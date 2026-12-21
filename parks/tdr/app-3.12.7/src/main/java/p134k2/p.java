package p134k2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p030c2.l;
import p030c2.u;

/* JADX INFO: compiled from: WorkSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f47035s = l.f("WorkSpec");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p131k.a<List<c>, List<u>> f47036t = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u.a f47038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f47040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f47041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.work.b f47042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f47043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f47044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f47045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p030c2.b f47046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f47047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p030c2.a f47048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f47049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f47050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f47051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f47052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f47053q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p030c2.p f47054r;

    /* JADX INFO: compiled from: WorkSpec.java */
    class a implements p131k.a<List<c>, List<u>> {
        a() {
        }

        @Override // p131k.a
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
        public String f47055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.a f47056b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f47056b != bVar.f47056b) {
                return false;
            }
            return this.f47055a.equals(bVar.f47055a);
        }

        public int hashCode() {
            return (this.f47055a.hashCode() * 31) + this.f47056b.hashCode();
        }
    }

    /* JADX INFO: compiled from: WorkSpec.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f47057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u.a f47058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.work.b f47059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47060d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<String> f47061e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<androidx.work.b> f47062f;

        public u a() {
            List<androidx.work.b> list = this.f47062f;
            return new u(UUID.fromString(this.f47057a), this.f47058b, this.f47059c, this.f47061e, (list == null || list.isEmpty()) ? androidx.work.b.f22297c : this.f47062f.get(0), this.f47060d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f47060d != cVar.f47060d) {
                return false;
            }
            String str = this.f47057a;
            if (str == null ? cVar.f47057a != null : !str.equals(cVar.f47057a)) {
                return false;
            }
            if (this.f47058b != cVar.f47058b) {
                return false;
            }
            androidx.work.b bVar = this.f47059c;
            if (bVar == null ? cVar.f47059c != null : !bVar.equals(cVar.f47059c)) {
                return false;
            }
            List<String> list = this.f47061e;
            if (list == null ? cVar.f47061e != null : !list.equals(cVar.f47061e)) {
                return false;
            }
            List<androidx.work.b> list2 = this.f47062f;
            if (list2 != null) {
                return list2.equals(cVar.f47062f);
            }
            return cVar.f47062f == null;
        }

        public int hashCode() {
            String str = this.f47057a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            u.a aVar = this.f47058b;
            int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
            androidx.work.b bVar = this.f47059c;
            int iHashCode3 = (((iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.f47060d) * 31;
            List<String> list = this.f47061e;
            int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            List<androidx.work.b> list2 = this.f47062f;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }
    }

    public p(String str, String str2) {
        this.f47038b = u.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f22297c;
        this.f47041e = bVar;
        this.f47042f = bVar;
        this.f47046j = p030c2.b.f23085i;
        this.f47048l = p030c2.a.EXPONENTIAL;
        this.f47049m = 30000L;
        this.f47052p = -1L;
        this.f47054r = p030c2.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f47037a = str;
        this.f47039c = str2;
    }

    public long a() {
        if (c()) {
            return this.f47050n + Math.min(18000000L, this.f47048l == p030c2.a.LINEAR ? this.f47049m * ((long) this.f47047k) : (long) Math.scalb(this.f47049m, this.f47047k - 1));
        }
        if (!d()) {
            long jCurrentTimeMillis = this.f47050n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.f47043g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j10 = this.f47050n;
        long j11 = j10 == 0 ? jCurrentTimeMillis2 + this.f47043g : j10;
        long j12 = this.f47045i;
        long j13 = this.f47044h;
        if (j12 != j13) {
            return j11 + j13 + (j10 == 0 ? j12 * (-1) : 0L);
        }
        return j11 + (j10 != 0 ? j13 : 0L);
    }

    public boolean b() {
        return !p030c2.b.f23085i.equals(this.f47046j);
    }

    public boolean c() {
        return this.f47038b == u.a.ENQUEUED && this.f47047k > 0;
    }

    public boolean d() {
        return this.f47044h != 0;
    }

    public void e(long j10) {
        if (j10 < 900000) {
            l.c().h(f47035s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j10 = 900000;
        }
        f(j10, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p.class == obj.getClass()) {
            p pVar = (p) obj;
            if (this.f47043g != pVar.f47043g || this.f47044h != pVar.f47044h || this.f47045i != pVar.f47045i || this.f47047k != pVar.f47047k || this.f47049m != pVar.f47049m || this.f47050n != pVar.f47050n || this.f47051o != pVar.f47051o || this.f47052p != pVar.f47052p || this.f47053q != pVar.f47053q || !this.f47037a.equals(pVar.f47037a) || this.f47038b != pVar.f47038b || !this.f47039c.equals(pVar.f47039c)) {
                return false;
            }
            String str = this.f47040d;
            if (str == null ? pVar.f47040d != null : !str.equals(pVar.f47040d)) {
                return false;
            }
            if (this.f47041e.equals(pVar.f47041e) && this.f47042f.equals(pVar.f47042f) && this.f47046j.equals(pVar.f47046j) && this.f47048l == pVar.f47048l && this.f47054r == pVar.f47054r) {
                return true;
            }
        }
        return false;
    }

    public void f(long j10, long j11) {
        if (j10 < 900000) {
            l.c().h(f47035s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j10 = 900000;
        }
        if (j11 < 300000) {
            l.c().h(f47035s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
            j11 = 300000;
        }
        if (j11 > j10) {
            l.c().h(f47035s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j10)), new Throwable[0]);
            j11 = j10;
        }
        this.f47044h = j10;
        this.f47045i = j11;
    }

    public int hashCode() {
        int iHashCode = ((((this.f47037a.hashCode() * 31) + this.f47038b.hashCode()) * 31) + this.f47039c.hashCode()) * 31;
        String str = this.f47040d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f47041e.hashCode()) * 31) + this.f47042f.hashCode()) * 31;
        long j10 = this.f47043g;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f47044h;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f47045i;
        int iHashCode3 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f47046j.hashCode()) * 31) + this.f47047k) * 31) + this.f47048l.hashCode()) * 31;
        long j13 = this.f47049m;
        int i12 = (iHashCode3 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.f47050n;
        int i13 = (i12 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f47051o;
        int i14 = (i13 + ((int) (j15 ^ (j15 >>> 32)))) * 31;
        long j16 = this.f47052p;
        return ((((i14 + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (this.f47053q ? 1 : 0)) * 31) + this.f47054r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.f47037a + "}";
    }

    public p(p pVar) {
        this.f47038b = u.a.ENQUEUED;
        androidx.work.b bVar = androidx.work.b.f22297c;
        this.f47041e = bVar;
        this.f47042f = bVar;
        this.f47046j = p030c2.b.f23085i;
        this.f47048l = p030c2.a.EXPONENTIAL;
        this.f47049m = 30000L;
        this.f47052p = -1L;
        this.f47054r = p030c2.p.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.f47037a = pVar.f47037a;
        this.f47039c = pVar.f47039c;
        this.f47038b = pVar.f47038b;
        this.f47040d = pVar.f47040d;
        this.f47041e = new androidx.work.b(pVar.f47041e);
        this.f47042f = new androidx.work.b(pVar.f47042f);
        this.f47043g = pVar.f47043g;
        this.f47044h = pVar.f47044h;
        this.f47045i = pVar.f47045i;
        this.f47046j = new p030c2.b(pVar.f47046j);
        this.f47047k = pVar.f47047k;
        this.f47048l = pVar.f47048l;
        this.f47049m = pVar.f47049m;
        this.f47050n = pVar.f47050n;
        this.f47051o = pVar.f47051o;
        this.f47052p = pVar.f47052p;
        this.f47053q = pVar.f47053q;
        this.f47054r = pVar.f47054r;
    }
}
