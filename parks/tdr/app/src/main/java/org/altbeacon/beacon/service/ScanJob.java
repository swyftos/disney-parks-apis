package org.altbeacon.beacon.service;

import Ib.e;
import Jb.d;
import Lb.m;
import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import java.util.ArrayList;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@TargetApi(21)
public class ScanJob extends JobService {
    private static final String f = "ScanJob";
    private static int g = -1;
    private static int h = -1;
    private org.altbeacon.beacon.service.a c;
    private m a = null;
    private Handler b = new Handler();
    private boolean d = false;
    private boolean e = false;

    class a implements Runnable {
        final /* synthetic */ JobParameters a;

        /* JADX INFO: renamed from: org.altbeacon.beacon.service.ScanJob$a$a, reason: collision with other inner class name */
        class RunnableC0174a implements Runnable {

            /* JADX INFO: renamed from: org.altbeacon.beacon.service.ScanJob$a$a$a, reason: collision with other inner class name */
            class RunnableC0175a implements Runnable {
                RunnableC0175a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanJob.this.q();
                }
            }

            RunnableC0174a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.d(ScanJob.f, "Scan job runtime expired: " + ScanJob.this, new Object[0]);
                ScanJob.this.t();
                ScanJob.this.a.n();
                a aVar = a.this;
                ScanJob.this.jobFinished(aVar.a, false);
                ScanJob.this.b.post(new RunnableC0175a());
            }
        }

        a(JobParameters jobParameters) {
            this.a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zS;
            BeaconManager.E(ScanJob.this).F();
            if (!ScanJob.this.o()) {
                d.b(ScanJob.f, "Cannot allocate a scanner to look for beacons.  System resources are low.", new Object[0]);
                ScanJob.this.jobFinished(this.a, false);
            }
            b.g().e(ScanJob.this.getApplicationContext());
            if (this.a.getJobId() == ScanJob.l(ScanJob.this)) {
                d.d(ScanJob.f, "Running immediate scan job: instance is " + ScanJob.this, new Object[0]);
            } else {
                d.d(ScanJob.f, "Running periodic scan job: instance is " + ScanJob.this, new Object[0]);
            }
            ArrayList<ScanResult> arrayList = new ArrayList(b.g().d());
            d.a(ScanJob.f, "Processing %d queued scan results", Integer.valueOf(arrayList.size()));
            for (ScanResult scanResult : arrayList) {
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord != null && ScanJob.this.c != null) {
                    ScanJob.this.c.q(scanResult.getDevice(), scanResult.getRssi(), scanRecord.getBytes(), (scanResult.getTimestampNanos() / 1000000) + (System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
            }
            d.a(ScanJob.f, "Done processing queued scan results", new Object[0]);
            synchronized (ScanJob.this) {
                try {
                    if (ScanJob.this.e) {
                        d.a(ScanJob.f, "Quitting scan job before we even start.  Somebody told us to stop.", new Object[0]);
                        ScanJob.this.jobFinished(this.a, false);
                        return;
                    }
                    if (ScanJob.this.d) {
                        d.a(ScanJob.f, "Scanning already started.  Resetting for current parameters", new Object[0]);
                        zS = ScanJob.this.p();
                    } else {
                        zS = ScanJob.this.s();
                    }
                    ScanJob.this.b.removeCallbacksAndMessages(null);
                    if (!zS) {
                        d.d(ScanJob.f, "Scanning not started so Scan job is complete.", new Object[0]);
                        ScanJob.this.t();
                        ScanJob.this.a.n();
                        d.a(ScanJob.f, "ScanJob Lifecycle STOP (start fail): " + ScanJob.this, new Object[0]);
                        ScanJob.this.jobFinished(this.a, false);
                    } else if (ScanJob.this.a != null) {
                        d.d(ScanJob.f, "Scan job running for " + ScanJob.this.a.l() + " millis", new Object[0]);
                        ScanJob.this.b.postDelayed(new RunnableC0174a(), (long) ScanJob.this.a.l());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static int l(Context context) {
        if (g < 0) {
            return m(context, "immediateScanJobId");
        }
        d.d(f, "Using ImmediateScanJobId from static override: " + g, new Object[0]);
        return g;
    }

    private static int m(Context context, String str) {
        ServiceInfo serviceInfo;
        Bundle bundle;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ScanJob.class), 128);
        } catch (PackageManager.NameNotFoundException unused) {
            serviceInfo = null;
        }
        if (serviceInfo == null || (bundle = ((PackageItemInfo) serviceInfo).metaData) == null || bundle.get(str) == null) {
            throw new RuntimeException("Cannot get job id from manifest.  Make sure that the " + str + " is configured in the manifest for the ScanJob.");
        }
        int i = ((PackageItemInfo) serviceInfo).metaData.getInt(str);
        d.d(f, "Using " + str + " from manifest: " + i, new Object[0]);
        return i;
    }

    public static int n(Context context) {
        if (g < 0) {
            return m(context, "periodicScanJobId");
        }
        d.d(f, "Using PeriodicScanJobId from static override: " + h, new Object[0]);
        return h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        m mVarM = m.m(this);
        this.a = mVarM;
        if (mVarM == null) {
            return false;
        }
        org.altbeacon.beacon.service.a aVar = new org.altbeacon.beacon.service.a(this);
        this.a.o(System.currentTimeMillis());
        aVar.u(this.a.i());
        aVar.v(this.a.j());
        aVar.s(this.a.e());
        aVar.t(this.a.f());
        if (aVar.i() == null) {
            try {
                aVar.h(this.a.c().booleanValue(), null);
            } catch (OutOfMemoryError unused) {
                d.f(f, "Failed to create CycledLeScanner thread.", new Object[0]);
                return false;
            }
        }
        this.c = aVar;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        org.altbeacon.beacon.service.a aVar;
        if (this.a == null || (aVar = this.c) == null) {
            return false;
        }
        aVar.z();
        long jLongValue = (this.a.c().booleanValue() ? this.a.d() : this.a.h()).longValue();
        long jLongValue2 = (this.a.c().booleanValue() ? this.a.b() : this.a.g()).longValue();
        if (this.c.i() != null) {
            this.c.i().u(jLongValue, jLongValue2, this.a.c().booleanValue());
        }
        this.d = true;
        if (jLongValue <= 0) {
            d.f(f, "Starting scan with scan period of zero.  Exiting ScanJob.", new Object[0]);
            if (this.c.i() != null) {
                this.c.i().y();
            }
            return false;
        }
        if (this.c.l().size() > 0 || this.c.k().i().size() > 0) {
            if (this.c.i() != null) {
                this.c.i().w();
            }
            return true;
        }
        if (this.c.i() != null) {
            this.c.i().y();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        m mVar = this.a;
        if (mVar != null) {
            if (mVar.c().booleanValue()) {
                r();
            } else {
                d.a(f, "In foreground mode, schedule next scan", new Object[0]);
                b.g().f(this);
            }
        }
    }

    private void r() {
        if (this.a != null) {
            String str = f;
            d.a(str, "Checking to see if we need to start a passive scan", new Object[0]);
            if (this.a.i().g()) {
                d.d(str, "We are inside a beacon region.  We will not scan between cycles.", new Object[0]);
                return;
            }
            org.altbeacon.beacon.service.a aVar = this.c;
            if (aVar != null) {
                aVar.x(this.a.e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s() {
        BeaconManager beaconManagerE = BeaconManager.E(getApplicationContext());
        beaconManagerE.e0(true);
        if (beaconManagerE.U()) {
            d.d(f, "scanJob version %s is starting up on the main process", "2.19");
        } else {
            String str = f;
            d.d(str, "beaconScanJob library version %s is starting up on a separate process", "2.19");
            Ob.a aVar = new Ob.a(this);
            d.d(str, "beaconScanJob PID is " + aVar.b() + " with process name " + aVar.c(), new Object[0]);
        }
        c.M(new e(this, BeaconManager.z()));
        return p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        this.d = false;
        org.altbeacon.beacon.service.a aVar = this.c;
        if (aVar != null) {
            aVar.z();
            if (this.c.i() != null) {
                this.c.i().y();
                this.c.i().i();
            }
        }
        d.a(f, "Scanning stopped", new Object[0]);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d.d(f, "ScanJob Lifecycle START: " + this, new Object[0]);
        new Thread(new a(jobParameters)).start();
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        String str = f;
        d.a(str, "onStopJob called", new Object[0]);
        synchronized (this) {
            try {
                this.e = true;
                if (jobParameters.getJobId() == n(this)) {
                    d.d(str, "onStopJob called for periodic scan " + this, new Object[0]);
                } else {
                    d.d(str, "onStopJob called for immediate scan " + this, new Object[0]);
                }
                d.d(str, "ScanJob Lifecycle STOP: " + this, new Object[0]);
                this.b.removeCallbacksAndMessages(null);
                BeaconManager.E(this).F();
                t();
                r();
                org.altbeacon.beacon.service.a aVar = this.c;
                if (aVar != null) {
                    aVar.A();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }
}
