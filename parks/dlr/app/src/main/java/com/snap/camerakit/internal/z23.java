package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z23 {
    public final byte[] a;

    public z23(byte[] bArr) {
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z23.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((z23) obj).a);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) + 31) * 961;
    }
}
