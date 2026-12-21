package X;

import java.util.ArrayList;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {
    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v28 boolean) = (r15v1 boolean), (r15v30 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v30 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [U.d] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [U.i] */
    static void a(f fVar, U.d dVar, int i10, int i11, c cVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        ?? r10;
        U.d dVar2;
        d dVar3;
        U.i iVar;
        U.i iVar2;
        int i12;
        d dVar4;
        U.i iVar3;
        int i13;
        d[] dVarArr;
        int i14;
        d dVar5;
        d dVar6;
        U.i iVar4;
        d dVar7;
        Object obj;
        int size;
        d dVar8;
        int i15;
        int i16 = i10;
        e eVar = cVar.f12820a;
        e eVar2 = cVar.f12822c;
        e eVar3 = cVar.f12821b;
        e eVar4 = cVar.f12823d;
        e eVar5 = cVar.f12824e;
        float f11 = cVar.f12830k;
        boolean z13 = fVar.f12898Z[i16] == e.b.WRAP_CONTENT;
        if (i16 == 0) {
            int i17 = eVar5.f12950z0;
            z10 = i17 == 0;
            z11 = i17 == 1;
            if (i17 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            int i18 = eVar5.f12864A0;
            z10 = i18 == 0;
            z11 = i18 == 1;
            if (i18 == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        ?? r14 = eVar;
        boolean z14 = false;
        while (true) {
            f10 = f11;
            Object obj2 = null;
            if (z14) {
                break;
            }
            d dVar9 = r14.f12895W[i11];
            int i19 = z12 ? 1 : 4;
            int iE = dVar9.e();
            e.b bVar = r14.f12898Z[i16];
            boolean z15 = z13;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z16 = bVar == bVar2 && r14.f12947y[i16] == 0;
            boolean z17 = z12;
            d dVar10 = dVar9.f12847f;
            if (dVar10 != null && r14 != eVar) {
                iE += dVar10.e();
            }
            int i20 = iE;
            if (z17 && r14 != eVar && r14 != eVar3) {
                i19 = 8;
            }
            boolean z18 = z16;
            d dVar11 = dVar9.f12847f;
            if (dVar11 != null) {
                if (r14 == eVar3) {
                    dVar.h(dVar9.f12850i, dVar11.f12850i, i20, 6);
                } else {
                    dVar.h(dVar9.f12850i, dVar11.f12850i, i20, 8);
                }
                if (z18 && !z17) {
                    i19 = 5;
                }
                dVar.e(dVar9.f12850i, dVar9.f12847f.f12850i, i20, (r14 == eVar3 && z17 && r14.f0(i16)) ? 5 : i19);
            } else {
                z14 = z14;
                z10 = z10;
            }
            if (z15) {
                if (r14.T() == 8 || r14.f12898Z[i16] != bVar2) {
                    i15 = 0;
                } else {
                    d[] dVarArr2 = r14.f12895W;
                    i15 = 0;
                    dVar.h(dVarArr2[i11 + 1].f12850i, dVarArr2[i11].f12850i, 0, 5);
                }
                dVar.h(r14.f12895W[i11].f12850i, fVar.f12895W[i11].f12850i, i15, 8);
            }
            d dVar12 = r14.f12895W[i11 + 1].f12847f;
            if (dVar12 != null) {
                e eVar6 = dVar12.f12845d;
                d dVar13 = eVar6.f12895W[i11].f12847f;
                if (dVar13 != null && dVar13.f12845d == r14) {
                    obj2 = eVar6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z14 = z14;
            } else {
                z14 = true;
            }
            f11 = f10;
            z13 = z15;
            z12 = z17;
            z10 = z10;
            r14 = r14;
        }
        boolean z19 = z13;
        boolean z20 = z12;
        boolean z21 = z10;
        if (eVar4 != null) {
            int i21 = i11 + 1;
            if (eVar2.f12895W[i21].f12847f != null) {
                d dVar14 = eVar4.f12895W[i21];
                if (eVar4.f12898Z[i16] == e.b.MATCH_CONSTRAINT && eVar4.f12947y[i16] == 0 && !z20) {
                    d dVar15 = dVar14.f12847f;
                    if (dVar15.f12845d == fVar) {
                        dVar.e(dVar14.f12850i, dVar15.f12850i, -dVar14.e(), 5);
                    } else if (z20) {
                        dVar8 = dVar14.f12847f;
                        if (dVar8.f12845d == fVar) {
                            dVar.e(dVar14.f12850i, dVar8.f12850i, -dVar14.e(), 4);
                        }
                    }
                } else if (z20) {
                    dVar8 = dVar14.f12847f;
                    if (dVar8.f12845d == fVar) {
                        dVar.e(dVar14.f12850i, dVar8.f12850i, -dVar14.e(), 4);
                    }
                }
                dVar.j(dVar14.f12850i, eVar2.f12895W[i21].f12847f.f12850i, -dVar14.e(), 6);
            }
        }
        if (z19) {
            int i22 = i11 + 1;
            U.i iVar5 = fVar.f12895W[i22].f12850i;
            d dVar16 = eVar2.f12895W[i22];
            dVar.h(iVar5, dVar16.f12850i, dVar16.e(), 8);
        }
        ArrayList<e> arrayList = cVar.f12827h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f12 = (!cVar.f12837r || cVar.f12839t) ? f10 : cVar.f12829j;
            float f13 = 0.0f;
            float f14 = 0.0f;
            e eVar7 = null;
            int i23 = 0;
            while (i23 < size) {
                e eVar8 = arrayList.get(i23);
                float f15 = eVar8.f12870D0[i16];
                if (f15 < f13) {
                    if (cVar.f12839t) {
                        d[] dVarArr3 = eVar8.f12895W;
                        f13 = f13;
                        dVar.e(dVarArr3[i11 + 1].f12850i, dVarArr3[i11].f12850i, 0, 4);
                    } else {
                        f15 = 1.0f;
                    }
                    arrayList = arrayList;
                    i23++;
                    f13 = f13;
                    arrayList = arrayList;
                }
                float f16 = f15;
                if (f16 == f13) {
                    d[] dVarArr4 = eVar8.f12895W;
                    dVar.e(dVarArr4[i11 + 1].f12850i, dVarArr4[i11].f12850i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (eVar7 != null) {
                        d[] dVarArr5 = eVar7.f12895W;
                        U.i iVar6 = dVarArr5[i11].f12850i;
                        int i24 = i11 + 1;
                        U.i iVar7 = dVarArr5[i24].f12850i;
                        d[] dVarArr6 = eVar8.f12895W;
                        U.i iVar8 = dVarArr6[i11].f12850i;
                        U.i iVar9 = dVarArr6[i24].f12850i;
                        U.b bVarR = dVar.r();
                        bVarR.l(f14, f12, f16, iVar6, iVar7, iVar8, iVar9);
                        dVar.d(bVarR);
                    }
                    eVar7 = eVar8;
                    f14 = f16;
                }
                i23++;
                f13 = f13;
                arrayList = arrayList;
            }
        }
        if (eVar3 != null && (eVar3 == eVar4 || z20)) {
            d dVar17 = eVar.f12895W[i11];
            int i25 = i11 + 1;
            d dVar18 = eVar2.f12895W[i25];
            d dVar19 = dVar17.f12847f;
            U.i iVar10 = dVar19 != null ? dVar19.f12850i : null;
            d dVar20 = dVar18.f12847f;
            U.i iVar11 = dVar20 != null ? dVar20.f12850i : null;
            d dVar21 = eVar3.f12895W[i11];
            if (eVar4 != null) {
                dVar18 = eVar4.f12895W[i25];
            }
            if (iVar10 != null && iVar11 != null) {
                dVar.c(dVar21.f12850i, iVar10, dVar21.e(), i16 == 0 ? eVar5.f12928o0 : eVar5.f12930p0, iVar11, dVar18.f12850i, dVar18.e(), 7);
            }
        } else {
            if (!z21 || eVar3 == null) {
                if (z11 && eVar3 != null) {
                    int i26 = cVar.f12829j;
                    boolean z22 = i26 > 0 && cVar.f12828i == i26;
                    e eVar9 = eVar3;
                    e eVar10 = eVar9;
                    while (eVar9 != null) {
                        e eVar11 = eVar9.f12874F0[i10];
                        while (eVar11 != null && eVar11.T() == 8) {
                            eVar11 = eVar11.f12874F0[i10];
                        }
                        if (eVar9 != eVar3 && eVar9 != eVar4 && eVar11 != null) {
                            if (eVar11 == eVar4) {
                                eVar11 = null;
                            }
                            d dVar22 = eVar9.f12895W[i11];
                            U.i iVar12 = dVar22.f12850i;
                            d dVar23 = dVar22.f12847f;
                            if (dVar23 != null) {
                                U.i iVar13 = dVar23.f12850i;
                            }
                            int i27 = i11 + 1;
                            U.i iVar14 = eVar10.f12895W[i27].f12850i;
                            int iE2 = dVar22.e();
                            int iE3 = eVar9.f12895W[i27].e();
                            if (eVar11 != null) {
                                dVar3 = eVar11.f12895W[i11];
                                iVar = dVar3.f12850i;
                                d dVar24 = dVar3.f12847f;
                                iVar2 = dVar24 != null ? dVar24.f12850i : null;
                            } else {
                                dVar3 = eVar4.f12895W[i11];
                                iVar = dVar3 != null ? dVar3.f12850i : null;
                                iVar2 = eVar9.f12895W[i27].f12850i;
                            }
                            if (dVar3 != null) {
                                iE3 += dVar3.e();
                            }
                            int iE4 = iE2 + eVar10.f12895W[i27].e();
                            int i28 = z22 ? 8 : 4;
                            if (iVar12 != null && iVar14 != null && iVar != null && iVar2 != null) {
                                dVar.c(iVar12, iVar14, iE4, 0.5f, iVar, iVar2, iE3, i28);
                            }
                            eVar11 = eVar11;
                        }
                        if (eVar9.T() != 8) {
                            eVar10 = eVar9;
                        }
                        eVar9 = eVar11;
                    }
                    d dVar25 = eVar3.f12895W[i11];
                    d dVar26 = eVar.f12895W[i11].f12847f;
                    int i29 = i11 + 1;
                    d dVar27 = eVar4.f12895W[i29];
                    d dVar28 = eVar2.f12895W[i29].f12847f;
                    if (dVar26 == null) {
                        r10 = dVar;
                    } else {
                        if (eVar3 != eVar4) {
                            dVar.e(dVar25.f12850i, dVar26.f12850i, dVar25.e(), 5);
                        } else if (dVar28 != null) {
                            dVar2 = dVar;
                            dVar2.c(dVar25.f12850i, dVar26.f12850i, dVar25.e(), 0.5f, dVar27.f12850i, dVar28.f12850i, dVar27.e(), 5);
                        }
                        r10 = dVar;
                    }
                    if (dVar28 != null && eVar3 != eVar4) {
                        r10.e(dVar27.f12850i, dVar28.f12850i, -dVar27.e(), 5);
                    }
                }
                if ((z21 && !z11) || eVar3 == null || eVar3 == eVar4) {
                    return;
                }
                dVarArr = eVar3.f12895W;
                d dVar29 = dVarArr[i11];
                if (eVar4 == null) {
                    eVar4 = eVar3;
                }
                i14 = i11 + 1;
                dVar5 = eVar4.f12895W[i14];
                dVar6 = dVar29.f12847f;
                if (dVar6 != null) {
                    iVar4 = dVar6.f12850i;
                } else {
                    iVar4 = null;
                }
                dVar7 = dVar5.f12847f;
                if (dVar7 != null) {
                    obj = dVar7.f12850i;
                } else {
                    obj = null;
                }
                if (eVar2 != eVar4) {
                    d dVar30 = eVar2.f12895W[i14].f12847f;
                    obj = dVar30 != null ? dVar30.f12850i : null;
                }
                if (eVar3 == eVar4) {
                    dVar5 = dVarArr[i14];
                }
                if (iVar4 != null || obj == null) {
                }
                r10.c(dVar29.f12850i, iVar4, dVar29.e(), 0.5f, obj, dVar5.f12850i, eVar4.f12895W[i14].e(), 5);
                return;
            }
            int i30 = cVar.f12829j;
            boolean z23 = i30 > 0 && cVar.f12828i == i30;
            e eVar12 = eVar3;
            e eVar13 = eVar12;
            while (eVar12 != null) {
                e eVar14 = eVar12.f12874F0[i16];
                while (true) {
                    if (eVar14 == null) {
                        i12 = 8;
                        break;
                    }
                    i12 = 8;
                    if (eVar14.T() != 8) {
                        break;
                    } else {
                        eVar14 = eVar14.f12874F0[i16];
                    }
                }
                if (eVar14 != null || eVar12 == eVar4) {
                    d dVar31 = eVar12.f12895W[i11];
                    U.i iVar15 = dVar31.f12850i;
                    d dVar32 = dVar31.f12847f;
                    U.i iVar16 = dVar32 != null ? dVar32.f12850i : null;
                    if (eVar13 != eVar12) {
                        iVar16 = eVar13.f12895W[i11 + 1].f12850i;
                    } else if (eVar12 == eVar3) {
                        d dVar33 = eVar.f12895W[i11].f12847f;
                        iVar16 = dVar33 != null ? dVar33.f12850i : null;
                    }
                    int iE5 = dVar31.e();
                    int i31 = i11 + 1;
                    int iE6 = eVar12.f12895W[i31].e();
                    if (eVar14 != null) {
                        dVar4 = eVar14.f12895W[i11];
                        iVar3 = dVar4.f12850i;
                    } else {
                        dVar4 = eVar2.f12895W[i31].f12847f;
                        iVar3 = dVar4 != null ? dVar4.f12850i : null;
                    }
                    U.i iVar17 = eVar12.f12895W[i31].f12850i;
                    if (dVar4 != null) {
                        iE6 += dVar4.e();
                    }
                    int iE7 = iE5 + eVar13.f12895W[i31].e();
                    if (iVar15 == null || iVar16 == null || iVar3 == null || iVar17 == null) {
                        i13 = 8;
                    } else {
                        if (eVar12 == eVar3) {
                            iE7 = eVar3.f12895W[i11].e();
                        }
                        if (eVar12 == eVar4) {
                            iE6 = eVar4.f12895W[i31].e();
                        }
                        eVar14 = eVar14;
                        i13 = 8;
                        dVar.c(iVar15, iVar16, iE7, 0.5f, iVar3, iVar17, iE6, z23 ? 8 : 5);
                    }
                    if (eVar12.T() != i13) {
                        eVar13 = eVar12;
                    }
                    i16 = i10;
                    eVar12 = eVar14;
                } else {
                    i13 = i12;
                }
                if (eVar12.T() != i13) {
                    eVar13 = eVar12;
                }
                i16 = i10;
                eVar12 = eVar14;
            }
        }
        r10 = dVar;
        if (z21) {
        }
        dVarArr = eVar3.f12895W;
        d dVar210 = dVarArr[i11];
        if (eVar4 == null) {
            eVar4 = eVar3;
        }
        i14 = i11 + 1;
        dVar5 = eVar4.f12895W[i14];
        dVar6 = dVar210.f12847f;
        if (dVar6 != null) {
            iVar4 = dVar6.f12850i;
        } else {
            iVar4 = null;
        }
        dVar7 = dVar5.f12847f;
        if (dVar7 != null) {
            obj = dVar7.f12850i;
        } else {
            obj = null;
        }
        if (eVar2 != eVar4) {
            d dVar34 = eVar2.f12895W[i14].f12847f;
            obj = dVar34 != null ? dVar34.f12850i : null;
        }
        if (eVar3 == eVar4) {
            dVar5 = dVarArr[i14];
        }
        if (iVar4 != null) {
        }
    }

    public static void b(f fVar, U.d dVar, ArrayList<e> arrayList, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        if (i10 == 0) {
            i11 = fVar.f12968W0;
            cVarArr = fVar.f12971Z0;
            i12 = 0;
        } else {
            i11 = fVar.f12969X0;
            cVarArr = fVar.f12970Y0;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            c cVar = cVarArr[i13];
            cVar.a();
            if (arrayList == null || arrayList.contains(cVar.f12820a)) {
                a(fVar, dVar, i10, i12, cVar);
            }
        }
    }
}
