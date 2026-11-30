package me;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
public final class a {
    public static void a(String str, String str2) {
        if (Log.isLoggable(str, 2)) {
            LogInstrumentation.v(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (Log.isLoggable(str, 5)) {
            LogInstrumentation.w(str, str2);
        }
    }
}
