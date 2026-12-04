package X;

import java.util.ArrayList;

/* JADX INFO: compiled from: ChainHead.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f4738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f4739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f4740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f4741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f4742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f4743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f4744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f4745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f4746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f4747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f4748k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f4750m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f4751n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f4752o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4753p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4754q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f4755r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f4756s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f4757t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f4758u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f4759v;

    public c(e eVar, int i5, boolean z4) {
        this.f4738a = eVar;
        this.f4753p = i5;
        this.f4754q = z4;
    }

    private void b() {
        int i5 = this.f4753p * 2;
        e eVar = this.f4738a;
        this.f4752o = true;
        e eVar2 = eVar;
        boolean z4 = false;
        while (!z4) {
            this.f4746i++;
            e[] eVarArr = eVar.f4792F0;
            int i6 = this.f4753p;
            e eVar3 = null;
            eVarArr[i6] = null;
            eVar.f4790E0[i6] = null;
            if (eVar.T() != 8) {
                this.f4749l++;
                e.b bVarS = eVar.s(this.f4753p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarS != bVar) {
                    this.f4750m += eVar.C(this.f4753p);
                }
                int iE = this.f4750m + eVar.f4813W[i5].e();
                this.f4750m = iE;
                int i7 = i5 + 1;
                this.f4750m = iE + eVar.f4813W[i7].e();
                int iE2 = this.f4751n + eVar.f4813W[i5].e();
                this.f4751n = iE2;
                this.f4751n = iE2 + eVar.f4813W[i7].e();
                if (this.f4739b == null) {
                    this.f4739b = eVar;
                }
                this.f4741d = eVar;
                e.b[] bVarArr = eVar.f4816Z;
                int i8 = this.f4753p;
                if (bVarArr[i8] == bVar) {
                    int i9 = eVar.f4865y[i8];
                    if (i9 == 0 || i9 == 3 || i9 == 2) {
                        this.f4747j++;
                        float f5 = eVar.f4788D0[i8];
                        if (f5 > 0.0f) {
                            this.f4748k += f5;
                        }
                        if (c(eVar, i8)) {
                            if (f5 < 0.0f) {
                                this.f4755r = true;
                            } else {
                                this.f4756s = true;
                            }
                            if (this.f4745h == null) {
                                this.f4745h = new ArrayList<>();
                            }
                            this.f4745h.add(eVar);
                        }
                        if (this.f4743f == null) {
                            this.f4743f = eVar;
                        }
                        e eVar4 = this.f4744g;
                        if (eVar4 != null) {
                            eVar4.f4790E0[this.f4753p] = eVar;
                        }
                        this.f4744g = eVar;
                    }
                    if (this.f4753p == 0) {
                        if (eVar.f4861w != 0 || eVar.f4867z != 0 || eVar.f4781A != 0) {
                            this.f4752o = false;
                        }
                    } else if (eVar.f4863x != 0 || eVar.f4785C != 0 || eVar.f4787D != 0) {
                        this.f4752o = false;
                    }
                    if (eVar.f4824d0 != 0.0f) {
                        this.f4752o = false;
                        this.f4758u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f4792F0[this.f4753p] = eVar;
            }
            d dVar = eVar.f4813W[i5 + 1].f4765f;
            if (dVar != null) {
                e eVar5 = dVar.f4763d;
                d dVar2 = eVar5.f4813W[i5].f4765f;
                if (dVar2 != null && dVar2.f4763d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z4 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f4739b;
        if (eVar6 != null) {
            this.f4750m -= eVar6.f4813W[i5].e();
        }
        e eVar7 = this.f4741d;
        if (eVar7 != null) {
            this.f4750m -= eVar7.f4813W[i5 + 1].e();
        }
        this.f4740c = eVar;
        if (this.f4753p == 0 && this.f4754q) {
            this.f4742e = eVar;
        } else {
            this.f4742e = this.f4738a;
        }
        this.f4757t = this.f4756s && this.f4755r;
    }

    private static boolean c(e eVar, int i5) {
        if (eVar.T() == 8 || eVar.f4816Z[i5] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i6 = eVar.f4865y[i5];
        return i6 == 0 || i6 == 3;
    }

    public void a() {
        if (!this.f4759v) {
            b();
        }
        this.f4759v = true;
    }
}
