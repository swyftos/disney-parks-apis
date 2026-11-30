package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gw4 extends gg5 {
    public final String a;

    public gw4(String str) {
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
        return (obj instanceof gw4) && vc0.f(this.a, ((gw4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return vd5.a(new StringBuilder("File(uri="), this.a, ')');
    }
}
