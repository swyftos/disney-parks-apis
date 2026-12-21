package Y;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList<p> f13472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f13473l;

    public c(X.e eVar, int i10) {
        super(eVar);
        this.f13472k = new ArrayList<>();
        this.f13541f = i10;
        q();
    }

    private void q() {
        X.e eVar;
        X.e eVar2 = this.f13537b;
        X.e eVarJ = eVar2.J(this.f13541f);
        while (true) {
            X.e eVar3 = eVarJ;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarJ = eVar2.J(this.f13541f);
            }
        }
        this.f13537b = eVar;
        this.f13472k.add(eVar.L(this.f13541f));
        X.e eVarH = eVar.H(this.f13541f);
        while (eVarH != null) {
            this.f13472k.add(eVarH.L(this.f13541f));
            eVarH = eVarH.H(this.f13541f);
        }
        for (p pVar : this.f13472k) {
            int i10 = this.f13541f;
            if (i10 == 0) {
                pVar.f13537b.f12903c = this;
            } else if (i10 == 1) {
                pVar.f13537b.f12905d = this;
            }
        }
        if (this.f13541f == 0 && ((X.f) this.f13537b.I()).L1() && this.f13472k.size() > 1) {
            ArrayList<p> arrayList = this.f13472k;
            this.f13537b = arrayList.get(arrayList.size() - 1).f13537b;
        }
        this.f13473l = this.f13541f == 0 ? this.f13537b.x() : this.f13537b.Q();
    }

    private X.e r() {
        for (int i10 = 0; i10 < this.f13472k.size(); i10++) {
            p pVar = this.f13472k.get(i10);
            if (pVar.f13537b.T() != 8) {
                return pVar.f13537b;
            }
        }
        return null;
    }

    private X.e s() {
        for (int size = this.f13472k.size() - 1; size >= 0; size--) {
            p pVar = this.f13472k.get(size);
            if (pVar.f13537b.T() != 8) {
                return pVar.f13537b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // Y.p, Y.d
    public void a(d dVar) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        if (this.f13543h.f13492j && this.f13544i.f13492j) {
            X.e eVarI = this.f13537b.I();
            boolean zL1 = eVarI instanceof X.f ? ((X.f) eVarI).L1() : false;
            int i20 = this.f13544i.f13489g - this.f13543h.f13489g;
            int size = this.f13472k.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (this.f13472k.get(i21).f13537b.T() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (this.f13472k.get(i23).f13537b.T() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zL1;
                    f10 = 0.0f;
                    f11 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = 0.0f;
                while (i25 < size) {
                    p pVar = this.f13472k.get(i25);
                    if (pVar.f13537b.T() == i11) {
                        z11 = zL1;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += pVar.f13543h.f13488f;
                        }
                        g gVar = pVar.f13540e;
                        int i27 = gVar.f13489g;
                        boolean z12 = pVar.f13539d != X.e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.f13541f;
                            if (i28 == 0 && !pVar.f13537b.f12907e.f13540e.f13492j) {
                                return;
                            }
                            if (i28 == 1 && !pVar.f13537b.f12909f.f13540e.f13492j) {
                                return;
                            } else {
                                z11 = zL1;
                            }
                        } else {
                            z11 = zL1;
                            if (pVar.f13536a == 1 && i24 == 0) {
                                i27 = gVar.f13504m;
                                i14++;
                            } else if (gVar.f13492j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = pVar.f13537b.f12870D0[this.f13541f];
                            if (f13 >= 0.0f) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -pVar.f13544i.f13488f;
                        }
                    }
                    i25++;
                    zL1 = z11;
                    i11 = 8;
                }
                z10 = zL1;
                f10 = 0.0f;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zL1 = z10;
                    i11 = 8;
                }
            }
            int i29 = this.f13543h.f13489g;
            if (z10) {
                i29 = this.f13544i.f13489g;
            }
            float f14 = 0.5f;
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f15 = i20 - i13;
                int i30 = (int) ((f15 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    p pVar2 = this.f13472k.get(i31);
                    float f16 = f14;
                    int i33 = i29;
                    if (pVar2.f13537b.T() != 8 && pVar2.f13539d == X.e.b.MATCH_CONSTRAINT) {
                        g gVar2 = pVar2.f13540e;
                        if (gVar2.f13492j) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((pVar2.f13537b.f12870D0[this.f13541f] * f15) / f11) + f16) : i30;
                            if (this.f13541f == 0) {
                                X.e eVar = pVar2.f13537b;
                                i18 = eVar.f12863A;
                                i19 = eVar.f12949z;
                            } else {
                                X.e eVar2 = pVar2.f13537b;
                                i18 = eVar2.f12869D;
                                i19 = eVar2.f12867C;
                            }
                            int i35 = i32;
                            int iMax = Math.max(i19, pVar2.f13536a == 1 ? Math.min(i34, gVar2.f13504m) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i35 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i35;
                            }
                            pVar2.f13540e.d(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    f14 = f16;
                    i29 = i33;
                    f15 = f15;
                    i30 = i30;
                }
                i15 = i29;
                f12 = f14;
                int i36 = i32;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i37 = 0; i37 < size; i37++) {
                        p pVar3 = this.f13472k.get(i37);
                        if (pVar3.f13537b.T() != 8) {
                            if (i37 > 0 && i37 >= i21) {
                                i13 += pVar3.f13543h.f13488f;
                            }
                            i13 += pVar3.f13540e.f13489g;
                            if (i37 < i22 && i37 < i10) {
                                i13 += -pVar3.f13544i.f13488f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f13473l == 2 && i36 == 0) {
                    i16 = 0;
                    this.f13473l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i20) {
                this.f13473l = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.f13473l = i17;
            }
            int i38 = this.f13473l;
            if (i38 == 1) {
                int i39 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : i16;
                if (i14 > 0) {
                    i39 = i16;
                }
                int i40 = i15;
                while (i16 < size) {
                    p pVar4 = this.f13472k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar4.f13537b.T() == 8) {
                        pVar4.f13543h.d(i40);
                        pVar4.f13544i.d(i40);
                    } else {
                        if (i16 > 0) {
                            i40 = z10 ? i40 - i39 : i40 + i39;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            i40 = z10 ? i40 - pVar4.f13543h.f13488f : i40 + pVar4.f13543h.f13488f;
                        }
                        if (z10) {
                            pVar4.f13544i.d(i40);
                        } else {
                            pVar4.f13543h.d(i40);
                        }
                        g gVar3 = pVar4.f13540e;
                        int i41 = gVar3.f13489g;
                        if (pVar4.f13539d == X.e.b.MATCH_CONSTRAINT && pVar4.f13536a == 1) {
                            i41 = gVar3.f13504m;
                        }
                        i40 = z10 ? i40 - i41 : i40 + i41;
                        if (z10) {
                            pVar4.f13543h.d(i40);
                        } else {
                            pVar4.f13544i.d(i40);
                        }
                        pVar4.f13542g = true;
                        if (i16 < i22 && i16 < i10) {
                            i40 = z10 ? i40 - (-pVar4.f13544i.f13488f) : i40 + (-pVar4.f13544i.f13488f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 0) {
                int i42 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i42 = i16;
                }
                int i43 = i15;
                while (i16 < size) {
                    p pVar5 = this.f13472k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar5.f13537b.T() == 8) {
                        pVar5.f13543h.d(i43);
                        pVar5.f13544i.d(i43);
                    } else {
                        int i44 = z10 ? i43 - i42 : i43 + i42;
                        if (i16 > 0 && i16 >= i21) {
                            i44 = z10 ? i44 - pVar5.f13543h.f13488f : i44 + pVar5.f13543h.f13488f;
                        }
                        if (z10) {
                            pVar5.f13544i.d(i44);
                        } else {
                            pVar5.f13543h.d(i44);
                        }
                        g gVar4 = pVar5.f13540e;
                        int iMin = gVar4.f13489g;
                        if (pVar5.f13539d == X.e.b.MATCH_CONSTRAINT && pVar5.f13536a == 1) {
                            iMin = Math.min(iMin, gVar4.f13504m);
                        }
                        i43 = z10 ? i44 - iMin : i44 + iMin;
                        if (z10) {
                            pVar5.f13543h.d(i43);
                        } else {
                            pVar5.f13544i.d(i43);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i43 = z10 ? i43 - (-pVar5.f13544i.f13488f) : i43 + (-pVar5.f13544i.f13488f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 2) {
                float fW = this.f13541f == 0 ? this.f13537b.w() : this.f13537b.P();
                if (z10) {
                    fW = 1.0f - fW;
                }
                int i45 = (int) (((i20 - i13) * fW) + f12);
                if (i45 < 0 || i14 > 0) {
                    i45 = i16;
                }
                int i46 = z10 ? i15 - i45 : i15 + i45;
                while (i16 < size) {
                    p pVar6 = this.f13472k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar6.f13537b.T() == 8) {
                        pVar6.f13543h.d(i46);
                        pVar6.f13544i.d(i46);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            i46 = z10 ? i46 - pVar6.f13543h.f13488f : i46 + pVar6.f13543h.f13488f;
                        }
                        if (z10) {
                            pVar6.f13544i.d(i46);
                        } else {
                            pVar6.f13543h.d(i46);
                        }
                        g gVar5 = pVar6.f13540e;
                        int i47 = gVar5.f13489g;
                        if (pVar6.f13539d == X.e.b.MATCH_CONSTRAINT && pVar6.f13536a == 1) {
                            i47 = gVar5.f13504m;
                        }
                        i46 = z10 ? i46 - i47 : i46 + i47;
                        if (z10) {
                            pVar6.f13543h.d(i46);
                        } else {
                            pVar6.f13544i.d(i46);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i46 = z10 ? i46 - (-pVar6.f13544i.f13488f) : i46 + (-pVar6.f13544i.f13488f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // Y.p
    void d() {
        Iterator<p> it = this.f13472k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f13472k.size();
        if (size < 1) {
            return;
        }
        X.e eVar = this.f13472k.get(0).f13537b;
        X.e eVar2 = this.f13472k.get(size - 1).f13537b;
        if (this.f13541f == 0) {
            X.d dVar = eVar.f12887O;
            X.d dVar2 = eVar2.f12889Q;
            f fVarI = i(dVar, 0);
            int iE = dVar.e();
            X.e eVarR = r();
            if (eVarR != null) {
                iE = eVarR.f12887O.e();
            }
            if (fVarI != null) {
                b(this.f13543h, fVarI, iE);
            }
            f fVarI2 = i(dVar2, 0);
            int iE2 = dVar2.e();
            X.e eVarS = s();
            if (eVarS != null) {
                iE2 = eVarS.f12889Q.e();
            }
            if (fVarI2 != null) {
                b(this.f13544i, fVarI2, -iE2);
            }
        } else {
            X.d dVar3 = eVar.f12888P;
            X.d dVar4 = eVar2.f12890R;
            f fVarI3 = i(dVar3, 1);
            int iE3 = dVar3.e();
            X.e eVarR2 = r();
            if (eVarR2 != null) {
                iE3 = eVarR2.f12888P.e();
            }
            if (fVarI3 != null) {
                b(this.f13543h, fVarI3, iE3);
            }
            f fVarI4 = i(dVar4, 1);
            int iE4 = dVar4.e();
            X.e eVarS2 = s();
            if (eVarS2 != null) {
                iE4 = eVarS2.f12890R.e();
            }
            if (fVarI4 != null) {
                b(this.f13544i, fVarI4, -iE4);
            }
        }
        this.f13543h.f13483a = this;
        this.f13544i.f13483a = this;
    }

    @Override // Y.p
    public void e() {
        for (int i10 = 0; i10 < this.f13472k.size(); i10++) {
            this.f13472k.get(i10).e();
        }
    }

    @Override // Y.p
    void f() {
        this.f13538c = null;
        Iterator<p> it = this.f13472k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // Y.p
    public long j() {
        int size = this.f13472k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = this.f13472k.get(i10);
            j10 = j10 + ((long) pVar.f13543h.f13488f) + pVar.j() + ((long) pVar.f13544i.f13488f);
        }
        return j10;
    }

    @Override // Y.p
    boolean m() {
        int size = this.f13472k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f13472k.get(i10).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f13541f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f13472k) {
            sb2.append("<");
            sb2.append(pVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
