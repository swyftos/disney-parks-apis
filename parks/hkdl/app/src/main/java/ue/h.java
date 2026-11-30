package ue;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
class h {
    private static final h a = new h();

    private h() {
    }

    static h c() {
        return a;
    }

    void a(Context context) {
        l.c("browserSwitch.request", context);
    }

    i b(Context context) {
        String strA = l.a("browserSwitch.request", context);
        if (strA == null) {
            return null;
        }
        try {
            return i.a(strA);
        } catch (JSONException e) {
            LogInstrumentation.d("BrowserSwitch", e.getMessage());
            LogInstrumentation.d("BrowserSwitch", Arrays.toString(e.getStackTrace()));
            return null;
        }
    }

    void d(i iVar, Context context) {
        try {
            l.b("browserSwitch.request", iVar.h(), context);
        } catch (JSONException e) {
            LogInstrumentation.d("BrowserSwitch", e.getMessage());
            LogInstrumentation.d("BrowserSwitch", Arrays.toString(e.getStackTrace()));
        }
    }
}
