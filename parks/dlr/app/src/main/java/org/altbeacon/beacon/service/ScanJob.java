package org.altbeacon.beacon.service;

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
import org.altbeacon.beacon.Beacon;
import pn0.c;
import sn0.e;
import un0.m;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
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
        class RunnableC0004a implements Runnable {

            /* JADX INFO: renamed from: org.altbeacon.beacon.service.ScanJob$a$a$a, reason: collision with other inner class name */
            class RunnableC0005a implements Runnable {
                RunnableC0005a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanJob.this.q();
                }
            }

            RunnableC0004a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.d(ScanJob.f, "Scan job runtime expired: " + ScanJob.this, new Object[0]);
                ScanJob.this.t();
                ScanJob.this.a.n();
                a aVar = a.this;
                ScanJob.this.jobFinished(aVar.a, false);
                ScanJob.this.b.post(new RunnableC0005a());
            }
        }

        a(JobParameters jobParameters) {
            this.a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zS;
            c.D(ScanJob.this).E();
            if (!ScanJob.this.o()) {
                e.b(ScanJob.f, "Cannot allocate a scanner to look for beacons.  System resources are low.", new Object[0]);
                ScanJob.this.jobFinished(this.a, false);
            }
            b.g().e(ScanJob.this.getApplicationContext());
            if (this.a.getJobId() == ScanJob.l(ScanJob.this)) {
                e.d(ScanJob.f, "Running immediate scan job: instance is " + ScanJob.this, new Object[0]);
            } else {
                e.d(ScanJob.f, "Running periodic scan job: instance is " + ScanJob.this, new Object[0]);
            }
            ArrayList<ScanResult> arrayList = new ArrayList(b.g().d());
            e.a(ScanJob.f, "Processing %d queued scan results", Integer.valueOf(arrayList.size()));
            for (ScanResult scanResult : arrayList) {
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord != null && ScanJob.this.c != null) {
                    ScanJob.this.c.q(scanResult.getDevice(), scanResult.getRssi(), scanRecord.getBytes(), (scanResult.getTimestampNanos() / 1000000) + (System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                }
            }
            e.a(ScanJob.f, "Done processing queued scan results", new Object[0]);
            synchronized (ScanJob.this) {
                try {
                    if (ScanJob.this.e) {
                        e.a(ScanJob.f, "Quitting scan job before we even start.  Somebody told us to stop.", new Object[0]);
                        ScanJob.this.jobFinished(this.a, false);
                        return;
                    }
                    if (ScanJob.this.d) {
                        e.a(ScanJob.f, "Scanning already started.  Resetting for current parameters", new Object[0]);
                        zS = ScanJob.this.p();
                    } else {
                        zS = ScanJob.this.s();
                    }
                    ScanJob.this.b.removeCallbacksAndMessages(null);
                    if (!zS) {
                        e.d(ScanJob.f, "Scanning not started so Scan job is complete.", new Object[0]);
                        ScanJob.this.t();
                        ScanJob.this.a.n();
                        e.a(ScanJob.f, "ScanJob Lifecycle STOP (start fail): " + ScanJob.this, new Object[0]);
                        ScanJob.this.jobFinished(this.a, false);
                    } else if (ScanJob.this.a != null) {
                        e.d(ScanJob.f, "Scan job running for " + ScanJob.this.a.l() + " millis", new Object[0]);
                        ScanJob.this.b.postDelayed(new RunnableC0004a(), (long) ScanJob.this.a.l());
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
        e.d(f, "Using ImmediateScanJobId from static override: " + g, new Object[0]);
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
        e.d(f, "Using " + str + " from manifest: " + i, new Object[0]);
        return i;
    }

    public static int n(Context context) {
        if (g < 0) {
            return m(context, "periodicScanJobId");
        }
        e.d(f, "Using PeriodicScanJobId from static override: " + h, new Object[0]);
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
                e.h(f, "Failed to create CycledLeScanner thread.", new Object[0]);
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
            e.h(f, "Starting scan with scan period of zero.  Exiting ScanJob.", new Object[0]);
            if (this.c.i() != null) {
                this.c.i().y();
            }
            return false;
        }
        if (this.c.l().size() > 0 || this.c.k().k().size() > 0) {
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
                e.a(f, "In foreground mode, schedule next scan", new Object[0]);
                b.g().f(this);
            }
        }
    }

    private void r() {
        if (this.a != null) {
            String str = f;
            e.a(str, "Checking to see if we need to start a passive scan", new Object[0]);
            if (this.a.i().h()) {
                e.d(str, "We are inside a beacon region.  We will not scan between cycles.", new Object[0]);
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
        c cVarD = c.D(getApplicationContext());
        cVarD.k0(true);
        if (cVarD.V()) {
            e.d(f, "scanJob version %s is starting up on the main process", "2.19.5");
        } else {
            String str = f;
            e.d(str, "beaconScanJob library version %s is starting up on a separate process", "2.19.5");
            yn0.c cVar = new yn0.c(this);
            e.d(str, "beaconScanJob PID is " + cVar.b() + " with process name " + cVar.c(), new Object[0]);
        }
        Beacon.w(new rn0.e(this, c.y()));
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
        e.a(f, "Scanning stopped", new Object[0]);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        e.d(f, "ScanJob Lifecycle START: " + this, new Object[0]);
        this.e = false;
        new Thread(new a(jobParameters)).start();
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        String str = f;
        e.a(str, "onStopJob called", new Object[0]);
        synchronized (this) {
            try {
                this.e = true;
                if (jobParameters.getJobId() == n(this)) {
                    e.d(str, "onStopJob called for periodic scan " + this, new Object[0]);
                } else {
                    e.d(str, "onStopJob called for immediate scan " + this, new Object[0]);
                }
                e.d(str, "ScanJob Lifecycle STOP: " + this, new Object[0]);
                this.b.removeCallbacksAndMessages(null);
                c.D(this).E();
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
