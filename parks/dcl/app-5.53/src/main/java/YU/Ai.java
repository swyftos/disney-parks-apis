package YU;

import PwJ.Tgm.Nzw;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.cyberfend.cyfsecurity.CYFMonitor;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class Ai implements Application.ActivityLifecycleCallbacks {
    static String DYZNZ;
    static String VjlKVu;
    static String smSqc;
    static String wAFTDs;
    static Nzw wscOqq;
    private int VDqOph = 0;
    private int AVWDHn = 0;

    static {
        ADB(false);
    }

    public static /* synthetic */ void ADB(boolean z) {
        if (z) {
            ADB(false);
        }
        VjlKVu = CircleProgressBar.zw("Xfkf[@XR\u0002bRzgPGG\u0010\u0019");
        wscOqq = CircleProgressBar.zw("Xfkf[@XR\u0002eElrVMZO]\u0002\u0017");
        DYZNZ = CircleProgressBar.zw("Xfkf[@XR\u0002qAjuAF\u0019\n");
        wAFTDs = CircleProgressBar.zw("Xfkf[@XR\u0002sElsIGG\u0010");
        smSqc = CircleProgressBar.zw("UlyjNPOGGbAsjFC@AJ");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        O.i(smSqc, VjlKVu + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        O.i(smSqc, ((String) wscOqq) + activity.getLocalClassName(), new Throwable[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        O.i(smSqc, DYZNZ + activity.getLocalClassName(), new Throwable[0]);
        int i = this.VDqOph + (-1);
        this.VDqOph = i;
        if (i == 0) {
            CYFMonitor._stopCollectingSensorData();
            CYFMonitor.setActivityVisible(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        O.i(smSqc, wAFTDs + activity.getLocalClassName(), new Throwable[0]);
        if (this.VDqOph == 0) {
            CYFMonitor._startCollectingSensorData(activity);
            CYFMonitor.setActivityVisible(true);
        }
        this.VDqOph++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.AVWDHn == 0) {
            CYFMonitor._refreshDSCSignal(activity.getApplication());
        }
        this.AVWDHn++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.AVWDHn--;
    }
}
