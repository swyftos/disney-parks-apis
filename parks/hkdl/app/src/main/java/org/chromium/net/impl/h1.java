package org.chromium.net.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class h1 implements CronetUrlRequest.h {
    h1() {
    }

    public static CronetUrlRequest.h h() {
        return new h1();
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public void a(long j) {
        ml0.a.q0(j);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public boolean b(long j, ByteBuffer byteBuffer, int i, int i2) {
        return ml0.a.o0(j, byteBuffer, i, i2);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public boolean c(long j, String str) {
        return ml0.a.p0(j, str);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public long d(CronetUrlRequest cronetUrlRequest, long j, String str, int i, boolean z, boolean z2, boolean z3, int i2, boolean z4, int i3, int i4, byte[] bArr, ByteBuffer byteBuffer, int i5, int i6, String str2, long j2) {
        return ml0.a.l0(cronetUrlRequest, j, str, i, z, z2, z3, i2, z4, i3, i4, bArr, byteBuffer, i5, i6, str2, j2);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public boolean e(long j, String str, String str2) {
        return ml0.a.k0(j, str, str2);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public void f(long j) {
        ml0.a.n0(j);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.h
    public void g(long j, boolean z) {
        ml0.a.m0(j, z);
    }
}
