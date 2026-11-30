package org.chromium.net.impl;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class y0 implements CronetUploadDataStream.d {
    y0() {
    }

    public static CronetUploadDataStream.d e() {
        return new y0();
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void a(long j) {
        ml0.a.c0(j);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void b(long j, int i, boolean z) {
        ml0.a.d0(j, i, z);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public void c(long j) {
        ml0.a.e0(j);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.d
    public long d(CronetUploadDataStream cronetUploadDataStream, long j, long j2) {
        return ml0.a.b0(cronetUploadDataStream, j, j2);
    }
}
