package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class dh4 extends AtomicReference implements cl5 {
    public db5 a;
    public int b;
    public long c;

    public dh4() {
        db5 db5Var = new db5(null, 0L);
        this.a = db5Var;
        set(db5Var);
    }

    @Override // com.snap.camerakit.internal.cl5
    public final void a() {
        l lVar = l.COMPLETE;
        long j = this.c + 1;
        this.c = j;
        db5 db5Var = new db5(lVar, j);
        this.a.set(db5Var);
        this.a = db5Var;
        this.b++;
        db5 db5Var2 = (db5) get();
        if (db5Var2.a != null) {
            db5 db5Var3 = new db5(null, 0L);
            db5Var3.lazySet(db5Var2.get());
            set(db5Var3);
        }
    }

    @Override // com.snap.camerakit.internal.cl5
    public final void b(d15 d15Var) {
        synchronized (d15Var) {
            try {
                if (d15Var.e) {
                    d15Var.f = true;
                    return;
                }
                d15Var.e = true;
                while (true) {
                    long j = d15Var.get();
                    boolean z = j == LongCompanionObject.MAX_VALUE;
                    db5 db5Var = (db5) d15Var.c;
                    if (db5Var == null) {
                        db5Var = (db5) get();
                        d15Var.c = db5Var;
                        vl3.b(d15Var.d, db5Var.b);
                    }
                    long j2 = 0;
                    while (j != 0) {
                        if (!d15Var.o()) {
                            db5 db5Var2 = (db5) db5Var.get();
                            if (db5Var2 == null) {
                                break;
                            }
                            Object obj = db5Var2.a;
                            try {
                                pi0 pi0Var = d15Var.b;
                                if (obj == l.COMPLETE) {
                                    pi0Var.a();
                                } else if (obj instanceof ps5) {
                                    pi0Var.a(((ps5) obj).a);
                                } else {
                                    pi0Var.a(obj);
                                    j2++;
                                    j--;
                                    db5Var = db5Var2;
                                }
                                d15Var.c = null;
                                return;
                            } catch (Throwable th) {
                                lc4.a(th);
                                d15Var.c = null;
                                d15Var.c();
                                if ((obj instanceof ps5) || obj == l.COMPLETE) {
                                    ud0.g(th);
                                    return;
                                } else {
                                    d15Var.b.a(th);
                                    return;
                                }
                            }
                        }
                        d15Var.c = null;
                        return;
                    }
                    if (j == 0 && d15Var.o()) {
                        d15Var.c = null;
                        return;
                    }
                    if (j2 != 0) {
                        d15Var.c = db5Var;
                        if (!z) {
                            d15Var.c(j2);
                        }
                    }
                    synchronized (d15Var) {
                        try {
                            if (!d15Var.f) {
                                d15Var.e = false;
                                return;
                            }
                            d15Var.f = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // com.snap.camerakit.internal.cl5
    public final void a(Throwable th) {
        ps5 ps5Var = new ps5(th);
        long j = this.c + 1;
        this.c = j;
        db5 db5Var = new db5(ps5Var, j);
        this.a.set(db5Var);
        this.a = db5Var;
        this.b++;
        db5 db5Var2 = (db5) get();
        if (db5Var2.a != null) {
            db5 db5Var3 = new db5(null, 0L);
            db5Var3.lazySet(db5Var2.get());
            set(db5Var3);
        }
    }

    @Override // com.snap.camerakit.internal.cl5
    public final void a(Object obj) {
        long j = this.c + 1;
        this.c = j;
        db5 db5Var = new db5(obj, j);
        this.a.set(db5Var);
        this.a = db5Var;
        this.b++;
        lb lbVar = (lb) this;
        if (lbVar.b > lbVar.d) {
            db5 db5Var2 = (db5) ((db5) lbVar.get()).get();
            if (db5Var2 != null) {
                lbVar.b--;
                lbVar.set(db5Var2);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }
    }
}
