package org.chromium.net.impl;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class g1 implements CronetUrlRequestContext.f {
    g1() {
    }

    public static CronetUrlRequestContext.f f() {
        return new g1();
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public long a(long j) {
        return ml0.a.h0(j);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public long b(byte[] bArr) {
        return ml0.a.i0(bArr);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void c(long j, String str, byte[][] bArr, boolean z, long j2) {
        ml0.a.f0(j, str, bArr, z, j2);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void d(long j, CronetUrlRequestContext cronetUrlRequestContext) {
        ml0.a.j0(j, cronetUrlRequestContext);
    }

    @Override // org.chromium.net.impl.CronetUrlRequestContext.f
    public void e(long j, String str, int i, int i2) {
        ml0.a.g0(j, str, i, i2);
    }
}
