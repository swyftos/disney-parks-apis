package org.altbeacon.bluetooth;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Handler;
import android.os.HandlerThread;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BluetoothTestJob extends JobService {
    private static final String TAG = "BluetoothTestJob";
    private Handler mHandler = null;
    private HandlerThread mHandlerThread = null;

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        if (this.mHandlerThread == null) {
            HandlerThread handlerThread = new HandlerThread("BluetoothTestThread");
            this.mHandlerThread = handlerThread;
            handlerThread.start();
        }
        if (this.mHandler == null) {
            this.mHandler = new Handler(this.mHandlerThread.getLooper());
        }
        this.mHandler.post(new Runnable() { // from class: org.altbeacon.bluetooth.BluetoothTestJob.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                LogManager.i(BluetoothTestJob.TAG, "Bluetooth Test Job running", new Object[0]);
                int i = jobParameters.getExtras().getInt("test_type");
                boolean z2 = true;
                if (i == 0) {
                    LogManager.d(BluetoothTestJob.TAG, "No test specified.  Done with job.", new Object[0]);
                    z = true;
                } else {
                    z = false;
                }
                if ((i & 1) == 1) {
                    LogManager.d(BluetoothTestJob.TAG, "Scan test specified.", new Object[0]);
                    if (!BluetoothMedic.getInstance().runScanTest(BluetoothTestJob.this)) {
                        LogManager.d(BluetoothTestJob.TAG, "scan test failed", new Object[0]);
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
                    LogManager.d(BluetoothTestJob.TAG, "Transmit test specified.", new Object[0]);
                    if (!BluetoothMedic.getInstance().runTransmitterTest(BluetoothTestJob.this)) {
                        LogManager.d(BluetoothTestJob.TAG, "transmit test failed", new Object[0]);
                    }
                } else {
                    z2 = z;
                }
                if (!z2) {
                    LogManager.w(BluetoothTestJob.TAG, "Unknown test type:" + i + "  Exiting.", new Object[0]);
                }
                BluetoothTestJob.this.jobFinished(jobParameters, false);
            }
        });
        return true;
    }
}
