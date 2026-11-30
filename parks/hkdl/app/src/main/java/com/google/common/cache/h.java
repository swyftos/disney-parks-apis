package com.google.common.cache;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class h {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;

    public h(long j, long j2, long j3, long j4, long j5, long j6) {
        com.google.common.base.p.d(j >= 0);
        com.google.common.base.p.d(j2 >= 0);
        com.google.common.base.p.d(j3 >= 0);
        com.google.common.base.p.d(j4 >= 0);
        com.google.common.base.p.d(j5 >= 0);
        com.google.common.base.p.d(j6 >= 0);
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public long a() {
        return this.f;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.c;
    }

    public long e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.a == hVar.a && this.b == hVar.b && this.c == hVar.c && this.d == hVar.d && this.e == hVar.e && this.f == hVar.f) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.e;
    }

    public int hashCode() {
        return com.google.common.base.l.b(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f));
    }

    public String toString() {
        return com.google.common.base.j.c(this).c("hitCount", this.a).c("missCount", this.b).c("loadSuccessCount", this.c).c("loadExceptionCount", this.d).c("totalLoadTime", this.e).c("evictionCount", this.f).toString();
    }
}
