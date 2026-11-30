package com.snap.camerakit.internal;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jc3 implements ik2 {
    public final m53 a;
    public final a5 b;
    public final gs5 c;
    public final in3 d;
    public final s44 e;
    public final s44 f;
    public final mo2 g;
    public final et4 h;

    public jc3(m53 m53Var, a5 a5Var, gs5 gs5Var, r8 r8Var) {
        vc0.j(gs5Var, "responseTransformer");
        vc0.j(r8Var, "clock");
        this.a = m53Var;
        this.b = a5Var;
        this.c = gs5Var;
        this.d = new in3();
        this.e = new s44(wj3.k(new Callable() { // from class: com.snap.camerakit.internal.gc3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return jc3.b(this.a);
            }
        }));
        this.f = new s44(wj3.k(new Callable() { // from class: com.snap.camerakit.internal.hc3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return jc3.d(this.a);
            }
        }));
        this.g = new mo2() { // from class: com.snap.camerakit.internal.ic3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                jc3.c(this.a, (wb0) obj);
            }
        };
        this.h = new et4(new wd1(this));
    }

    public static final g02 a(jc3 jc3Var, Object obj, wb0 wb0Var, String str, fv3 fv3Var) {
        byte[] bArrC;
        jc3Var.getClass();
        if (wb0Var.f.equals("application/grpc")) {
            byte[] bArr = wb0Var.d;
            bArrC = az2.c(bArr, 5, bArr.length);
        } else {
            bArrC = wb0Var.d;
        }
        ec6 ec6Var = ec6.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jA = ec6Var.a(timeUnit);
        sm1 sm1Var = (sm1) fv3Var.a(obj, bArrC);
        long jA2 = ec6Var.a(timeUnit) - jA;
        fu0.a.a("GrpcLensLandmarkersUriDataHandler", "Got " + str + " metadata response in [" + jA2 + "ms]", new Object[0]);
        byte[] bArrE = sm1Var.e();
        if (wb0Var.f.equals("application/grpc")) {
            bArrE = ByteBuffer.allocate(bArrE.length + 5).put((byte) 0).order(ByteOrder.BIG_ENDIAN).putInt(bArrE.length).put(bArrE).array();
            vc0.i(bArrE, "allocate(GRPC_OVER_HTTP_…\n                .array()");
        }
        return new g02(wb0Var.a, wb0Var.c, "OK", bArrE, wb0Var.f, null, 96, 0);
    }

    public static final gb3 d(jc3 jc3Var) {
        vc0.j(jc3Var, "this$0");
        return new gb3(jc3Var.a, v41.j.b(w14.c, g63.BLOCKING), 0);
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        return gn3.a.contains(wb0Var.c);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return true;
    }

    public static final wi4 b(jc3 jc3Var) {
        vc0.j(jc3Var, "this$0");
        return new wi4(jc3Var.a, v41.j.b(w14.c, g63.BLOCKING), 0);
    }

    public static final void c(jc3 jc3Var, wb0 wb0Var) {
        vc0.j(jc3Var, "this$0");
        vc0.j(wb0Var, "it");
        jc3Var.d.a(wb0Var);
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.h.getValue();
    }
}
