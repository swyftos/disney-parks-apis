package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s00 implements wg1 {
    @Override // com.snap.camerakit.internal.j61
    public final byte[] a(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.snap.camerakit.internal.j61
    public final Object a(byte[] bArr) {
        if (bArr.length >= 3) {
            return Integer.valueOf((bArr[2] - 48) + ((bArr[1] - 48) * 10) + ((bArr[0] - 48) * 100));
        }
        throw new NumberFormatException("Malformed status code ".concat(new String(bArr, yq1.a)));
    }
}
