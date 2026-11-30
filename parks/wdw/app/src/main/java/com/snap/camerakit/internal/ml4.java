package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes31.dex */
public final class ml4 extends jo3 {
    public long d;
    public final /* synthetic */ gf5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml4(gf5 gf5Var, long j) {
        super(gf5Var);
        this.e = gf5Var;
        this.d = j;
        if (j == 0) {
            b();
        }
    }

    @Override // com.snap.camerakit.internal.jo3, com.snap.camerakit.internal.f25
    public final long W1(long j, ox3 ox3Var) throws IOException {
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        long j2 = this.d;
        if (j2 == 0) {
            return -1L;
        }
        long jW1 = super.W1(Math.min(j2, j), ox3Var);
        if (jW1 != -1) {
            long j3 = this.d - jW1;
            this.d = j3;
            if (j3 == 0) {
                b();
            }
            return jW1;
        }
        gd3 gd3Var = this.e.b;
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
        if (this.d != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArr = bf3.a;
            vc0.j(timeUnit, "timeUnit");
            try {
                zR = bf3.r(this, 100, timeUnit);
            } catch (IOException unused) {
                zR = false;
            }
            if (!zR) {
                gd3 gd3Var = this.e.b;
                synchronized (gd3Var) {
                    gd3Var.j = true;
                }
                b();
            }
        }
        this.b = true;
    }
}
