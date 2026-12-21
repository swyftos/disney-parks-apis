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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@TargetApi(21)
public class ScanJob extends JobService {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f49737f = "ScanJob";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f49738g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f49739h = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.altbeacon.beacon.service.a f49742c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f49740a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f49741b = new Handler();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f49743d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f49744e = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JobParameters f49745a;

        /* JADX INFO: renamed from: org.altbeacon.beacon.service.ScanJob$a$a, reason: collision with other inner class name */
        class RunnableC0462a implements Runnable {

            /* JADX INFO: renamed from: org.altbeacon.beacon.service.ScanJob$a$a$a, reason: collision with other inner class name */
            class RunnableC0463a implements Runnable {
                RunnableC0463a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanJob.this.q();
                }
            }

            RunnableC0462a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.d(ScanJob.f49737f, "Scan job runtime expired: " + ScanJob.this, new Object[0]);
                ScanJob.this.t();
                ScanJob.this.f49740a.n();
                a aVar = a.this;
                ScanJob.this.jobFinished(aVar.f49745a, false);
                ScanJob.this.f49741b.post(new RunnableC0463a());
            }
        }

        a(JobParameters jobParameters) {
            this.f49745a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zS;
            BeaconManager.E(ScanJob.this).F();
            if (!ScanJob.this.o()) {
                d.b(ScanJob.f49737f, "Cannot allocate a scanner to look for beacons.  System resources are low.", new Object[0]);
                ScanJob.this.jobFinished(this.f49745a, false);
            }
            b.g().e(ScanJob.this.getApplicationContext());
            if (this.f49745a.getJobId() == ScanJob.l(ScanJob.this)) {
                d.d(ScanJob.f49737f, "Running immediate scan job: instance is " + ScanJob.this, new Object[0]);
            } else {
                d.d(ScanJob.f49737f, "Running periodic scan job: instance is " + ScanJob.this, new Object[0]);
            }
            ArrayList<ScanResult> arrayList = new ArrayList(b.g().d());
            d.a(ScanJob.f49737f, "Processing %d queued scan results", Integer.valueOf(arrayList.size()));
            for (ScanResult scanResult : arrayList) {
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord != null && ScanJob.this.f49742c != null) {
                    ScanJob.this.f49742c.q(scanResult.getDevice(), scanResult.getRssi(), scanRecord.getBytes(), (scanResult.getTimestampNanos() / 1000000) + (System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
            }
            d.a(ScanJob.f49737f, "Done processing queued scan results", new Object[0]);
            synchronized (ScanJob.this) {
                try {
                    if (ScanJob.this.f49744e) {
                        d.a(ScanJob.f49737f, "Quitting scan job before we even start.  Somebody told us to stop.", new Object[0]);
                        ScanJob.this.jobFinished(this.f49745a, false);
                        return;
                    }
                    if (ScanJob.this.f49743d) {
                        d.a(ScanJob.f49737f, "Scanning already started.  Resetting for current parameters", new Object[0]);
                        zS = ScanJob.this.p();
                    } else {
                        zS = ScanJob.this.s();
                    }
                    ScanJob.this.f49741b.removeCallbacksAndMessages(null);
                    if (!zS) {
                        d.d(ScanJob.f49737f, "Scanning not started so Scan job is complete.", new Object[0]);
                        ScanJob.this.t();
                        ScanJob.this.f49740a.n();
                        d.a(ScanJob.f49737f, "ScanJob Lifecycle STOP (start fail): " + ScanJob.this, new Object[0]);
                        ScanJob.this.jobFinished(this.f49745a, false);
                    } else if (ScanJob.this.f49740a != null) {
                        d.d(ScanJob.f49737f, "Scan job running for " + ScanJob.this.f49740a.l() + " millis", new Object[0]);
                        ScanJob.this.f49741b.postDelayed(new RunnableC0462a(), (long) ScanJob.this.f49740a.l());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static int l(Context context) {
        if (f49738g < 0) {
            return m(context, "immediateScanJobId");
        }
        d.d(f49737f, "Using ImmediateScanJobId from static override: " + f49738g, new Object[0]);
        return f49738g;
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
        int i10 = ((PackageItemInfo) serviceInfo).metaData.getInt(str);
        d.d(f49737f, "Using " + str + " from manifest: " + i10, new Object[0]);
        return i10;
    }

    public static int n(Context context) {
        if (f49738g < 0) {
            return m(context, "periodicScanJobId");
        }
        d.d(f49737f, "Using PeriodicScanJobId from static override: " + f49739h, new Object[0]);
        return f49739h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        m mVarM = m.m(this);
        this.f49740a = mVarM;
        if (mVarM == null) {
            return false;
        }
        org.altbeacon.beacon.service.a aVar = new org.altbeacon.beacon.service.a(this);
        this.f49740a.o(System.currentTimeMillis());
        aVar.u(this.f49740a.i());
        aVar.v(this.f49740a.j());
        aVar.s(this.f49740a.e());
        aVar.t(this.f49740a.f());
        if (aVar.i() == null) {
            try {
                aVar.h(this.f49740a.c().booleanValue(), null);
            } catch (OutOfMemoryError unused) {
                d.f(f49737f, "Failed to create CycledLeScanner thread.", new Object[0]);
                return false;
            }
        }
        this.f49742c = aVar;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        org.altbeacon.beacon.service.a aVar;
        if (this.f49740a == null || (aVar = this.f49742c) == null) {
            return false;
        }
        aVar.z();
        long jLongValue = (this.f49740a.c().booleanValue() ? this.f49740a.d() : this.f49740a.h()).longValue();
        long jLongValue2 = (this.f49740a.c().booleanValue() ? this.f49740a.b() : this.f49740a.g()).longValue();
        if (this.f49742c.i() != null) {
            this.f49742c.i().u(jLongValue, jLongValue2, this.f49740a.c().booleanValue());
        }
        this.f49743d = true;
        if (jLongValue <= 0) {
            d.f(f49737f, "Starting scan with scan period of zero.  Exiting ScanJob.", new Object[0]);
            if (this.f49742c.i() != null) {
                this.f49742c.i().y();
            }
            return false;
        }
        if (this.f49742c.l().size() > 0 || this.f49742c.k().i().size() > 0) {
            if (this.f49742c.i() != null) {
                this.f49742c.i().w();
            }
            return true;
        }
        if (this.f49742c.i() != null) {
            this.f49742c.i().y();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        m mVar = this.f49740a;
        if (mVar != null) {
            if (mVar.c().booleanValue()) {
                r();
            } else {
                d.a(f49737f, "In foreground mode, schedule next scan", new Object[0]);
                b.g().f(this);
            }
        }
    }

    private void r() {
        if (this.f49740a != null) {
            String str = f49737f;
            d.a(str, "Checking to see if we need to start a passive scan", new Object[0]);
            if (this.f49740a.i().g()) {
                d.d(str, "We are inside a beacon region.  We will not scan between cycles.", new Object[0]);
                return;
            }
            org.altbeacon.beacon.service.a aVar = this.f49742c;
            if (aVar != null) {
                aVar.x(this.f49740a.e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s() {
        BeaconManager beaconManagerE = BeaconManager.E(getApplicationContext());
        beaconManagerE.e0(true);
        if (beaconManagerE.U()) {
            d.d(f49737f, "scanJob version %s is starting up on the main process", "2.19");
        } else {
            String str = f49737f;
            d.d(str, "beaconScanJob library version %s is starting up on a separate process", "2.19");
            Ob.a aVar = new Ob.a(this);
            d.d(str, "beaconScanJob PID is " + aVar.b() + " with process name " + aVar.c(), new Object[0]);
        }
        c.L(new e(this, BeaconManager.z()));
        return p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        this.f49743d = false;
        org.altbeacon.beacon.service.a aVar = this.f49742c;
        if (aVar != null) {
            aVar.z();
            if (this.f49742c.i() != null) {
                this.f49742c.i().y();
                this.f49742c.i().i();
            }
        }
        d.a(f49737f, "Scanning stopped", new Object[0]);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d.d(f49737f, "ScanJob Lifecycle START: " + this, new Object[0]);
        new Thread(new a(jobParameters)).start();
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        String str = f49737f;
        d.a(str, "onStopJob called", new Object[0]);
        synchronized (this) {
            try {
                this.f49744e = true;
                if (jobParameters.getJobId() == n(this)) {
                    d.d(str, "onStopJob called for periodic scan " + this, new Object[0]);
                } else {
                    d.d(str, "onStopJob called for immediate scan " + this, new Object[0]);
                }
                d.d(str, "ScanJob Lifecycle STOP: " + this, new Object[0]);
                this.f49741b.removeCallbacksAndMessages(null);
                BeaconManager.E(this).F();
                t();
                r();
                org.altbeacon.beacon.service.a aVar = this.f49742c;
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
