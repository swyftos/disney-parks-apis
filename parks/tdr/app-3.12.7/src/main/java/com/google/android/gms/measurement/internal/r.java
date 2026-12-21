package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f30231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f30232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f30233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f30234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f30235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f30236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f30237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Long f30238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f30239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Long f30240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Boolean f30241k;

    r(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        C2608m.f(str);
        C2608m.f(str2);
        C2608m.a(j10 >= 0);
        C2608m.a(j11 >= 0);
        C2608m.a(j12 >= 0);
        C2608m.a(j14 >= 0);
        this.f30231a = str;
        this.f30232b = str2;
        this.f30233c = j10;
        this.f30234d = j11;
        this.f30235e = j12;
        this.f30236f = j13;
        this.f30237g = j14;
        this.f30238h = l10;
        this.f30239i = l11;
        this.f30240j = l12;
        this.f30241k = bool;
    }

    final r a(Long l10, Long l11, Boolean bool) {
        return new r(this.f30231a, this.f30232b, this.f30233c, this.f30234d, this.f30235e, this.f30236f, this.f30237g, this.f30238h, l10, l11, (bool == null || bool.booleanValue()) ? bool : null);
    }

    final r b(long j10, long j11) {
        return new r(this.f30231a, this.f30232b, this.f30233c, this.f30234d, this.f30235e, this.f30236f, j10, Long.valueOf(j11), this.f30239i, this.f30240j, this.f30241k);
    }

    final r c(long j10) {
        return new r(this.f30231a, this.f30232b, this.f30233c, this.f30234d, this.f30235e, j10, this.f30237g, this.f30238h, this.f30239i, this.f30240j, this.f30241k);
    }
}
