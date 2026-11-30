package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tb4 extends vo0 implements Serializable {
    public static final tb4 b = new tb4(0);
    public final int a;

    static {
        new tb4(un3.a);
    }

    public tb4(int i) {
        this.a = i;
    }

    public final w23 a() {
        return new n14(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tb4) && this.a == ((tb4) obj).a;
    }

    public final int hashCode() {
        return this.a ^ tb4.class.hashCode();
    }

    public final String toString() {
        return "Hashing.murmur3_128(" + this.a + ")";
    }
}
