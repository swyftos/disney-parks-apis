package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.venuenext.vncoredata.utils.Utils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xl2 implements ik2 {
    public final ss a;
    public final a5 b;
    public final in3 c;
    public final mo2 d;
    public final fk1 e;
    public final jm2 f;

    public xl2(ss ssVar, a5 a5Var, bd4 bd4Var) {
        this.a = ssVar;
        this.b = a5Var;
        in3 in3Var = new in3();
        this.c = in3Var;
        this.d = new mo2() { // from class: com.snap.camerakit.internal.ul2
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                xl2.c(this.a, (wb0) obj);
            }
        };
        this.e = in3Var.e(mh1.a).o0(tr1.a).c0(new ub2(this)).t0();
        this.f = (jm2) bd4Var.v0(ux0.a).P(wu.class).q0(new q71(this)).i(oi4.d, oi4.e, oi4.c);
    }

    public static final void a(final wb0 wb0Var, xl2 xl2Var, final oj5 oj5Var) {
        byte[] bytes;
        vc0.j(wb0Var, "$request");
        vc0.j(xl2Var, "this$0");
        vc0.j(oj5Var, "emitter");
        try {
            c8 c8Var = new c8(wb0Var.a.a, wb0Var.b.toString(), wb0Var.c, wb0Var.d, wb0Var.f, wb0Var.g, wb0Var.i);
            fu0.a.a("WebSocketRequestUriDataHandler", "Request: " + c8Var, new Object[0]);
            ((ml5) xl2Var.a).d(c8Var, new Consumer() { // from class: com.snap.camerakit.internal.wl2
                public final void accept(Object obj) {
                    xl2.b(wb0Var, oj5Var, (fi) obj);
                }
            });
        } catch (Exception e) {
            fu0.a.d("WebSocketRequestUriDataHandler", e, "WebSocketHandlerError error", new Object[0]);
            String message = e.getMessage();
            if (message != null) {
                bytes = message.getBytes(hn0.a);
                vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
            } else {
                bytes = x84.a;
            }
            ((bs3) oj5Var).a(new nw0(wb0Var, Utils.Str.EMPTY_STRING, bytes, i45.b(new y56("x-camera-kit-error-type", "WebSocketHandlerError")), "text/plain"));
        }
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
        jm2 jm2Var = this.f;
        jm2Var.getClass();
        d04.a((AtomicReference) jm2Var);
    }

    public final bd4 d(final wb0 wb0Var) {
        vc0.j(wb0Var, "request");
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.vl2
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                xl2.a(wb0Var, this, oj5Var);
            }
        }).I(this.b.h);
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        return rn.r(wb0Var.c, "wss:", false);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.f.o();
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.Map] */
    public static final void b(wb0 wb0Var, oj5 oj5Var, fi fiVar) {
        vc0.j(wb0Var, "$request");
        vc0.j(oj5Var, "$emitter");
        fu0.a.a("WebSocketRequestUriDataHandler", "Response: " + fiVar, new Object[0]);
        tb0 tb0Var = wb0Var.a;
        String str = wb0Var.c;
        String str2 = fiVar.c;
        byte[] bArr = fiVar.e;
        if (bArr == null) {
            bArr = x84.a;
        }
        ((bs3) oj5Var).a(new g02(tb0Var, str, str2, bArr, fiVar.f, fiVar.d, fiVar.b));
    }

    public static final void c(xl2 xl2Var, wb0 wb0Var) {
        vc0.j(xl2Var, "this$0");
        vc0.j(wb0Var, "it");
        xl2Var.c.a(wb0Var);
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return this.e;
    }
}
