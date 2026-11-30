package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vj2 implements fr0 {
    public final String a;

    public vj2(String str) {
        vc0.j(str, "sourceName");
        this.a = str;
    }

    @Override // com.snap.camerakit.internal.fr0
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vj2) && vc0.f(this.a, ((vj2) obj).a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 1;
    }

    public final String toString() {
        return ej1.a(new StringBuilder("Custom(sourceName="), this.a, ", remote=true)");
    }
}
