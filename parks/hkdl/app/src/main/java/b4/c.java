package b4;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<p> f9965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9966l;

    public c(a4.e eVar, int i6) {
        super(eVar);
        this.f9965k = new ArrayList<>();
        this.f10025f = i6;
        q();
    }

    private void q() {
        a4.e eVar;
        a4.e eVar2 = this.f10021b;
        a4.e eVarN = eVar2.N(this.f10025f);
        while (true) {
            a4.e eVar3 = eVarN;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarN = eVar2.N(this.f10025f);
            }
        }
        this.f10021b = eVar;
        this.f9965k.add(eVar.P(this.f10025f));
        a4.e eVarL = eVar.L(this.f10025f);
        while (eVarL != null) {
            this.f9965k.add(eVarL.P(this.f10025f));
            eVarL = eVarL.L(this.f10025f);
        }
        for (p pVar : this.f9965k) {
            int i6 = this.f10025f;
            if (i6 == 0) {
                pVar.f10021b.f424c = this;
            } else if (i6 == 1) {
                pVar.f10021b.f426d = this;
            }
        }
        if (this.f10025f == 0 && ((a4.f) this.f10021b.M()).U1() && this.f9965k.size() > 1) {
            ArrayList<p> arrayList = this.f9965k;
            this.f10021b = arrayList.get(arrayList.size() - 1).f10021b;
        }
        this.f9966l = this.f10025f == 0 ? this.f10021b.B() : this.f10021b.U();
    }

    private a4.e r() {
        for (int i6 = 0; i6 < this.f9965k.size(); i6++) {
            p pVar = this.f9965k.get(i6);
            if (pVar.f10021b.X() != 8) {
                return pVar.f10021b;
            }
        }
        return null;
    }

    private a4.e s() {
        for (int size = this.f9965k.size() - 1; size >= 0; size--) {
            p pVar = this.f9965k.get(size);
            if (pVar.f10021b.X() != 8) {
                return pVar.f10021b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // b4.p, b4.d
    public void a(d dVar) {
        int i6;
        int i7;
        boolean z6;
        float f6;
        float f7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f8;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z7;
        if (this.f10027h.f9985j && this.f10028i.f9985j) {
            a4.e eVarM = this.f10021b.M();
            boolean zU1 = eVarM instanceof a4.f ? ((a4.f) eVarM).U1() : false;
            int i16 = this.f10028i.f9982g - this.f10027h.f9982g;
            int size = this.f9965k.size();
            int i17 = 0;
            while (true) {
                i6 = -1;
                i7 = 8;
                if (i17 >= size) {
                    i17 = -1;
                    break;
                } else if (this.f9965k.get(i17).f10021b.X() != 8) {
                    break;
                } else {
                    i17++;
                }
            }
            int i18 = size - 1;
            for (int i19 = i18; i19 >= 0; i19--) {
                if (this.f9965k.get(i19).f10021b.X() != 8) {
                    i6 = i19;
                    break;
                }
            }
            int i20 = 0;
            while (true) {
                if (i20 >= 2) {
                    z6 = zU1;
                    f6 = 0.0f;
                    f7 = 0.0f;
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    break;
                }
                int i21 = 0;
                i9 = 0;
                i10 = 0;
                int i22 = 0;
                f7 = 0.0f;
                while (i21 < size) {
                    p pVar = this.f9965k.get(i21);
                    if (pVar.f10021b.X() == i7) {
                        z7 = zU1;
                    } else {
                        i22++;
                        if (i21 > 0 && i21 >= i17) {
                            i9 += pVar.f10027h.f9981f;
                        }
                        g gVar = pVar.f10024e;
                        int i23 = gVar.f9982g;
                        boolean z8 = pVar.f10023d != a4.e.b.MATCH_CONSTRAINT;
                        if (z8) {
                            int i24 = this.f10025f;
                            if (i24 == 0 && !pVar.f10021b.f428e.f10024e.f9985j) {
                                return;
                            }
                            if (i24 == 1 && !pVar.f10021b.f430f.f10024e.f9985j) {
                                return;
                            } else {
                                z7 = zU1;
                            }
                        } else {
                            z7 = zU1;
                            if (pVar.f10020a == 1 && i20 == 0) {
                                i23 = gVar.f9988m;
                                i10++;
                            } else if (gVar.f9985j) {
                            }
                            z8 = true;
                        }
                        if (z8) {
                            i9 += i23;
                        } else {
                            i10++;
                            float f9 = pVar.f10021b.N0[this.f10025f];
                            if (f9 >= 0.0f) {
                                f7 += f9;
                            }
                        }
                        if (i21 < i18 && i21 < i6) {
                            i9 += -pVar.f10028i.f9981f;
                        }
                    }
                    i21++;
                    zU1 = z7;
                    i7 = 8;
                }
                z6 = zU1;
                f6 = 0.0f;
                if (i9 < i16 || i10 == 0) {
                    i8 = i22;
                    break;
                } else {
                    i20++;
                    zU1 = z6;
                    i7 = 8;
                }
            }
            int i25 = this.f10027h.f9982g;
            if (z6) {
                i25 = this.f10028i.f9982g;
            }
            float f10 = 0.5f;
            if (i9 > i16) {
                i25 = z6 ? i25 + ((int) (((i9 - i16) / 2.0f) + 0.5f)) : i25 - ((int) (((i9 - i16) / 2.0f) + 0.5f));
            }
            if (i10 > 0) {
                float f11 = i16 - i9;
                int i26 = (int) ((f11 / i10) + 0.5f);
                int i27 = 0;
                int i28 = 0;
                while (i27 < size) {
                    p pVar2 = this.f9965k.get(i27);
                    float f12 = f10;
                    int i29 = i25;
                    if (pVar2.f10021b.X() != 8 && pVar2.f10023d == a4.e.b.MATCH_CONSTRAINT) {
                        g gVar2 = pVar2.f10024e;
                        if (gVar2.f9985j) {
                            i26 = i26;
                            i28 = i28;
                        } else {
                            int i30 = f7 > f6 ? (int) (((pVar2.f10021b.N0[this.f10025f] * f11) / f7) + f12) : i26;
                            if (this.f10025f == 0) {
                                a4.e eVar = pVar2.f10021b;
                                i14 = eVar.A;
                                i15 = eVar.f470z;
                            } else {
                                a4.e eVar2 = pVar2.f10021b;
                                i14 = eVar2.D;
                                i15 = eVar2.C;
                            }
                            int i31 = i28;
                            int iMax = Math.max(i15, pVar2.f10020a == 1 ? Math.min(i30, gVar2.f9988m) : i30);
                            if (i14 > 0) {
                                iMax = Math.min(i14, iMax);
                            }
                            if (iMax != i30) {
                                i28 = i31 + 1;
                                i30 = iMax;
                            } else {
                                i28 = i31;
                            }
                            pVar2.f10024e.d(i30);
                        }
                    } else {
                        i26 = i26;
                        i28 = i28;
                    }
                    i27++;
                    f10 = f12;
                    i25 = i29;
                    f11 = f11;
                    i26 = i26;
                }
                i11 = i25;
                f8 = f10;
                int i32 = i28;
                if (i32 > 0) {
                    i10 -= i32;
                    i9 = 0;
                    for (int i33 = 0; i33 < size; i33++) {
                        p pVar3 = this.f9965k.get(i33);
                        if (pVar3.f10021b.X() != 8) {
                            if (i33 > 0 && i33 >= i17) {
                                i9 += pVar3.f10027h.f9981f;
                            }
                            i9 += pVar3.f10024e.f9982g;
                            if (i33 < i18 && i33 < i6) {
                                i9 += -pVar3.f10028i.f9981f;
                            }
                        }
                    }
                }
                i13 = 2;
                if (this.f9966l == 2 && i32 == 0) {
                    i12 = 0;
                    this.f9966l = 0;
                } else {
                    i12 = 0;
                }
            } else {
                i11 = i25;
                f8 = 0.5f;
                i12 = 0;
                i13 = 2;
            }
            if (i9 > i16) {
                this.f9966l = i13;
            }
            if (i8 > 0 && i10 == 0 && i17 == i6) {
                this.f9966l = i13;
            }
            int i34 = this.f9966l;
            if (i34 == 1) {
                int i35 = i8 > 1 ? (i16 - i9) / (i8 - 1) : i8 == 1 ? (i16 - i9) / 2 : i12;
                if (i10 > 0) {
                    i35 = i12;
                }
                int i36 = i11;
                while (i12 < size) {
                    p pVar4 = this.f9965k.get(z6 ? size - (i12 + 1) : i12);
                    if (pVar4.f10021b.X() == 8) {
                        pVar4.f10027h.d(i36);
                        pVar4.f10028i.d(i36);
                    } else {
                        if (i12 > 0) {
                            i36 = z6 ? i36 - i35 : i36 + i35;
                        }
                        if (i12 > 0 && i12 >= i17) {
                            i36 = z6 ? i36 - pVar4.f10027h.f9981f : i36 + pVar4.f10027h.f9981f;
                        }
                        if (z6) {
                            pVar4.f10028i.d(i36);
                        } else {
                            pVar4.f10027h.d(i36);
                        }
                        g gVar3 = pVar4.f10024e;
                        int i37 = gVar3.f9982g;
                        if (pVar4.f10023d == a4.e.b.MATCH_CONSTRAINT && pVar4.f10020a == 1) {
                            i37 = gVar3.f9988m;
                        }
                        i36 = z6 ? i36 - i37 : i36 + i37;
                        if (z6) {
                            pVar4.f10027h.d(i36);
                        } else {
                            pVar4.f10028i.d(i36);
                        }
                        pVar4.f10026g = true;
                        if (i12 < i18 && i12 < i6) {
                            i36 = z6 ? i36 - (-pVar4.f10028i.f9981f) : i36 + (-pVar4.f10028i.f9981f);
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i34 == 0) {
                int i38 = (i16 - i9) / (i8 + 1);
                if (i10 > 0) {
                    i38 = i12;
                }
                int i39 = i11;
                while (i12 < size) {
                    p pVar5 = this.f9965k.get(z6 ? size - (i12 + 1) : i12);
                    if (pVar5.f10021b.X() == 8) {
                        pVar5.f10027h.d(i39);
                        pVar5.f10028i.d(i39);
                    } else {
                        int i40 = z6 ? i39 - i38 : i39 + i38;
                        if (i12 > 0 && i12 >= i17) {
                            i40 = z6 ? i40 - pVar5.f10027h.f9981f : i40 + pVar5.f10027h.f9981f;
                        }
                        if (z6) {
                            pVar5.f10028i.d(i40);
                        } else {
                            pVar5.f10027h.d(i40);
                        }
                        g gVar4 = pVar5.f10024e;
                        int iMin = gVar4.f9982g;
                        if (pVar5.f10023d == a4.e.b.MATCH_CONSTRAINT && pVar5.f10020a == 1) {
                            iMin = Math.min(iMin, gVar4.f9988m);
                        }
                        i39 = z6 ? i40 - iMin : i40 + iMin;
                        if (z6) {
                            pVar5.f10027h.d(i39);
                        } else {
                            pVar5.f10028i.d(i39);
                        }
                        if (i12 < i18 && i12 < i6) {
                            i39 = z6 ? i39 - (-pVar5.f10028i.f9981f) : i39 + (-pVar5.f10028i.f9981f);
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i34 == 2) {
                float fA = this.f10025f == 0 ? this.f10021b.A() : this.f10021b.T();
                if (z6) {
                    fA = 1.0f - fA;
                }
                int i41 = (int) (((i16 - i9) * fA) + f8);
                if (i41 < 0 || i10 > 0) {
                    i41 = i12;
                }
                int i42 = z6 ? i11 - i41 : i11 + i41;
                while (i12 < size) {
                    p pVar6 = this.f9965k.get(z6 ? size - (i12 + 1) : i12);
                    if (pVar6.f10021b.X() == 8) {
                        pVar6.f10027h.d(i42);
                        pVar6.f10028i.d(i42);
                    } else {
                        if (i12 > 0 && i12 >= i17) {
                            i42 = z6 ? i42 - pVar6.f10027h.f9981f : i42 + pVar6.f10027h.f9981f;
                        }
                        if (z6) {
                            pVar6.f10028i.d(i42);
                        } else {
                            pVar6.f10027h.d(i42);
                        }
                        g gVar5 = pVar6.f10024e;
                        int i43 = gVar5.f9982g;
                        if (pVar6.f10023d == a4.e.b.MATCH_CONSTRAINT && pVar6.f10020a == 1) {
                            i43 = gVar5.f9988m;
                        }
                        i42 = z6 ? i42 - i43 : i42 + i43;
                        if (z6) {
                            pVar6.f10027h.d(i42);
                        } else {
                            pVar6.f10028i.d(i42);
                        }
                        if (i12 < i18 && i12 < i6) {
                            i42 = z6 ? i42 - (-pVar6.f10028i.f9981f) : i42 + (-pVar6.f10028i.f9981f);
                        }
                    }
                    i12++;
                }
            }
        }
    }

    @Override // b4.p
    void d() {
        Iterator<p> it = this.f9965k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f9965k.size();
        if (size < 1) {
            return;
        }
        a4.e eVar = this.f9965k.get(0).f10021b;
        a4.e eVar2 = this.f9965k.get(size - 1).f10021b;
        if (this.f10025f == 0) {
            a4.d dVar = eVar.Q;
            a4.d dVar2 = eVar2.S;
            f fVarI = i(dVar, 0);
            int iF = dVar.f();
            a4.e eVarR = r();
            if (eVarR != null) {
                iF = eVarR.Q.f();
            }
            if (fVarI != null) {
                b(this.f10027h, fVarI, iF);
            }
            f fVarI2 = i(dVar2, 0);
            int iF2 = dVar2.f();
            a4.e eVarS = s();
            if (eVarS != null) {
                iF2 = eVarS.S.f();
            }
            if (fVarI2 != null) {
                b(this.f10028i, fVarI2, -iF2);
            }
        } else {
            a4.d dVar3 = eVar.R;
            a4.d dVar4 = eVar2.T;
            f fVarI3 = i(dVar3, 1);
            int iF3 = dVar3.f();
            a4.e eVarR2 = r();
            if (eVarR2 != null) {
                iF3 = eVarR2.R.f();
            }
            if (fVarI3 != null) {
                b(this.f10027h, fVarI3, iF3);
            }
            f fVarI4 = i(dVar4, 1);
            int iF4 = dVar4.f();
            a4.e eVarS2 = s();
            if (eVarS2 != null) {
                iF4 = eVarS2.T.f();
            }
            if (fVarI4 != null) {
                b(this.f10028i, fVarI4, -iF4);
            }
        }
        this.f10027h.f9976a = this;
        this.f10028i.f9976a = this;
    }

    @Override // b4.p
    public void e() {
        for (int i6 = 0; i6 < this.f9965k.size(); i6++) {
            this.f9965k.get(i6).e();
        }
    }

    @Override // b4.p
    void f() {
        this.f10022c = null;
        Iterator<p> it = this.f9965k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // b4.p
    public long j() {
        int size = this.f9965k.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            p pVar = this.f9965k.get(i6);
            j6 = j6 + ((long) pVar.f10027h.f9981f) + pVar.j() + ((long) pVar.f10028i.f9981f);
        }
        return j6;
    }

    @Override // b4.p
    boolean m() {
        int size = this.f9965k.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!this.f9965k.get(i6).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f10025f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f9965k) {
            sb.append("<");
            sb.append(pVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
