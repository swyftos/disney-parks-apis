package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B2 {
    final String a;
    final Uri b;
    final String c;
    final String d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;

    private B2(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z8, J2 j2) {
        this.a = null;
        this.b = uri;
        this.c = "";
        this.d = "";
        this.e = z;
        this.f = false;
        this.g = z3;
        this.h = false;
    }

    public final B2 a() {
        return new B2(null, this.b, this.c, this.d, this.e, false, true, false, null);
    }

    public final B2 b() {
        if (this.c.isEmpty()) {
            return new B2(null, this.b, this.c, this.d, true, false, this.g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final F2 c(String str, double d) {
        return new C1045z2(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final F2 d(String str, long j) {
        return new C1031x2(this, str, Long.valueOf(j), true);
    }

    public final F2 e(String str, String str2) {
        return new A2(this, str, str2, true);
    }

    public final F2 f(String str, boolean z) {
        return new C1038y2(this, str, Boolean.valueOf(z), true);
    }

    public B2(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
