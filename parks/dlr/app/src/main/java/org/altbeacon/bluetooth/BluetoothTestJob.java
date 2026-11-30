package org.altbeacon.bluetooth;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.HandlerThread;
import sn0.e;
import zn0.c;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class BluetoothTestJob extends JobService {
    private static final String c = "BluetoothTestJob";
    private Handler a = null;
    private HandlerThread b = null;

    class a implements Runnable {
        final /* synthetic */ JobParameters a;

        a(JobParameters jobParameters) {
            this.a = jobParameters;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            e.d(BluetoothTestJob.c, "Bluetooth Test Job running", new Object[0]);
            int i = this.a.getExtras().getInt("test_type");
            boolean z2 = true;
            if (i == 0) {
                e.a(BluetoothTestJob.c, "No test specified.  Done with job.", new Object[0]);
                z = true;
            } else {
                z = false;
            }
            if ((i & 1) == 1) {
                e.a(BluetoothTestJob.c, "Scan test specified.", new Object[0]);
                if (!c.k().n(BluetoothTestJob.this)) {
                    e.a(BluetoothTestJob.c, "scan test failed", new Object[0]);
                }
                z = true;
            }
            if ((i & 2) == 2) {
                if (z) {
                    try {
                        Thread.sleep(10000L);
                    } catch (InterruptedException unused) {
                    }
                }
                e.a(BluetoothTestJob.c, "Transmit test specified.", new Object[0]);
                if (!c.k().o(BluetoothTestJob.this)) {
                    e.a(BluetoothTestJob.c, "transmit test failed", new Object[0]);
                }
            } else {
                z2 = z;
            }
            if (!z2) {
                e.h(BluetoothTestJob.c, "Unknown test type:" + i + "  Exiting.", new Object[0]);
            }
            BluetoothTestJob.this.jobFinished(this.a, false);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.b == null) {
            HandlerThread handlerThread = new HandlerThread("BluetoothTestThread");
            this.b = handlerThread;
            handlerThread.start();
        }
        if (this.a == null) {
            this.a = new Handler(this.b.getLooper());
        }
        this.a.post(new a(jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
