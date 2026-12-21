package X;

import java.util.ArrayList;

/* JADX INFO: compiled from: ChainHead.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f12820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f12821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f12822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f12823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f12824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f12825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f12826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f12827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f12828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f12829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f12830k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f12832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f12833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f12834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12836q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f12837r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f12838s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f12839t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f12840u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12841v;

    public c(e eVar, int i10, boolean z10) {
        this.f12820a = eVar;
        this.f12835p = i10;
        this.f12836q = z10;
    }

    private void b() {
        int i10 = this.f12835p * 2;
        e eVar = this.f12820a;
        this.f12834o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f12828i++;
            e[] eVarArr = eVar.f12874F0;
            int i11 = this.f12835p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.f12872E0[i11] = null;
            if (eVar.T() != 8) {
                this.f12831l++;
                e.b bVarS = eVar.s(this.f12835p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar) {
                    this.f12832m += eVar.C(this.f12835p);
                }
                int iE = this.f12832m + eVar.f12895W[i10].e();
                this.f12832m = iE;
                int i12 = i10 + 1;
                this.f12832m = iE + eVar.f12895W[i12].e();
                int iE2 = this.f12833n + eVar.f12895W[i10].e();
                this.f12833n = iE2;
                this.f12833n = iE2 + eVar.f12895W[i12].e();
                if (this.f12821b == null) {
                    this.f12821b = eVar;
                }
                this.f12823d = eVar;
                e.b[] bVarArr = eVar.f12898Z;
                int i13 = this.f12835p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f12947y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f12829j++;
                        float f10 = eVar.f12870D0[i13];
                        if (f10 > 0.0f) {
                            this.f12830k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f12837r = true;
                            } else {
                                this.f12838s = true;
                            }
                            if (this.f12827h == null) {
                                this.f12827h = new ArrayList<>();
                            }
                            this.f12827h.add(eVar);
                        }
                        if (this.f12825f == null) {
                            this.f12825f = eVar;
                        }
                        e eVar4 = this.f12826g;
                        if (eVar4 != null) {
                            eVar4.f12872E0[this.f12835p] = eVar;
                        }
                        this.f12826g = eVar;
                    }
                    if (this.f12835p == 0) {
                        if (eVar.f12943w != 0 || eVar.f12949z != 0 || eVar.f12863A != 0) {
                            this.f12834o = false;
                        }
                    } else if (eVar.f12945x != 0 || eVar.f12867C != 0 || eVar.f12869D != 0) {
                        this.f12834o = false;
                    }
                    if (eVar.f12906d0 != 0.0f) {
                        this.f12834o = false;
                        this.f12840u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f12874F0[this.f12835p] = eVar;
            }
            d dVar = eVar.f12895W[i10 + 1].f12847f;
            if (dVar != null) {
                e eVar5 = dVar.f12845d;
                d dVar2 = eVar5.f12895W[i10].f12847f;
                if (dVar2 != null && dVar2.f12845d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f12821b;
        if (eVar6 != null) {
            this.f12832m -= eVar6.f12895W[i10].e();
        }
        e eVar7 = this.f12823d;
        if (eVar7 != null) {
            this.f12832m -= eVar7.f12895W[i10 + 1].e();
        }
        this.f12822c = eVar;
        if (this.f12835p == 0 && this.f12836q) {
            this.f12824e = eVar;
        } else {
            this.f12824e = this.f12820a;
        }
        this.f12839t = this.f12838s && this.f12837r;
    }

    private static boolean c(e eVar, int i10) {
        if (eVar.T() == 8 || eVar.f12898Z[i10] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = eVar.f12947y[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f12841v) {
            b();
        }
        this.f12841v = true;
    }
}
