package J0;

import M0.C1466a;

/* JADX INFO: renamed from: J0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0893l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0893l f3379e = new b(0).e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3380f = M0.G.y0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3381g = M0.G.y0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3382h = M0.G.y0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3383i = M0.G.y0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3387d;

    /* JADX INFO: renamed from: J0.l$b */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3391d;

        public b(int i10) {
            this.f3388a = i10;
        }

        public C0893l e() {
            C1466a.a(this.f3389b <= this.f3390c);
            return new C0893l(this);
        }

        public b f(int i10) {
            this.f3390c = i10;
            return this;
        }

        public b g(int i10) {
            this.f3389b = i10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0893l)) {
            return false;
        }
        C0893l c0893l = (C0893l) obj;
        return this.f3384a == c0893l.f3384a && this.f3385b == c0893l.f3385b && this.f3386c == c0893l.f3386c && M0.G.c(this.f3387d, c0893l.f3387d);
    }

    public int hashCode() {
        int i10 = (((((527 + this.f3384a) * 31) + this.f3385b) * 31) + this.f3386c) * 31;
        String str = this.f3387d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    private C0893l(b bVar) {
        this.f3384a = bVar.f3388a;
        this.f3385b = bVar.f3389b;
        this.f3386c = bVar.f3390c;
        this.f3387d = bVar.f3391d;
    }
}
