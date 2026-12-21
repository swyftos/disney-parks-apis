package org.altbeacon.beacon.service;

import Jb.d;
import Lb.m;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import org.altbeacon.beacon.BeaconManager;

/* JADX INFO: compiled from: ScanJobScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f49769e = "b";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f49770f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile b f49771g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Gb.b f49774c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f49772a = 0L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ScanResult> f49773b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f49775d = true;

    private b() {
    }

    private void b(Context context, BeaconManager beaconManager, m mVar) {
        mVar.a(beaconManager);
        String str = f49769e;
        boolean z10 = false;
        d.a(str, "Applying scan job settings with background mode " + mVar.c(), new Object[0]);
        if (this.f49775d && mVar.c().booleanValue()) {
            d.a(str, "This is the first time we schedule a job and we are in background, set immediate scan flag to true in order to trigger the HW filter install.", new Object[0]);
            z10 = true;
        }
        h(context, mVar, z10);
    }

    public static b g() {
        b bVar;
        b bVar2 = f49771g;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (f49770f) {
            try {
                bVar = f49771g;
                if (bVar == null) {
                    bVar = new b();
                    f49771g = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private void h(Context context, m mVar, boolean z10) {
        long jElapsedRealtime;
        e(context);
        long jK = mVar.k() - mVar.l();
        if (z10) {
            d.a(f49769e, "We just woke up in the background based on a new scan result or first run of the app. Start scan job immediately.", new Object[0]);
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = jK > 0 ? SystemClock.elapsedRealtime() % ((long) mVar.k()) : 0L;
            if (jElapsedRealtime < 50) {
                jElapsedRealtime = 50;
            }
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (mVar.i().i().size() + mVar.j().size() <= 0) {
            d.a(f49769e, "We are not monitoring or ranging any regions.  We are going to cancel all scan jobs.", new Object[0]);
            jobScheduler.cancel(ScanJob.l(context));
            jobScheduler.cancel(ScanJob.n(context));
            new a(context).z();
            return;
        }
        if (!z10 && mVar.c().booleanValue()) {
            d.a(f49769e, "Not scheduling an immediate scan because we are in background mode.   Cancelling existing immediate ScanJob.", new Object[0]);
            jobScheduler.cancel(ScanJob.l(context));
        } else if (jElapsedRealtime < mVar.k() - 50) {
            String str = f49769e;
            d.a(str, "Scheduling immediate ScanJob to run in " + jElapsedRealtime + " millis", new Object[0]);
            int iSchedule = jobScheduler.schedule(new JobInfo.Builder(ScanJob.l(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle()).setMinimumLatency(jElapsedRealtime).setOverrideDeadline(jElapsedRealtime).build());
            if (iSchedule < 0) {
                d.b(str, "Failed to schedule an immediate scan job.  Beacons will not be detected. Error: " + iSchedule, new Object[0]);
            } else if (this.f49775d) {
                d.a(str, "First immediate scan job scheduled successful, change the flag to false.", new Object[0]);
                this.f49775d = false;
            }
        } else {
            d.a(f49769e, "Not scheduling immediate scan, assuming periodic is about to run", new Object[0]);
        }
        JobInfo.Builder extras = new JobInfo.Builder(ScanJob.n(context), new ComponentName(context, (Class<?>) ScanJob.class)).setPersisted(true).setExtras(new PersistableBundle());
        extras.setPeriodic(mVar.k(), 0L).build();
        JobInfo jobInfoBuild = extras.build();
        String str2 = f49769e;
        d.a(str2, "Scheduling periodic ScanJob " + jobInfoBuild + " to run every " + mVar.k() + " millis", new Object[0]);
        int iSchedule2 = jobScheduler.schedule(jobInfoBuild);
        if (iSchedule2 < 0) {
            d.b(str2, "Failed to schedule a periodic scan job.  Beacons will not be detected. Error: " + iSchedule2, new Object[0]);
        }
    }

    public void a(Context context, BeaconManager beaconManager) {
        d.a(f49769e, "Applying settings to ScanJob", new Object[0]);
        b(context, beaconManager, m.m(context));
    }

    public void c(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.cancel(ScanJob.l(context));
        jobScheduler.cancel(ScanJob.n(context));
        Gb.b bVar = this.f49774c;
        if (bVar != null) {
            bVar.c();
        }
        this.f49775d = true;
    }

    List<ScanResult> d() {
        List<ScanResult> list = this.f49773b;
        this.f49773b = new ArrayList();
        return list;
    }

    void e(Context context) {
        if (this.f49774c == null) {
            this.f49774c = Gb.b.a(context);
        }
        this.f49774c.b();
    }

    public void f(Context context) {
        h(context, m.m(context), false);
    }

    public void i(Context context, List<ScanResult> list) {
        if (list != null) {
            this.f49773b.addAll(list);
        }
        synchronized (this) {
            if (System.currentTimeMillis() - this.f49772a.longValue() <= 10000) {
                d.a(f49769e, "Not scheduling an immediate scan job because we just did recently.", new Object[0]);
                return;
            }
            d.a(f49769e, "scheduling an immediate scan job because last did " + (System.currentTimeMillis() - this.f49772a.longValue()) + "millis ago.", new Object[0]);
            this.f49772a = Long.valueOf(System.currentTimeMillis());
            h(context, m.m(context), true);
        }
    }
}
