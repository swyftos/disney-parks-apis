package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D {
    public static InterfaceC2769q a(String str, C2685f c2685f, C1 c10, List list) {
        byte b10;
        double dA;
        String strA;
        double d10;
        C2685f c2685f2;
        switch (str) {
            case "toString":
                b10 = 18;
                break;
            case "concat":
                b10 = 0;
                break;
            case "filter":
                b10 = 2;
                break;
            case "reduce":
                b10 = 10;
                break;
            case "splice":
                b10 = 17;
                break;
            case "forEach":
                b10 = 3;
                break;
            case "lastIndexOf":
                b10 = 6;
                break;
            case "unshift":
                b10 = 19;
                break;
            case "map":
                b10 = 7;
                break;
            case "pop":
                b10 = 8;
                break;
            case "join":
                b10 = 5;
                break;
            case "push":
                b10 = 9;
                break;
            case "some":
                b10 = 15;
                break;
            case "sort":
                b10 = 16;
                break;
            case "every":
                b10 = 1;
                break;
            case "shift":
                b10 = 13;
                break;
            case "slice":
                b10 = 14;
                break;
            case "reduceRight":
                b10 = 11;
                break;
            case "reverse":
                b10 = 12;
                break;
            case "indexOf":
                b10 = 4;
                break;
            default:
                b10 = -1;
                break;
        }
        AbstractC2717j abstractC2717j = null;
        switch (b10) {
            case 0:
                InterfaceC2769q interfaceC2769qD = c2685f.d();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) it.next());
                        if (interfaceC2769qB instanceof C2701h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        C2685f c2685f3 = (C2685f) interfaceC2769qD;
                        int iS = c2685f3.s();
                        if (interfaceC2769qB instanceof C2685f) {
                            C2685f c2685f4 = (C2685f) interfaceC2769qB;
                            Iterator itV = c2685f4.v();
                            while (itV.hasNext()) {
                                Integer num = (Integer) itV.next();
                                c2685f3.C(num.intValue() + iS, c2685f4.t(num.intValue()));
                            }
                        } else {
                            c2685f3.C(iS, interfaceC2769qB);
                        }
                    }
                }
                return interfaceC2769qD;
            case 1:
                C2672d2.h("every", 1, list);
                InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(0));
                if (!(interfaceC2769qB2 instanceof C2762p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c2685f.s() == 0) {
                    return InterfaceC2769q.f27562S;
                }
                return b(c2685f, c10, (C2762p) interfaceC2769qB2, Boolean.FALSE, Boolean.TRUE).s() != c2685f.s() ? InterfaceC2769q.f27563T : InterfaceC2769q.f27562S;
            case 2:
                C2672d2.h("filter", 1, list);
                InterfaceC2769q interfaceC2769qB3 = c10.b((InterfaceC2769q) list.get(0));
                if (!(interfaceC2769qB3 instanceof C2762p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c2685f.r() == 0) {
                    return new C2685f();
                }
                InterfaceC2769q interfaceC2769qD2 = c2685f.d();
                C2685f c2685fB = b(c2685f, c10, (C2762p) interfaceC2769qB3, null, Boolean.TRUE);
                C2685f c2685f5 = new C2685f();
                Iterator itV2 = c2685fB.v();
                while (itV2.hasNext()) {
                    c2685f5.C(c2685f5.s(), ((C2685f) interfaceC2769qD2).t(((Integer) itV2.next()).intValue()));
                }
                return c2685f5;
            case 3:
                C2672d2.h("forEach", 1, list);
                InterfaceC2769q interfaceC2769qB4 = c10.b((InterfaceC2769q) list.get(0));
                if (!(interfaceC2769qB4 instanceof C2762p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c2685f.r() == 0) {
                    return InterfaceC2769q.f27557N;
                }
                b(c2685f, c10, (C2762p) interfaceC2769qB4, null, null);
                return InterfaceC2769q.f27557N;
            case 4:
                C2672d2.j("indexOf", 2, list);
                InterfaceC2769q interfaceC2769qB5 = InterfaceC2769q.f27557N;
                if (!list.isEmpty()) {
                    interfaceC2769qB5 = c10.b((InterfaceC2769q) list.get(0));
                }
                if (list.size() > 1) {
                    dA = C2672d2.a(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue());
                    if (dA >= c2685f.s()) {
                        return new C2709i(Double.valueOf(-1.0d));
                    }
                    if (dA < 0.0d) {
                        dA += (double) c2685f.s();
                    }
                } else {
                    dA = 0.0d;
                }
                Iterator itV3 = c2685f.v();
                while (itV3.hasNext()) {
                    int iIntValue = ((Integer) itV3.next()).intValue();
                    double d11 = iIntValue;
                    if (d11 >= dA && C2672d2.l(c2685f.t(iIntValue), interfaceC2769qB5)) {
                        return new C2709i(Double.valueOf(d11));
                    }
                }
                return new C2709i(Double.valueOf(-1.0d));
            case 5:
                C2672d2.j("join", 1, list);
                if (c2685f.s() == 0) {
                    return InterfaceC2769q.f27564U;
                }
                if (list.isEmpty()) {
                    strA = ",";
                } else {
                    InterfaceC2769q interfaceC2769qB6 = c10.b((InterfaceC2769q) list.get(0));
                    strA = ((interfaceC2769qB6 instanceof C2755o) || (interfaceC2769qB6 instanceof C2803v)) ? "" : interfaceC2769qB6.a();
                }
                return new C2796u(c2685f.u(strA));
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                C2672d2.j("lastIndexOf", 2, list);
                InterfaceC2769q interfaceC2769qB7 = InterfaceC2769q.f27557N;
                if (!list.isEmpty()) {
                    interfaceC2769qB7 = c10.b((InterfaceC2769q) list.get(0));
                }
                double dS = c2685f.s() - 1;
                if (list.size() > 1) {
                    InterfaceC2769q interfaceC2769qB8 = c10.b((InterfaceC2769q) list.get(1));
                    dS = Double.isNaN(interfaceC2769qB8.b().doubleValue()) ? c2685f.s() - 1 : C2672d2.a(interfaceC2769qB8.b().doubleValue());
                    d10 = 0.0d;
                    if (dS < 0.0d) {
                        dS += (double) c2685f.s();
                    }
                } else {
                    d10 = 0.0d;
                }
                if (dS < d10) {
                    return new C2709i(Double.valueOf(-1.0d));
                }
                for (int iMin = (int) Math.min(c2685f.s(), dS); iMin >= 0; iMin--) {
                    if (c2685f.D(iMin) && C2672d2.l(c2685f.t(iMin), interfaceC2769qB7)) {
                        return new C2709i(Double.valueOf(iMin));
                    }
                }
                return new C2709i(Double.valueOf(-1.0d));
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                C2672d2.h("map", 1, list);
                InterfaceC2769q interfaceC2769qB9 = c10.b((InterfaceC2769q) list.get(0));
                if (interfaceC2769qB9 instanceof C2762p) {
                    return c2685f.s() == 0 ? new C2685f() : b(c2685f, c10, (C2762p) interfaceC2769qB9, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                C2672d2.h("pop", 0, list);
                int iS2 = c2685f.s();
                if (iS2 == 0) {
                    return InterfaceC2769q.f27557N;
                }
                int i10 = iS2 - 1;
                InterfaceC2769q interfaceC2769qT = c2685f.t(i10);
                c2685f.B(i10);
                return interfaceC2769qT;
            case 9:
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c2685f.C(c2685f.s(), c10.b((InterfaceC2769q) it2.next()));
                    }
                }
                return new C2709i(Double.valueOf(c2685f.s()));
            case 10:
                return c(c2685f, c10, list, true);
            case 11:
                return c(c2685f, c10, list, false);
            case 12:
                C2672d2.h("reverse", 0, list);
                int iS3 = c2685f.s();
                if (iS3 != 0) {
                    for (int i11 = 0; i11 < iS3 / 2; i11++) {
                        if (c2685f.D(i11)) {
                            InterfaceC2769q interfaceC2769qT2 = c2685f.t(i11);
                            c2685f.C(i11, null);
                            int i12 = (iS3 - 1) - i11;
                            if (c2685f.D(i12)) {
                                c2685f.C(i11, c2685f.t(i12));
                            }
                            c2685f.C(i12, interfaceC2769qT2);
                        }
                    }
                }
                return c2685f;
            case 13:
                C2672d2.h("shift", 0, list);
                if (c2685f.s() == 0) {
                    return InterfaceC2769q.f27557N;
                }
                InterfaceC2769q interfaceC2769qT3 = c2685f.t(0);
                c2685f.B(0);
                return interfaceC2769qT3;
            case 14:
                C2672d2.j("slice", 2, list);
                if (list.isEmpty()) {
                    return c2685f.d();
                }
                double dS2 = c2685f.s();
                double dA2 = C2672d2.a(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue());
                double dMax = dA2 < 0.0d ? Math.max(dA2 + dS2, 0.0d) : Math.min(dA2, dS2);
                if (list.size() == 2) {
                    double dA3 = C2672d2.a(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue());
                    dS2 = dA3 < 0.0d ? Math.max(dS2 + dA3, 0.0d) : Math.min(dS2, dA3);
                }
                C2685f c2685f6 = new C2685f();
                for (int i13 = (int) dMax; i13 < dS2; i13++) {
                    c2685f6.C(c2685f6.s(), c2685f.t(i13));
                }
                return c2685f6;
            case 15:
                C2672d2.h("some", 1, list);
                InterfaceC2769q interfaceC2769qB10 = c10.b((InterfaceC2769q) list.get(0));
                if (!(interfaceC2769qB10 instanceof AbstractC2717j)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c2685f.s() == 0) {
                    return InterfaceC2769q.f27563T;
                }
                AbstractC2717j abstractC2717j2 = (AbstractC2717j) interfaceC2769qB10;
                Iterator itV4 = c2685f.v();
                while (itV4.hasNext()) {
                    int iIntValue2 = ((Integer) itV4.next()).intValue();
                    if (c2685f.D(iIntValue2) && abstractC2717j2.c(c10, Arrays.asList(c2685f.t(iIntValue2), new C2709i(Double.valueOf(iIntValue2)), c2685f)).h().booleanValue()) {
                        return InterfaceC2769q.f27562S;
                    }
                }
                return InterfaceC2769q.f27563T;
            case 16:
                C2672d2.j("sort", 1, list);
                if (c2685f.s() >= 2) {
                    List listW = c2685f.w();
                    if (!list.isEmpty()) {
                        InterfaceC2769q interfaceC2769qB11 = c10.b((InterfaceC2769q) list.get(0));
                        if (!(interfaceC2769qB11 instanceof AbstractC2717j)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        abstractC2717j = (AbstractC2717j) interfaceC2769qB11;
                    }
                    Collections.sort(listW, new C(abstractC2717j, c10));
                    c2685f.x();
                    Iterator it3 = listW.iterator();
                    int i14 = 0;
                    while (it3.hasNext()) {
                        c2685f.C(i14, (InterfaceC2769q) it3.next());
                        i14++;
                    }
                }
                return c2685f;
            case 17:
                if (list.isEmpty()) {
                    return new C2685f();
                }
                int iA = (int) C2672d2.a(c10.b((InterfaceC2769q) list.get(0)).b().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + c2685f.s());
                } else if (iA > c2685f.s()) {
                    iA = c2685f.s();
                }
                int iS4 = c2685f.s();
                C2685f c2685f7 = new C2685f();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) C2672d2.a(c10.b((InterfaceC2769q) list.get(1)).b().doubleValue()));
                    if (iMax > 0) {
                        for (int i15 = iA; i15 < Math.min(iS4, iA + iMax); i15++) {
                            c2685f7.C(c2685f7.s(), c2685f.t(iA));
                            c2685f.B(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i16 = 2; i16 < list.size(); i16++) {
                            InterfaceC2769q interfaceC2769qB12 = c10.b((InterfaceC2769q) list.get(i16));
                            if (interfaceC2769qB12 instanceof C2701h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            c2685f.y((iA + i16) - 2, interfaceC2769qB12);
                        }
                    }
                } else {
                    while (iA < iS4) {
                        c2685f7.C(c2685f7.s(), c2685f.t(iA));
                        c2685f.C(iA, null);
                        iA++;
                    }
                }
                return c2685f7;
            case 18:
                C2672d2.h("toString", 0, list);
                return new C2796u(c2685f.u(","));
            case 19:
                if (list.isEmpty()) {
                    c2685f2 = c2685f;
                } else {
                    C2685f c2685f8 = new C2685f();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        InterfaceC2769q interfaceC2769qB13 = c10.b((InterfaceC2769q) it4.next());
                        if (interfaceC2769qB13 instanceof C2701h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        c2685f8.C(c2685f8.s(), interfaceC2769qB13);
                    }
                    int iS5 = c2685f8.s();
                    Iterator itV5 = c2685f.v();
                    while (itV5.hasNext()) {
                        Integer num2 = (Integer) itV5.next();
                        c2685f8.C(num2.intValue() + iS5, c2685f.t(num2.intValue()));
                    }
                    c2685f2 = c2685f;
                    c2685f2.x();
                    Iterator itV6 = c2685f8.v();
                    while (itV6.hasNext()) {
                        Integer num3 = (Integer) itV6.next();
                        c2685f2.C(num3.intValue(), c2685f8.t(num3.intValue()));
                    }
                }
                return new C2709i(Double.valueOf(c2685f2.s()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static C2685f b(C2685f c2685f, C1 c10, AbstractC2717j abstractC2717j, Boolean bool, Boolean bool2) {
        C2685f c2685f2 = new C2685f();
        Iterator itV = c2685f.v();
        while (itV.hasNext()) {
            int iIntValue = ((Integer) itV.next()).intValue();
            if (c2685f.D(iIntValue)) {
                InterfaceC2769q interfaceC2769qC = abstractC2717j.c(c10, Arrays.asList(c2685f.t(iIntValue), new C2709i(Double.valueOf(iIntValue)), c2685f));
                if (interfaceC2769qC.h().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC2769qC.h().equals(bool2)) {
                    c2685f2.C(iIntValue, interfaceC2769qC);
                }
            }
        }
        return c2685f2;
    }

    private static InterfaceC2769q c(C2685f c2685f, C1 c10, List list, boolean z10) {
        InterfaceC2769q interfaceC2769qC;
        C2672d2.i("reduce", 1, list);
        C2672d2.j("reduce", 2, list);
        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
        if (!(interfaceC2769qB instanceof AbstractC2717j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC2769qC = c10.b((InterfaceC2769q) list.get(1));
            if (interfaceC2769qC instanceof C2701h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c2685f.s() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC2769qC = null;
        }
        AbstractC2717j abstractC2717j = (AbstractC2717j) interfaceC2769qB;
        int iS = c2685f.s();
        int i10 = z10 ? 0 : iS - 1;
        int i11 = z10 ? iS - 1 : 0;
        int i12 = true == z10 ? 1 : -1;
        if (interfaceC2769qC == null) {
            interfaceC2769qC = c2685f.t(i10);
            i10 += i12;
        }
        while ((i11 - i10) * i12 >= 0) {
            if (c2685f.D(i10)) {
                interfaceC2769qC = abstractC2717j.c(c10, Arrays.asList(interfaceC2769qC, c2685f.t(i10), new C2709i(Double.valueOf(i10)), c2685f));
                if (interfaceC2769qC instanceof C2701h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i10 += i12;
            } else {
                i10 += i12;
            }
        }
        return interfaceC2769qC;
    }
}
