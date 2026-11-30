package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z82 implements Cloneable {
    public final e11 a;
    public final w43 b;
    public final boolean c;
    public final jy3 d;
    public final di5 e;
    public final xy1 f;
    public final AtomicBoolean g;
    public Object h;
    public g26 i;
    public gd3 j;
    public boolean k;
    public ki5 l;
    public boolean m;
    public boolean n;
    public boolean o;
    public volatile boolean p;
    public volatile ki5 q;
    public volatile gd3 r;

    public z82(e11 e11Var, w43 w43Var, boolean z) {
        vc0.j(e11Var, "client");
        this.a = e11Var;
        this.b = w43Var;
        this.c = z;
        this.d = e11Var.b.a;
        this.e = e11Var.e.a(this);
        xy1 xy1Var = new xy1(this);
        xy1Var.c(0, TimeUnit.MILLISECONDS);
        this.f = xy1Var;
        this.g = new AtomicBoolean();
        this.o = true;
    }

    public static final String c(z82 z82Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(z82Var.p ? "canceled " : Utils.Str.EMPTY_STRING);
        sb.append(z82Var.c ? "web socket" : "call");
        sb.append(" to ");
        sb.append(z82Var.b.a.e());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001b), top: B:45:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001b), top: B:45:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException a(ki5 ki5Var, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        vc0.j(ki5Var, "exchange");
        if (ki5Var.equals(this.q)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.m) {
                            if (z) {
                                this.m = false;
                            }
                            if (z2) {
                                this.n = false;
                            }
                            z5 = this.m;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.n) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.m = false;
                            }
                            if (z2) {
                                this.n = false;
                            }
                            z5 = this.m;
                            if (z5 || this.n) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.n && !this.o) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.q = null;
                gd3 gd3Var = this.j;
                if (gd3Var != null) {
                    gd3Var.d();
                }
            }
            if (z4) {
                return b(iOException);
            }
        }
        return iOException;
    }

    public final IOException b(IOException iOException) {
        IOException interruptedIOException;
        Socket socketI;
        boolean z = bf3.f;
        if (z && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        gd3 gd3Var = this.j;
        if (gd3Var != null) {
            if (z && Thread.holdsLock(gd3Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + gd3Var);
            }
            synchronized (gd3Var) {
                socketI = i();
            }
            if (this.j == null) {
                if (socketI != null) {
                    bf3.p(socketI);
                }
                this.e.getClass();
            } else if (socketI != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.k && this.f.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException == null) {
            this.e.getClass();
            return interruptedIOException;
        }
        di5 di5Var = this.e;
        vc0.d(interruptedIOException);
        di5Var.getClass();
        return interruptedIOException;
    }

    public final Object clone() {
        return new z82(this.a, this.b, this.c);
    }

    public final void d() {
        Socket socket;
        if (this.p) {
            return;
        }
        this.p = true;
        ki5 ki5Var = this.q;
        if (ki5Var != null) {
            ki5Var.d.b();
        }
        gd3 gd3Var = this.r;
        if (gd3Var != null && (socket = gd3Var.c) != null) {
            bf3.p(socket);
        }
        this.e.getClass();
    }

    public final void e(gd3 gd3Var) {
        if (!bf3.f || Thread.holdsLock(gd3Var)) {
            if (this.j != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.j = gd3Var;
            gd3Var.p.add(new zo1(this, this.h));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + gd3Var);
    }

    public final void f(boolean z) {
        ki5 ki5Var;
        synchronized (this) {
            if (!this.o) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (ki5Var = this.q) != null) {
            ki5Var.d.b();
            ki5Var.a.a(ki5Var, true, true, null);
        }
        this.l = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0086  */
    public final z20 g() {
        ArrayList arrayList = new ArrayList();
        wt.f(this.a.c, arrayList);
        arrayList.add(new w16(this.a));
        arrayList.add(new ei2(this.a.j));
        this.a.getClass();
        arrayList.add(new zy5());
        arrayList.add(mf0.a);
        if (!this.c) {
            wt.f(this.a.d, arrayList);
        }
        arrayList.add(new ve1(this.c));
        w43 w43Var = this.b;
        e11 e11Var = this.a;
        b94 b94Var = new b94(this, arrayList, 0, null, w43Var, e11Var.v, e11Var.w, e11Var.x);
        boolean z = false;
        try {
            try {
                z20 z20VarA = b94Var.a(this.b);
                if (this.p) {
                    bf3.o(z20VarA);
                    throw new IOException("Canceled");
                }
                h(null);
                return z20VarA;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionH = h(e);
                vc0.g(iOExceptionH, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionH;
            }
        } catch (Throwable th) {
            if (!z) {
                h(null);
            }
            throw th;
        }
        if (!z) {
            h(null);
        }
        throw th;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.o) {
                this.o = false;
                if (!this.m && !this.n) {
                    z = true;
                }
            }
        }
        return z ? b(iOException) : iOException;
    }

    public final Socket i() {
        gd3 gd3Var = this.j;
        vc0.d(gd3Var);
        if (bf3.f && !Thread.holdsLock(gd3Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + gd3Var);
        }
        ArrayList arrayList = gd3Var.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (vc0.f(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i);
        this.j = null;
        if (arrayList.isEmpty()) {
            gd3Var.q = System.nanoTime();
            jy3 jy3Var = this.d;
            jy3Var.getClass();
            if (bf3.f && !Thread.holdsLock(gd3Var)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + gd3Var);
            }
            if (gd3Var.j) {
                gd3Var.j = true;
                jy3Var.d.remove(gd3Var);
                if (jy3Var.d.isEmpty()) {
                    jy3Var.b.a();
                }
                Socket socket = gd3Var.d;
                vc0.d(socket);
                return socket;
            }
            jy3Var.b.b(jy3Var.c, 0L);
        }
        return null;
    }
}
