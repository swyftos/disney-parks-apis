package ze0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
public abstract class r implements com.google.zxing.p {
    private com.google.zxing.r d(com.google.zxing.c cVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m {
        Map<com.google.zxing.e, ?> map2;
        int i;
        Map<com.google.zxing.e, ?> map3 = map;
        int iD = cVar.d();
        int iC = cVar.c();
        qe0.a aVar = new qe0.a(iD);
        int i2 = 1;
        boolean z = map3 != null && map3.containsKey(com.google.zxing.e.TRY_HARDER);
        int iMax = Math.max(1, iC >> (z ? 8 : 5));
        int i3 = z ? iC : 15;
        int i4 = iC / 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if ((i5 & 1) != 0) {
                i7 = -i7;
            }
            int i8 = (i7 * iMax) + i4;
            if (i8 < 0 || i8 >= iC) {
                break;
            }
            try {
                aVar = cVar.b(i8, aVar);
                int i9 = 0;
                while (i9 < 2) {
                    if (i9 == i2) {
                        aVar.p();
                        if (map3 != null) {
                            com.google.zxing.e eVar = com.google.zxing.e.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(eVar)) {
                                EnumMap enumMap = new EnumMap(com.google.zxing.e.class);
                                enumMap.putAll(map3);
                                enumMap.remove(eVar);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        com.google.zxing.r rVarC = c(i8, aVar, map3);
                        if (i9 == i2) {
                            try {
                                rVarC.i(com.google.zxing.s.ORIENTATION, 180);
                                com.google.zxing.t[] tVarArrE = rVarC.e();
                                if (tVarArrE != null) {
                                    i = i2;
                                    float f = iD;
                                    try {
                                        map2 = map3;
                                        try {
                                            try {
                                                tVarArrE[0] = new com.google.zxing.t((f - tVarArrE[0].c()) - 1.0f, tVarArrE[0].d());
                                                tVarArrE[i] = new com.google.zxing.t((f - tVarArrE[i].c()) - 1.0f, tVarArrE[i].d());
                                            } catch (com.google.zxing.q unused) {
                                                continue;
                                                i9++;
                                                map3 = map2;
                                                i2 = i;
                                                iD = iD;
                                            }
                                        } catch (com.google.zxing.q unused2) {
                                            i9++;
                                            map3 = map2;
                                            i2 = i;
                                            iD = iD;
                                        }
                                    } catch (com.google.zxing.q unused3) {
                                        map2 = map3;
                                    }
                                }
                            } catch (com.google.zxing.q unused4) {
                                map2 = map3;
                                i = i2;
                            }
                        }
                        return rVarC;
                    } catch (com.google.zxing.q unused5) {
                        map2 = map3;
                        i = i2;
                    }
                }
            } catch (com.google.zxing.m unused6) {
            }
            i5 = i6;
            i2 = i2;
            iD = iD;
        }
        throw com.google.zxing.m.a();
    }

    protected static float e(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f6 = iArr2[i4] * f3;
            float f7 = i5;
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    protected static void f(qe0.a aVar, int i, int[] iArr) throws com.google.zxing.m {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iK = aVar.k();
        if (i >= iK) {
            throw com.google.zxing.m.a();
        }
        boolean z = !aVar.g(i);
        while (i < iK) {
            if (aVar.g(i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                i2++;
                if (i2 == length) {
                    break;
                }
                iArr[i2] = 1;
                z = !z;
            }
            i++;
        }
        if (i2 != length) {
            if (i2 != length - 1 || i != iK) {
                throw com.google.zxing.m.a();
            }
        }
    }

    protected static void g(qe0.a aVar, int i, int[] iArr) throws com.google.zxing.m {
        int length = iArr.length;
        boolean zG = aVar.g(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.g(i) != zG) {
                length--;
                zG = !zG;
            }
        }
        if (length >= 0) {
            throw com.google.zxing.m.a();
        }
        f(aVar, i + 1, iArr);
    }

    @Override // com.google.zxing.p
    public com.google.zxing.r a(com.google.zxing.c cVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.h {
        try {
            return d(cVar, map);
        } catch (com.google.zxing.m e) {
            if (map == null || !map.containsKey(com.google.zxing.e.TRY_HARDER) || !cVar.e()) {
                throw e;
            }
            com.google.zxing.c cVarF = cVar.f();
            com.google.zxing.r rVarD = d(cVarF, map);
            Map<com.google.zxing.s, Object> mapD = rVarD.d();
            int iIntValue = 270;
            if (mapD != null) {
                com.google.zxing.s sVar = com.google.zxing.s.ORIENTATION;
                if (mapD.containsKey(sVar)) {
                    iIntValue = (((Integer) mapD.get(sVar)).intValue() + 270) % 360;
                }
            }
            rVarD.i(com.google.zxing.s.ORIENTATION, Integer.valueOf(iIntValue));
            com.google.zxing.t[] tVarArrE = rVarD.e();
            if (tVarArrE != null) {
                int iC = cVarF.c();
                for (int i = 0; i < tVarArrE.length; i++) {
                    tVarArrE[i] = new com.google.zxing.t((iC - tVarArrE[i].d()) - 1.0f, tVarArrE[i].c());
                }
            }
            return rVarD;
        }
    }

    @Override // com.google.zxing.p
    public com.google.zxing.r b(com.google.zxing.c cVar) throws com.google.zxing.m, com.google.zxing.h {
        return a(cVar, null);
    }

    public abstract com.google.zxing.r c(int i, qe0.a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.d, com.google.zxing.h;

    @Override // com.google.zxing.p
    public void reset() {
    }
}
