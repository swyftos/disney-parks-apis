package com.disney.wdpro.scanner.zxing.client.camera;

import android.hardware.Camera;
import android.os.AsyncTask;
import android.os.Bundle;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class AutoFocusManager implements Camera.AutoFocusCallback {
    private static final Collection<String> FOCUS_MODES_CALLING_AF;
    private final Camera camera;
    private boolean focusing;
    private AsyncTask<?, ?, ?> outstandingTask;
    private boolean stopped;
    private final boolean useAutoFocus;

    private final class AutoFocusTask extends AsyncTask {
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ AutoFocusManager this$0;

        private AutoFocusTask(AutoFocusManager autoFocusManager) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = autoFocusManager;
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Thread.sleep(600L);
            } catch (InterruptedException unused) {
            }
            this.this$0.start();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        FOCUS_MODES_CALLING_AF = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    AutoFocusManager(Camera camera, Bundle bundle) {
        this.camera = camera;
        this.useAutoFocus = bundle.getBoolean("preferences_auto_focus", true) && FOCUS_MODES_CALLING_AF.contains(camera.getParameters().getFocusMode());
        start();
    }

    private synchronized void autoFocusAgainLater() {
        if (!this.stopped && this.outstandingTask == null) {
            AutoFocusTask autoFocusTask = new AutoFocusTask();
            try {
                autoFocusTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.outstandingTask = autoFocusTask;
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    private synchronized void cancelOutstandingTask() {
        try {
            AsyncTask<?, ?, ?> asyncTask = this.outstandingTask;
            if (asyncTask != null) {
                if (asyncTask.getStatus() != AsyncTask.Status.FINISHED) {
                    this.outstandingTask.cancel(true);
                }
                this.outstandingTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean z, Camera camera) {
        this.focusing = false;
        autoFocusAgainLater();
    }

    synchronized void start() {
        try {
            if (this.useAutoFocus) {
                this.outstandingTask = null;
                if (!this.stopped && !this.focusing) {
                    try {
                        this.camera.autoFocus(this);
                        this.focusing = true;
                    } catch (RuntimeException unused) {
                        autoFocusAgainLater();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void stop() {
        this.stopped = true;
        if (this.useAutoFocus) {
            cancelOutstandingTask();
            try {
                this.camera.cancelAutoFocus();
            } catch (RuntimeException unused) {
            }
        }
    }
}
