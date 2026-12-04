package K0;

import N0.C0574a;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Tracks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f1719b = new I(v5.t.z());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1720c = N0.G.y0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v5.t<a> f1721a;

    /* JADX INFO: compiled from: Tracks.java */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f1722f = N0.G.y0(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f1723g = N0.G.y0(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f1724h = N0.G.y0(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f1725i = N0.G.y0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final F f1727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f1728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1729d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f1730e;

        public a(F f5, boolean z4, int[] iArr, boolean[] zArr) {
            int i5 = f5.f1611a;
            this.f1726a = i5;
            boolean z5 = false;
            C0574a.a(i5 == iArr.length && i5 == zArr.length);
            this.f1727b = f5;
            if (z4 && i5 > 1) {
                z5 = true;
            }
            this.f1728c = z5;
            this.f1729d = (int[]) iArr.clone();
            this.f1730e = (boolean[]) zArr.clone();
        }

        public F a() {
            return this.f1727b;
        }

        public r b(int i5) {
            return this.f1727b.a(i5);
        }

        public int c() {
            return this.f1727b.f1613c;
        }

        public boolean d() {
            return this.f1728c;
        }

        public boolean e() {
            return y5.a.b(this.f1730e, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f1728c == aVar.f1728c && this.f1727b.equals(aVar.f1727b) && Arrays.equals(this.f1729d, aVar.f1729d) && Arrays.equals(this.f1730e, aVar.f1730e)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f(boolean z4) {
            for (int i5 = 0; i5 < this.f1729d.length; i5++) {
                if (i(i5, z4)) {
                    return true;
                }
            }
            return false;
        }

        public boolean g(int i5) {
            return this.f1730e[i5];
        }

        public boolean h(int i5) {
            return i(i5, false);
        }

        public int hashCode() {
            return (((((this.f1727b.hashCode() * 31) + (this.f1728c ? 1 : 0)) * 31) + Arrays.hashCode(this.f1729d)) * 31) + Arrays.hashCode(this.f1730e);
        }

        public boolean i(int i5, boolean z4) {
            int i6 = this.f1729d[i5];
            if (i6 != 4) {
                return z4 && i6 == 3;
            }
            return true;
        }
    }

    public I(List<a> list) {
        this.f1721a = v5.t.v(list);
    }

    public v5.t<a> a() {
        return this.f1721a;
    }

    public boolean b() {
        return this.f1721a.isEmpty();
    }

    public boolean c(int i5) {
        for (int i6 = 0; i6 < this.f1721a.size(); i6++) {
            a aVar = (a) this.f1721a.get(i6);
            if (aVar.e() && aVar.c() == i5) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i5) {
        return e(i5, false);
    }

    public boolean e(int i5, boolean z4) {
        for (int i6 = 0; i6 < this.f1721a.size(); i6++) {
            if (((a) this.f1721a.get(i6)).c() == i5 && ((a) this.f1721a.get(i6)).f(z4)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || I.class != obj.getClass()) {
            return false;
        }
        return this.f1721a.equals(((I) obj).f1721a);
    }

    public int hashCode() {
        return this.f1721a.hashCode();
    }
}
