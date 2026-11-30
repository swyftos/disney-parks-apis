package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h85 {
    public final tb0 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h85) || !this.a.equals(((h85) obj).a)) {
            return false;
        }
        Object obj2 = vd0.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return vd0.a.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "Trigger(lensId=" + this.a + ", interfaceControl=" + vd0.a + ')';
    }
}
