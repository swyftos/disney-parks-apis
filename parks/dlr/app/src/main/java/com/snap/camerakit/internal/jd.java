package com.snap.camerakit.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class jd extends Handler implements Runnable {
    public final int a;
    public final e23 b;
    public final long c;
    public a84 d;
    public IOException e;
    public int f;
    public Thread g;
    public boolean h;
    public volatile boolean i;
    public final /* synthetic */ o80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(o80 o80Var, Looper looper, e23 e23Var, a84 a84Var, int i, long j) {
        super(looper);
        this.j = o80Var;
        this.b = e23Var;
        this.d = a84Var;
        this.a = i;
        this.c = j;
    }

    public final void a(boolean z) {
        this.i = z;
        this.e = null;
        if (hasMessages(0)) {
            this.h = true;
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                try {
                    this.h = true;
                    this.b.g = true;
                    Thread thread = this.g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.j.b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a84 a84Var = this.d;
            a84Var.getClass();
            a84Var.k(this.b, jElapsedRealtime, jElapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0192 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:77:0x0149  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0167  */
    /* JADX WARN: Code duplicated, block: B:92:0x0179  */
    /* JADX WARN: Code duplicated, block: B:94:0x017f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:98:0x018c  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long j;
        long jMin;
        int iP;
        int i;
        k3 k3Var;
        bd2 bd2Var;
        int i2;
        boolean z;
        int i3;
        long jMin2;
        o80 o80Var;
        if (this.i) {
            return;
        }
        int i4 = message.what;
        if (i4 == 0) {
            this.e = null;
            o80 o80Var2 = this.j;
            ExecutorService executorService = o80Var2.a;
            jd jdVar = o80Var2.b;
            jdVar.getClass();
            executorService.execute(jdVar);
            return;
        }
        if (i4 == 3) {
            throw ((Error) message.obj);
        }
        this.j.b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime - this.c;
        a84 a84Var = this.d;
        a84Var.getClass();
        if (this.h) {
            a84Var.k(this.b, jElapsedRealtime, j2, false);
            return;
        }
        int i5 = message.what;
        if (i5 == 1) {
            try {
                a84Var.j(this.b, jElapsedRealtime, j2);
                return;
            } catch (RuntimeException e) {
                LogInstrumentation.e("LoadTask", bn5.a("Unexpected exception handling load completed", e));
                this.j.c = new ey(e);
                return;
            }
        }
        if (i5 != 2) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.e = iOException;
        int i6 = this.f;
        this.f = i6 + 1;
        e23 e23Var = this.b;
        long j3 = -1;
        if (a84Var.E == -1) {
            a84Var.E = e23Var.k;
        }
        Uri uri = e23Var.b.c;
        t66 t66Var = new t66();
        int i7 = up3.a;
        a84Var.d.getClass();
        if (!(iOException instanceof z11) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof ey)) {
            int i8 = e64.b;
            Throwable cause = iOException;
            while (true) {
                if (cause == null) {
                    j = j3;
                    jMin = Math.min(i6 * 1000, 5000);
                    break;
                } else {
                    j = j3;
                    if (!(cause instanceof e64) || ((e64) cause).a != 2008) {
                        cause = cause.getCause();
                        j3 = j;
                    }
                }
            }
            if (jMin == -9223372036854775807L) {
                k3Var = o80.e;
            } else {
                iP = a84Var.p();
                if (iP > a84Var.I) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (a84Var.E == j || !((bd2Var = a84Var.x) == null || bd2Var.c() == -9223372036854775807L)) {
                    e23Var = e23Var;
                    a84Var.I = iP;
                } else {
                    boolean z2 = a84Var.u;
                    if (z2 && !a84Var.C && a84Var.G == -9223372036854775807L) {
                        a84Var.H = true;
                        k3Var = o80.d;
                        e23Var = e23Var;
                    } else {
                        a84Var.C = z2;
                        a84Var.F = 0L;
                        a84Var.I = 0;
                        for (m63 m63Var : a84Var.r) {
                            m63Var.n(false);
                        }
                        e23Var = e23Var;
                        e23Var.f.a = 0L;
                        e23Var.i = 0L;
                        e23Var.h = true;
                        e23Var.m = false;
                    }
                }
                k3Var = new k3(i, jMin);
            }
            i2 = k3Var.a;
            if (i2 != 0 || i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            m10 m10Var = a84Var.e;
            m10Var.g(t66Var, new k55(-1, null, m10Var.a(e23Var.i), m10Var.a(a84Var.y)), iOException, !z);
            if (!z) {
                a84Var.d.getClass();
            }
            i3 = k3Var.a;
            if (i3 == 3) {
                this.j.c = this.e;
                return;
            }
            if (i3 != 2) {
                if (i3 == 1) {
                    this.f = 1;
                }
                jMin2 = k3Var.b;
                if (jMin2 == -9223372036854775807L) {
                    jMin2 = Math.min((this.f - 1) * 1000, 5000);
                }
                o80Var = this.j;
                if (o80Var.b == null) {
                    throw new IllegalStateException();
                }
                o80Var.b = this;
                if (jMin2 > 0) {
                    sendEmptyMessageDelayed(0, jMin2);
                } else {
                    this.e = null;
                    o80Var.a.execute(this);
                }
            }
        }
        j = -1;
        jMin = -9223372036854775807L;
        if (jMin == -9223372036854775807L) {
            k3Var = o80.e;
        } else {
            iP = a84Var.p();
            if (iP > a84Var.I) {
                i = 1;
            } else {
                i = 0;
            }
            if (a84Var.E == j) {
                e23Var = e23Var;
                a84Var.I = iP;
                k3Var = new k3(i, jMin);
            } else {
                e23Var = e23Var;
                a84Var.I = iP;
                k3Var = new k3(i, jMin);
            }
        }
        i2 = k3Var.a;
        if (i2 != 0) {
            z = true;
        } else {
            z = true;
        }
        m10 m10Var2 = a84Var.e;
        m10Var2.g(t66Var, new k55(-1, null, m10Var2.a(e23Var.i), m10Var2.a(a84Var.y)), iOException, !z);
        if (!z) {
            a84Var.d.getClass();
        }
        i3 = k3Var.a;
        if (i3 == 3) {
            this.j.c = this.e;
            return;
        }
        if (i3 != 2) {
            if (i3 == 1) {
                this.f = 1;
            }
            jMin2 = k3Var.b;
            if (jMin2 == -9223372036854775807L) {
                jMin2 = Math.min((this.f - 1) * 1000, 5000);
            }
            o80Var = this.j;
            if (o80Var.b == null) {
                throw new IllegalStateException();
            }
            o80Var.b = this;
            if (jMin2 > 0) {
                sendEmptyMessageDelayed(0, jMin2);
            } else {
                this.e = null;
                o80Var.a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.h;
                this.g = Thread.currentThread();
            }
            if (!z) {
                to1.b("load:".concat(this.b.getClass().getSimpleName()));
                try {
                    this.b.b();
                    to1.a();
                } catch (Throwable th) {
                    to1.a();
                    throw th;
                }
            }
            synchronized (this) {
                this.g = null;
                Thread.interrupted();
            }
            if (this.i) {
                return;
            }
            sendEmptyMessage(1);
        } catch (IOException e) {
            if (this.i) {
                return;
            }
            obtainMessage(2, e).sendToTarget();
        } catch (Exception e2) {
            if (this.i) {
                return;
            }
            LogInstrumentation.e("LoadTask", bn5.a("Unexpected exception loading stream", e2));
            obtainMessage(2, new ey(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.i) {
                return;
            }
            LogInstrumentation.e("LoadTask", bn5.a("OutOfMemory error loading stream", e3));
            obtainMessage(2, new ey(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.i) {
                LogInstrumentation.e("LoadTask", bn5.a("Unexpected error loading stream", e4));
                obtainMessage(3, e4).sendToTarget();
            }
            throw e4;
        }
    }
}
