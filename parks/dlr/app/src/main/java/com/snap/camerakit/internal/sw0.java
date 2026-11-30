package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sw0 extends hm0 {
    public final j61 e;

    public sw0(String str, boolean z, j61 j61Var) {
        super(j61Var, str, z);
        if (str.endsWith("-bin")) {
            throw new IllegalArgumentException(yv3.a("ASCII header is named %s.  Only binary headers may end with %s", str, "-bin"));
        }
        this.e = j61Var;
    }

    @Override // com.snap.camerakit.internal.hm0
    public final Object a(byte[] bArr) {
        return this.e.a(bArr);
    }

    @Override // com.snap.camerakit.internal.hm0
    public final byte[] b(Object obj) {
        return (byte[]) gt0.a(this.e.a(obj), "null marshaller.toAsciiString()");
    }
}
