package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fw5 implements b85 {
    public final Class a;

    public fw5(Class cls) {
        this.a = cls;
    }

    @Override // com.snap.camerakit.internal.b85
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fw5) && vc0.f(this.a, ((fw5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
