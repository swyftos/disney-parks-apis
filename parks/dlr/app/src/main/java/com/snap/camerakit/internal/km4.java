package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class km4 {
    public static final km4 b = new km4(false);
    public final boolean a;

    public km4(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && km4.class == obj.getClass() && this.a == ((km4) obj).a;
    }

    public final int hashCode() {
        return !this.a ? 1 : 0;
    }
}
