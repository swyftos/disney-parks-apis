package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z3 extends AbstractC1324b4 {
    private final AlarmManager d;
    private AbstractC1389o e;
    private Integer f;

    protected Z3(m4 m4Var) {
        super(m4Var);
        this.d = (AlarmManager) this.a.f().getSystemService("alarm");
    }

    private final int o() {
        if (this.f == null) {
            this.f = Integer.valueOf("measurement".concat(String.valueOf(this.a.f().getPackageName())).hashCode());
        }
        return this.f.intValue();
    }

    private final PendingIntent p() {
        Context contextF = this.a.f();
        return PendingIntent.getBroadcast(contextF, 0, new Intent().setClassName(contextF, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.P.a);
    }

    private final AbstractC1389o q() {
        if (this.e == null) {
            this.e = new Y3(this, this.b.c0());
        }
        return this.e;
    }

    @TargetApi(24)
    private final void r() {
        JobScheduler jobScheduler = (JobScheduler) this.a.f().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(o());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1324b4
    protected final boolean l() {
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        r();
        return false;
    }

    public final void m() {
        i();
        this.a.b().v().a("Unscheduling upload");
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(p());
        }
        q().b();
        r();
    }

    public final void n(long j) {
        i();
        this.a.d();
        Context contextF = this.a.f();
        if (!t4.Y(contextF)) {
            this.a.b().q().a("Receiver not registered/enabled");
        }
        if (!t4.Z(contextF, false)) {
            this.a.b().q().a("Service not registered/enabled");
        }
        m();
        this.a.b().v().b("Scheduling upload, millis", Long.valueOf(j));
        this.a.c().c();
        this.a.z();
        if (j < Math.max(0L, ((Long) C1366j1.y.a(null)).longValue()) && !q().e()) {
            q().d(j);
        }
        this.a.d();
        Context contextF2 = this.a.f();
        ComponentName componentName = new ComponentName(contextF2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iO = o();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.Q.a(contextF2, new JobInfo.Builder(iO, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }
}
