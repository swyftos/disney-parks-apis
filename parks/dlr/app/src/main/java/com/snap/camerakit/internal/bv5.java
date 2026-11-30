package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class bv5 extends mc3 {
    public static final ReentrantLock h;
    public static final Condition i;
    public static final long j;
    public static final long k;
    public static bv5 l;
    public boolean e;
    public bv5 f;
    public long g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        vc0.i(conditionNewCondition, "newCondition(...)");
        i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        bv5 bv5Var;
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                if (this.e) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.e = true;
                if (l == null) {
                    l = new bv5();
                    new a15().start();
                }
                long jNanoTime = System.nanoTime();
                if (j2 != 0 && z) {
                    this.g = Math.min(j2, e() - jNanoTime) + jNanoTime;
                } else if (j2 != 0) {
                    this.g = j2 + jNanoTime;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    this.g = e();
                }
                long j3 = this.g - jNanoTime;
                bv5 bv5Var2 = l;
                vc0.d(bv5Var2);
                while (true) {
                    bv5Var = bv5Var2.f;
                    if (bv5Var == null || j3 < bv5Var.g - jNanoTime) {
                        break;
                        break;
                    }
                    bv5Var2 = bv5Var;
                }
                this.f = bv5Var;
                bv5Var2.f = this;
                if (bv5Var2 == l) {
                    i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (!this.e) {
                return false;
            }
            this.e = false;
            bv5 bv5Var = l;
            while (bv5Var != null) {
                bv5 bv5Var2 = bv5Var.f;
                if (bv5Var2 == this) {
                    bv5Var.f = this.f;
                    this.f = null;
                    return false;
                }
                bv5Var = bv5Var2;
            }
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void k() {
    }
}
