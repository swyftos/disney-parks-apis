package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t92 {
    public final gl0 a;
    public final tb0 b;
    public final kw0 c;
    public final kw0 d;
    public final byte[] e;
    public final byte[] f;

    public t92(gl0 gl0Var, tb0 tb0Var, kw0 kw0Var, kw0 kw0Var2, byte[] bArr, byte[] bArr2) {
        this.a = gl0Var;
        this.b = tb0Var;
        this.c = kw0Var;
        this.d = kw0Var2;
        this.e = bArr;
        this.f = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t92.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.RemoteAssetsProcessor.RemoteAssetRequest");
        t92 t92Var = (t92) obj;
        return vc0.f(this.b, t92Var.b) && vc0.f(this.c, t92Var.c) && vc0.f(this.d, t92Var.d) && Arrays.equals(this.e, t92Var.e) && Arrays.equals(this.f, t92Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.d.hashCode() + (this.b.a.hashCode() * 31)) * 31)) * 31;
        byte[] bArr = this.e;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        byte[] bArr2 = this.f;
        return iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
    }

    public final String toString() {
        return "RemoteAssetRequest(assetSource=" + this.a + ", assetId=" + this.b + ", avatarId=" + this.c + ", effectId=" + this.d + ", encryptionKey=" + Arrays.toString(this.e) + ", encryptionIv=" + Arrays.toString(this.f) + ')';
    }
}
