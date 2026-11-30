package ql0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class d implements Application.ActivityLifecycleCallbacks {
    private int a = 0;
    private Set<String> b = new HashSet();

    d() {
    }

    boolean a() {
        c cVarP = c.P();
        if (cVarP == null || cVarP.K() == null) {
            return false;
        }
        j.l("activitiesOnStack_: " + this.b + " Current Activity: " + cVarP.K());
        return this.b.contains(cVarP.K().toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        c cVarP = c.P();
        j.l("onActivityCreated, activity = " + activity + " branch: " + cVarP + " Activities on stack: " + this.b);
        if (cVarP == null) {
            return;
        }
        cVarP.B0(c.e.PENDING);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        c cVarP = c.P();
        j.l("onActivityDestroyed, activity = " + activity + " branch: " + cVarP);
        if (cVarP == null) {
            return;
        }
        if (cVarP.K() == activity) {
            cVarP.o.clear();
        }
        this.b.remove(activity.toString());
        j.l("activitiesOnStack_: " + this.b);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        c cVarP = c.P();
        j.l("onActivityPaused, activity = " + activity + " branch: " + cVarP);
        if (cVarP == null) {
            return;
        }
        cVarP.V();
        j.l("activityCnt_: " + this.a);
        j.l("activitiesOnStack_: " + this.b);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        c cVarP = c.P();
        j.l("onActivityResumed, activity = " + activity + " branch: " + cVarP);
        if (cVarP == null) {
            return;
        }
        boolean zI = c.i();
        j.l("bypassIntentState: " + zI);
        if (!zI) {
            cVarP.m0(activity);
        }
        if (cVarP.N() == c.g.UNINITIALISED && !c.C) {
            if (c.R() == null) {
                j.l("initializing session on user's behalf (onActivityResumed called but SESSION_STATE = UNINITIALISED)");
                c.t0(activity).c(true).b();
            } else {
                j.l("onActivityResumed called and SESSION_STATE = UNINITIALISED, however this is a " + c.R() + " plugin, so we are NOT initializing session on user's behalf");
            }
        }
        this.b.add(activity.toString());
        j.l("activityCnt_: " + this.a);
        j.l("activitiesOnStack_: " + this.b);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        c cVarP = c.P();
        j.l("onActivityStarted, activity = " + activity + " branch: " + cVarP + " Activities on stack: " + this.b);
        if (cVarP == null) {
            return;
        }
        cVarP.o = new WeakReference<>(activity);
        cVarP.B0(c.e.PENDING);
        this.a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        c cVarP = c.P();
        j.l("onActivityStopped, activity = " + activity + " branch: " + cVarP);
        if (cVarP == null) {
            return;
        }
        this.a--;
        j.l("activityCnt_: " + this.a);
        if (this.a < 1) {
            cVarP.A0(false);
            cVarP.r();
            this.a = 0;
            j.l("activityCnt_: reset to 0");
        }
        j.l("activitiesOnStack_: " + this.b);
    }
}
