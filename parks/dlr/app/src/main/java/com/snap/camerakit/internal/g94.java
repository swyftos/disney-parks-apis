package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g94 extends jo3 {
    public final g43 d;
    public long e;
    public boolean f;
    public final /* synthetic */ gf5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g94(gf5 gf5Var, g43 g43Var) {
        super(gf5Var);
        vc0.j(g43Var, "url");
        this.g = gf5Var;
        this.d = g43Var;
        this.e = -1L;
        this.f = true;
    }

    @Override // com.snap.camerakit.internal.jo3, com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) throws IOException {
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        if (!this.f) {
            return -1L;
        }
        long j2 = this.e;
        if (j2 == 0 || j2 == -1) {
            if (j2 != -1) {
                this.g.c.b(LongCompanionObject.MAX_VALUE);
            }
            try {
                this.e = this.g.c.H();
                String string = rn.v(this.g.c.b(LongCompanionObject.MAX_VALUE)).toString();
                if (this.e < 0 || (string.length() > 0 && !rn.r(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.e + string + '\"');
                }
                if (this.e == 0) {
                    this.f = false;
                    gf5 gf5Var = this.g;
                    gf5Var.g = gf5Var.f.a();
                    e11 e11Var = this.g.a;
                    vc0.d(e11Var);
                    yj3 yj3Var = e11Var.j;
                    g43 g43Var = this.d;
                    ff ffVar = this.g.g;
                    vc0.d(ffVar);
                    r92.a(yj3Var, g43Var, ffVar);
                    b();
                }
                if (!this.f) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long jC2 = super.c2(Math.min(j, this.e), ox3Var);
        if (jC2 != -1) {
            this.e -= jC2;
            return jC2;
        }
        gd3 gd3Var = this.g.b;
        synchronized (gd3Var) {
            gd3Var.j = true;
        }
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        b();
        throw protocolException;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zR;
        if (this.b) {
            return;
        }
        if (this.f) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = bf3.a;
            vc0.j(timeUnit, "timeUnit");
            try {
                zR = bf3.r(this, 100, timeUnit);
            } catch (IOException unused) {
                zR = false;
            }
            if (!zR) {
                gd3 gd3Var = this.g.b;
                synchronized (gd3Var) {
                    gd3Var.j = true;
                }
                b();
            }
        }
        this.b = true;
    }
}
