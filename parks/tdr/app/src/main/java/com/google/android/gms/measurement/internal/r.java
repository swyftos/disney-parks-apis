package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class r {
    final String a;
    final String b;
    final long c;
    final long d;
    final long e;
    final long f;
    final long g;
    final Long h;
    final Long i;
    final Long j;
    final Boolean k;

    r(String str, String str2, long j, long j2, long j3, long j4, long j9, Long l, Long l2, Long l3, Boolean bool) {
        C0819m.f(str);
        C0819m.f(str2);
        C0819m.a(j >= 0);
        C0819m.a(j2 >= 0);
        C0819m.a(j3 >= 0);
        C0819m.a(j9 >= 0);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j9;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    final r a(Long l, Long l2, Boolean bool) {
        return new r(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }

    final r b(long j, long j2) {
        return new r(this.a, this.b, this.c, this.d, this.e, this.f, j, Long.valueOf(j2), this.i, this.j, this.k);
    }

    final r c(long j) {
        return new r(this.a, this.b, this.c, this.d, this.e, j, this.g, this.h, this.i, this.j, this.k);
    }
}
