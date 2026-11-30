package e4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f10937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f10938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f10939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f10940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f10941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f10942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f10943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f10944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f10945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f10946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f10947k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f10948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f10949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f10950n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f10951o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10952p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10953q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f10954r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f10955s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f10956t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f10957u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10958v;

    public c(e eVar, int i6, boolean z5) {
        this.f10937a = eVar;
        this.f10952p = i6;
        this.f10953q = z5;
    }

    private void b() {
        int i6 = this.f10952p * 2;
        e eVar = this.f10937a;
        this.f10951o = true;
        e eVar2 = eVar;
        boolean z5 = false;
        while (!z5) {
            this.f10945i++;
            e[] eVarArr = eVar.P0;
            int i7 = this.f10952p;
            e eVar3 = null;
            eVarArr[i7] = null;
            eVar.O0[i7] = null;
            if (eVar.X() != 8) {
                this.f10948l++;
                e.b bVarW = eVar.w(this.f10952p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar) {
                    this.f10949m += eVar.G(this.f10952p);
                }
                int iF = this.f10949m + eVar.Y[i6].f();
                this.f10949m = iF;
                int i8 = i6 + 1;
                this.f10949m = iF + eVar.Y[i8].f();
                int iF2 = this.f10950n + eVar.Y[i6].f();
                this.f10950n = iF2;
                this.f10950n = iF2 + eVar.Y[i8].f();
                if (this.f10938b == null) {
                    this.f10938b = eVar;
                }
                this.f10940d = eVar;
                e.b[] bVarArr = eVar.f10972b0;
                int i9 = this.f10952p;
                if (bVarArr[i9] == bVar) {
                    int i10 = eVar.f11017y[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f10946j++;
                        float f6 = eVar.N0[i9];
                        if (f6 > 0.0f) {
                            this.f10947k += f6;
                        }
                        if (c(eVar, i9)) {
                            if (f6 < 0.0f) {
                                this.f10954r = true;
                            } else {
                                this.f10955s = true;
                            }
                            if (this.f10944h == null) {
                                this.f10944h = new ArrayList<>();
                            }
                            this.f10944h.add(eVar);
                        }
                        if (this.f10942f == null) {
                            this.f10942f = eVar;
                        }
                        e eVar4 = this.f10943g;
                        if (eVar4 != null) {
                            eVar4.O0[this.f10952p] = eVar;
                        }
                        this.f10943g = eVar;
                    }
                    if (this.f10952p == 0) {
                        if (eVar.f11013w != 0 || eVar.f11019z != 0 || eVar.A != 0) {
                            this.f10951o = false;
                        }
                    } else if (eVar.f11015x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f10951o = false;
                    }
                    if (eVar.f10980f0 != 0.0f) {
                        this.f10951o = false;
                        this.f10957u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.P0[this.f10952p] = eVar;
            }
            d dVar = eVar.Y[i6 + 1].f10964f;
            if (dVar != null) {
                e eVar5 = dVar.f10962d;
                d dVar2 = eVar5.Y[i6].f10964f;
                if (dVar2 != null && dVar2.f10962d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z5 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f10938b;
        if (eVar6 != null) {
            this.f10949m -= eVar6.Y[i6].f();
        }
        e eVar7 = this.f10940d;
        if (eVar7 != null) {
            this.f10949m -= eVar7.Y[i6 + 1].f();
        }
        this.f10939c = eVar;
        if (this.f10952p == 0 && this.f10953q) {
            this.f10941e = eVar;
        } else {
            this.f10941e = this.f10937a;
        }
        this.f10956t = this.f10955s && this.f10954r;
    }

    private static boolean c(e eVar, int i6) {
        if (eVar.X() == 8 || eVar.f10972b0[i6] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i7 = eVar.f11017y[i6];
        return i7 == 0 || i7 == 3;
    }

    public void a() {
        if (!this.f10958v) {
            b();
        }
        this.f10958v = true;
    }
}
