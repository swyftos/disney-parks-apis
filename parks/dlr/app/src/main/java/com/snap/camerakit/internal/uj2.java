package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uj2 {
    public final int a;
    public final byte[] b;

    public uj2(byte[] bArr, int i) {
        this.a = i;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uj2)) {
            return false;
        }
        uj2 uj2Var = (uj2) obj;
        return this.a == uj2Var.a && Arrays.equals(this.b, uj2Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + ((this.a + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31);
    }
}
