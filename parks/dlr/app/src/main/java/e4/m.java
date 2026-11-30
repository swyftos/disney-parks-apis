package e4;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class m extends j {
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f11321a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f11322b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f11323c1 = 0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f11324d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f11325e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f11326f1 = false;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f11327g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f11328h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected f4.b.a f11329i1 = new f4.b.a();

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    f4.b.InterfaceC0152b f11330j1 = null;

    public int A1() {
        return this.f11328h1;
    }

    public int B1() {
        return this.f11327g1;
    }

    public int C1() {
        return this.Y0;
    }

    public int D1() {
        return this.f11324d1;
    }

    public int E1() {
        return this.f11325e1;
    }

    public int F1() {
        return this.X0;
    }

    public void G1(int i6, int i7, int i8, int i9) {
    }

    protected void H1(e eVar, e.b bVar, int i6, e.b bVar2, int i7) {
        while (this.f11330j1 == null && M() != null) {
            this.f11330j1 = ((f) M()).N1();
        }
        f4.b.a aVar = this.f11329i1;
        aVar.f11428a = bVar;
        aVar.f11429b = bVar2;
        aVar.f11430c = i6;
        aVar.f11431d = i7;
        this.f11330j1.b(eVar, aVar);
        eVar.o1(this.f11329i1.f11432e);
        eVar.P0(this.f11329i1.f11433f);
        eVar.O0(this.f11329i1.f11435h);
        eVar.E0(this.f11329i1.f11434g);
    }

    protected boolean I1() {
        e eVar = this.f11207c0;
        f4.b.InterfaceC0152b interfaceC0152bN1 = eVar != null ? ((f) eVar).N1() : null;
        if (interfaceC0152bN1 == null) {
            return false;
        }
        for (int i6 = 0; i6 < this.W0; i6++) {
            e eVar2 = this.V0[i6];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarW = eVar2.w(0);
                e.b bVarW2 = eVar2.w(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar || eVar2.f11246w == 1 || bVarW2 != bVar || eVar2.f11248x == 1) {
                    if (bVarW == bVar) {
                        bVarW = e.b.WRAP_CONTENT;
                    }
                    if (bVarW2 == bVar) {
                        bVarW2 = e.b.WRAP_CONTENT;
                    }
                    f4.b.a aVar = this.f11329i1;
                    aVar.f11428a = bVarW;
                    aVar.f11429b = bVarW2;
                    aVar.f11430c = eVar2.Y();
                    this.f11329i1.f11431d = eVar2.z();
                    interfaceC0152bN1.b(eVar2, this.f11329i1);
                    eVar2.o1(this.f11329i1.f11432e);
                    eVar2.P0(this.f11329i1.f11433f);
                    eVar2.E0(this.f11329i1.f11434g);
                }
            }
        }
        return true;
    }

    public boolean J1() {
        return this.f11326f1;
    }

    protected void K1(boolean z5) {
        this.f11326f1 = z5;
    }

    public void L1(int i6, int i7) {
        this.f11327g1 = i6;
        this.f11328h1 = i7;
    }

    public void M1(int i6) {
        this.Z0 = i6;
        this.X0 = i6;
        this.f11321a1 = i6;
        this.Y0 = i6;
        this.f11322b1 = i6;
        this.f11323c1 = i6;
    }

    public void N1(int i6) {
        this.Y0 = i6;
    }

    public void O1(int i6) {
        this.f11323c1 = i6;
    }

    public void P1(int i6) {
        this.Z0 = i6;
        this.f11324d1 = i6;
    }

    public void Q1(int i6) {
        this.f11321a1 = i6;
        this.f11325e1 = i6;
    }

    public void R1(int i6) {
        this.f11322b1 = i6;
        this.f11324d1 = i6;
        this.f11325e1 = i6;
    }

    public void S1(int i6) {
        this.X0 = i6;
    }

    @Override // e4.j, e4.i
    public void a(f fVar) {
        y1();
    }

    public void x1(boolean z5) {
        int i6 = this.f11322b1;
        if (i6 > 0 || this.f11323c1 > 0) {
            if (z5) {
                this.f11324d1 = this.f11323c1;
                this.f11325e1 = i6;
            } else {
                this.f11324d1 = i6;
                this.f11325e1 = this.f11323c1;
            }
        }
    }

    public void y1() {
        for (int i6 = 0; i6 < this.W0; i6++) {
            e eVar = this.V0[i6];
            if (eVar != null) {
                eVar.Y0(true);
            }
        }
    }

    public boolean z1(HashSet<e> hashSet) {
        for (int i6 = 0; i6 < this.W0; i6++) {
            if (hashSet.contains(this.V0[i6])) {
                return true;
            }
        }
        return false;
    }
}
