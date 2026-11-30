package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes31.dex */
public final class x76 implements v43 {
    public static final ThreadLocal d = new ThreadLocal();
    public final cs0 a;
    public final t40 b;
    public final int c = -1;

    public x76(sm1 sm1Var) {
        this.b = (t40) gt0.a(sm1Var, "defaultInstance cannot be null");
        this.a = (cs0) sm1Var.h(lc1.GET_PARSER);
    }

    @Override // com.snap.camerakit.internal.v43
    public final InputStream a(Object obj) {
        return new cy5((t40) obj, this.a);
    }

    public final sm1 b(jr3 jr3Var) throws hr1 {
        cs0 cs0Var = this.a;
        lj ljVar = n4.a;
        sm1 sm1VarR = ((l21) cs0Var).a.r();
        try {
            xo xoVar = xo.c;
            xoVar.getClass();
            f32 f32VarA = xoVar.a(sm1VarR.getClass());
            qc4 qc4Var = jr3Var.c;
            if (qc4Var == null) {
                qc4Var = new qc4(jr3Var);
            }
            f32VarA.d(sm1VarR, qc4Var, ljVar);
            f32VarA.b(sm1VarR);
            if (!sm1.k(sm1VarR, true)) {
                throw new hr1(new tp1().getMessage());
            }
            jr3Var.c(0);
            return sm1VarR;
        } catch (hr1 e) {
            if (e.a) {
                throw new hr1(e);
            }
            throw e;
        } catch (tp1 e2) {
            throw new hr1(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof hr1) {
                throw ((hr1) e3.getCause());
            }
            throw new hr1(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof hr1) {
                throw ((hr1) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // com.snap.camerakit.internal.v43
    public final Object a(InputStream inputStream) {
        jr3 vg3Var;
        byte[] bArr;
        if ((inputStream instanceof cy5) && ((cy5) inputStream).b == this.a) {
            try {
                t40 t40Var = ((cy5) inputStream).a;
                if (t40Var != null) {
                    return t40Var;
                }
                throw new IllegalStateException("message not available");
            } catch (IllegalStateException unused) {
            }
        }
        try {
            if (inputStream instanceof g22) {
                int iAvailable = inputStream.available();
                if (iAvailable <= 0 || iAvailable > 4194304) {
                    if (iAvailable == 0) {
                        return this.b;
                    }
                    vg3Var = null;
                } else {
                    ThreadLocal threadLocal = d;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i = iAvailable;
                    while (i > 0) {
                        int i2 = inputStream.read(bArr, iAvailable - i, i);
                        if (i2 == -1) {
                            break;
                        }
                        i -= i2;
                    }
                    if (i == 0) {
                        vg3Var = new o63(bArr, 0, iAvailable, false);
                        try {
                            vg3Var.h(iAvailable);
                        } catch (hr1 e) {
                            throw new IllegalArgumentException(e);
                        }
                    } else {
                        throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i));
                    }
                }
            } else {
                vg3Var = null;
            }
            if (vg3Var == null) {
                vg3Var = new vg3(inputStream);
            }
            int i3 = this.c;
            if (i3 >= 0) {
                if (i3 >= 0) {
                    vg3Var.b = i3;
                } else {
                    throw new IllegalArgumentException(ue5.a(i3, "Recursion limit cannot be negative: "));
                }
            }
            try {
                return b(vg3Var);
            } catch (hr1 e2) {
                throw lg2.n.e("Invalid protobuf byte sequence").b(e2).d();
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
