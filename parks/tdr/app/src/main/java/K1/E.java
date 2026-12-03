package K1;

/* JADX INFO: compiled from: SectionReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class E implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f2256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.v f2257b = new N0.v(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2261f;

    public E(D d5) {
        this.f2256a = d5;
    }

    @Override // K1.K
    public void a(N0.B b5, p023e1.r rVar, K.d dVar) {
        this.f2256a.a(b5, rVar, dVar);
        this.f2261f = true;
    }

    @Override // K1.K
    public void b() {
        this.f2261f = true;
    }

    @Override // K1.K
    public void c(N0.v vVar, int i5) {
        int iF;
        boolean z4 = (i5 & 1) != 0;
        if (z4) {
            iF = vVar.f() + vVar.H();
        } else {
            iF = -1;
        }
        if (this.f2261f) {
            if (!z4) {
                return;
            }
            this.f2261f = false;
            vVar.U(iF);
            this.f2259d = 0;
        }
        while (vVar.a() > 0) {
            int i6 = this.f2259d;
            if (i6 < 3) {
                if (i6 == 0) {
                    int iH = vVar.H();
                    vVar.U(vVar.f() - 1);
                    if (iH == 255) {
                        this.f2261f = true;
                        return;
                    }
                }
                int iMin = Math.min(vVar.a(), 3 - this.f2259d);
                vVar.l(this.f2257b.e(), this.f2259d, iMin);
                int i7 = this.f2259d + iMin;
                this.f2259d = i7;
                if (i7 == 3) {
                    this.f2257b.U(0);
                    this.f2257b.T(3);
                    this.f2257b.V(1);
                    int iH2 = this.f2257b.H();
                    int iH3 = this.f2257b.H();
                    this.f2260e = (iH2 & 128) != 0;
                    this.f2258c = (((iH2 & 15) << 8) | iH3) + 3;
                    int iB = this.f2257b.b();
                    int i8 = this.f2258c;
                    if (iB < i8) {
                        this.f2257b.c(Math.min(4098, Math.max(i8, this.f2257b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(vVar.a(), this.f2258c - this.f2259d);
                vVar.l(this.f2257b.e(), this.f2259d, iMin2);
                int i9 = this.f2259d + iMin2;
                this.f2259d = i9;
                int i10 = this.f2258c;
                if (i9 != i10) {
                    continue;
                } else {
                    if (!this.f2260e) {
                        this.f2257b.T(i10);
                    } else {
                        if (N0.G.w(this.f2257b.e(), 0, this.f2258c, -1) != 0) {
                            this.f2261f = true;
                            return;
                        }
                        this.f2257b.T(this.f2258c - 4);
                    }
                    this.f2257b.U(0);
                    this.f2256a.c(this.f2257b);
                    this.f2259d = 0;
                }
            }
        }
    }
}
