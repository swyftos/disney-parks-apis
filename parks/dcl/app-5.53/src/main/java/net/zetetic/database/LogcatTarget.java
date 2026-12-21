package net.zetetic.database;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Instrumented
public class LogcatTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public boolean isLoggable(String str, int i) {
        return Log.isLoggable(str, i);
    }

    @Override // net.zetetic.database.LogTarget
    public void log(int i, String str, String str2, Throwable th) {
        switch (i) {
            case 2:
                LogInstrumentation.v(str, str2, th);
                break;
            case 3:
                LogInstrumentation.d(str, str2, th);
                break;
            case 4:
                LogInstrumentation.i(str, str2, th);
                break;
            case 5:
                LogInstrumentation.w(str, str2, th);
                break;
            case 6:
                LogInstrumentation.e(str, str2, th);
                break;
            case 7:
                Log.wtf(str, str2, th);
                break;
        }
    }
}
