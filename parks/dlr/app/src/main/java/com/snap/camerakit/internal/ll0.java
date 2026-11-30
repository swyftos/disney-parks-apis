package com.snap.camerakit.internal;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ll0 implements pq2 {
    public final /* synthetic */ wz1 a;
    public final /* synthetic */ be3 b;
    public final /* synthetic */ yc5 c;

    public ll0(yc5 yc5Var, wz1 wz1Var, be3 be3Var) {
        this.a = wz1Var;
        this.b = be3Var;
        this.c = yc5Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at2 a(final z33 z33Var) {
        vc0.j(z33Var, "content");
        final be3 be3Var = this.b;
        final yc5 yc5Var = this.c;
        final wz1 wz1Var = this.a;
        wj0 wj0VarY = wj3.k(new Callable() { // from class: com.snap.camerakit.internal.kl0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ll0.a(be3Var, z33Var, yc5Var, wz1Var);
            }
        }).e(new mb0(z33Var, this.c)).j(this.a.f.b(i8.b)).t(this.a.l).y();
        String str = this.b.d;
        return wj0VarY;
    }

    public static final u92 a(be3 be3Var, z33 z33Var, yc5 yc5Var, wz1 wz1Var) throws IllegalAccessException, IOException, InvocationTargetException {
        long jN;
        vc0.j(be3Var, "$resolvable");
        vc0.j(z33Var, "$content");
        vc0.j(yc5Var, "$statusSubject");
        vc0.j(wz1Var, "this$0");
        fu0.a.a("HttpResourceResolver", "Cache file for key [" + be3Var.d + "] does not exist, requesting it from [" + z33Var.a + ']', new Object[0]);
        yc5Var.a(new bb6());
        wz1Var.n.a(new bm4(be3Var));
        wz1Var.n.a(new xz5(z33Var));
        w43 w43VarC = new ok2().a(z33Var.a.a).c();
        long jA = wz1Var.g.a(TimeUnit.MILLISECONDS);
        ny0 ny0Var = (ny0) wz1Var.e.a();
        e11 e11Var = wz1Var.a;
        e11Var.getClass();
        z82 z82Var = new z82(e11Var, w43VarC, false);
        if (!z82Var.g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        z82Var.f.i();
        u21 u21Var = u21.a;
        z82Var.h = u21.a.b();
        z82Var.e.getClass();
        try {
            e11Var.a.c(z82Var);
            z20 z20VarG = z82Var.g();
            e11Var.a.g(z82Var);
            try {
                int i = z20VarG.d;
                if (200 > i || i >= 300) {
                    wz1Var.n.a(new x55(z33Var, ny0Var, i));
                    throw new IOException("Failed to fetch [" + z33Var.a + "], error code [" + z20VarG.d + ']');
                }
                fn0 fn0Var = z20VarG.g;
                if (fn0Var == null) {
                    throw new IllegalStateException("No response body available for [" + z33Var.a + ']');
                }
                na4 na4VarB = null;
                while (na4VarB == null) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedException("Interrupted while trying to acquire a writer for key [" + be3Var.d + ']');
                    }
                    na4VarB = wz1Var.b.b(be3Var.d);
                }
                r90 r90Var = fu0.a;
                r90Var.a("HttpResourceResolver", "Writing content for key [" + be3Var.d + "] with writer: " + na4VarB, new Object[0]);
                try {
                    int i2 = un3.a;
                    o43 o43Var = xc3.a;
                    OutputStream outputStream = na4VarB.d;
                    vu4 vu4Var = new vu4(o43Var, outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, ConstantsKt.DEFAULT_BUFFER_SIZE));
                    try {
                        fx1 fx1Var = z33Var.d;
                        if (fx1Var != null) {
                            byte[] bArrA = fx1Var.a(fn0Var.b());
                            jN = bArrA.length;
                            vu4Var.write(bArrA);
                        } else {
                            jN = fn0Var.n();
                            o41.a(fn0Var.q().m(), vu4Var);
                        }
                        String str = z33Var.b;
                        if (str != null) {
                            String strC = fd.d.c((byte[]) vu4Var.a.a().b.clone());
                            if (!vc0.f(strC, str)) {
                                in3 in3Var = wz1Var.n;
                                vc0.i(strC, "computedHash");
                                in3Var.a(new h6(z33Var, strC));
                                throw new IllegalStateException("Expected checksum [" + z33Var.b + "] but got [" + strC + "] for content from [" + z33Var.a + ']');
                            }
                        }
                        wd0.a(vu4Var, null);
                        wd0.a(na4VarB, null);
                        wd0.a(z20VarG, null);
                        if (jN == Long.MIN_VALUE) {
                            throw new IllegalStateException("Expected content from [" + z33Var.a + "] to have a size");
                        }
                        long jA2 = wz1Var.g.a(TimeUnit.MILLISECONDS) - jA;
                        r90Var.a("HttpResourceResolver", "Resolved content from [" + z33Var.a + "}] with a size of [" + jN + "] bytes in [" + jA2 + "ms]", new Object[0]);
                        wz1Var.n.a(new uf5(z33Var, ny0Var, jA2, jN));
                        yc5Var.a(t7.a);
                        return u92.a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            wd0.a(vu4Var, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        wd0.a(na4VarB, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    wd0.a(z20VarG, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            z82Var.a.a.g(z82Var);
            throw th7;
        }
    }
}
