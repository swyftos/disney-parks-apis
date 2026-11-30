package net.zetetic.database;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
@Instrumented
public class LogcatTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public boolean a(String str, int i) {
        return Log.isLoggable(str, i);
    }

    @Override // net.zetetic.database.LogTarget
    public void b(int i, String str, String str2, Throwable th) {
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
            case Http2.TYPE_GOAWAY /* 7 */:
                Log.wtf(str, str2, th);
                break;
        }
    }
}
