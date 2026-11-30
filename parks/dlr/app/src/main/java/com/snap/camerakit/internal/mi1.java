package com.snap.camerakit.internal;

import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mi1 extends lr2 {
    public final int c;
    public final String d;
    public final int e;
    public final th4 f;
    public final int g;
    public final kj2 h;
    public final boolean i;

    static {
        new jq();
    }

    public mi1(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, false);
    }

    public mi1(String str, Throwable th, int i, int i2, String str2, int i3, th4 th4Var, int i4, kj2 kj2Var, long j, boolean z) {
        super(str, th, i, j);
        if (z && i2 != 1) {
            throw new IllegalArgumentException();
        }
        if (th == null && i2 != 3) {
            throw new IllegalArgumentException();
        }
        this.c = i2;
        this.d = str2;
        this.e = i3;
        this.f = th4Var;
        this.g = i4;
        this.h = kj2Var;
        this.i = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mi1(int i, Exception exc, int i2, String str, int i3, th4 th4Var, int i4, boolean z) {
        String str2;
        int i5;
        th4 th4Var2;
        String string;
        String str3;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            th4Var2 = th4Var;
            string = "Source error";
        } else if (i != 1) {
            if (i != 3) {
                string = "Unexpected runtime error";
            } else {
                string = "Remote error";
            }
            str2 = str;
            i5 = i3;
            th4Var2 = th4Var;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            th4Var2 = th4Var;
            sb.append(th4Var2);
            sb.append(", format_supported=");
            int i6 = up3.a;
            if (i4 == 0) {
                str3 = "NO";
            } else if (i4 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i4 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i4 == 4) {
                str3 = "YES";
            } else {
                throw new IllegalStateException();
            }
            sb.append(str3);
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(null)) {
            string = string + ": null";
        }
        this(string, exc, i2, i, str2, i5, th4Var2, i4, null, SystemClock.elapsedRealtime(), z);
    }
}
