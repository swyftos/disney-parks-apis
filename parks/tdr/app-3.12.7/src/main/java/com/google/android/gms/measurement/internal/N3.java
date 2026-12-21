package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class N3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29673a;

    public N3(Context context) {
        C2608m.l(context);
        this.f29673a = context;
    }

    private final C3199s1 k() {
        return W1.H(this.f29673a, null, null).b();
    }

    public final int a(final Intent intent, int i10, final int i11) {
        W1 w1H = W1.H(this.f29673a, null, null);
        final C3199s1 c3199s1B = w1H.b();
        if (intent == null) {
            c3199s1B.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        w1H.d();
        c3199s1B.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.L3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29657a.c(i11, c3199s1B, intent);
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
            return new zzgw(m4.f0(this.f29673a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void c(int i10, C3199s1 c3199s1, Intent intent) {
        if (((S4.x) this.f29673a).a(i10)) {
            c3199s1.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i10));
            k().v().a("Completed wakeful intent.");
            ((S4.x) this.f29673a).b(intent);
        }
    }

    final /* synthetic */ void d(C3199s1 c3199s1, JobParameters jobParameters) {
        c3199s1.v().a("AppMeasurementJobService processed last upload request.");
        ((S4.x) this.f29673a).c(jobParameters, false);
    }

    public final void e() {
        W1 w1H = W1.H(this.f29673a, null, null);
        C3199s1 c3199s1B = w1H.b();
        w1H.d();
        c3199s1B.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        W1 w1H = W1.H(this.f29673a, null, null);
        C3199s1 c3199s1B = w1H.b();
        w1H.d();
        c3199s1B.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        m4 m4VarF0 = m4.f0(this.f29673a);
        m4VarF0.a().z(new M3(this, m4VarF0, runnable));
    }

    @TargetApi(24)
    public final boolean i(final JobParameters jobParameters) {
        W1 w1H = W1.H(this.f29673a, null, null);
        final C3199s1 c3199s1B = w1H.b();
        String string = jobParameters.getExtras().getString("action");
        w1H.d();
        c3199s1B.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.K3
            @Override // java.lang.Runnable
            public final void run() {
                this.f29648a.d(c3199s1B, jobParameters);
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
