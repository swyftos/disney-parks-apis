package X;

import java.util.ArrayList;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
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
    static void a(f fVar, U.d dVar, int i5, int i6, c cVar) {
        boolean z4;
        boolean z5;
        boolean z6;
        float f5;
        ?? r5;
        U.d dVar2;
        d dVar3;
        U.i iVar;
        U.i iVar2;
        int i7;
        d dVar4;
        U.i iVar3;
        int i8;
        d[] dVarArr;
        int i9;
        d dVar5;
        d dVar6;
        U.i iVar4;
        d dVar7;
        Object obj;
        int size;
        d dVar8;
        int i10;
        int i11 = i5;
        e eVar = cVar.f4738a;
        e eVar2 = cVar.f4740c;
        e eVar3 = cVar.f4739b;
        e eVar4 = cVar.f4741d;
        e eVar5 = cVar.f4742e;
        float f6 = cVar.f4748k;
        boolean z7 = fVar.f4816Z[i11] == e.b.WRAP_CONTENT;
        if (i11 == 0) {
            int i12 = eVar5.f4868z0;
            z4 = i12 == 0;
            z5 = i12 == 1;
            if (i12 == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            int i13 = eVar5.f4782A0;
            z4 = i13 == 0;
            z5 = i13 == 1;
            if (i13 == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        ?? r14 = eVar;
        boolean z8 = false;
        while (true) {
            f5 = f6;
            Object obj2 = null;
            if (z8) {
                break;
            }
            d dVar9 = r14.f4813W[i6];
            int i14 = z6 ? 1 : 4;
            int iE = dVar9.e();
            e.b bVar = r14.f4816Z[i11];
            boolean z9 = z7;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z10 = bVar == bVar2 && r14.f4865y[i11] == 0;
            boolean z11 = z6;
            d dVar10 = dVar9.f4765f;
            if (dVar10 != null && r14 != eVar) {
                iE += dVar10.e();
            }
            int i15 = iE;
            if (z11 && r14 != eVar && r14 != eVar3) {
                i14 = 8;
            }
            boolean z12 = z10;
            d dVar11 = dVar9.f4765f;
            if (dVar11 != null) {
                if (r14 == eVar3) {
                    dVar.h(dVar9.f4768i, dVar11.f4768i, i15, 6);
                } else {
                    dVar.h(dVar9.f4768i, dVar11.f4768i, i15, 8);
                }
                if (z12 && !z11) {
                    i14 = 5;
                }
                dVar.e(dVar9.f4768i, dVar9.f4765f.f4768i, i15, (r14 == eVar3 && z11 && r14.f0(i11)) ? 5 : i14);
            } else {
                z8 = z8;
                z4 = z4;
            }
            if (z9) {
                if (r14.T() == 8 || r14.f4816Z[i11] != bVar2) {
                    i10 = 0;
                } else {
                    d[] dVarArr2 = r14.f4813W;
                    i10 = 0;
                    dVar.h(dVarArr2[i6 + 1].f4768i, dVarArr2[i6].f4768i, 0, 5);
                }
                dVar.h(r14.f4813W[i6].f4768i, fVar.f4813W[i6].f4768i, i10, 8);
            }
            d dVar12 = r14.f4813W[i6 + 1].f4765f;
            if (dVar12 != null) {
                e eVar6 = dVar12.f4763d;
                d dVar13 = eVar6.f4813W[i6].f4765f;
                if (dVar13 != null && dVar13.f4763d == r14) {
                    obj2 = eVar6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z8 = z8;
            } else {
                z8 = true;
            }
            f6 = f5;
            z7 = z9;
            z6 = z11;
            z4 = z4;
            r14 = r14;
        }
        boolean z13 = z7;
        boolean z14 = z6;
        boolean z15 = z4;
        if (eVar4 != null) {
            int i16 = i6 + 1;
            if (eVar2.f4813W[i16].f4765f != null) {
                d dVar14 = eVar4.f4813W[i16];
                if (eVar4.f4816Z[i11] == e.b.MATCH_CONSTRAINT && eVar4.f4865y[i11] == 0 && !z14) {
                    d dVar15 = dVar14.f4765f;
                    if (dVar15.f4763d == fVar) {
                        dVar.e(dVar14.f4768i, dVar15.f4768i, -dVar14.e(), 5);
                    } else if (z14) {
                        dVar8 = dVar14.f4765f;
                        if (dVar8.f4763d == fVar) {
                            dVar.e(dVar14.f4768i, dVar8.f4768i, -dVar14.e(), 4);
                        }
                    }
                } else if (z14) {
                    dVar8 = dVar14.f4765f;
                    if (dVar8.f4763d == fVar) {
                        dVar.e(dVar14.f4768i, dVar8.f4768i, -dVar14.e(), 4);
                    }
                }
                dVar.j(dVar14.f4768i, eVar2.f4813W[i16].f4765f.f4768i, -dVar14.e(), 6);
            }
        }
        if (z13) {
            int i17 = i6 + 1;
            U.i iVar5 = fVar.f4813W[i17].f4768i;
            d dVar16 = eVar2.f4813W[i17];
            dVar.h(iVar5, dVar16.f4768i, dVar16.e(), 8);
        }
        ArrayList<e> arrayList = cVar.f4745h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f7 = (!cVar.f4755r || cVar.f4757t) ? f5 : cVar.f4747j;
            float f8 = 0.0f;
            float f9 = 0.0f;
            e eVar7 = null;
            int i18 = 0;
            while (i18 < size) {
                e eVar8 = arrayList.get(i18);
                float f10 = eVar8.f4788D0[i11];
                if (f10 < f8) {
                    if (cVar.f4757t) {
                        d[] dVarArr3 = eVar8.f4813W;
                        f8 = f8;
                        dVar.e(dVarArr3[i6 + 1].f4768i, dVarArr3[i6].f4768i, 0, 4);
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList = arrayList;
                    i18++;
                    f8 = f8;
                    arrayList = arrayList;
                }
                float f11 = f10;
                if (f11 == f8) {
                    d[] dVarArr4 = eVar8.f4813W;
                    dVar.e(dVarArr4[i6 + 1].f4768i, dVarArr4[i6].f4768i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (eVar7 != null) {
                        d[] dVarArr5 = eVar7.f4813W;
                        U.i iVar6 = dVarArr5[i6].f4768i;
                        int i19 = i6 + 1;
                        U.i iVar7 = dVarArr5[i19].f4768i;
                        d[] dVarArr6 = eVar8.f4813W;
                        U.i iVar8 = dVarArr6[i6].f4768i;
                        U.i iVar9 = dVarArr6[i19].f4768i;
                        U.b bVarR = dVar.r();
                        bVarR.l(f9, f7, f11, iVar6, iVar7, iVar8, iVar9);
                        dVar.d(bVarR);
                    }
                    eVar7 = eVar8;
                    f9 = f11;
                }
                i18++;
                f8 = f8;
                arrayList = arrayList;
            }
        }
        if (eVar3 != null && (eVar3 == eVar4 || z14)) {
            d dVar17 = eVar.f4813W[i6];
            int i20 = i6 + 1;
            d dVar18 = eVar2.f4813W[i20];
            d dVar19 = dVar17.f4765f;
            U.i iVar10 = dVar19 != null ? dVar19.f4768i : null;
            d dVar20 = dVar18.f4765f;
            U.i iVar11 = dVar20 != null ? dVar20.f4768i : null;
            d dVar21 = eVar3.f4813W[i6];
            if (eVar4 != null) {
                dVar18 = eVar4.f4813W[i20];
            }
            if (iVar10 != null && iVar11 != null) {
                dVar.c(dVar21.f4768i, iVar10, dVar21.e(), i11 == 0 ? eVar5.f4846o0 : eVar5.f4848p0, iVar11, dVar18.f4768i, dVar18.e(), 7);
            }
        } else {
            if (!z15 || eVar3 == null) {
                if (z5 && eVar3 != null) {
                    int i21 = cVar.f4747j;
                    boolean z16 = i21 > 0 && cVar.f4746i == i21;
                    e eVar9 = eVar3;
                    e eVar10 = eVar9;
                    while (eVar9 != null) {
                        e eVar11 = eVar9.f4792F0[i5];
                        while (eVar11 != null && eVar11.T() == 8) {
                            eVar11 = eVar11.f4792F0[i5];
                        }
                        if (eVar9 != eVar3 && eVar9 != eVar4 && eVar11 != null) {
                            if (eVar11 == eVar4) {
                                eVar11 = null;
                            }
                            d dVar22 = eVar9.f4813W[i6];
                            U.i iVar12 = dVar22.f4768i;
                            d dVar23 = dVar22.f4765f;
                            if (dVar23 != null) {
                                U.i iVar13 = dVar23.f4768i;
                            }
                            int i22 = i6 + 1;
                            U.i iVar14 = eVar10.f4813W[i22].f4768i;
                            int iE2 = dVar22.e();
                            int iE3 = eVar9.f4813W[i22].e();
                            if (eVar11 != null) {
                                dVar3 = eVar11.f4813W[i6];
                                iVar = dVar3.f4768i;
                                d dVar24 = dVar3.f4765f;
                                iVar2 = dVar24 != null ? dVar24.f4768i : null;
                            } else {
                                dVar3 = eVar4.f4813W[i6];
                                iVar = dVar3 != null ? dVar3.f4768i : null;
                                iVar2 = eVar9.f4813W[i22].f4768i;
                            }
                            if (dVar3 != null) {
                                iE3 += dVar3.e();
                            }
                            int iE4 = iE2 + eVar10.f4813W[i22].e();
                            int i23 = z16 ? 8 : 4;
                            if (iVar12 != null && iVar14 != null && iVar != null && iVar2 != null) {
                                dVar.c(iVar12, iVar14, iE4, 0.5f, iVar, iVar2, iE3, i23);
                            }
                            eVar11 = eVar11;
                        }
                        if (eVar9.T() != 8) {
                            eVar10 = eVar9;
                        }
                        eVar9 = eVar11;
                    }
                    d dVar25 = eVar3.f4813W[i6];
                    d dVar26 = eVar.f4813W[i6].f4765f;
                    int i24 = i6 + 1;
                    d dVar27 = eVar4.f4813W[i24];
                    d dVar28 = eVar2.f4813W[i24].f4765f;
                    if (dVar26 == null) {
                        r5 = dVar;
                    } else {
                        if (eVar3 != eVar4) {
                            dVar.e(dVar25.f4768i, dVar26.f4768i, dVar25.e(), 5);
                        } else if (dVar28 != null) {
                            dVar2 = dVar;
                            dVar2.c(dVar25.f4768i, dVar26.f4768i, dVar25.e(), 0.5f, dVar27.f4768i, dVar28.f4768i, dVar27.e(), 5);
                        }
                        r5 = dVar;
                    }
                    if (dVar28 != null && eVar3 != eVar4) {
                        r5.e(dVar27.f4768i, dVar28.f4768i, -dVar27.e(), 5);
                    }
                }
                if ((z15 && !z5) || eVar3 == null || eVar3 == eVar4) {
                    return;
                }
                dVarArr = eVar3.f4813W;
                d dVar29 = dVarArr[i6];
                if (eVar4 == null) {
                    eVar4 = eVar3;
                }
                i9 = i6 + 1;
                dVar5 = eVar4.f4813W[i9];
                dVar6 = dVar29.f4765f;
                if (dVar6 != null) {
                    iVar4 = dVar6.f4768i;
                } else {
                    iVar4 = null;
                }
                dVar7 = dVar5.f4765f;
                if (dVar7 != null) {
                    obj = dVar7.f4768i;
                } else {
                    obj = null;
                }
                if (eVar2 != eVar4) {
                    d dVar30 = eVar2.f4813W[i9].f4765f;
                    obj = dVar30 != null ? dVar30.f4768i : null;
                }
                if (eVar3 == eVar4) {
                    dVar5 = dVarArr[i9];
                }
                if (iVar4 != null || obj == null) {
                }
                r5.c(dVar29.f4768i, iVar4, dVar29.e(), 0.5f, obj, dVar5.f4768i, eVar4.f4813W[i9].e(), 5);
                return;
            }
            int i25 = cVar.f4747j;
            boolean z17 = i25 > 0 && cVar.f4746i == i25;
            e eVar12 = eVar3;
            e eVar13 = eVar12;
            while (eVar12 != null) {
                e eVar14 = eVar12.f4792F0[i11];
                while (true) {
                    if (eVar14 == null) {
                        i7 = 8;
                        break;
                    }
                    i7 = 8;
                    if (eVar14.T() != 8) {
                        break;
                    } else {
                        eVar14 = eVar14.f4792F0[i11];
                    }
                }
                if (eVar14 != null || eVar12 == eVar4) {
                    d dVar31 = eVar12.f4813W[i6];
                    U.i iVar15 = dVar31.f4768i;
                    d dVar32 = dVar31.f4765f;
                    U.i iVar16 = dVar32 != null ? dVar32.f4768i : null;
                    if (eVar13 != eVar12) {
                        iVar16 = eVar13.f4813W[i6 + 1].f4768i;
                    } else if (eVar12 == eVar3) {
                        d dVar33 = eVar.f4813W[i6].f4765f;
                        iVar16 = dVar33 != null ? dVar33.f4768i : null;
                    }
                    int iE5 = dVar31.e();
                    int i26 = i6 + 1;
                    int iE6 = eVar12.f4813W[i26].e();
                    if (eVar14 != null) {
                        dVar4 = eVar14.f4813W[i6];
                        iVar3 = dVar4.f4768i;
                    } else {
                        dVar4 = eVar2.f4813W[i26].f4765f;
                        iVar3 = dVar4 != null ? dVar4.f4768i : null;
                    }
                    U.i iVar17 = eVar12.f4813W[i26].f4768i;
                    if (dVar4 != null) {
                        iE6 += dVar4.e();
                    }
                    int iE7 = iE5 + eVar13.f4813W[i26].e();
                    if (iVar15 == null || iVar16 == null || iVar3 == null || iVar17 == null) {
                        i8 = 8;
                    } else {
                        if (eVar12 == eVar3) {
                            iE7 = eVar3.f4813W[i6].e();
                        }
                        if (eVar12 == eVar4) {
                            iE6 = eVar4.f4813W[i26].e();
                        }
                        eVar14 = eVar14;
                        i8 = 8;
                        dVar.c(iVar15, iVar16, iE7, 0.5f, iVar3, iVar17, iE6, z17 ? 8 : 5);
                    }
                    if (eVar12.T() != i8) {
                        eVar13 = eVar12;
                    }
                    i11 = i5;
                    eVar12 = eVar14;
                } else {
                    i8 = i7;
                }
                if (eVar12.T() != i8) {
                    eVar13 = eVar12;
                }
                i11 = i5;
                eVar12 = eVar14;
            }
        }
        r5 = dVar;
        if (z15) {
        }
        dVarArr = eVar3.f4813W;
        d dVar210 = dVarArr[i6];
        if (eVar4 == null) {
            eVar4 = eVar3;
        }
        i9 = i6 + 1;
        dVar5 = eVar4.f4813W[i9];
        dVar6 = dVar210.f4765f;
        if (dVar6 != null) {
            iVar4 = dVar6.f4768i;
        } else {
            iVar4 = null;
        }
        dVar7 = dVar5.f4765f;
        if (dVar7 != null) {
            obj = dVar7.f4768i;
        } else {
            obj = null;
        }
        if (eVar2 != eVar4) {
            d dVar34 = eVar2.f4813W[i9].f4765f;
            obj = dVar34 != null ? dVar34.f4768i : null;
        }
        if (eVar3 == eVar4) {
            dVar5 = dVarArr[i9];
        }
        if (iVar4 != null) {
        }
    }

    public static void b(f fVar, U.d dVar, ArrayList<e> arrayList, int i5) {
        int i6;
        c[] cVarArr;
        int i7;
        if (i5 == 0) {
            i6 = fVar.f4886W0;
            cVarArr = fVar.f4889Z0;
            i7 = 0;
        } else {
            i6 = fVar.f4887X0;
            cVarArr = fVar.f4888Y0;
            i7 = 2;
        }
        for (int i8 = 0; i8 < i6; i8++) {
            c cVar = cVarArr[i8];
            cVar.a();
            if (arrayList == null || arrayList.contains(cVar.f4738a)) {
                a(fVar, dVar, i5, i7, cVar);
            }
        }
    }
}
