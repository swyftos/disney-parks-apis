package K0;

import N0.C0574a;

/* JADX INFO: renamed from: K0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0405l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0405l f1824e = new b(0).e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f1825f = N0.G.y0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f1826g = N0.G.y0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f1827h = N0.G.y0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f1828i = N0.G.y0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1832d;

    /* JADX INFO: renamed from: K0.l$b */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1836d;

        public b(int i5) {
            this.f1833a = i5;
        }

        public C0405l e() {
            C0574a.a(this.f1834b <= this.f1835c);
            return new C0405l(this);
        }

        public b f(int i5) {
            this.f1835c = i5;
            return this;
        }

        public b g(int i5) {
            this.f1834b = i5;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0405l)) {
            return false;
        }
        C0405l c0405l = (C0405l) obj;
        return this.f1829a == c0405l.f1829a && this.f1830b == c0405l.f1830b && this.f1831c == c0405l.f1831c && N0.G.c(this.f1832d, c0405l.f1832d);
    }

    public int hashCode() {
        int i5 = (((((527 + this.f1829a) * 31) + this.f1830b) * 31) + this.f1831c) * 31;
        String str = this.f1832d;
        return i5 + (str == null ? 0 : str.hashCode());
    }

    private C0405l(b bVar) {
        this.f1829a = bVar.f1833a;
        this.f1830b = bVar.f1834b;
        this.f1831c = bVar.f1835c;
        this.f1832d = bVar.f1836d;
    }
}
