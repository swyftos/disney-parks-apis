package org.jivesoftware.smack.tcp;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class BundleAndDefer {
    private final AtomicBoolean isStopped;

    BundleAndDefer(AtomicBoolean atomicBoolean) {
        this.isStopped = atomicBoolean;
    }

    public void stopCurrentBundleAndDefer() {
        synchronized (this.isStopped) {
            try {
                if (this.isStopped.get()) {
                    return;
                }
                this.isStopped.set(true);
                this.isStopped.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
