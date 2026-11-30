package hq0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    static String c;
    static String d;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String e;
    static String f;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String g;
    private int a = 0;
    private int b = 0;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z) {
        if (z) {
            a(false);
        }
        c = s0.b("`~lfCkUZ\n{MT[@IO9");
        d = s0.b("`~lfCkUZ\nmMTZ_CRfT\u0014(");
        e = s0.b("`~lfCkUZ\njZBOYIO9\u0010");
        f = s0.b("mt~jV{BOOjIKBOMHhC");
        g = s0.b("`~lfCkUZ\nyIR]HH\u0011#");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity != null) {
            a.a.g(f, e + activity.getLocalClassName(), new Throwable[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity != null) {
            a.a.g(f, d + activity.getLocalClassName(), new Throwable[0]);
            com.cyberfend.cyfsecurity.c.b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        a.a.g(f, g + activity.getLocalClassName(), new Throwable[0]);
        try {
            int iMax = Math.max(0, this.a - 1);
            this.a = iMax;
            if (iMax == 0) {
                com.cyberfend.cyfsecurity.c.i();
                com.cyberfend.cyfsecurity.c.B(false);
            }
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            a.a.g(f, c + activity.getLocalClassName(), new Throwable[0]);
            if (this.a == 0) {
                com.cyberfend.cyfsecurity.c.h(activity);
                com.cyberfend.cyfsecurity.c.B(true);
            }
            this.a++;
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            if (this.b == 0) {
                com.cyberfend.cyfsecurity.c.g(activity.getApplication());
            }
            this.b++;
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            this.b--;
        } catch (Exception e2) {
            f0.b(e2);
        }
    }
}
