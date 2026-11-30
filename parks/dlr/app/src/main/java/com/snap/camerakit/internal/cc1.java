package com.snap.camerakit.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cc1 {
    public final String a;
    public final th4 b;
    public final th4 c;
    public final int d;
    public final int e;

    public cc1(String str, th4 th4Var, th4 th4Var2, int i, int i2) {
        if (i != 0 && i2 != 0) {
            throw new IllegalArgumentException();
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.a = str;
        th4Var.getClass();
        this.b = th4Var;
        th4Var2.getClass();
        this.c = th4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cc1.class == obj.getClass()) {
            cc1 cc1Var = (cc1) obj;
            if (this.d == cc1Var.d && this.e == cc1Var.e && this.a.equals(cc1Var.a) && this.b.equals(cc1Var.b) && this.c.equals(cc1Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + c21.a(this.a, (((this.d + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31) + this.e) * 31, 31)) * 31);
    }
}
