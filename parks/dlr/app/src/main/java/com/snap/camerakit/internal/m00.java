package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m00 extends qa0 {
    public final boolean a = false;

    public m00() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m00) && this.a == ((m00) obj).a;
    }

    public final int hashCode() {
        boolean z = this.a;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return t42.a(new StringBuilder("Hidden(animated="), this.a, ')');
    }

    public m00(int i) {
    }
}
