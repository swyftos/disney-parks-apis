package e4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f11170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f11171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f11172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f11173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f11174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f11175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f11176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f11177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f11178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f11179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f11180k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f11181l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f11182m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f11183n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f11184o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11185p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11186q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f11187r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f11188s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f11189t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f11190u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11191v;

    public c(e eVar, int i6, boolean z5) {
        this.f11170a = eVar;
        this.f11185p = i6;
        this.f11186q = z5;
    }

    private void b() {
        int i6 = this.f11185p * 2;
        e eVar = this.f11170a;
        this.f11184o = true;
        e eVar2 = eVar;
        boolean z5 = false;
        while (!z5) {
            this.f11178i++;
            e[] eVarArr = eVar.P0;
            int i7 = this.f11185p;
            e eVar3 = null;
            eVarArr[i7] = null;
            eVar.O0[i7] = null;
            if (eVar.X() != 8) {
                this.f11181l++;
                e.b bVarW = eVar.w(this.f11185p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarW != bVar) {
                    this.f11182m += eVar.G(this.f11185p);
                }
                int iF = this.f11182m + eVar.Y[i6].f();
                this.f11182m = iF;
                int i8 = i6 + 1;
                this.f11182m = iF + eVar.Y[i8].f();
                int iF2 = this.f11183n + eVar.Y[i6].f();
                this.f11183n = iF2;
                this.f11183n = iF2 + eVar.Y[i8].f();
                if (this.f11171b == null) {
                    this.f11171b = eVar;
                }
                this.f11173d = eVar;
                e.b[] bVarArr = eVar.f11205b0;
                int i9 = this.f11185p;
                if (bVarArr[i9] == bVar) {
                    int i10 = eVar.f11250y[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f11179j++;
                        float f6 = eVar.N0[i9];
                        if (f6 > 0.0f) {
                            this.f11180k += f6;
                        }
                        if (c(eVar, i9)) {
                            if (f6 < 0.0f) {
                                this.f11187r = true;
                            } else {
                                this.f11188s = true;
                            }
                            if (this.f11177h == null) {
                                this.f11177h = new ArrayList<>();
                            }
                            this.f11177h.add(eVar);
                        }
                        if (this.f11175f == null) {
                            this.f11175f = eVar;
                        }
                        e eVar4 = this.f11176g;
                        if (eVar4 != null) {
                            eVar4.O0[this.f11185p] = eVar;
                        }
                        this.f11176g = eVar;
                    }
                    if (this.f11185p == 0) {
                        if (eVar.f11246w != 0 || eVar.f11252z != 0 || eVar.A != 0) {
                            this.f11184o = false;
                        }
                    } else if (eVar.f11248x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f11184o = false;
                    }
                    if (eVar.f11213f0 != 0.0f) {
                        this.f11184o = false;
                        this.f11190u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.P0[this.f11185p] = eVar;
            }
            d dVar = eVar.Y[i6 + 1].f11197f;
            if (dVar != null) {
                e eVar5 = dVar.f11195d;
                d dVar2 = eVar5.Y[i6].f11197f;
                if (dVar2 != null && dVar2.f11195d == eVar) {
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
        e eVar6 = this.f11171b;
        if (eVar6 != null) {
            this.f11182m -= eVar6.Y[i6].f();
        }
        e eVar7 = this.f11173d;
        if (eVar7 != null) {
            this.f11182m -= eVar7.Y[i6 + 1].f();
        }
        this.f11172c = eVar;
        if (this.f11185p == 0 && this.f11186q) {
            this.f11174e = eVar;
        } else {
            this.f11174e = this.f11170a;
        }
        this.f11189t = this.f11188s && this.f11187r;
    }

    private static boolean c(e eVar, int i6) {
        if (eVar.X() == 8 || eVar.f11205b0[i6] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i7 = eVar.f11250y[i6];
        return i7 == 0 || i7 == 3;
    }

    public void a() {
        if (!this.f11191v) {
            b();
        }
        this.f11191v = true;
    }
}
