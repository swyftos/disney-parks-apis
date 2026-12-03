package p059l2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p019d2.l;
import p019d2.u;

/* JADX INFO: compiled from: WorkSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18073s = l.f("WorkSpec");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p051k.a<List<c>, List<u>> f18074t = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u.a f18076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f18078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f18079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.b f18080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p019d2.b f18084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18085k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p019d2.a f18086l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18087m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18088n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f18089o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f18090p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p019d2.p f18092r;

    /* JADX INFO: compiled from: WorkSpec.java */
    class a implements p051k.a<List<c>, List<u>> {
        a() {
        }

        @Override // p051k.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<u> apply(List<c> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: WorkSpec.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.a f18094b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f18094b != bVar.f18094b) {
                return false;
            }
            return this.f18093a.equals(bVar.f18093a);
        }

        public int hashCode() {
            return (this.f18093a.hashCode() * 31) + this.f18094b.hashCode();
        }
    }

    /* JADX INFO: compiled from: WorkSpec.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f18095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.a f18096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.work.b f18097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f18098d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<String> f18099e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<androidx.work.b> f18100f;

        public u a() {
            List<androidx.work.b> list = this.f18100f;
            return new u(UUID.fromString(this.f18095a), this.f18096b, this.f18097c, this.f18099e, (list == null || list.isEmpty()) ? androidx.work.b.f12945c : this.f18100f.get(0), this.f18098d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f18098d != cVar.f18098d) {
                return false;
            }
            String str = this.f18095a;
            if (str == null ? cVar.f18095a != null : !str.equals(cVar.f18095a)) {
                return false;
            }
            if (this.f18096b != cVar.f18096b) {
                return false;
            }
            androidx.work.b bVar = this.f18097c;
            if (bVar == null ? cVar.f18097c != null : !bVar.equals(cVar.f18097c)) {
                return false;
            }
            List<String> list = this.f18099e;
            if (list == null ? cVar.f18099e != null : !list.equals(cVar.f18099e)) {
                return false;
            }
            List<androidx.work.b> list2 = this.f18100f;
            if (list2 != null) {
                return list2.equals(cVar.f18100f);
            }
            return cVar.f18100f == null;
        }

        public int hashCode() {
            String str = this.f18095a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            u.a aVar = this.f18096b;
            int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
            androidx.work.b bVar = this.f18097c;
            int iHashCode3 = (((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.f18098d) * 31;
            List<String> list = this.f18099e;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<androidx.work.b> list2 = this.f18100f;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }
    }

    public p(String str, String str2) {
        this.f18076b = u.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f12945c;
        this.f18079e = bVar;
        this.f18080f = bVar;
        this.f18084j = p019d2.b.f16873i;
        this.f18086l = p019d2.a.EXPONENTIAL;
        this.f18087m = 30000L;
        this.f18090p = -1L;
        this.f18092r = p019d2.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f18075a = str;
        this.f18077c = str2;
    }

    public long a() {
        if (c()) {
            return this.f18088n + Math.min(18000000L, this.f18086l == p019d2.a.LINEAR ? this.f18087m * ((long) this.f18085k) : (long) Math.scalb(this.f18087m, this.f18085k - 1));
        }
        if (!d()) {
            long jCurrentTimeMillis = this.f18088n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f18081g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j5 = this.f18088n;
        long j6 = j5 == 0 ? jCurrentTimeMillis2 + this.f18081g : j5;
        long j7 = this.f18083i;
        long j8 = this.f18082h;
        if (j7 != j8) {
            return j6 + j8 + (j5 == 0 ? j7 * (-1) : 0L);
        }
        return j6 + (j5 != 0 ? j8 : 0L);
    }

    public boolean b() {
        return !p019d2.b.f16873i.equals(this.f18084j);
    }

    public boolean c() {
        return this.f18076b == u.a.ENQUEUED && this.f18085k > 0;
    }

    public boolean d() {
        return this.f18082h != 0;
    }

    public void e(long j5) {
        if (j5 < 900000) {
            l.c().h(f18073s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j5 = 900000;
        }
        f(j5, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f18081g != pVar.f18081g || this.f18082h != pVar.f18082h || this.f18083i != pVar.f18083i || this.f18085k != pVar.f18085k || this.f18087m != pVar.f18087m || this.f18088n != pVar.f18088n || this.f18089o != pVar.f18089o || this.f18090p != pVar.f18090p || this.f18091q != pVar.f18091q || !this.f18075a.equals(pVar.f18075a) || this.f18076b != pVar.f18076b || !this.f18077c.equals(pVar.f18077c)) {
                return false;
            }
            String str = this.f18078d;
            if (str == null ? pVar.f18078d != null : !str.equals(pVar.f18078d)) {
                return false;
            }
            if (this.f18079e.equals(pVar.f18079e) && this.f18080f.equals(pVar.f18080f) && this.f18084j.equals(pVar.f18084j) && this.f18086l == pVar.f18086l && this.f18092r == pVar.f18092r) {
                return true;
            }
        }
        return false;
    }

    public void f(long j5, long j6) {
        if (j5 < 900000) {
            l.c().h(f18073s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j5 = 900000;
        }
        if (j6 < 300000) {
            l.c().h(f18073s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
            j6 = 300000;
        }
        if (j6 > j5) {
            l.c().h(f18073s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j5)), new Throwable[0]);
            j6 = j5;
        }
        this.f18082h = j5;
        this.f18083i = j6;
    }

    public int hashCode() {
        int iHashCode = ((((this.f18075a.hashCode() * 31) + this.f18076b.hashCode()) * 31) + this.f18077c.hashCode()) * 31;
        String str = this.f18078d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f18079e.hashCode()) * 31) + this.f18080f.hashCode()) * 31;
        long j5 = this.f18081g;
        int i5 = (iHashCode2 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f18082h;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f18083i;
        int iHashCode3 = (((((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f18084j.hashCode()) * 31) + this.f18085k) * 31) + this.f18086l.hashCode()) * 31;
        long j8 = this.f18087m;
        int i7 = (iHashCode3 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f18088n;
        int i8 = (i7 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f18089o;
        int i9 = (i8 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f18090p;
        return ((((i9 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f18091q ? 1 : 0)) * 31) + this.f18092r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f18075a + "}";
    }

    public p(p pVar) {
        this.f18076b = u.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f12945c;
        this.f18079e = bVar;
        this.f18080f = bVar;
        this.f18084j = p019d2.b.f16873i;
        this.f18086l = p019d2.a.EXPONENTIAL;
        this.f18087m = 30000L;
        this.f18090p = -1L;
        this.f18092r = p019d2.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f18075a = pVar.f18075a;
        this.f18077c = pVar.f18077c;
        this.f18076b = pVar.f18076b;
        this.f18078d = pVar.f18078d;
        this.f18079e = new androidx.work.b(pVar.f18079e);
        this.f18080f = new androidx.work.b(pVar.f18080f);
        this.f18081g = pVar.f18081g;
        this.f18082h = pVar.f18082h;
        this.f18083i = pVar.f18083i;
        this.f18084j = new p019d2.b(pVar.f18084j);
        this.f18085k = pVar.f18085k;
        this.f18086l = pVar.f18086l;
        this.f18087m = pVar.f18087m;
        this.f18088n = pVar.f18088n;
        this.f18089o = pVar.f18089o;
        this.f18090p = pVar.f18090p;
        this.f18091q = pVar.f18091q;
        this.f18092r = pVar.f18092r;
    }
}
