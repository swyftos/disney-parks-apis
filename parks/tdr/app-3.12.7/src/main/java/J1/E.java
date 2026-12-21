package J1;

/* JADX INFO: compiled from: SectionReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class E implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f3811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.v f3812b = new M0.v(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3816f;

    public E(D d10) {
        this.f3811a = d10;
    }

    @Override // J1.K
    public void a(M0.v vVar, int i10) {
        int iF;
        boolean z10 = (i10 & 1) != 0;
        if (z10) {
            iF = vVar.f() + vVar.H();
        } else {
            iF = -1;
        }
        if (this.f3816f) {
            if (!z10) {
                return;
            }
            this.f3816f = false;
            vVar.U(iF);
            this.f3814d = 0;
        }
        while (vVar.a() > 0) {
            int i11 = this.f3814d;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iH = vVar.H();
                    vVar.U(vVar.f() - 1);
                    if (iH == 255) {
                        this.f3816f = true;
                        return;
                    }
                }
                int iMin = Math.min(vVar.a(), 3 - this.f3814d);
                vVar.l(this.f3812b.e(), this.f3814d, iMin);
                int i12 = this.f3814d + iMin;
                this.f3814d = i12;
                if (i12 == 3) {
                    this.f3812b.U(0);
                    this.f3812b.T(3);
                    this.f3812b.V(1);
                    int iH2 = this.f3812b.H();
                    int iH3 = this.f3812b.H();
                    this.f3815e = (iH2 & 128) != 0;
                    this.f3813c = (((iH2 & 15) << 8) | iH3) + 3;
                    int iB = this.f3812b.b();
                    int i13 = this.f3813c;
                    if (iB < i13) {
                        this.f3812b.c(Math.min(4098, Math.max(i13, this.f3812b.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(vVar.a(), this.f3813c - this.f3814d);
                vVar.l(this.f3812b.e(), this.f3814d, iMin2);
                int i14 = this.f3814d + iMin2;
                this.f3814d = i14;
                int i15 = this.f3813c;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f3815e) {
                        this.f3812b.T(i15);
                    } else {
                        if (M0.G.w(this.f3812b.e(), 0, this.f3813c, -1) != 0) {
                            this.f3816f = true;
                            return;
                        }
                        this.f3812b.T(this.f3813c - 4);
                    }
                    this.f3812b.U(0);
                    this.f3811a.a(this.f3812b);
                    this.f3814d = 0;
                }
            }
        }
    }

    @Override // J1.K
    public void b(M0.B b10, p042d1.r rVar, K.d dVar) {
        this.f3811a.b(b10, rVar, dVar);
        this.f3816f = true;
    }

    @Override // J1.K
    public void c() {
        this.f3816f = true;
    }
}
