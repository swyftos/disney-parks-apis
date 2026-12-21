package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f26997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f26998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f26999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f27000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f27001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f27002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f27003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f27004h;

    private B2(String str, Uri uri, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, J2 j10) {
        this.f26997a = null;
        this.f26998b = uri;
        this.f26999c = "";
        this.f27000d = "";
        this.f27001e = z10;
        this.f27002f = false;
        this.f27003g = z12;
        this.f27004h = false;
    }

    public final B2 a() {
        return new B2(null, this.f26998b, this.f26999c, this.f27000d, this.f27001e, false, true, false, null);
    }

    public final B2 b() {
        if (this.f26999c.isEmpty()) {
            return new B2(null, this.f26998b, this.f26999c, this.f27000d, true, false, this.f27003g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final F2 c(String str, double d10) {
        return new C2834z2(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final F2 d(String str, long j10) {
        return new C2820x2(this, str, Long.valueOf(j10), true);
    }

    public final F2 e(String str, String str2) {
        return new A2(this, str, str2, true);
    }

    public final F2 f(String str, boolean z10) {
        return new C2827y2(this, str, Boolean.valueOf(z10), true);
    }

    public B2(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
