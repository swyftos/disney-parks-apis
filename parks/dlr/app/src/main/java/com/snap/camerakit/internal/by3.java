package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class by3 {
    public final ji0[] a;
    public int b;

    public by3(ji0... ji0VarArr) {
        this.a = ji0VarArr;
        int length = ji0VarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || by3.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((by3) obj).a);
    }

    public final int hashCode() {
        if (this.b == 0) {
            this.b = Arrays.hashCode(this.a) + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER;
        }
        return this.b;
    }
}
