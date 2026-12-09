package com.example.liquidworkout;

import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.os.*;
import android.widget.*;
import java.util.*;

public class WorkoutWidget extends AppWidgetProvider {
    static final String P="workout_widget";
    static final String[] DAYS={"ТОЛКАЙ","ТЯНИ","НОГИ"};
    static final String[][] EX={
      {"Жим лёжа в Смите — 3 × 6–8","Жим на наклонной — 3 × 8–10","Жим плеч в тренажёре — 3 × 8–10","Махи в стороны — 3 × 12–15","Разгибание на блоке — 3 × 10–12","Отжимания в тренажёре — 3 × 8–12"},
      {"Тяга верхнего блока — 3 × 8–10","Тяга с упором в грудь — 3 × 8–10","Тяга Пендлея — 3 × 6–8","Обратная бабочка — 3 × 12–15","Сгибание Скотта — 3 × 8–12","Молотки на блоке — 3 × 10–12"},
      {"Присед в Смите — 3 × 6–8","Румынская тяга — 3 × 8–10","Гакк-присед — 3 × 8–12","Сгибание ног лёжа — 3 × 10–12","Подъём на носки — 3 × 10–15","Подъём ног лёжа — 3 × 10–15"}
    };
    static int scheduledDay() {
        Calendar c=Calendar.getInstance(); int d=c.get(Calendar.DAY_OF_WEEK);
        return d==Calendar.MONDAY?0:d==Calendar.WEDNESDAY?1:d==Calendar.FRIDAY?2:-1;
    }
    static void update(Context c, AppWidgetManager m, int id) {
        SharedPreferences p=c.getSharedPreferences(P,0);
        int day=p.getInt("day",scheduledDay()); if(day<0||day>2) day=scheduledDay();
        RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
        int[] btn={R.id.mon,R.id.wed,R.id.fri};
        for(int x=0;x<3;x++) v.setOnClickPendingIntent(btn[x],action(c,"DAY",id,x));
        v.setTextViewText(R.id.dayTitle, day<0?"СЕГОДНЯ: ОТДЫХ":"ДЕНЬ "+(day+1)+": "+DAYS[day]);
        StringBuilder s=new StringBuilder(); int count=0;
        if(day>=0) for(int x=0;x<6;x++){
            boolean done=p.getBoolean("d"+day+"e"+x,false); if(done) count++;
            s.append(done?"✓  ":"○  ").append(EX[day][x]).append("\n");
            v.setOnClickPendingIntent(R.id.exercises,action(c,"TOGGLE",id,x));
        } else s.append("Сегодня отдых или лёгкая растяжка.\n");
        v.setTextViewText(R.id.exercises,s.toString());
        v.setProgressBar(R.id.bar,6,count,false); v.setTextViewText(R.id.progress,"ПРОГРЕСС "+count+"/6");
        long until=p.getLong("until",0); long now=System.currentTimeMillis();
        if(until>now) v.setTextViewText(R.id.timer,"ОТДЫХ "+((until-now+999)/1000)+"с");
        else v.setTextViewText(R.id.timer,"ОТДЫХ 90с");
        v.setOnClickPendingIntent(R.id.timer,action(c,"TIMER",id,0));
        m.updateAppWidget(id,v);
    }
    static PendingIntent action(Context c,String a,int id,int value){
        Intent i=new Intent(c,WorkoutWidget.class); i.setAction("com.example.liquidworkout."+a); i.putExtra("value",value);
        return PendingIntent.getBroadcast(c, id*20+value+(a.equals("DAY")?100:a.equals("TOGGLE")?200:a.equals("TIMER")?300:0),i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
    }
    @Override public void onReceive(Context c,Intent i){
        super.onReceive(c,i); String a=i.getAction(); SharedPreferences p=c.getSharedPreferences(P,0);
        if("com.example.liquidworkout.DAY".equals(a)) p.edit().putInt("day",i.getIntExtra("value",0)).apply();
        if("com.example.liquidworkout.TOGGLE".equals(a)){
            int d=p.getInt("day",scheduledDay()); if(d>=0){int x=i.getIntExtra("value",0); String k="d"+d+"e"+x;p.edit().putBoolean(k,!p.getBoolean(k,false)).apply();}
        }
        if("com.example.liquidworkout.TIMER".equals(a)) p.edit().putLong("until",System.currentTimeMillis()+90000).apply();
        AppWidgetManager m=AppWidgetManager.getInstance(c);
        int[] ids=m.getAppWidgetIds(new ComponentName(c,WorkoutWidget.class));
        for(int id:ids) update(c,m,id);
    }
    @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids)update(c,m,id);}
}
