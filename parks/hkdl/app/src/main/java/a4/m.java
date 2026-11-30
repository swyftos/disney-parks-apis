package a4;

import java.util.HashSet;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class m extends j {
    private int X0 = 0;
    private int Y0 = 0;
    private int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f539a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f540b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private int f541c1 = 0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f542d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f543e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private boolean f544f1 = false;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private int f545g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f546h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    protected b4.b.a f547i1 = new b4.b.a();

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    b4.b.InterfaceC0143b f548j1 = null;

    public int A1() {
        return this.f546h1;
    }

    public int B1() {
        return this.f545g1;
    }

    public int C1() {
        return this.Y0;
    }

    public int D1() {
        return this.f542d1;
    }

    public int E1() {
        return this.f543e1;
    }

    public int F1() {
        return this.X0;
    }

    public void G1(int i6, int i7, int i8, int i9) {
    }

    protected void H1(e eVar, e.b bVar, int i6, e.b bVar2, int i7) {
        while (this.f548j1 == null && M() != null) {
            this.f548j1 = ((f) M()).N1();
        }
        b4.b.a aVar = this.f547i1;
        aVar.f9955a = bVar;
        aVar.f9956b = bVar2;
        aVar.f9957c = i6;
        aVar.f9958d = i7;
        this.f548j1.a(eVar, aVar);
        eVar.o1(this.f547i1.f9959e);
        eVar.P0(this.f547i1.f9960f);
        eVar.O0(this.f547i1.f9962h);
        eVar.E0(this.f547i1.f9961g);
    }

    protected boolean I1() {
        e eVar = this.f425c0;
        b4.b.InterfaceC0143b interfaceC0143bN1 = eVar != null ? ((f) eVar).N1() : null;
        if (interfaceC0143bN1 == null) {
            return false;
        }
        for (int i6 = 0; i6 < this.W0; i6++) {
            e eVar2 = this.V0[i6];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b bVarW = eVar2.w(0);
                e.b bVarW2 = eVar2.w(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar || eVar2.f464w == 1 || bVarW2 != bVar || eVar2.f466x == 1) {
                    if (bVarW == bVar) {
                        bVarW = e.b.WRAP_CONTENT;
                    }
                    if (bVarW2 == bVar) {
                        bVarW2 = e.b.WRAP_CONTENT;
                    }
                    b4.b.a aVar = this.f547i1;
                    aVar.f9955a = bVarW;
                    aVar.f9956b = bVarW2;
                    aVar.f9957c = eVar2.Y();
                    this.f547i1.f9958d = eVar2.z();
                    interfaceC0143bN1.a(eVar2, this.f547i1);
                    eVar2.o1(this.f547i1.f9959e);
                    eVar2.P0(this.f547i1.f9960f);
                    eVar2.E0(this.f547i1.f9961g);
                }
            }
        }
        return true;
    }

    public boolean J1() {
        return this.f544f1;
    }

    protected void K1(boolean z6) {
        this.f544f1 = z6;
    }

    public void L1(int i6, int i7) {
        this.f545g1 = i6;
        this.f546h1 = i7;
    }

    public void M1(int i6) {
        this.Z0 = i6;
        this.X0 = i6;
        this.f539a1 = i6;
        this.Y0 = i6;
        this.f540b1 = i6;
        this.f541c1 = i6;
    }

    public void N1(int i6) {
        this.Y0 = i6;
    }

    public void O1(int i6) {
        this.f541c1 = i6;
    }

    public void P1(int i6) {
        this.Z0 = i6;
        this.f542d1 = i6;
    }

    public void Q1(int i6) {
        this.f539a1 = i6;
        this.f543e1 = i6;
    }

    public void R1(int i6) {
        this.f540b1 = i6;
        this.f542d1 = i6;
        this.f543e1 = i6;
    }

    public void S1(int i6) {
        this.X0 = i6;
    }

    @Override // a4.j, a4.i
    public void b(f fVar) {
        y1();
    }

    public void x1(boolean z6) {
        int i6 = this.f540b1;
        if (i6 > 0 || this.f541c1 > 0) {
            if (z6) {
                this.f542d1 = this.f541c1;
                this.f543e1 = i6;
            } else {
                this.f542d1 = i6;
                this.f543e1 = this.f541c1;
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
