package com.example.liquidworkout;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.content.*;
import android.view.View;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(24,32,24,24);
        l.setBackgroundColor(0xFF10131A);
        TextView t=new TextView(this); t.setText("LIQUID WORKOUT"); t.setTextSize(24); t.setTextColor(0xFFFFFFFF); l.addView(t);
        TextView info=new TextView(this); info.setText("Добавь виджет на главный экран: удерживай пустое место → Виджеты → Liquid Workout.\n\nПН — Толкай\nСР — Тяни\nПТ — Ноги\nОстальные дни — отдых.\n\nНажимай на упражнения в виджете, чтобы отмечать выполнение. Кнопка «Отдых» запускает таймер.");
        info.setTextColor(0xFFE0E4EC); info.setTextSize(16); info.setPadding(0,24,0,24); l.addView(info);
        Button b1=new Button(this); b1.setText("Обновить виджет"); b1.setOnClickListener(v -> {
            Intent i=new Intent(this, WorkoutWidget.class); i.setAction("android.appwidget.action.APPWIDGET_UPDATE");
            int[] ids=android.appwidget.AppWidgetManager.getInstance(this).getAppWidgetIds(new android.content.ComponentName(this,WorkoutWidget.class));
            i.putExtra(android.appwidget.AppWidgetManager.EXTRA_APPWIDGET_IDS,ids); sendBroadcast(i);
        }); l.addView(b1); setContentView(l);
    }
}
