package com.microblink.blinkcard.util;

import android.content.Context;
import android.os.Environment;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public class a {
    private static String a;

    public static synchronized String a(Context context) {
        String absolutePath;
        try {
            if (a == null) {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    absolutePath = Environment.getExternalStorageDirectory().toString();
                } else {
                    absolutePath = context != null ? context.getCacheDir().getAbsolutePath() : Environment.getDataDirectory().getAbsolutePath();
                }
                a = absolutePath + "/Documents/microblink";
                if (b.d().ordinal() >= b.a.LOG_INFORMATION.ordinal()) {
                    LogInstrumentation.i("LOG", "Log folder will be " + a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
