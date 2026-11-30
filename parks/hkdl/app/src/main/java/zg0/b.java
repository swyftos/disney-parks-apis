package zg0;

import android.content.Context;
import android.os.Environment;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public class b {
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
                if (e.d().ordinal() >= e.a.LOG_INFORMATION.ordinal()) {
                    LogInstrumentation.i("LOG", "Log folder will be " + a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
