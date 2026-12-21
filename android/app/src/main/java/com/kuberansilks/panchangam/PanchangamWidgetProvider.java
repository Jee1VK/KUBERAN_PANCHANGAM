package com.kuberansilks.panchangam;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Native Android Home-Screen Widget for Kuberan Panchangam.
 * Zero network calls, zero PII, 100% offline-safe RemoteViews widget.
 */
public class PanchangamWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        String todayLabel = new SimpleDateFormat("EEE, dd MMM yyyy", Locale.ENGLISH).format(new Date());
        for (int appWidgetId : appWidgetIds) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_panchangam);
            views.setTextViewText(R.id.widget_title, "KUBERAN PANCHANGAM");
            views.setTextViewText(R.id.widget_date, todayLabel);
            views.setTextViewText(R.id.widget_subtitle, "Tap for Tithi, Nakshatra & Rahu Kala");

            Intent launchIntent = new Intent(context, MainActivity.class);
            launchIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            PendingIntent pendingIntent = PendingIntent.getActivity(
                    context,
                    0,
                    launchIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );
            views.setOnClickPendingIntent(R.id.widget_root, pendingIntent);
            appWidgetManager.updateAppWidget(appWidgetId, views);
        }
    }
}
