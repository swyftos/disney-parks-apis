package org.chromium.net.impl;

import internal.org.jni_zero.CalledByNative;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CronetMetrics extends org.chromium.net.f0.b {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final long l;
    private final long m;
    private final boolean n;
    private final Long o;
    private final Long p;
    private final Long q;
    private final Long r;

    @CalledByNative
    public CronetMetrics(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z, long j14, long j15) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = z;
        this.q = Long.valueOf(j14);
        this.r = Long.valueOf(j15);
        if (j == -1 || j12 == -1) {
            this.o = null;
        } else {
            this.o = Long.valueOf(j12 - j);
        }
        if (j == -1 || j13 == -1) {
            this.p = null;
        } else {
            this.p = Long.valueOf(j13 - j);
        }
    }

    public static CronetMetrics a() {
        return new CronetMetrics(-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, false, 0L, 0L);
    }

    static long d(Date date, Date date2, long j) {
        return (date == null || date2 == null) ? j : date2.getTime() - date.getTime();
    }

    private static Date p(long j) {
        if (j != -1) {
            return new Date(j);
        }
        return null;
    }

    public Date b() {
        return p(this.e);
    }

    public Date c() {
        return p(this.d);
    }

    public Date e() {
        return p(this.c);
    }

    public Date f() {
        return p(this.b);
    }

    public Long g() {
        return this.r;
    }

    public Date h() {
        return p(this.m);
    }

    public Date i() {
        return p(this.a);
    }

    public Date j() {
        return p(this.l);
    }

    public Date k() {
        return p(this.h);
    }

    public Long l() {
        return this.q;
    }

    public boolean m() {
        return this.n;
    }

    public Date n() {
        return p(this.g);
    }

    public Date o() {
        return p(this.f);
    }
}
