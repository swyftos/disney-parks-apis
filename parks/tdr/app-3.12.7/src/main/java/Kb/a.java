package Kb;

import Jb.d;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: BackgroundPowerSaverInternal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@TargetApi(18)
public class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BeaconManager f5073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5074b = 0;

    public a(Context context) {
        this.f5073a = BeaconManager.E(context);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i10 = this.f5074b - 1;
        this.f5074b = i10;
        d.a("BackgroundPowerSaver", "activity paused: %s active activities: %s", activity, Integer.valueOf(i10));
        if (this.f5074b < 1) {
            d.a("BackgroundPowerSaver", "setting background mode", new Object[0]);
            this.f5073a.b0(true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i10 = this.f5074b + 1;
        this.f5074b = i10;
        if (i10 < 1) {
            d.a("BackgroundPowerSaver", "reset active activity count on resume.  It was %s", Integer.valueOf(i10));
            this.f5074b = 1;
        }
        this.f5073a.b0(false);
        d.a("BackgroundPowerSaver", "activity resumed: %s active activities: %s", activity, Integer.valueOf(this.f5074b));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
