package s6;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.s;
import com.google.common.collect.a1;
import com.google.common.collect.k1;
import com.google.common.collect.y0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class f extends i {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final DrmInitData q;
    public final List<C0303f> r;
    public final List<d> s;
    public final Map<Uri, e> t;
    public final long u;
    public final h v;
    public final y0<c> w;

    public static final class c {
        public final String a;
        public final Uri b;
        public final Uri c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final List<String> h;
        public final boolean i;
        public final long j;
        public final long k;
        public final y0<String> l;
        public final y0<String> m;
        public final y0<b> n;
        public final boolean o;
        public final String p;
        public final String q;
        public final long r;
        public final long s;
        public final String t;

        public static final class a {
            private final String a;
            private Uri c;
            private Uri d;
            private boolean j;
            private Boolean o;
            private String p;
            private String q;
            private String t;
            private final Map<String, b> b = new HashMap();
            private long e = -9223372036854775807L;
            private long f = -9223372036854775807L;
            private long g = -9223372036854775807L;
            private long h = -9223372036854775807L;
            private List<String> i = new ArrayList();
            private long k = -9223372036854775807L;
            private long l = -9223372036854775807L;
            private List<String> m = new ArrayList();
            private List<String> n = new ArrayList();
            private long r = -9223372036854775807L;
            private long s = -9223372036854775807L;

            public a(String str) {
                this.a = str;
            }

            public c a() {
                Uri uri = this.d;
                if ((uri != null || this.c == null) && (uri == null || this.c != null)) {
                    return null;
                }
                long j = this.e;
                if (j == -9223372036854775807L) {
                    return null;
                }
                String str = this.a;
                Uri uri2 = this.c;
                long j2 = this.f;
                long j3 = this.g;
                long j4 = this.h;
                List<String> list = this.i;
                boolean z = this.j;
                long j5 = this.k;
                long j10 = this.l;
                List<String> list2 = this.m;
                List<String> list3 = this.n;
                ArrayList arrayList = new ArrayList(this.b.values());
                Boolean bool = this.o;
                boolean z2 = bool == null || bool.booleanValue();
                String str2 = this.p;
                if (str2 == null) {
                    str2 = "POINT";
                }
                String str3 = str2;
                String str4 = this.q;
                if (str4 == null) {
                    str4 = "HIGHLIGHT";
                }
                return new c(str, uri2, uri, j, j2, j3, j4, list, z, j5, j10, list2, list3, arrayList, z2, str3, str4, this.r, this.s, this.t);
            }

            public a b(Uri uri) {
                if (uri == null) {
                    return this;
                }
                Uri uri2 = this.d;
                if (uri2 != null) {
                    s.n(uri2.equals(uri), "Can't change assetListUri from %s to %s", this.d, uri);
                }
                this.d = uri;
                return this;
            }

            public a c(Uri uri) {
                if (uri == null) {
                    return this;
                }
                Uri uri2 = this.c;
                if (uri2 != null) {
                    s.n(uri2.equals(uri), "Can't change assetUri from %s to %s", this.c, uri);
                }
                this.c = uri;
                return this;
            }

            public a d(List<b> list) {
                if (!list.isEmpty()) {
                    for (int i = 0; i < list.size(); i++) {
                        b bVar = list.get(i);
                        String str = bVar.a;
                        b bVar2 = this.b.get(str);
                        if (bVar2 != null) {
                            s.p(bVar2.equals(bVar), "Can't change %s from %s %s to %s %s", new Object[]{str, bVar2.d, Double.valueOf(bVar2.c), bVar.d, Double.valueOf(bVar.c)});
                        }
                        this.b.put(str, bVar);
                    }
                }
                return this;
            }

            public a e(Boolean bool) {
                if (bool == null) {
                    return this;
                }
                Boolean bool2 = this.o;
                if (bool2 != null) {
                    s.n(bool2.equals(bool), "Can't change contentMayVary from %s to %s", this.o, bool);
                }
                this.o = bool;
                return this;
            }

            public a f(List<String> list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.i.isEmpty()) {
                    s.e(this.i.equals(list), "Can't change cue from " + String.join(", ", this.i) + " to " + String.join(", ", list));
                }
                this.i = list;
                return this;
            }

            public a g(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.g;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change durationUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.g = j2;
                return this;
            }

            public a h(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.f;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change endDateUnixUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.f = j2;
                return this;
            }

            public a i(boolean z) {
                if (!z) {
                    return this;
                }
                this.j = true;
                return this;
            }

            public a j(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.h;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change plannedDurationUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.h = j2;
                return this;
            }

            public a k(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.l;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change playoutLimitUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.l = j2;
                return this;
            }

            public a l(List<String> list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.n.isEmpty()) {
                    s.e(this.n.equals(list), "Can't change restrictions from " + String.join(", ", this.n) + " to " + String.join(", ", list));
                }
                this.n = list;
                return this;
            }

            public a m(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.k;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change resumeOffsetUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.k = j2;
                return this;
            }

            public a n(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.s;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change skipControlDurationUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.s = j2;
                return this;
            }

            public a o(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.t;
                if (str2 != null) {
                    s.n(str2.equals(str), "Can't change skipControlLabelId from %s to %s", this.t, str);
                }
                this.t = str;
                return this;
            }

            public a p(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.r;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change skipControlOffsetUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.r = j2;
                return this;
            }

            public a q(List<String> list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.m.isEmpty()) {
                    s.e(this.m.equals(list), "Can't change snapTypes from " + String.join(", ", this.m) + " to " + String.join(", ", list));
                }
                this.m = list;
                return this;
            }

            public a r(long j) {
                long j2;
                if (j == -9223372036854775807L) {
                    return this;
                }
                long j3 = this.e;
                if (j3 != -9223372036854775807L) {
                    j2 = j;
                    s.j(j3 == j, "Can't change startDateUnixUs from %s to %s", j3, j2);
                } else {
                    j2 = j;
                }
                this.e = j2;
                return this;
            }

            public a s(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.p;
                if (str2 != null) {
                    s.n(str2.equals(str), "Can't change timelineOccupies from %s to %s", this.p, str);
                }
                this.p = str;
                return this;
            }

            public a t(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.q;
                if (str2 != null) {
                    s.n(str2.equals(str), "Can't change timelineStyle from %s to %s", this.q, str);
                }
                this.q = str;
                return this;
            }
        }

        public c(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, List<String> list, boolean z, long j5, long j10, List<String> list2, List<String> list3, List<b> list4, boolean z2, String str2, String str3, long j11, long j12, String str4) {
            s.d((uri == null || uri2 == null) && !(uri == null && uri2 == null));
            this.a = str;
            this.b = uri;
            this.c = uri2;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = list;
            this.i = z;
            this.j = j5;
            this.k = j10;
            this.l = y0.s(list2);
            this.m = y0.s(list3);
            this.n = y0.F(new Comparator() { // from class: s6.g
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((f.b) obj).a.compareTo(((f.b) obj2).a);
                }
            }, list4);
            this.o = z2;
            this.p = str2;
            this.q = str3;
            this.r = j11;
            this.s = j12;
            this.t = str4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.i == cVar.i && this.j == cVar.j && this.k == cVar.k && this.o == cVar.o && this.r == cVar.r && this.s == cVar.s && Objects.equals(this.a, cVar.a) && Objects.equals(this.b, cVar.b) && Objects.equals(this.c, cVar.c) && Objects.equals(this.h, cVar.h) && Objects.equals(this.l, cVar.l) && Objects.equals(this.m, cVar.m) && Objects.equals(this.n, cVar.n) && Objects.equals(this.p, cVar.p) && Objects.equals(this.q, cVar.q) && Objects.equals(this.t, cVar.t);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
        }
    }

    public static final class d extends g {
        public final boolean l;
        public final boolean m;

        public d(String str, C0303f c0303f, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, c0303f, j, i, j2, drmInitData, str2, str3, j3, j4, z);
            this.l = z2;
            this.m = z3;
        }

        public d c(long j, int i) {
            return new d(this.a, this.b, this.c, i, j, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
    }

    public static final class e {
        public final Uri a;
        public final long b;
        public final int c;

        public e(Uri uri, long j, int i) {
            this.a = uri;
            this.b = j;
            this.c = i;
        }
    }

    public static class g implements Comparable<Long> {
        public final String a;
        public final C0303f b;
        public final long c;
        public final int d;
        public final long e;
        public final DrmInitData f;
        public final String g;
        public final String h;
        public final long i;
        public final long j;
        public final boolean k;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l) {
            if (this.e > l.longValue()) {
                return 1;
            }
            return this.e < l.longValue() ? -1 : 0;
        }

        private g(String str, C0303f c0303f, long j, int i, long j2, DrmInitData drmInitData, String str2, String str3, long j3, long j4, boolean z) {
            this.a = str;
            this.b = c0303f;
            this.c = j;
            this.d = i;
            this.e = j2;
            this.f = drmInitData;
            this.g = str2;
            this.h = str3;
            this.i = j3;
            this.j = j4;
            this.k = z;
        }
    }

    public static final class h {
        public final long a;
        public final boolean b;
        public final long c;
        public final long d;
        public final boolean e;

        public h(long j, boolean z, long j2, long j3, boolean z2) {
            this.a = j;
            this.b = z;
            this.c = j2;
            this.d = j3;
            this.e = z2;
        }
    }

    public f(int i, String str, List<String> list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z10, DrmInitData drmInitData, List<C0303f> list2, List<d> list3, h hVar, Map<Uri, e> map, List<c> list4) {
        super(str, list, z3);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z10;
        this.q = drmInitData;
        this.r = y0.s(list2);
        this.s = y0.s(list3);
        this.t = a1.e(map);
        this.w = y0.s(list4);
        if (!list3.isEmpty()) {
            d dVar = (d) k1.i(list3);
            this.u = dVar.e + dVar.c;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            C0303f c0303f = (C0303f) k1.i(list2);
            this.u = c0303f.e + c0303f.c;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(this.u, j) : Math.max(0L, this.u + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = hVar;
    }

    @Override // w6.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f copy(List<StreamKey> list) {
        return this;
    }

    public f b(long j, int i) {
        return new f(this.d, this.a, this.b, this.e, this.g, j, true, i, this.k, this.l, this.m, this.n, this.c, this.o, this.p, this.q, this.r, this.s, this.v, this.t, this.w);
    }

    public f c() {
        return this.o ? this : new f(this.d, this.a, this.b, this.e, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.c, true, this.p, this.q, this.r, this.s, this.v, this.t, this.w);
    }

    public long d() {
        return this.h + this.u;
    }

    public boolean e(f fVar) {
        if (fVar != null) {
            long j = this.k;
            long j2 = fVar.k;
            if (j <= j2) {
                if (j < j2) {
                    return false;
                }
                int size = this.r.size() - fVar.r.size();
                if (size != 0) {
                    return size > 0;
                }
                int size2 = this.s.size();
                int size3 = fVar.s.size();
                if (size2 <= size3 && (size2 != size3 || !this.o || fVar.o)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s6.f$f, reason: collision with other inner class name */
    public static final class C0303f extends g {
        public final String l;
        public final List<d> m;

        public C0303f(String str, long j, long j2, String str2, String str3) {
            this(str, null, ResidentOffersDataFactory.EMPTY_STRING, 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, y0.x());
        }

        public C0303f c(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                d dVar = this.m.get(i2);
                arrayList.add(dVar.c(j2, i));
                j2 += dVar.c;
            }
            return new C0303f(this.a, this.b, this.l, this.c, i, j, this.f, this.g, this.h, this.i, this.j, this.k, arrayList);
        }

        public C0303f(String str, C0303f c0303f, String str2, long j, int i, long j2, DrmInitData drmInitData, String str3, String str4, long j3, long j4, boolean z, List<d> list) {
            super(str, c0303f, j, i, j2, drmInitData, str3, str4, j3, j4, z);
            this.l = str2;
            this.m = y0.s(list);
        }
    }

    public static class b {
        public final String a;
        public final int b;
        private final double c;
        private final String d;

        public b(String str, double d) {
            this.a = str;
            this.b = 2;
            this.c = d;
            this.d = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && Double.compare(this.c, bVar.c) == 0 && Objects.equals(this.a, bVar.a) && Objects.equals(this.d, bVar.d);
        }

        public int hashCode() {
            return Objects.hash(this.a, Integer.valueOf(this.b), Double.valueOf(this.c), this.d);
        }

        public b(String str, String str2, int i) {
            boolean z = true;
            if (i == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
                z = false;
            }
            s.y(z);
            this.a = str;
            this.b = i;
            this.d = str2;
            this.c = 0.0d;
        }
    }
}
