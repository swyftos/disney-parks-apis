package com.disney.wdpro.paymentsui.barcodescanner.camera;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
class CameraThread {
    private static CameraThread instance;
    private Handler handler;
    private HandlerThread thread;
    private int openCount = 0;
    private final Object LOCK = new Object();

    public static CameraThread getInstance() {
        if (instance == null) {
            instance = new CameraThread();
        }
        return instance;
    }

    private CameraThread() {
    }

    protected void enqueue(Runnable runnable) {
        synchronized (this.LOCK) {
            checkRunning();
            this.handler.post(runnable);
        }
    }

    private void checkRunning() {
        synchronized (this.LOCK) {
            try {
                if (this.handler == null) {
                    if (this.openCount <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.thread = handlerThread;
                    handlerThread.start();
                    this.handler = new Handler(this.thread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void quit() {
        synchronized (this.LOCK) {
            this.thread.quit();
            this.thread = null;
            this.handler = null;
        }
    }

    protected void decrementInstances() {
        synchronized (this.LOCK) {
            try {
                int i = this.openCount - 1;
                this.openCount = i;
                if (i == 0) {
                    quit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void incrementAndEnqueue(Runnable runnable) {
        synchronized (this.LOCK) {
            this.openCount++;
            enqueue(runnable);
        }
    }
}
