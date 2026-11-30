package com.disney.wdpro.rate_app;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class b implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler defaultExceptionHandler;
    SharedPreferences preferences;

    public b(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Context context) {
        this.preferences = context.getSharedPreferences("apprate_prefs", 0);
        this.defaultExceptionHandler = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.preferences.edit().putBoolean("pref_app_has_crashed", true).commit();
        this.defaultExceptionHandler.uncaughtException(thread, th);
    }
}
