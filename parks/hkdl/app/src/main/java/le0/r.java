package le0;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class r implements vd0.o {
    private vd0.q d(vd0.c cVar, Map<vd0.e, ?> map) throws vd0.m {
        Map<vd0.e, ?> map2;
        int i;
        Map<vd0.e, ?> map3 = map;
        int iD = cVar.d();
        int iC = cVar.c();
        ce0.a aVar = new ce0.a(iD);
        int i2 = 1;
        boolean z = map3 != null && map3.containsKey(vd0.e.TRY_HARDER);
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
                        aVar.r();
                        if (map3 != null) {
                            vd0.e eVar = vd0.e.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(eVar)) {
                                EnumMap enumMap = new EnumMap(vd0.e.class);
                                enumMap.putAll(map3);
                                enumMap.remove(eVar);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        vd0.q qVarC = c(i8, aVar, map3);
                        if (i9 == i2) {
                            try {
                                qVarC.h(vd0.r.ORIENTATION, 180);
                                vd0.s[] sVarArrE = qVarC.e();
                                if (sVarArrE != null) {
                                    i = i2;
                                    float f = iD;
                                    try {
                                        map2 = map3;
                                        try {
                                            try {
                                                sVarArrE[0] = new vd0.s((f - sVarArrE[0].c()) - 1.0f, sVarArrE[0].d());
                                                sVarArrE[i] = new vd0.s((f - sVarArrE[i].c()) - 1.0f, sVarArrE[i].d());
                                            } catch (vd0.p unused) {
                                                continue;
                                                i9++;
                                                map3 = map2;
                                                i2 = i;
                                                iD = iD;
                                            }
                                        } catch (vd0.p unused2) {
                                            i9++;
                                            map3 = map2;
                                            i2 = i;
                                            iD = iD;
                                        }
                                    } catch (vd0.p unused3) {
                                        map2 = map3;
                                    }
                                }
                            } catch (vd0.p unused4) {
                                map2 = map3;
                                i = i2;
                            }
                        }
                        return qVarC;
                    } catch (vd0.p unused5) {
                        map2 = map3;
                        i = i2;
                    }
                }
            } catch (vd0.m unused6) {
            }
            i5 = i6;
            i2 = i2;
            iD = iD;
        }
        throw vd0.m.a();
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
        float f5 = 0.0f;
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

    protected static void f(ce0.a aVar, int i, int[] iArr) throws vd0.m {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iM = aVar.m();
        if (i >= iM) {
            throw vd0.m.a();
        }
        boolean z = !aVar.h(i);
        while (i < iM) {
            if (aVar.h(i) != z) {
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
            if (i2 != length - 1 || i != iM) {
                throw vd0.m.a();
            }
        }
    }

    protected static void g(ce0.a aVar, int i, int[] iArr) throws vd0.m {
        int length = iArr.length;
        boolean zH = aVar.h(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.h(i) != zH) {
                length--;
                zH = !zH;
            }
        }
        if (length >= 0) {
            throw vd0.m.a();
        }
        f(aVar, i + 1, iArr);
    }

    @Override // vd0.o
    public vd0.q a(vd0.c cVar, Map<vd0.e, ?> map) throws vd0.h, vd0.m {
        try {
            return d(cVar, map);
        } catch (vd0.m e) {
            if (map == null || !map.containsKey(vd0.e.TRY_HARDER) || !cVar.e()) {
                throw e;
            }
            vd0.c cVarF = cVar.f();
            vd0.q qVarD = d(cVarF, map);
            Map<vd0.r, Object> mapD = qVarD.d();
            int iIntValue = 270;
            if (mapD != null) {
                vd0.r rVar = vd0.r.ORIENTATION;
                if (mapD.containsKey(rVar)) {
                    iIntValue = (((Integer) mapD.get(rVar)).intValue() + 270) % 360;
                }
            }
            qVarD.h(vd0.r.ORIENTATION, Integer.valueOf(iIntValue));
            vd0.s[] sVarArrE = qVarD.e();
            if (sVarArrE != null) {
                int iC = cVarF.c();
                for (int i = 0; i < sVarArrE.length; i++) {
                    sVarArrE[i] = new vd0.s((iC - sVarArrE[i].d()) - 1.0f, sVarArrE[i].c());
                }
            }
            return qVarD;
        }
    }

    @Override // vd0.o
    public vd0.q b(vd0.c cVar) throws vd0.h, vd0.m {
        return a(cVar, null);
    }

    public abstract vd0.q c(int i, ce0.a aVar, Map<vd0.e, ?> map) throws vd0.h, vd0.d, vd0.m;

    @Override // vd0.o
    public void reset() {
    }
}
