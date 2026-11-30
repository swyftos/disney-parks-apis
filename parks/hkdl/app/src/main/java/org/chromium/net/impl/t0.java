package org.chromium.net.impl;

import java.time.Duration;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class t0 {

    public static class a {
        private final boolean a;
        private final String b;
        private final String c;
        private final boolean d;
        private final boolean e;
        private final boolean f;
        private final int g;
        private final String h;
        private final boolean i;
        private final int j;
        private final long k;

        public a(boolean z, String str, String str2, boolean z2, boolean z3, boolean z4, int i, String str3, boolean z5, int i2, long j) {
            this.a = z;
            this.b = str;
            this.c = str2;
            this.d = z2;
            this.e = z3;
            this.f = z4;
            this.g = i;
            this.h = str3;
            this.i = z5;
            this.j = i2;
            this.k = j;
        }

        public long a() {
            return this.k;
        }

        public String b() {
            return this.h;
        }

        public int c() {
            return this.g;
        }

        public int d() {
            return this.j;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.i;
        }

        public boolean h() {
            return this.a;
        }

        public boolean i() {
            return this.d;
        }
    }

    public static final class b {
        public long a;
        public a b;
        public int c = -1;
        public d d = d.CRONET_SOURCE_UNSPECIFIED;
        public Boolean e;
        public f f;
        public f g;
        public int h;

        public enum a {
            API,
            IMPL
        }
    }

    public static final class c {
        public long a;
        public String e;
        public int b = -1;
        public int c = -1;
        public int d = -1;
        public d f = d.CRONET_SOURCE_UNSPECIFIED;
    }

    public enum d {
        CRONET_SOURCE_UNSPECIFIED,
        CRONET_SOURCE_STATICALLY_LINKED,
        CRONET_SOURCE_PLAY_SERVICES,
        CRONET_SOURCE_FALLBACK,
        CRONET_SOURCE_PLATFORM,
        CRONET_SOURCE_FAKE
    }

    public static class e {
        private final long A;
        private final long B;
        private final long a;
        private final long b;
        private final long c;
        private final long d;
        private final int e;
        private final Duration f;
        private final Duration g;
        private final String h;
        private final boolean i;
        private final boolean j;
        private final b k;
        private final int l;
        private final int m;
        private final int n;
        private final boolean o;
        private final boolean p;
        private final int q;
        private final int r;
        private final int s;
        private final int t;
        private final a u;
        private final boolean v;
        private final String w;
        private final d x;
        private final long y;
        private final long z;

        public enum a {
            UNKNOWN,
            NETWORK,
            OTHER
        }

        public enum b {
            SUCCEEDED,
            ERROR,
            CANCELLED
        }

        public e(long j, long j2, long j3, long j4, int i, Duration duration, Duration duration2, String str, boolean z, boolean z2, b bVar, int i2, int i3, int i4, boolean z3, boolean z4, int i5, int i6, int i7, int i8, a aVar, boolean z5, String str2, d dVar, long j5, long j6, long j7, long j8) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
            this.e = i;
            this.f = duration;
            this.g = duration2;
            this.h = str;
            this.i = z;
            this.j = z2;
            this.k = bVar;
            this.l = i2;
            this.m = i3;
            this.n = i4;
            this.o = z3;
            this.p = z4;
            this.q = i5;
            this.r = i6;
            this.s = i7;
            this.t = i8;
            this.u = aVar;
            this.v = z5;
            this.w = str2;
            this.x = dVar;
            this.y = j5;
            this.z = j6;
            this.A = j7;
            this.B = j8;
        }

        public int A() {
            return this.q;
        }

        public boolean B() {
            return this.i;
        }

        public boolean a() {
            return this.j;
        }

        public int b() {
            return this.t;
        }

        public d c() {
            return this.x;
        }

        public String d() {
            return this.w;
        }

        public a e() {
            return this.u;
        }

        public boolean f() {
            return this.p;
        }

        public Duration g() {
            return this.f;
        }

        public boolean h() {
            return this.o;
        }

        public boolean i() {
            return this.v;
        }

        public String j() {
            return this.h;
        }

        public int k() {
            return this.r;
        }

        public int l() {
            return this.l;
        }

        public int m() {
            return this.n;
        }

        public int n() {
            return this.s;
        }

        public int o() {
            return this.m;
        }

        public long p() {
            return this.b;
        }

        public long q() {
            return this.a;
        }

        public long r() {
            return this.d;
        }

        public long s() {
            return this.c;
        }

        public int t() {
            return this.e;
        }

        public b u() {
            return this.k;
        }

        public long v() {
            return this.A;
        }

        public long w() {
            return this.y;
        }

        public long x() {
            return this.z;
        }

        public long y() {
            return this.B;
        }

        public Duration z() {
            return this.g;
        }
    }

    public static class f {
        private final int a;
        private final int b;
        private final int c;
        private final int d;

        public f(String str) {
            String[] strArrSplit = str.split("\\.");
            this.a = Integer.parseInt(strArrSplit[0]);
            this.b = Integer.parseInt(strArrSplit[1]);
            this.c = Integer.parseInt(strArrSplit[2]);
            this.d = Integer.parseInt(strArrSplit[3]);
        }

        public int a() {
            return this.c;
        }

        public int b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public int d() {
            return this.d;
        }

        public String toString() {
            return this.a + "." + this.b + "." + this.c + "." + this.d;
        }
    }

    public abstract long a();

    public abstract void b(b bVar);

    public abstract void c(long j, a aVar, f fVar, d dVar);

    public abstract void d(c cVar);

    public abstract void e(long j, e eVar);
}
