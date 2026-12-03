package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N3 {
    private final Context a;

    public N3(Context context) {
        C0819m.l(context);
        this.a = context;
    }

    private final C1410s1 k() {
        return W1.H(this.a, null, null).b();
    }

    public final int a(final Intent intent, int i, final int i2) {
        W1 w1H = W1.H(this.a, null, null);
        final C1410s1 c1410s1B = w1H.b();
        if (intent == null) {
            c1410s1B.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        w1H.d();
        c1410s1B.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.L3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c(i2, c1410s1B, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzgw(m4.f0(this.a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void c(int i, C1410s1 c1410s1, Intent intent) {
        if (((T4.x) this.a).a(i)) {
            c1410s1.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            k().v().a("Completed wakeful intent.");
            ((T4.x) this.a).b(intent);
        }
    }

    final /* synthetic */ void d(C1410s1 c1410s1, JobParameters jobParameters) {
        c1410s1.v().a("AppMeasurementJobService processed last upload request.");
        ((T4.x) this.a).c(jobParameters, false);
    }

    public final void e() {
        W1 w1H = W1.H(this.a, null, null);
        C1410s1 c1410s1B = w1H.b();
        w1H.d();
        c1410s1B.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        W1 w1H = W1.H(this.a, null, null);
        C1410s1 c1410s1B = w1H.b();
        w1H.d();
        c1410s1B.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        m4 m4VarF0 = m4.f0(this.a);
        m4VarF0.a().z(new M3(this, m4VarF0, runnable));
    }

    @TargetApi(24)
    public final boolean i(final JobParameters jobParameters) {
        W1 w1H = W1.H(this.a, null, null);
        final C1410s1 c1410s1B = w1H.b();
        String string = jobParameters.getExtras().getString("action");
        w1H.d();
        c1410s1B.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.K3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(c1410s1B, jobParameters);
            }
        });
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
