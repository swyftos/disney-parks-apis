package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oc2 implements ea3 {
    public jg1 a;
    public boolean b;
    public final hc1 c;
    public byte[] d;
    public final /* synthetic */ u63 e;

    public oc2(u63 u63Var, jg1 jg1Var, hc1 hc1Var) {
        this.e = u63Var;
        this.a = (jg1) gt0.a(jg1Var, "headers");
        this.c = hc1Var;
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void a(int i) {
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void close() {
        this.b = true;
        gt0.f("Lack of request message. GET request is only supported for unary requests", this.d != null);
        ((fv1) this.e).m.b(this.a, this.d);
        this.d = null;
        this.a = null;
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void e(InputStream inputStream) {
        gt0.f("writePayload should not be called multiple times", this.d == null);
        try {
            this.d = uu0.a(inputStream);
            for (d24 d24Var : this.c.a) {
                d24Var.getClass();
            }
            hc1 hc1Var = this.c;
            int length = this.d.length;
            for (d24 d24Var2 : hc1Var.a) {
                d24Var2.getClass();
            }
            hc1 hc1Var2 = this.c;
            int length2 = this.d.length;
            for (d24 d24Var3 : hc1Var2.a) {
                d24Var3.getClass();
            }
            hc1 hc1Var3 = this.c;
            long length3 = this.d.length;
            for (d24 d24Var4 : hc1Var3.a) {
                d24Var4.a(length3);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.snap.camerakit.internal.ea3
    public final ea3 f(ic2 ic2Var) {
        return this;
    }

    @Override // com.snap.camerakit.internal.ea3
    public final void flush() {
    }

    @Override // com.snap.camerakit.internal.ea3
    public final boolean a() {
        return this.b;
    }
}
