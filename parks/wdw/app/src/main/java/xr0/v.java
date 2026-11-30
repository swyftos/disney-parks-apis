package xr0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Pair;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class v implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String b;
    static String c;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String d;

    /* JADX INFO: Incorrect field signature: Llong; */
    private final List a = new ArrayList();

    static {
        b(false);
    }

    public static /* synthetic */ void b(boolean z) {
        if (z) {
            b(false);
        }
        b = s0.b("c|{dRpNVDMmQKCXfb^OoeB");
        c = s0.b("`~lfCkUZ\n[MT[@IO9\u0010");
        d = s0.b("`~lfCkUZ\nYIR]HH\u0011#");
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        try {
            try {
                for (Pair pair : this.a) {
                    sb.append((String) pair.first);
                    sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                    sb.append(pair.second);
                    sb.append(";");
                }
            } catch (Exception e) {
                f0.b(e);
            } finally {
                this.a.clear();
            }
        } catch (Exception e2) {
            f0.b(e2);
        }
        return sb.toString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            if (this.a.size() < 10) {
                this.a.add(new Pair("2", Long.valueOf(System.currentTimeMillis())));
            }
            a.a.g(b, d + activity.getLocalClassName(), new Throwable[0]);
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            if (this.a.size() < 10) {
                this.a.add(new Pair("3", Long.valueOf(System.currentTimeMillis())));
            }
            a.a.g(b, c + activity.getLocalClassName(), new Throwable[0]);
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
