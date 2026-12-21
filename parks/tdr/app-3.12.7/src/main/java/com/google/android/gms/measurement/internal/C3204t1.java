package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3204t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f30306d;

    public C3204t1(String str, String str2, Bundle bundle, long j10) {
        this.f30303a = str;
        this.f30304b = str2;
        this.f30306d = bundle;
        this.f30305c = j10;
    }

    public static C3204t1 b(C3212v c3212v) {
        return new C3204t1(c3212v.f30335a, c3212v.f30337c, c3212v.f30336b.Y(), c3212v.f30338d);
    }

    public final C3212v a() {
        return new C3212v(this.f30303a, new C3202t(new Bundle(this.f30306d)), this.f30304b, this.f30305c);
    }

    public final String toString() {
        return "origin=" + this.f30304b + ",name=" + this.f30303a + ",params=" + this.f30306d.toString();
    }
}
