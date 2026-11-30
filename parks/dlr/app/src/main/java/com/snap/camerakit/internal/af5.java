package com.snap.camerakit.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class af5 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public af5(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == af5.class) {
            af5 af5Var = (af5) obj;
            if (TextUtils.equals(this.a, af5Var.a) && this.b == af5Var.b && this.c == af5Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((c21.a(this.a, 31, 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
