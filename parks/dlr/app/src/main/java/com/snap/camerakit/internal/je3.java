package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class je3 {
    public final String a;
    public final int b;
    public final String c;

    public je3(yj2 yj2Var) {
        String str = yj2Var.a;
        this.a = yj2Var.b;
        int i = yj2Var.c;
        this.b = i == -1 ? str.equals(Constants.HTTP_SCHEME) ? 80 : str.equals(Constants.HTTPS_SCHEME) ? n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER : -1 : i;
        this.c = yj2Var.toString();
    }

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof je3) && ((je3) obj).c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c;
    }
}
