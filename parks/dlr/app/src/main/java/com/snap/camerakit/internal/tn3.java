package com.snap.camerakit.internal;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tn3 implements mo2 {
    public final /* synthetic */ gy3 a;

    public tn3(gy3 gy3Var) {
        this.a = gy3Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        gy3 gy3Var = this.a;
        ReentrantLock reentrantLock = gy3Var.d;
        reentrantLock.lock();
        try {
            gy3Var.g = bool;
            gy3Var.e.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }
}
