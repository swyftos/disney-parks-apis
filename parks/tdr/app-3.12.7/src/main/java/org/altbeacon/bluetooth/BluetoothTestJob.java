package org.altbeacon.bluetooth;

import Jb.d;
import Pb.c;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class BluetoothTestJob extends JobService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f49776c = "BluetoothTestJob";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f49777a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f49778b = null;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JobParameters f49779a;

        a(JobParameters jobParameters) {
            this.f49779a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            d.d(BluetoothTestJob.f49776c, "Bluetooth Test Job running", new Object[0]);
            int i10 = this.f49779a.getExtras().getInt("test_type");
            boolean z11 = true;
            if (i10 == 0) {
                d.a(BluetoothTestJob.f49776c, "No test specified.  Done with job.", new Object[0]);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i10 & 1) == 1) {
                d.a(BluetoothTestJob.f49776c, "Scan test specified.", new Object[0]);
                if (!c.k().n(BluetoothTestJob.this)) {
                    d.a(BluetoothTestJob.f49776c, "scan test failed", new Object[0]);
                }
                z10 = true;
            }
            if ((i10 & 2) == 2) {
                if (z10) {
                    try {
                        Thread.sleep(10000L);
                    } catch (InterruptedException unused) {
                    }
                }
                d.a(BluetoothTestJob.f49776c, "Transmit test specified.", new Object[0]);
                if (!c.k().o(BluetoothTestJob.this)) {
                    d.a(BluetoothTestJob.f49776c, "transmit test failed", new Object[0]);
                }
            } else {
                z11 = z10;
            }
            if (!z11) {
                d.f(BluetoothTestJob.f49776c, "Unknown test type:" + i10 + "  Exiting.", new Object[0]);
            }
            BluetoothTestJob.this.jobFinished(this.f49779a, false);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f49778b == null) {
            HandlerThread handlerThread = new HandlerThread("BluetoothTestThread");
            this.f49778b = handlerThread;
            handlerThread.start();
        }
        if (this.f49777a == null) {
            this.f49777a = new Handler(this.f49778b.getLooper());
        }
        this.f49777a.post(new a(jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
