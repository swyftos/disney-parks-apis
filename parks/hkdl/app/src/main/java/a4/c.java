package a4;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f398k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f409v;

    public c(e eVar, int i6, boolean z6) {
        this.f388a = eVar;
        this.f403p = i6;
        this.f404q = z6;
    }

    private void b() {
        int i6 = this.f403p * 2;
        e eVar = this.f388a;
        this.f402o = true;
        e eVar2 = eVar;
        boolean z6 = false;
        while (!z6) {
            this.f396i++;
            e[] eVarArr = eVar.P0;
            int i7 = this.f403p;
            e eVar3 = null;
            eVarArr[i7] = null;
            eVar.O0[i7] = null;
            if (eVar.X() != 8) {
                this.f399l++;
                e.b bVarW = eVar.w(this.f403p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar) {
                    this.f400m += eVar.G(this.f403p);
                }
                int iF = this.f400m + eVar.Y[i6].f();
                this.f400m = iF;
                int i8 = i6 + 1;
                this.f400m = iF + eVar.Y[i8].f();
                int iF2 = this.f401n + eVar.Y[i6].f();
                this.f401n = iF2;
                this.f401n = iF2 + eVar.Y[i8].f();
                if (this.f389b == null) {
                    this.f389b = eVar;
                }
                this.f391d = eVar;
                e.b[] bVarArr = eVar.f423b0;
                int i9 = this.f403p;
                if (bVarArr[i9] == bVar) {
                    int i10 = eVar.f468y[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f397j++;
                        float f6 = eVar.N0[i9];
                        if (f6 > 0.0f) {
                            this.f398k += f6;
                        }
                        if (c(eVar, i9)) {
                            if (f6 < 0.0f) {
                                this.f405r = true;
                            } else {
                                this.f406s = true;
                            }
                            if (this.f395h == null) {
                                this.f395h = new ArrayList<>();
                            }
                            this.f395h.add(eVar);
                        }
                        if (this.f393f == null) {
                            this.f393f = eVar;
                        }
                        e eVar4 = this.f394g;
                        if (eVar4 != null) {
                            eVar4.O0[this.f403p] = eVar;
                        }
                        this.f394g = eVar;
                    }
                    if (this.f403p == 0) {
                        if (eVar.f464w != 0 || eVar.f470z != 0 || eVar.A != 0) {
                            this.f402o = false;
                        }
                    } else if (eVar.f466x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f402o = false;
                    }
                    if (eVar.f431f0 != 0.0f) {
                        this.f402o = false;
                        this.f408u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.P0[this.f403p] = eVar;
            }
            d dVar = eVar.Y[i6 + 1].f415f;
            if (dVar != null) {
                e eVar5 = dVar.f413d;
                d dVar2 = eVar5.Y[i6].f415f;
                if (dVar2 != null && dVar2.f413d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z6 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f389b;
        if (eVar6 != null) {
            this.f400m -= eVar6.Y[i6].f();
        }
        e eVar7 = this.f391d;
        if (eVar7 != null) {
            this.f400m -= eVar7.Y[i6 + 1].f();
        }
        this.f390c = eVar;
        if (this.f403p == 0 && this.f404q) {
            this.f392e = eVar;
        } else {
            this.f392e = this.f388a;
        }
        this.f407t = this.f406s && this.f405r;
    }

    private static boolean c(e eVar, int i6) {
        if (eVar.X() == 8 || eVar.f423b0[i6] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i7 = eVar.f468y[i6];
        return i7 == 0 || i7 == 3;
    }

    public void a() {
        if (!this.f409v) {
            b();
        }
        this.f409v = true;
    }
}
