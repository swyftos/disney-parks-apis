package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.snap.camerakit.common.Consumer;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v13 implements Runnable, gc0 {
    public final gc0 a;
    public final Consumer b;
    public final long c;
    public final TimeUnit d;
    public final hc e;
    public final ry0 f;
    public Looper g;

    public v13(u00 u00Var, ry0 ry0Var) {
        ti tiVarD = gc0.d();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        kh2 kh2Var = kh2.b;
        vc0.j(u00Var, "errorHandler");
        vc0.j(timeUnit, "queueQuitTimeoutTimeUnit");
        this.a = tiVarD;
        this.b = u00Var;
        this.c = 100L;
        this.d = timeUnit;
        this.e = kh2Var;
        this.f = ry0Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        fu0.a.a("GlRunnable", "dispose", new Object[0]);
        this.a.c();
        synchronized (this) {
            try {
                Looper looper = this.g;
                if (looper != null) {
                    looper.quitSafely();
                }
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.o();
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Handler handler;
        if (this.a.o()) {
            fu0.a.a("GlRunnable", "Disposed before running", new Object[0]);
            return;
        }
        r90 r90Var = fu0.a;
        r90Var.a("GlRunnable", "starting", new Object[0]);
        synchronized (this) {
            Looper.prepare();
            Looper looperMyLooper = Looper.myLooper();
            vc0.d(looperMyLooper);
            this.g = looperMyLooper;
            handler = new Handler(looperMyLooper);
        }
        gc0 gc0Var = m16.INSTANCE;
        vc0.i(gc0Var, "disposed()");
        o53 o53Var = null;
        try {
            try {
                try {
                    o53 o53Var2 = (o53) this.e.a();
                    try {
                        CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = new CopyOnWriteArrayList();
                        ry0 ry0Var = this.f;
                        vc0.d(o53Var2);
                        gc0 gc0Var2 = (gc0) ry0Var.a(o53Var2, new wr2(this, handler, copyOnWriteArrayList));
                        try {
                            r90Var.a("GlRunnable", "eglClient invoked", new Object[0]);
                            Looper.loop();
                            SystemClock.sleep(this.d.toMillis(this.c));
                            for (Runnable runnable : copyOnWriteArrayList) {
                                fu0.a.a("GlRunnable", "Running late runnable: " + runnable, new Object[0]);
                                runnable.run();
                            }
                            fu0.a.a("GlRunnable", "stopping", new Object[0]);
                            gc0Var2.c();
                            try {
                                wf3.d(((y35) o53Var2).b);
                                ((y35) o53Var2).close();
                            } catch (q72 e) {
                                fu0.a.d("GlRunnable", e, "Failure while closing egl14ContextWrapper", new Object[0]);
                                this.b.accept(e);
                            }
                        } catch (q72 e2) {
                            e = e2;
                            gc0Var = gc0Var2;
                            o53Var = o53Var2;
                            r90 r90Var2 = fu0.a;
                            r90Var2.d("GlRunnable", e, "Graphics failure while running eglClient, going to stop", new Object[0]);
                            this.b.accept(e);
                            r90Var2.a("GlRunnable", "stopping", new Object[0]);
                            gc0Var.c();
                            if (o53Var != null) {
                                try {
                                    wf3.d(((y35) o53Var).b);
                                    ((y35) o53Var).close();
                                } catch (q72 e3) {
                                    fu0.a.d("GlRunnable", e3, "Failure while closing egl14ContextWrapper", new Object[0]);
                                    this.b.accept(e3);
                                }
                            }
                        } catch (Error e4) {
                            e = e4;
                            gc0Var = gc0Var2;
                            o53Var = o53Var2;
                            r90 r90Var3 = fu0.a;
                            r90Var3.d("GlRunnable", e, "Unexpected failure while running eglClient, going to stop", new Object[0]);
                            this.b.accept(e);
                            r90Var3.a("GlRunnable", "stopping", new Object[0]);
                            gc0Var.c();
                            if (o53Var != null) {
                                try {
                                    wf3.d(((y35) o53Var).b);
                                    ((y35) o53Var).close();
                                } catch (q72 e5) {
                                    fu0.a.d("GlRunnable", e5, "Failure while closing egl14ContextWrapper", new Object[0]);
                                    this.b.accept(e5);
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                            gc0Var = gc0Var2;
                            o53Var = o53Var2;
                            r90 r90Var4 = fu0.a;
                            r90Var4.d("GlRunnable", e, "Failure while running eglClient, going to stop", new Object[0]);
                            this.b.accept(e);
                            r90Var4.a("GlRunnable", "stopping", new Object[0]);
                            gc0Var.c();
                            if (o53Var != null) {
                                try {
                                    wf3.d(((y35) o53Var).b);
                                    ((y35) o53Var).close();
                                } catch (q72 e7) {
                                    fu0.a.d("GlRunnable", e7, "Failure while closing egl14ContextWrapper", new Object[0]);
                                    this.b.accept(e7);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            gc0Var = gc0Var2;
                            o53Var = o53Var2;
                            fu0.a.a("GlRunnable", "stopping", new Object[0]);
                            gc0Var.c();
                            if (o53Var != null) {
                                try {
                                    wf3.d(((y35) o53Var).b);
                                    ((y35) o53Var).close();
                                } catch (q72 e8) {
                                    fu0.a.d("GlRunnable", e8, "Failure while closing egl14ContextWrapper", new Object[0]);
                                    this.b.accept(e8);
                                }
                            }
                            throw th;
                        }
                    } catch (q72 e9) {
                        e = e9;
                    } catch (Error e10) {
                        e = e10;
                    } catch (Exception e11) {
                        e = e11;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (q72 e12) {
                try {
                    throw new q72("Failed to create a valid OpenGL ES 3.0 context", e12);
                } catch (q72 e13) {
                    e = e13;
                    r90 r90Var5 = fu0.a;
                    r90Var5.d("GlRunnable", e, "Graphics failure while running eglClient, going to stop", new Object[0]);
                    this.b.accept(e);
                    r90Var5.a("GlRunnable", "stopping", new Object[0]);
                    gc0Var.c();
                    if (o53Var != null) {
                        wf3.d(((y35) o53Var).b);
                        ((y35) o53Var).close();
                    }
                }
            }
        } catch (Error e14) {
            e = e14;
        } catch (Exception e15) {
            e = e15;
        }
    }
}
