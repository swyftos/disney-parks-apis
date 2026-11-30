package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nu1 extends ma1 {
    public final ku3 d;

    public nu1(ku3 ku3Var, Iterator it) {
        super(it);
        this.d = ku3Var;
    }

    @Override // com.snap.camerakit.internal.ma1
    public final void c() {
        Iterator it = this.a;
        ku3 ku3Var = this.d;
        while (!this.b) {
            try {
                Object next = it.next();
                if (this.b) {
                    return;
                }
                if (next == null) {
                    ku3Var.a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                ku3Var.a(next);
                if (this.b) {
                    return;
                }
                try {
                    if (!it.hasNext()) {
                        if (this.b) {
                            return;
                        }
                        ku3Var.a();
                        return;
                    }
                } catch (Throwable th) {
                    lc4.a(th);
                    ku3Var.a(th);
                    return;
                }
            } catch (Throwable th2) {
                lc4.a(th2);
                ku3Var.a(th2);
                return;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ma1
    public final void d(long j) {
        Iterator it = this.a;
        ku3 ku3Var = this.d;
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
                            ku3Var.a((Throwable) new NullPointerException("Iterator.next() returned a null value"));
                            return;
                        }
                        ku3Var.a(next);
                        if (this.b) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                if (this.b) {
                                    return;
                                }
                                ku3Var.a();
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            lc4.a(th);
                            ku3Var.a(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        lc4.a(th2);
                        ku3Var.a(th2);
                        return;
                    }
                }
            }
            j = addAndGet(-j2);
        } while (j != 0);
    }
}
