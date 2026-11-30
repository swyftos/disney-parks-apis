package com.snap.camerakit.internal;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class rd3 implements n63 {
    public static final /* synthetic */ boolean j = true;
    public volatile boolean a;
    public ir3 b;
    public n63 c;
    public lg2 d;
    public q33 f;
    public long g;
    public long h;
    public List e = new ArrayList();
    public ArrayList i = new ArrayList();

    @Override // com.snap.camerakit.internal.n63
    public final void a(int i) {
        gt0.f("May only be called before start", this.b == null);
        this.i.add(new r00(this, i));
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b(int i) {
        gt0.f("May only be called before start", this.b == null);
        this.i.add(new hq(this, i));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void c(int i) {
        gt0.f("May only be called after start", this.b != null);
        if (this.a) {
            this.c.c(i);
        } else {
            k(new iz5(this, i));
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public void d(lg2 lg2Var) {
        boolean z = false;
        boolean z2 = true;
        gt0.f("May only be called after start", this.b != null);
        gt0.a(lg2Var, "reason");
        synchronized (this) {
            try {
                n63 n63Var = this.c;
                if (n63Var == null) {
                    nr3 nr3Var = nr3.a;
                    if (n63Var != null) {
                        z2 = false;
                    }
                    gt0.h(n63Var, "realStream already set to %s", z2);
                    this.c = nr3Var;
                    this.h = System.nanoTime();
                    this.d = lg2Var;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            k(new ef1(this, lg2Var));
            return;
        }
        m();
        n();
        this.b.a(lg2Var, ug3.PROCESSED, new jg1());
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void e(InputStream inputStream) {
        gt0.f("May only be called after start", this.b != null);
        gt0.a(inputStream, "message");
        if (this.a) {
            this.c.e(inputStream);
        } else {
            k(new kv0(this, inputStream));
        }
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void f(ic2 ic2Var) {
        gt0.f("May only be called before start", this.b == null);
        this.i.add(new r5(this, ic2Var));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void flush() {
        gt0.f("May only be called after start", this.b != null);
        if (this.a) {
            this.c.flush();
        } else {
            k(new e51(this));
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void g(ir3 ir3Var) {
        lg2 lg2Var;
        boolean z;
        gt0.a(ir3Var, "listener");
        gt0.f("already started", this.b == null);
        synchronized (this) {
            try {
                lg2Var = this.d;
                z = this.a;
                if (!z) {
                    q33 q33Var = new q33(ir3Var);
                    this.f = q33Var;
                    ir3Var = q33Var;
                }
                this.b = ir3Var;
                this.g = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lg2Var != null) {
            ir3Var.a(lg2Var, ug3.PROCESSED, new jg1());
        } else if (z) {
            l(ir3Var);
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public void h(hc0 hc0Var) {
        synchronized (this) {
            try {
                if (this.b == null) {
                    return;
                }
                if (this.c != null) {
                    hc0Var.a(Long.valueOf(this.h - this.g), "buffered_nanos");
                    this.c.h(hc0Var);
                } else {
                    hc0Var.a(Long.valueOf(System.nanoTime() - this.g), "buffered_nanos");
                    hc0Var.a.add("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void i(hw1 hw1Var) {
        gt0.f("May only be called before start", this.b == null);
        gt0.a(hw1Var, "decompressorRegistry");
        this.i.add(new tf(this, hw1Var));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final boolean isReady() {
        if (this.a) {
            return this.c.isReady();
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.n63
    public final void j(c66 c66Var) {
        gt0.f("May only be called before start", this.b == null);
        this.i.add(new ya0(this, c66Var));
    }

    public final void k(Runnable runnable) {
        gt0.f("May only be called after start", this.b != null);
        synchronized (this) {
            try {
                if (this.a) {
                    runnable.run();
                } else {
                    this.e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(ir3 ir3Var) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.i = null;
        this.c.g(ir3Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0040, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0048, code lost:
    
        if (r0.hasNext() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        q33 q33Var;
        List list;
        boolean z = j;
        if (!z && this.c == null) {
            throw new AssertionError();
        }
        if (!z && this.a) {
            throw new AssertionError();
        }
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.e.isEmpty()) {
                    break;
                }
                list = this.e;
                this.e = arrayList;
            }
            if (q33Var != null) {
                q33Var.e();
            }
            list.clear();
            arrayList = list;
        }
        this.e = null;
        this.a = true;
        q33Var = this.f;
        if (q33Var != null) {
            q33Var.e();
        }
    }

    public void n() {
    }

    public final wk0 a(n63 n63Var) {
        synchronized (this) {
            try {
                if (this.c != null) {
                    return null;
                }
                n63 n63Var2 = (n63) gt0.a(n63Var, "stream");
                n63 n63Var3 = this.c;
                gt0.h(n63Var3, "realStream already set to %s", n63Var3 == null);
                this.c = n63Var2;
                this.h = System.nanoTime();
                ir3 ir3Var = this.b;
                if (ir3Var == null) {
                    if (!j && !this.e.isEmpty()) {
                        throw new AssertionError();
                    }
                    this.e = null;
                    this.a = true;
                }
                if (ir3Var == null) {
                    return null;
                }
                l(ir3Var);
                return new wk0(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.n63
    public final void b() {
        gt0.f("May only be called after start", this.b != null);
        k(new kp1(this));
    }

    @Override // com.snap.camerakit.internal.ss0
    public final void a() {
        gt0.f("May only be called before start", this.b == null);
        this.i.add(new a96(this));
    }
}
