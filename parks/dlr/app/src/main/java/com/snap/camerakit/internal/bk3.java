package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bk3 extends x44 {
    public final Set a;

    public bk3(Set set) {
        this.a = set;
    }

    @Override // com.snap.camerakit.internal.x44
    public final Set a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bk3) && vc0.f(this.a, ((bk3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Applied(appliedLayers=" + this.a + ')';
    }
}
