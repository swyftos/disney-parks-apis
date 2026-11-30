package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ez2 extends y83 {
    public final int a = 0;

    @Override // com.snap.camerakit.internal.y83
    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ez2) && this.a == ((ez2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return uh0.a(new StringBuilder("BelowLens(sortOrder="), this.a, ')');
    }
}
