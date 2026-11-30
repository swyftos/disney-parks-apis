package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nz3 extends i06 {
    public final String a;

    public nz3(String str) {
        vc0.j(str, "uri");
        this.a = str;
    }

    @Override // com.snap.camerakit.internal.i06
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nz3) && vc0.f(this.a, ((nz3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return vd5.a(new StringBuilder("DeepLink(uri="), this.a, ')');
    }
}
