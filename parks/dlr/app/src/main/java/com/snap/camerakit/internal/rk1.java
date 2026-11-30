package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rk1 extends ma1 {
    public final o91 d;

    public rk1(o91 o91Var, Iterator it) {
        super(it);
        this.d = o91Var;
    }

    @Override // com.snap.camerakit.internal.ma1
    public final void c() {
        Iterator it = this.a;
        o91 o91Var = this.d;
        while (!this.b) {
            try {
                Object next = it.next();
                if (this.b) {
                    return;
                }
                if (next == null) {
                    o91Var.a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                o91Var.c(next);
                if (this.b) {
                    return;
                }
                try {
                    if (!it.hasNext()) {
                        if (this.b) {
                            return;
                        }
                        o91Var.a();
                        return;
                    }
                } catch (Throwable th) {
                    lc4.a(th);
                    o91Var.a(th);
                    return;
                }
            } catch (Throwable th2) {
                lc4.a(th2);
                o91Var.a(th2);
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ma1
    public final void d(long j) {
        Iterator it = this.a;
        o91 o91Var = this.d;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    j = get();
                    if (j2 == j) {
                        break;
                    }
                } else {
                    if (this.b) {
                        return;
                    }
                    try {
                        Object next = it.next();
                        if (this.b) {
                            return;
                        }
                        if (next == null) {
                            o91Var.a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        boolean zC = o91Var.c(next);
                        if (this.b) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                if (this.b) {
                                    return;
                                }
                                o91Var.a();
                                return;
                            } else if (zC) {
                                j2++;
                            }
                        } catch (Throwable th) {
                            lc4.a(th);
                            o91Var.a(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        lc4.a(th2);
                        o91Var.a(th2);
                        return;
                    }
                }
            }
            j = addAndGet(-j2);
        } while (j != 0);
    }
}
