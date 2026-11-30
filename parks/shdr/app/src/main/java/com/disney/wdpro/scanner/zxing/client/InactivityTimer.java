package com.disney.wdpro.scanner.zxing.client;

import android.os.AsyncTask;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class InactivityTimer {
    private static final String TAG = "InactivityTimer";
    private final ErrorHandler errorHandler;
    private AsyncTask<Object, Object, Object> inactivityTask;
    private final int inactivityTimeOut;

    private final class InactivityAsyncTask extends AsyncTask {
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ InactivityTimer this$0;

        private InactivityAsyncTask(InactivityTimer inactivityTimer) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = inactivityTimer;
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Thread.sleep(((long) this.this$0.inactivityTimeOut) * 1000);
                String unused = InactivityTimer.TAG;
                this.this$0.errorHandler.reportTimeOut();
            } catch (InterruptedException unused2) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    InactivityTimer(ErrorHandler errorHandler, int i) {
        this.errorHandler = errorHandler;
        this.inactivityTimeOut = i;
    }

    private synchronized void cancel() {
        AsyncTask<Object, Object, Object> asyncTask = this.inactivityTask;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.inactivityTask = null;
        }
    }

    synchronized void onActivity() {
        cancel();
        InactivityAsyncTask inactivityAsyncTask = new InactivityAsyncTask();
        this.inactivityTask = inactivityAsyncTask;
        inactivityAsyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }

    public synchronized void onPause() {
        cancel();
    }

    public synchronized void onResume() {
        onActivity();
    }

    void shutdown() {
        cancel();
    }
}
