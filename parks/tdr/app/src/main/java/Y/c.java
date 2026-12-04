package Y;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<p> f5177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5178l;

    public c(X.e eVar, int i5) {
        super(eVar);
        this.f5177k = new ArrayList<>();
        this.f5246f = i5;
        q();
    }

    private void q() {
        X.e eVar;
        X.e eVar2 = this.f5242b;
        X.e eVarJ = eVar2.J(this.f5246f);
        while (true) {
            X.e eVar3 = eVarJ;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarJ = eVar2.J(this.f5246f);
            }
        }
        this.f5242b = eVar;
        this.f5177k.add(eVar.L(this.f5246f));
        X.e eVarH = eVar.H(this.f5246f);
        while (eVarH != null) {
            this.f5177k.add(eVarH.L(this.f5246f));
            eVarH = eVarH.H(this.f5246f);
        }
        for (p pVar : this.f5177k) {
            int i5 = this.f5246f;
            if (i5 == 0) {
                pVar.f5242b.f4821c = this;
            } else if (i5 == 1) {
                pVar.f5242b.f4823d = this;
            }
        }
        if (this.f5246f == 0 && ((X.f) this.f5242b.I()).L1() && this.f5177k.size() > 1) {
            ArrayList<p> arrayList = this.f5177k;
            this.f5242b = arrayList.get(arrayList.size() - 1).f5242b;
        }
        this.f5178l = this.f5246f == 0 ? this.f5242b.x() : this.f5242b.Q();
    }

    private X.e r() {
        for (int i5 = 0; i5 < this.f5177k.size(); i5++) {
            p pVar = this.f5177k.get(i5);
            if (pVar.f5242b.T() != 8) {
                return pVar.f5242b;
            }
        }
        return null;
    }

    private X.e s() {
        for (int size = this.f5177k.size() - 1; size >= 0; size--) {
            p pVar = this.f5177k.get(size);
            if (pVar.f5242b.T() != 8) {
                return pVar.f5242b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // Y.p, Y.d
    public void a(d dVar) {
        int i5;
        int i6;
        boolean z4;
        float f5;
        float f6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f7;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z5;
        if (this.f5248h.f5197j && this.f5249i.f5197j) {
            X.e eVarI = this.f5242b.I();
            boolean zL1 = eVarI instanceof X.f ? ((X.f) eVarI).L1() : false;
            int i15 = this.f5249i.f5194g - this.f5248h.f5194g;
            int size = this.f5177k.size();
            int i16 = 0;
            while (true) {
                i5 = -1;
                i6 = 8;
                if (i16 >= size) {
                    i16 = -1;
                    break;
                } else if (this.f5177k.get(i16).f5242b.T() != 8) {
                    break;
                } else {
                    i16++;
                }
            }
            int i17 = size - 1;
            for (int i18 = i17; i18 >= 0; i18--) {
                if (this.f5177k.get(i18).f5242b.T() != 8) {
                    i5 = i18;
                    break;
                }
            }
            int i19 = 0;
            while (true) {
                if (i19 >= 2) {
                    z4 = zL1;
                    f5 = 0.0f;
                    f6 = 0.0f;
                    i7 = 0;
                    i8 = 0;
                    i9 = 0;
                    break;
                }
                int i20 = 0;
                i8 = 0;
                i9 = 0;
                int i21 = 0;
                f6 = 0.0f;
                while (i20 < size) {
                    p pVar = this.f5177k.get(i20);
                    if (pVar.f5242b.T() == i6) {
                        z5 = zL1;
                    } else {
                        i21++;
                        if (i20 > 0 && i20 >= i16) {
                            i8 += pVar.f5248h.f5193f;
                        }
                        g gVar = pVar.f5245e;
                        int i22 = gVar.f5194g;
                        boolean z6 = pVar.f5244d != X.e.b.MATCH_CONSTRAINT;
                        if (z6) {
                            int i23 = this.f5246f;
                            if (i23 == 0 && !pVar.f5242b.f4825e.f5245e.f5197j) {
                                return;
                            }
                            if (i23 == 1 && !pVar.f5242b.f4827f.f5245e.f5197j) {
                                return;
                            } else {
                                z5 = zL1;
                            }
                        } else {
                            z5 = zL1;
                            if (pVar.f5241a == 1 && i19 == 0) {
                                i22 = gVar.f5209m;
                                i9++;
                            } else if (gVar.f5197j) {
                            }
                            z6 = true;
                        }
                        if (z6) {
                            i8 += i22;
                        } else {
                            i9++;
                            float f8 = pVar.f5242b.f4788D0[this.f5246f];
                            if (f8 >= 0.0f) {
                                f6 += f8;
                            }
                        }
                        if (i20 < i17 && i20 < i5) {
                            i8 += -pVar.f5249i.f5193f;
                        }
                    }
                    i20++;
                    zL1 = z5;
                    i6 = 8;
                }
                z4 = zL1;
                f5 = 0.0f;
                if (i8 < i15 || i9 == 0) {
                    i7 = i21;
                    break;
                } else {
                    i19++;
                    zL1 = z4;
                    i6 = 8;
                }
            }
            int i24 = this.f5248h.f5194g;
            if (z4) {
                i24 = this.f5249i.f5194g;
            }
            float f9 = 0.5f;
            if (i8 > i15) {
                i24 = z4 ? i24 + ((int) (((i8 - i15) / 2.0f) + 0.5f)) : i24 - ((int) (((i8 - i15) / 2.0f) + 0.5f));
            }
            if (i9 > 0) {
                float f10 = i15 - i8;
                int i25 = (int) ((f10 / i9) + 0.5f);
                int i26 = 0;
                int i27 = 0;
                while (i26 < size) {
                    p pVar2 = this.f5177k.get(i26);
                    float f11 = f9;
                    int i28 = i24;
                    if (pVar2.f5242b.T() != 8 && pVar2.f5244d == X.e.b.MATCH_CONSTRAINT) {
                        g gVar2 = pVar2.f5245e;
                        if (gVar2.f5197j) {
                            i25 = i25;
                            i27 = i27;
                        } else {
                            int i29 = f6 > f5 ? (int) (((pVar2.f5242b.f4788D0[this.f5246f] * f10) / f6) + f11) : i25;
                            if (this.f5246f == 0) {
                                X.e eVar = pVar2.f5242b;
                                i13 = eVar.f4781A;
                                i14 = eVar.f4867z;
                            } else {
                                X.e eVar2 = pVar2.f5242b;
                                i13 = eVar2.f4787D;
                                i14 = eVar2.f4785C;
                            }
                            int i30 = i27;
                            int iMax = Math.max(i14, pVar2.f5241a == 1 ? Math.min(i29, gVar2.f5209m) : i29);
                            if (i13 > 0) {
                                iMax = Math.min(i13, iMax);
                            }
                            if (iMax != i29) {
                                i27 = i30 + 1;
                                i29 = iMax;
                            } else {
                                i27 = i30;
                            }
                            pVar2.f5245e.d(i29);
                        }
                    } else {
                        i25 = i25;
                        i27 = i27;
                    }
                    i26++;
                    f9 = f11;
                    i24 = i28;
                    f10 = f10;
                    i25 = i25;
                }
                i10 = i24;
                f7 = f9;
                int i31 = i27;
                if (i31 > 0) {
                    i9 -= i31;
                    i8 = 0;
                    for (int i32 = 0; i32 < size; i32++) {
                        p pVar3 = this.f5177k.get(i32);
                        if (pVar3.f5242b.T() != 8) {
                            if (i32 > 0 && i32 >= i16) {
                                i8 += pVar3.f5248h.f5193f;
                            }
                            i8 += pVar3.f5245e.f5194g;
                            if (i32 < i17 && i32 < i5) {
                                i8 += -pVar3.f5249i.f5193f;
                            }
                        }
                    }
                }
                i12 = 2;
                if (this.f5178l == 2 && i31 == 0) {
                    i11 = 0;
                    this.f5178l = 0;
                } else {
                    i11 = 0;
                }
            } else {
                i10 = i24;
                f7 = 0.5f;
                i11 = 0;
                i12 = 2;
            }
            if (i8 > i15) {
                this.f5178l = i12;
            }
            if (i7 > 0 && i9 == 0 && i16 == i5) {
                this.f5178l = i12;
            }
            int i33 = this.f5178l;
            if (i33 == 1) {
                int i34 = i7 > 1 ? (i15 - i8) / (i7 - 1) : i7 == 1 ? (i15 - i8) / 2 : i11;
                if (i9 > 0) {
                    i34 = i11;
                }
                int i35 = i10;
                while (i11 < size) {
                    p pVar4 = this.f5177k.get(z4 ? size - (i11 + 1) : i11);
                    if (pVar4.f5242b.T() == 8) {
                        pVar4.f5248h.d(i35);
                        pVar4.f5249i.d(i35);
                    } else {
                        if (i11 > 0) {
                            i35 = z4 ? i35 - i34 : i35 + i34;
                        }
                        if (i11 > 0 && i11 >= i16) {
                            i35 = z4 ? i35 - pVar4.f5248h.f5193f : i35 + pVar4.f5248h.f5193f;
                        }
                        if (z4) {
                            pVar4.f5249i.d(i35);
                        } else {
                            pVar4.f5248h.d(i35);
                        }
                        g gVar3 = pVar4.f5245e;
                        int i36 = gVar3.f5194g;
                        if (pVar4.f5244d == X.e.b.MATCH_CONSTRAINT && pVar4.f5241a == 1) {
                            i36 = gVar3.f5209m;
                        }
                        i35 = z4 ? i35 - i36 : i35 + i36;
                        if (z4) {
                            pVar4.f5248h.d(i35);
                        } else {
                            pVar4.f5249i.d(i35);
                        }
                        pVar4.f5247g = true;
                        if (i11 < i17 && i11 < i5) {
                            i35 = z4 ? i35 - (-pVar4.f5249i.f5193f) : i35 + (-pVar4.f5249i.f5193f);
                        }
                    }
                    i11++;
                }
                return;
            }
            if (i33 == 0) {
                int i37 = (i15 - i8) / (i7 + 1);
                if (i9 > 0) {
                    i37 = i11;
                }
                int i38 = i10;
                while (i11 < size) {
                    p pVar5 = this.f5177k.get(z4 ? size - (i11 + 1) : i11);
                    if (pVar5.f5242b.T() == 8) {
                        pVar5.f5248h.d(i38);
                        pVar5.f5249i.d(i38);
                    } else {
                        int i39 = z4 ? i38 - i37 : i38 + i37;
                        if (i11 > 0 && i11 >= i16) {
                            i39 = z4 ? i39 - pVar5.f5248h.f5193f : i39 + pVar5.f5248h.f5193f;
                        }
                        if (z4) {
                            pVar5.f5249i.d(i39);
                        } else {
                            pVar5.f5248h.d(i39);
                        }
                        g gVar4 = pVar5.f5245e;
                        int iMin = gVar4.f5194g;
                        if (pVar5.f5244d == X.e.b.MATCH_CONSTRAINT && pVar5.f5241a == 1) {
                            iMin = Math.min(iMin, gVar4.f5209m);
                        }
                        i38 = z4 ? i39 - iMin : i39 + iMin;
                        if (z4) {
                            pVar5.f5248h.d(i38);
                        } else {
                            pVar5.f5249i.d(i38);
                        }
                        if (i11 < i17 && i11 < i5) {
                            i38 = z4 ? i38 - (-pVar5.f5249i.f5193f) : i38 + (-pVar5.f5249i.f5193f);
                        }
                    }
                    i11++;
                }
                return;
            }
            if (i33 == 2) {
                float fW = this.f5246f == 0 ? this.f5242b.w() : this.f5242b.P();
                if (z4) {
                    fW = 1.0f - fW;
                }
                int i40 = (int) (((i15 - i8) * fW) + f7);
                if (i40 < 0 || i9 > 0) {
                    i40 = i11;
                }
                int i41 = z4 ? i10 - i40 : i10 + i40;
                while (i11 < size) {
                    p pVar6 = this.f5177k.get(z4 ? size - (i11 + 1) : i11);
                    if (pVar6.f5242b.T() == 8) {
                        pVar6.f5248h.d(i41);
                        pVar6.f5249i.d(i41);
                    } else {
                        if (i11 > 0 && i11 >= i16) {
                            i41 = z4 ? i41 - pVar6.f5248h.f5193f : i41 + pVar6.f5248h.f5193f;
                        }
                        if (z4) {
                            pVar6.f5249i.d(i41);
                        } else {
                            pVar6.f5248h.d(i41);
                        }
                        g gVar5 = pVar6.f5245e;
                        int i42 = gVar5.f5194g;
                        if (pVar6.f5244d == X.e.b.MATCH_CONSTRAINT && pVar6.f5241a == 1) {
                            i42 = gVar5.f5209m;
                        }
                        i41 = z4 ? i41 - i42 : i41 + i42;
                        if (z4) {
                            pVar6.f5248h.d(i41);
                        } else {
                            pVar6.f5249i.d(i41);
                        }
                        if (i11 < i17 && i11 < i5) {
                            i41 = z4 ? i41 - (-pVar6.f5249i.f5193f) : i41 + (-pVar6.f5249i.f5193f);
                        }
                    }
                    i11++;
                }
            }
        }
    }

    @Override // Y.p
    void d() {
        Iterator<p> it = this.f5177k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f5177k.size();
        if (size < 1) {
            return;
        }
        X.e eVar = this.f5177k.get(0).f5242b;
        X.e eVar2 = this.f5177k.get(size - 1).f5242b;
        if (this.f5246f == 0) {
            X.d dVar = eVar.f4805O;
            X.d dVar2 = eVar2.f4807Q;
            f fVarI = i(dVar, 0);
            int iE = dVar.e();
            X.e eVarR = r();
            if (eVarR != null) {
                iE = eVarR.f4805O.e();
            }
            if (fVarI != null) {
                b(this.f5248h, fVarI, iE);
            }
            f fVarI2 = i(dVar2, 0);
            int iE2 = dVar2.e();
            X.e eVarS = s();
            if (eVarS != null) {
                iE2 = eVarS.f4807Q.e();
            }
            if (fVarI2 != null) {
                b(this.f5249i, fVarI2, -iE2);
            }
        } else {
            X.d dVar3 = eVar.f4806P;
            X.d dVar4 = eVar2.f4808R;
            f fVarI3 = i(dVar3, 1);
            int iE3 = dVar3.e();
            X.e eVarR2 = r();
            if (eVarR2 != null) {
                iE3 = eVarR2.f4806P.e();
            }
            if (fVarI3 != null) {
                b(this.f5248h, fVarI3, iE3);
            }
            f fVarI4 = i(dVar4, 1);
            int iE4 = dVar4.e();
            X.e eVarS2 = s();
            if (eVarS2 != null) {
                iE4 = eVarS2.f4808R.e();
            }
            if (fVarI4 != null) {
                b(this.f5249i, fVarI4, -iE4);
            }
        }
        this.f5248h.f5188a = this;
        this.f5249i.f5188a = this;
    }

    @Override // Y.p
    public void e() {
        for (int i5 = 0; i5 < this.f5177k.size(); i5++) {
            this.f5177k.get(i5).e();
        }
    }

    @Override // Y.p
    void f() {
        this.f5243c = null;
        Iterator<p> it = this.f5177k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // Y.p
    public long j() {
        int size = this.f5177k.size();
        long j5 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            p pVar = this.f5177k.get(i5);
            j5 = j5 + ((long) pVar.f5248h.f5193f) + pVar.j() + ((long) pVar.f5249i.f5193f);
        }
        return j5;
    }

    @Override // Y.p
    boolean m() {
        int size = this.f5177k.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!this.f5177k.get(i5).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f5246f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f5177k) {
            sb.append("<");
            sb.append(pVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
