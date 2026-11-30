package e4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {
    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
  0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
  0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX WARN: Type inference failed for: r0v27, types: [b4.d] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [b4.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [e4.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [b4.i] */
    static void a(f fVar, b4.d dVar, int i6, int i7, c cVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        float f6;
        ?? r6;
        b4.d dVar2;
        d dVar3;
        b4.i iVar;
        b4.i iVar2;
        int i8;
        d dVar4;
        b4.i iVar3;
        int i9;
        d[] dVarArr;
        int i10;
        d dVar5;
        d dVar6;
        b4.i iVar4;
        d dVar7;
        Object obj;
        int size;
        d dVar8;
        int i11;
        int i12 = i6;
        e eVar = cVar.f11170a;
        e eVar2 = cVar.f11172c;
        e eVar3 = cVar.f11171b;
        e eVar4 = cVar.f11173d;
        e eVar5 = cVar.f11174e;
        float f7 = cVar.f11180k;
        boolean z8 = fVar.f11205b0[i12] == e.b.WRAP_CONTENT;
        if (i12 == 0) {
            int i13 = eVar5.J0;
            z5 = i13 == 0;
            z6 = i13 == 1;
            if (i13 == 2) {
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            int i14 = eVar5.K0;
            z5 = i14 == 0;
            z6 = i14 == 1;
            if (i14 == 2) {
                z7 = true;
            } else {
                z7 = false;
            }
        }
        ?? r14 = eVar;
        boolean z9 = false;
        while (true) {
            f6 = f7;
            Object obj2 = null;
            if (z9) {
                break;
            }
            d dVar9 = r14.Y[i7];
            int i15 = z7 ? 1 : 4;
            int iF = dVar9.f();
            e.b bVar = r14.f11205b0[i12];
            boolean z10 = z8;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z11 = bVar == bVar2 && r14.f11250y[i12] == 0;
            boolean z12 = z7;
            d dVar10 = dVar9.f11197f;
            if (dVar10 != null && r14 != eVar) {
                iF += dVar10.f();
            }
            int i16 = iF;
            if (z12 && r14 != eVar && r14 != eVar3) {
                i15 = 8;
            }
            boolean z13 = z11;
            d dVar11 = dVar9.f11197f;
            if (dVar11 != null) {
                if (r14 == eVar3) {
                    dVar.h(dVar9.f11200i, dVar11.f11200i, i16, 6);
                } else {
                    dVar.h(dVar9.f11200i, dVar11.f11200i, i16, 8);
                }
                if (z13 && !z12) {
                    i15 = 5;
                }
                dVar.e(dVar9.f11200i, dVar9.f11197f.f11200i, i16, (r14 == eVar3 && z12 && r14.j0(i12)) ? 5 : i15);
            } else {
                z9 = z9;
                z5 = z5;
            }
            if (z10) {
                if (r14.X() == 8 || r14.f11205b0[i12] != bVar2) {
                    i11 = 0;
                } else {
                    d[] dVarArr2 = r14.Y;
                    i11 = 0;
                    dVar.h(dVarArr2[i7 + 1].f11200i, dVarArr2[i7].f11200i, 0, 5);
                }
                dVar.h(r14.Y[i7].f11200i, fVar.Y[i7].f11200i, i11, 8);
            }
            d dVar12 = r14.Y[i7 + 1].f11197f;
            if (dVar12 != null) {
                e eVar6 = dVar12.f11195d;
                d dVar13 = eVar6.Y[i7].f11197f;
                if (dVar13 != null && dVar13.f11195d == r14) {
                    obj2 = eVar6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z9 = z9;
            } else {
                z9 = true;
            }
            f7 = f6;
            z8 = z10;
            z7 = z12;
            z5 = z5;
            r14 = r14;
        }
        boolean z14 = z8;
        boolean z15 = z7;
        boolean z16 = z5;
        if (eVar4 != null) {
            int i17 = i7 + 1;
            if (eVar2.Y[i17].f11197f != null) {
                d dVar14 = eVar4.Y[i17];
                if (eVar4.f11205b0[i12] == e.b.MATCH_CONSTRAINT && eVar4.f11250y[i12] == 0 && !z15) {
                    d dVar15 = dVar14.f11197f;
                    if (dVar15.f11195d == fVar) {
                        dVar.e(dVar14.f11200i, dVar15.f11200i, -dVar14.f(), 5);
                    } else if (z15) {
                        dVar8 = dVar14.f11197f;
                        if (dVar8.f11195d == fVar) {
                            dVar.e(dVar14.f11200i, dVar8.f11200i, -dVar14.f(), 4);
                        }
                    }
                } else if (z15) {
                    dVar8 = dVar14.f11197f;
                    if (dVar8.f11195d == fVar) {
                        dVar.e(dVar14.f11200i, dVar8.f11200i, -dVar14.f(), 4);
                    }
                }
                dVar.j(dVar14.f11200i, eVar2.Y[i17].f11197f.f11200i, -dVar14.f(), 6);
            }
        }
        if (z14) {
            int i18 = i7 + 1;
            b4.i iVar5 = fVar.Y[i18].f11200i;
            d dVar16 = eVar2.Y[i18];
            dVar.h(iVar5, dVar16.f11200i, dVar16.f(), 8);
        }
        ArrayList<e> arrayList = cVar.f11177h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f8 = (!cVar.f11187r || cVar.f11189t) ? f6 : cVar.f11179j;
            float f9 = 0.0f;
            float f10 = 0.0f;
            e eVar7 = null;
            int i19 = 0;
            while (i19 < size) {
                e eVar8 = arrayList.get(i19);
                float f11 = eVar8.N0[i12];
                if (f11 < f9) {
                    if (cVar.f11189t) {
                        d[] dVarArr3 = eVar8.Y;
                        f9 = f9;
                        dVar.e(dVarArr3[i7 + 1].f11200i, dVarArr3[i7].f11200i, 0, 4);
                    } else {
                        f11 = 1.0f;
                    }
                    arrayList = arrayList;
                    i19++;
                    f9 = f9;
                    arrayList = arrayList;
                }
                float f12 = f11;
                if (f12 == f9) {
                    d[] dVarArr4 = eVar8.Y;
                    dVar.e(dVarArr4[i7 + 1].f11200i, dVarArr4[i7].f11200i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (eVar7 != null) {
                        d[] dVarArr5 = eVar7.Y;
                        b4.i iVar6 = dVarArr5[i7].f11200i;
                        int i20 = i7 + 1;
                        b4.i iVar7 = dVarArr5[i20].f11200i;
                        d[] dVarArr6 = eVar8.Y;
                        b4.i iVar8 = dVarArr6[i7].f11200i;
                        b4.i iVar9 = dVarArr6[i20].f11200i;
                        b4.b bVarR = dVar.r();
                        bVarR.l(f10, f8, f12, iVar6, iVar7, iVar8, iVar9);
                        dVar.d(bVarR);
                    }
                    eVar7 = eVar8;
                    f10 = f12;
                }
                i19++;
                f9 = f9;
                arrayList = arrayList;
            }
        }
        if (eVar3 != null && (eVar3 == eVar4 || z15)) {
            d dVar17 = eVar.Y[i7];
            int i21 = i7 + 1;
            d dVar18 = eVar2.Y[i21];
            d dVar19 = dVar17.f11197f;
            b4.i iVar10 = dVar19 != null ? dVar19.f11200i : null;
            d dVar20 = dVar18.f11197f;
            b4.i iVar11 = dVar20 != null ? dVar20.f11200i : null;
            d dVar21 = eVar3.Y[i7];
            if (eVar4 != null) {
                dVar18 = eVar4.Y[i21];
            }
            if (iVar10 != null && iVar11 != null) {
                dVar.c(dVar21.f11200i, iVar10, dVar21.f(), i12 == 0 ? eVar5.f11235q0 : eVar5.f11237r0, iVar11, dVar18.f11200i, dVar18.f(), 7);
            }
        } else {
            if (!z16 || eVar3 == null) {
                if (z6 && eVar3 != null) {
                    int i22 = cVar.f11179j;
                    boolean z17 = i22 > 0 && cVar.f11178i == i22;
                    e eVar9 = eVar3;
                    e eVar10 = eVar9;
                    while (eVar9 != null) {
                        e eVar11 = eVar9.P0[i6];
                        while (eVar11 != null && eVar11.X() == 8) {
                            eVar11 = eVar11.P0[i6];
                        }
                        if (eVar9 != eVar3 && eVar9 != eVar4 && eVar11 != null) {
                            if (eVar11 == eVar4) {
                                eVar11 = null;
                            }
                            d dVar22 = eVar9.Y[i7];
                            b4.i iVar12 = dVar22.f11200i;
                            d dVar23 = dVar22.f11197f;
                            if (dVar23 != null) {
                                b4.i iVar13 = dVar23.f11200i;
                            }
                            int i23 = i7 + 1;
                            b4.i iVar14 = eVar10.Y[i23].f11200i;
                            int iF2 = dVar22.f();
                            int iF3 = eVar9.Y[i23].f();
                            if (eVar11 != null) {
                                dVar3 = eVar11.Y[i7];
                                iVar = dVar3.f11200i;
                                d dVar24 = dVar3.f11197f;
                                iVar2 = dVar24 != null ? dVar24.f11200i : null;
                            } else {
                                dVar3 = eVar4.Y[i7];
                                iVar = dVar3 != null ? dVar3.f11200i : null;
                                iVar2 = eVar9.Y[i23].f11200i;
                            }
                            if (dVar3 != null) {
                                iF3 += dVar3.f();
                            }
                            int iF4 = iF2 + eVar10.Y[i23].f();
                            int i24 = z17 ? 8 : 4;
                            if (iVar12 != null && iVar14 != null && iVar != null && iVar2 != null) {
                                dVar.c(iVar12, iVar14, iF4, 0.5f, iVar, iVar2, iF3, i24);
                            }
                            eVar11 = eVar11;
                        }
                        if (eVar9.X() != 8) {
                            eVar10 = eVar9;
                        }
                        eVar9 = eVar11;
                    }
                    d dVar25 = eVar3.Y[i7];
                    d dVar26 = eVar.Y[i7].f11197f;
                    int i25 = i7 + 1;
                    d dVar27 = eVar4.Y[i25];
                    d dVar28 = eVar2.Y[i25].f11197f;
                    if (dVar26 == null) {
                        r6 = dVar;
                    } else {
                        if (eVar3 != eVar4) {
                            dVar.e(dVar25.f11200i, dVar26.f11200i, dVar25.f(), 5);
                        } else if (dVar28 != null) {
                            dVar2 = dVar;
                            dVar2.c(dVar25.f11200i, dVar26.f11200i, dVar25.f(), 0.5f, dVar27.f11200i, dVar28.f11200i, dVar27.f(), 5);
                        }
                        r6 = dVar;
                    }
                    if (dVar28 != null && eVar3 != eVar4) {
                        r6.e(dVar27.f11200i, dVar28.f11200i, -dVar27.f(), 5);
                    }
                }
                if ((z16 && !z6) || eVar3 == null || eVar3 == eVar4) {
                    return;
                }
                dVarArr = eVar3.Y;
                d dVar29 = dVarArr[i7];
                if (eVar4 == null) {
                    eVar4 = eVar3;
                }
                i10 = i7 + 1;
                dVar5 = eVar4.Y[i10];
                dVar6 = dVar29.f11197f;
                if (dVar6 != null) {
                    iVar4 = dVar6.f11200i;
                } else {
                    iVar4 = null;
                }
                dVar7 = dVar5.f11197f;
                if (dVar7 != null) {
                    obj = dVar7.f11200i;
                } else {
                    obj = null;
                }
                if (eVar2 != eVar4) {
                    d dVar30 = eVar2.Y[i10].f11197f;
                    obj = dVar30 != null ? dVar30.f11200i : null;
                }
                if (eVar3 == eVar4) {
                    dVar5 = dVarArr[i10];
                }
                if (iVar4 != null || obj == null) {
                }
                r6.c(dVar29.f11200i, iVar4, dVar29.f(), 0.5f, obj, dVar5.f11200i, eVar4.Y[i10].f(), 5);
                return;
            }
            int i26 = cVar.f11179j;
            boolean z18 = i26 > 0 && cVar.f11178i == i26;
            e eVar12 = eVar3;
            e eVar13 = eVar12;
            while (eVar12 != null) {
                e eVar14 = eVar12.P0[i12];
                while (true) {
                    if (eVar14 == null) {
                        i8 = 8;
                        break;
                    }
                    i8 = 8;
                    if (eVar14.X() != 8) {
                        break;
                    } else {
                        eVar14 = eVar14.P0[i12];
                    }
                }
                if (eVar14 != null || eVar12 == eVar4) {
                    d dVar31 = eVar12.Y[i7];
                    b4.i iVar15 = dVar31.f11200i;
                    d dVar32 = dVar31.f11197f;
                    b4.i iVar16 = dVar32 != null ? dVar32.f11200i : null;
                    if (eVar13 != eVar12) {
                        iVar16 = eVar13.Y[i7 + 1].f11200i;
                    } else if (eVar12 == eVar3) {
                        d dVar33 = eVar.Y[i7].f11197f;
                        iVar16 = dVar33 != null ? dVar33.f11200i : null;
                    }
                    int iF5 = dVar31.f();
                    int i27 = i7 + 1;
                    int iF6 = eVar12.Y[i27].f();
                    if (eVar14 != null) {
                        dVar4 = eVar14.Y[i7];
                        iVar3 = dVar4.f11200i;
                    } else {
                        dVar4 = eVar2.Y[i27].f11197f;
                        iVar3 = dVar4 != null ? dVar4.f11200i : null;
                    }
                    b4.i iVar17 = eVar12.Y[i27].f11200i;
                    if (dVar4 != null) {
                        iF6 += dVar4.f();
                    }
                    int iF7 = iF5 + eVar13.Y[i27].f();
                    if (iVar15 == null || iVar16 == null || iVar3 == null || iVar17 == null) {
                        i9 = 8;
                    } else {
                        if (eVar12 == eVar3) {
                            iF7 = eVar3.Y[i7].f();
                        }
                        if (eVar12 == eVar4) {
                            iF6 = eVar4.Y[i27].f();
                        }
                        eVar14 = eVar14;
                        i9 = 8;
                        dVar.c(iVar15, iVar16, iF7, 0.5f, iVar3, iVar17, iF6, z18 ? 8 : 5);
                    }
                    if (eVar12.X() != i9) {
                        eVar13 = eVar12;
                    }
                    i12 = i6;
                    eVar12 = eVar14;
                } else {
                    i9 = i8;
                }
                if (eVar12.X() != i9) {
                    eVar13 = eVar12;
                }
                i12 = i6;
                eVar12 = eVar14;
            }
        }
        r6 = dVar;
        if (z16) {
        }
        dVarArr = eVar3.Y;
        d dVar210 = dVarArr[i7];
        if (eVar4 == null) {
            eVar4 = eVar3;
        }
        i10 = i7 + 1;
        dVar5 = eVar4.Y[i10];
        dVar6 = dVar210.f11197f;
        if (dVar6 != null) {
            iVar4 = dVar6.f11200i;
        } else {
            iVar4 = null;
        }
        dVar7 = dVar5.f11197f;
        if (dVar7 != null) {
            obj = dVar7.f11200i;
        } else {
            obj = null;
        }
        if (eVar2 != eVar4) {
            d dVar34 = eVar2.Y[i10].f11197f;
            obj = dVar34 != null ? dVar34.f11200i : null;
        }
        if (eVar3 == eVar4) {
            dVar5 = dVarArr[i10];
        }
        if (iVar4 != null) {
        }
    }

    public static void b(f fVar, b4.d dVar, ArrayList<e> arrayList, int i6) {
        int i7;
        c[] cVarArr;
        int i8;
        if (i6 == 0) {
            i7 = fVar.f11262g1;
            cVarArr = fVar.f11265j1;
            i8 = 0;
        } else {
            i7 = fVar.f11263h1;
            cVarArr = fVar.f11264i1;
            i8 = 2;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            c cVar = cVarArr[i9];
            cVar.a();
            if (arrayList == null || arrayList.contains(cVar.f11170a)) {
                a(fVar, dVar, i6, i8, cVar);
            }
        }
    }
}
