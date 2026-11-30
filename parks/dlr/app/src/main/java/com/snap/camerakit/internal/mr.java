package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mr extends hm0 {
    public final z10 e;

    public mr(String str, z10 z10Var) {
        super(z10Var, str, false);
        if (str.endsWith("-bin")) {
            throw new IllegalArgumentException(yv3.a("ASCII header is named %s.  Only binary headers may end with %s", str, "-bin"));
        }
        this.e = (z10) gt0.a(z10Var, "marshaller");
    }

    @Override // com.snap.camerakit.internal.hm0
    public final Object a(byte[] bArr) {
        return this.e.a(new String(bArr, ox0.a));
    }

    @Override // com.snap.camerakit.internal.hm0
    public final byte[] b(Object obj) {
        return ((String) gt0.a(this.e.a(obj), "null marshaller.toAsciiString()")).getBytes(ox0.a);
    }
}
