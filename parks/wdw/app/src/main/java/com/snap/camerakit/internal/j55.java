package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes31.dex */
public final class j55 extends jo3 {
    public boolean d;

    public j55(gf5 gf5Var) {
        super(gf5Var);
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
        if (this.d) {
            return -1L;
        }
        long jW1 = super.W1(j, ox3Var);
        if (jW1 != -1) {
            return jW1;
        }
        this.d = true;
        b();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        if (!this.d) {
            b();
        }
        this.b = true;
    }
}
