package J0;

import M0.C1466a;
import java.util.Arrays;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: Tracks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f3274b = new I(AbstractC5173t.B());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3275c = M0.G.y0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC5173t<a> f3276a;

    /* JADX INFO: compiled from: Tracks.java */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f3277f = M0.G.y0(0);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f3278g = M0.G.y0(1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f3279h = M0.G.y0(3);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3280i = M0.G.y0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final F f3282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3283c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f3284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean[] f3285e;

        public a(F f10, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = f10.f3166a;
            this.f3281a = i10;
            boolean z11 = false;
            C1466a.a(i10 == iArr.length && i10 == zArr.length);
            this.f3282b = f10;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f3283c = z11;
            this.f3284d = (int[]) iArr.clone();
            this.f3285e = (boolean[]) zArr.clone();
        }

        public F a() {
            return this.f3282b;
        }

        public r b(int i10) {
            return this.f3282b.a(i10);
        }

        public int c() {
            return this.f3282b.f3168c;
        }

        public boolean d() {
            return this.f3283c;
        }

        public boolean e() {
            return p306x5.a.b(this.f3285e, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f3283c == aVar.f3283c && this.f3282b.equals(aVar.f3282b) && Arrays.equals(this.f3284d, aVar.f3284d) && Arrays.equals(this.f3285e, aVar.f3285e)) {
                    return true;
                }
            }
            return false;
        }

        public boolean f(boolean z10) {
            for (int i10 = 0; i10 < this.f3284d.length; i10++) {
                if (i(i10, z10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean g(int i10) {
            return this.f3285e[i10];
        }

        public boolean h(int i10) {
            return i(i10, false);
        }

        public int hashCode() {
            return (((((this.f3282b.hashCode() * 31) + (this.f3283c ? 1 : 0)) * 31) + Arrays.hashCode(this.f3284d)) * 31) + Arrays.hashCode(this.f3285e);
        }

        public boolean i(int i10, boolean z10) {
            int i11 = this.f3284d[i10];
            if (i11 != 4) {
                return z10 && i11 == 3;
            }
            return true;
        }
    }

    public I(List<a> list) {
        this.f3276a = AbstractC5173t.v(list);
    }

    public AbstractC5173t<a> a() {
        return this.f3276a;
    }

    public boolean b() {
        return this.f3276a.isEmpty();
    }

    public boolean c(int i10) {
        for (int i11 = 0; i11 < this.f3276a.size(); i11++) {
            a aVar = this.f3276a.get(i11);
            if (aVar.e() && aVar.c() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i10) {
        return e(i10, false);
    }

    public boolean e(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f3276a.size(); i11++) {
            if (this.f3276a.get(i11).c() == i10 && this.f3276a.get(i11).f(z10)) {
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
        return this.f3276a.equals(((I) obj).f3276a);
    }

    public int hashCode() {
        return this.f3276a.hashCode();
    }
}
