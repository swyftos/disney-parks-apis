package f4;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<p> f11438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11439l;

    public c(e4.e eVar, int i6) {
        super(eVar);
        this.f11438k = new ArrayList<>();
        this.f11498f = i6;
        q();
    }

    private void q() {
        e4.e eVar;
        e4.e eVar2 = this.f11494b;
        e4.e eVarN = eVar2.N(this.f11498f);
        while (true) {
            e4.e eVar3 = eVarN;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarN = eVar2.N(this.f11498f);
            }
        }
        this.f11494b = eVar;
        this.f11438k.add(eVar.P(this.f11498f));
        e4.e eVarL = eVar.L(this.f11498f);
        while (eVarL != null) {
            this.f11438k.add(eVarL.P(this.f11498f));
            eVarL = eVarL.L(this.f11498f);
        }
        for (p pVar : this.f11438k) {
            int i6 = this.f11498f;
            if (i6 == 0) {
                pVar.f11494b.f11206c = this;
            } else if (i6 == 1) {
                pVar.f11494b.f11208d = this;
            }
        }
        if (this.f11498f == 0 && ((e4.f) this.f11494b.M()).U1() && this.f11438k.size() > 1) {
            ArrayList<p> arrayList = this.f11438k;
            this.f11494b = arrayList.get(arrayList.size() - 1).f11494b;
        }
        this.f11439l = this.f11498f == 0 ? this.f11494b.B() : this.f11494b.U();
    }

    private e4.e r() {
        for (int i6 = 0; i6 < this.f11438k.size(); i6++) {
            p pVar = this.f11438k.get(i6);
            if (pVar.f11494b.X() != 8) {
                return pVar.f11494b;
            }
        }
        return null;
    }

    private e4.e s() {
        for (int size = this.f11438k.size() - 1; size >= 0; size--) {
            p pVar = this.f11438k.get(size);
            if (pVar.f11494b.X() != 8) {
                return pVar.f11494b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // f4.p, f4.d
    public void a(d dVar) {
        int i6;
        int i7;
        boolean z5;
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
        boolean z6;
        if (this.f11500h.f11458j && this.f11501i.f11458j) {
            e4.e eVarM = this.f11494b.M();
            boolean zU1 = eVarM instanceof e4.f ? ((e4.f) eVarM).U1() : false;
            int i16 = this.f11501i.f11455g - this.f11500h.f11455g;
            int size = this.f11438k.size();
            int i17 = 0;
            while (true) {
                i6 = -1;
                i7 = 8;
                if (i17 >= size) {
                    i17 = -1;
                    break;
                } else if (this.f11438k.get(i17).f11494b.X() != 8) {
                    break;
                } else {
                    i17++;
                }
            }
            int i18 = size - 1;
            for (int i19 = i18; i19 >= 0; i19--) {
                if (this.f11438k.get(i19).f11494b.X() != 8) {
                    i6 = i19;
                    break;
                }
            }
            int i20 = 0;
            while (true) {
                if (i20 >= 2) {
                    z5 = zU1;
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
                    p pVar = this.f11438k.get(i21);
                    if (pVar.f11494b.X() == i7) {
                        z6 = zU1;
                    } else {
                        i22++;
                        if (i21 > 0 && i21 >= i17) {
                            i9 += pVar.f11500h.f11454f;
                        }
                        g gVar = pVar.f11497e;
                        int i23 = gVar.f11455g;
                        boolean z7 = pVar.f11496d != e4.e.b.MATCH_CONSTRAINT;
                        if (z7) {
                            int i24 = this.f11498f;
                            if (i24 == 0 && !pVar.f11494b.f11210e.f11497e.f11458j) {
                                return;
                            }
                            if (i24 == 1 && !pVar.f11494b.f11212f.f11497e.f11458j) {
                                return;
                            } else {
                                z6 = zU1;
                            }
                        } else {
                            z6 = zU1;
                            if (pVar.f11493a == 1 && i20 == 0) {
                                i23 = gVar.f11461m;
                                i10++;
                            } else if (gVar.f11458j) {
                            }
                            z7 = true;
                        }
                        if (z7) {
                            i9 += i23;
                        } else {
                            i10++;
                            float f9 = pVar.f11494b.N0[this.f11498f];
                            if (f9 >= 0.0f) {
                                f7 += f9;
                            }
                        }
                        if (i21 < i18 && i21 < i6) {
                            i9 += -pVar.f11501i.f11454f;
                        }
                    }
                    i21++;
                    zU1 = z6;
                    i7 = 8;
                }
                z5 = zU1;
                f6 = 0.0f;
                if (i9 < i16 || i10 == 0) {
                    i8 = i22;
                    break;
                } else {
                    i20++;
                    zU1 = z5;
                    i7 = 8;
                }
            }
            int i25 = this.f11500h.f11455g;
            if (z5) {
                i25 = this.f11501i.f11455g;
            }
            float f10 = 0.5f;
            if (i9 > i16) {
                i25 = z5 ? i25 + ((int) (((i9 - i16) / 2.0f) + 0.5f)) : i25 - ((int) (((i9 - i16) / 2.0f) + 0.5f));
            }
            if (i10 > 0) {
                float f11 = i16 - i9;
                int i26 = (int) ((f11 / i10) + 0.5f);
                int i27 = 0;
                int i28 = 0;
                while (i27 < size) {
                    p pVar2 = this.f11438k.get(i27);
                    float f12 = f10;
                    int i29 = i25;
                    if (pVar2.f11494b.X() != 8 && pVar2.f11496d == e4.e.b.MATCH_CONSTRAINT) {
                        g gVar2 = pVar2.f11497e;
                        if (gVar2.f11458j) {
                            i26 = i26;
                            i28 = i28;
                        } else {
                            int i30 = f7 > f6 ? (int) (((pVar2.f11494b.N0[this.f11498f] * f11) / f7) + f12) : i26;
                            if (this.f11498f == 0) {
                                e4.e eVar = pVar2.f11494b;
                                i14 = eVar.A;
                                i15 = eVar.f11252z;
                            } else {
                                e4.e eVar2 = pVar2.f11494b;
                                i14 = eVar2.D;
                                i15 = eVar2.C;
                            }
                            int i31 = i28;
                            int iMax = Math.max(i15, pVar2.f11493a == 1 ? Math.min(i30, gVar2.f11461m) : i30);
                            if (i14 > 0) {
                                iMax = Math.min(i14, iMax);
                            }
                            if (iMax != i30) {
                                i28 = i31 + 1;
                                i30 = iMax;
                            } else {
                                i28 = i31;
                            }
                            pVar2.f11497e.d(i30);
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
                        p pVar3 = this.f11438k.get(i33);
                        if (pVar3.f11494b.X() != 8) {
                            if (i33 > 0 && i33 >= i17) {
                                i9 += pVar3.f11500h.f11454f;
                            }
                            i9 += pVar3.f11497e.f11455g;
                            if (i33 < i18 && i33 < i6) {
                                i9 += -pVar3.f11501i.f11454f;
                            }
                        }
                    }
                }
                i13 = 2;
                if (this.f11439l == 2 && i32 == 0) {
                    i12 = 0;
                    this.f11439l = 0;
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
                this.f11439l = i13;
            }
            if (i8 > 0 && i10 == 0 && i17 == i6) {
                this.f11439l = i13;
            }
            int i34 = this.f11439l;
            if (i34 == 1) {
                int i35 = i8 > 1 ? (i16 - i9) / (i8 - 1) : i8 == 1 ? (i16 - i9) / 2 : i12;
                if (i10 > 0) {
                    i35 = i12;
                }
                int i36 = i11;
                while (i12 < size) {
                    p pVar4 = this.f11438k.get(z5 ? size - (i12 + 1) : i12);
                    if (pVar4.f11494b.X() == 8) {
                        pVar4.f11500h.d(i36);
                        pVar4.f11501i.d(i36);
                    } else {
                        if (i12 > 0) {
                            i36 = z5 ? i36 - i35 : i36 + i35;
                        }
                        if (i12 > 0 && i12 >= i17) {
                            i36 = z5 ? i36 - pVar4.f11500h.f11454f : i36 + pVar4.f11500h.f11454f;
                        }
                        if (z5) {
                            pVar4.f11501i.d(i36);
                        } else {
                            pVar4.f11500h.d(i36);
                        }
                        g gVar3 = pVar4.f11497e;
                        int i37 = gVar3.f11455g;
                        if (pVar4.f11496d == e4.e.b.MATCH_CONSTRAINT && pVar4.f11493a == 1) {
                            i37 = gVar3.f11461m;
                        }
                        i36 = z5 ? i36 - i37 : i36 + i37;
                        if (z5) {
                            pVar4.f11500h.d(i36);
                        } else {
                            pVar4.f11501i.d(i36);
                        }
                        pVar4.f11499g = true;
                        if (i12 < i18 && i12 < i6) {
                            i36 = z5 ? i36 - (-pVar4.f11501i.f11454f) : i36 + (-pVar4.f11501i.f11454f);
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
                    p pVar5 = this.f11438k.get(z5 ? size - (i12 + 1) : i12);
                    if (pVar5.f11494b.X() == 8) {
                        pVar5.f11500h.d(i39);
                        pVar5.f11501i.d(i39);
                    } else {
                        int i40 = z5 ? i39 - i38 : i39 + i38;
                        if (i12 > 0 && i12 >= i17) {
                            i40 = z5 ? i40 - pVar5.f11500h.f11454f : i40 + pVar5.f11500h.f11454f;
                        }
                        if (z5) {
                            pVar5.f11501i.d(i40);
                        } else {
                            pVar5.f11500h.d(i40);
                        }
                        g gVar4 = pVar5.f11497e;
                        int iMin = gVar4.f11455g;
                        if (pVar5.f11496d == e4.e.b.MATCH_CONSTRAINT && pVar5.f11493a == 1) {
                            iMin = Math.min(iMin, gVar4.f11461m);
                        }
                        i39 = z5 ? i40 - iMin : i40 + iMin;
                        if (z5) {
                            pVar5.f11500h.d(i39);
                        } else {
                            pVar5.f11501i.d(i39);
                        }
                        if (i12 < i18 && i12 < i6) {
                            i39 = z5 ? i39 - (-pVar5.f11501i.f11454f) : i39 + (-pVar5.f11501i.f11454f);
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i34 == 2) {
                float fA = this.f11498f == 0 ? this.f11494b.A() : this.f11494b.T();
                if (z5) {
                    fA = 1.0f - fA;
                }
                int i41 = (int) (((i16 - i9) * fA) + f8);
                if (i41 < 0 || i10 > 0) {
                    i41 = i12;
                }
                int i42 = z5 ? i11 - i41 : i11 + i41;
                while (i12 < size) {
                    p pVar6 = this.f11438k.get(z5 ? size - (i12 + 1) : i12);
                    if (pVar6.f11494b.X() == 8) {
                        pVar6.f11500h.d(i42);
                        pVar6.f11501i.d(i42);
                    } else {
                        if (i12 > 0 && i12 >= i17) {
                            i42 = z5 ? i42 - pVar6.f11500h.f11454f : i42 + pVar6.f11500h.f11454f;
                        }
                        if (z5) {
                            pVar6.f11501i.d(i42);
                        } else {
                            pVar6.f11500h.d(i42);
                        }
                        g gVar5 = pVar6.f11497e;
                        int i43 = gVar5.f11455g;
                        if (pVar6.f11496d == e4.e.b.MATCH_CONSTRAINT && pVar6.f11493a == 1) {
                            i43 = gVar5.f11461m;
                        }
                        i42 = z5 ? i42 - i43 : i42 + i43;
                        if (z5) {
                            pVar6.f11500h.d(i42);
                        } else {
                            pVar6.f11501i.d(i42);
                        }
                        if (i12 < i18 && i12 < i6) {
                            i42 = z5 ? i42 - (-pVar6.f11501i.f11454f) : i42 + (-pVar6.f11501i.f11454f);
                        }
                    }
                    i12++;
                }
            }
        }
    }

    @Override // f4.p
    void d() {
        Iterator<p> it = this.f11438k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f11438k.size();
        if (size < 1) {
            return;
        }
        e4.e eVar = this.f11438k.get(0).f11494b;
        e4.e eVar2 = this.f11438k.get(size - 1).f11494b;
        if (this.f11498f == 0) {
            e4.d dVar = eVar.Q;
            e4.d dVar2 = eVar2.S;
            f fVarI = i(dVar, 0);
            int iF = dVar.f();
            e4.e eVarR = r();
            if (eVarR != null) {
                iF = eVarR.Q.f();
            }
            if (fVarI != null) {
                b(this.f11500h, fVarI, iF);
            }
            f fVarI2 = i(dVar2, 0);
            int iF2 = dVar2.f();
            e4.e eVarS = s();
            if (eVarS != null) {
                iF2 = eVarS.S.f();
            }
            if (fVarI2 != null) {
                b(this.f11501i, fVarI2, -iF2);
            }
        } else {
            e4.d dVar3 = eVar.R;
            e4.d dVar4 = eVar2.T;
            f fVarI3 = i(dVar3, 1);
            int iF3 = dVar3.f();
            e4.e eVarR2 = r();
            if (eVarR2 != null) {
                iF3 = eVarR2.R.f();
            }
            if (fVarI3 != null) {
                b(this.f11500h, fVarI3, iF3);
            }
            f fVarI4 = i(dVar4, 1);
            int iF4 = dVar4.f();
            e4.e eVarS2 = s();
            if (eVarS2 != null) {
                iF4 = eVarS2.T.f();
            }
            if (fVarI4 != null) {
                b(this.f11501i, fVarI4, -iF4);
            }
        }
        this.f11500h.f11449a = this;
        this.f11501i.f11449a = this;
    }

    @Override // f4.p
    public void e() {
        for (int i6 = 0; i6 < this.f11438k.size(); i6++) {
            this.f11438k.get(i6).e();
        }
    }

    @Override // f4.p
    void f() {
        this.f11495c = null;
        Iterator<p> it = this.f11438k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // f4.p
    public long j() {
        int size = this.f11438k.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            p pVar = this.f11438k.get(i6);
            j6 = j6 + ((long) pVar.f11500h.f11454f) + pVar.j() + ((long) pVar.f11501i.f11454f);
        }
        return j6;
    }

    @Override // f4.p
    boolean m() {
        int size = this.f11438k.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!this.f11438k.get(i6).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f11498f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f11438k) {
            sb.append("<");
            sb.append(pVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
