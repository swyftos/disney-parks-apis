package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D {
    public static InterfaceC0980q a(String str, C0896f c0896f, C1 c1, List list) {
        byte b;
        double dA;
        String strA;
        double d;
        C0896f c0896f2;
        switch (str) {
            case "toString":
                b = 18;
                break;
            case "concat":
                b = 0;
                break;
            case "filter":
                b = 2;
                break;
            case "reduce":
                b = 10;
                break;
            case "splice":
                b = 17;
                break;
            case "forEach":
                b = 3;
                break;
            case "lastIndexOf":
                b = 6;
                break;
            case "unshift":
                b = 19;
                break;
            case "map":
                b = 7;
                break;
            case "pop":
                b = 8;
                break;
            case "join":
                b = 5;
                break;
            case "push":
                b = 9;
                break;
            case "some":
                b = 15;
                break;
            case "sort":
                b = 16;
                break;
            case "every":
                b = 1;
                break;
            case "shift":
                b = 13;
                break;
            case "slice":
                b = 14;
                break;
            case "reduceRight":
                b = 11;
                break;
            case "reverse":
                b = 12;
                break;
            case "indexOf":
                b = 4;
                break;
            default:
                b = -1;
                break;
        }
        AbstractC0928j abstractC0928j = null;
        switch (b) {
            case 0:
                InterfaceC0980q interfaceC0980qD = c0896f.d();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) it.next());
                        if (interfaceC0980qB instanceof C0912h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        C0896f c0896f3 = (C0896f) interfaceC0980qD;
                        int iS = c0896f3.s();
                        if (interfaceC0980qB instanceof C0896f) {
                            C0896f c0896f4 = (C0896f) interfaceC0980qB;
                            Iterator itV = c0896f4.v();
                            while (itV.hasNext()) {
                                Integer num = (Integer) itV.next();
                                c0896f3.C(num.intValue() + iS, c0896f4.t(num.intValue()));
                            }
                        } else {
                            c0896f3.C(iS, interfaceC0980qB);
                        }
                    }
                }
                return interfaceC0980qD;
            case 1:
                C0883d2.h("every", 1, list);
                InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(0));
                if (!(interfaceC0980qB2 instanceof C0973p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0896f.s() == 0) {
                    return InterfaceC0980q.S;
                }
                return b(c0896f, c1, (C0973p) interfaceC0980qB2, Boolean.FALSE, Boolean.TRUE).s() != c0896f.s() ? InterfaceC0980q.T : InterfaceC0980q.S;
            case 2:
                C0883d2.h("filter", 1, list);
                InterfaceC0980q interfaceC0980qB3 = c1.b((InterfaceC0980q) list.get(0));
                if (!(interfaceC0980qB3 instanceof C0973p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0896f.r() == 0) {
                    return new C0896f();
                }
                InterfaceC0980q interfaceC0980qD2 = c0896f.d();
                C0896f c0896fB = b(c0896f, c1, (C0973p) interfaceC0980qB3, null, Boolean.TRUE);
                C0896f c0896f5 = new C0896f();
                Iterator itV2 = c0896fB.v();
                while (itV2.hasNext()) {
                    c0896f5.C(c0896f5.s(), ((C0896f) interfaceC0980qD2).t(((Integer) itV2.next()).intValue()));
                }
                return c0896f5;
            case 3:
                C0883d2.h("forEach", 1, list);
                InterfaceC0980q interfaceC0980qB4 = c1.b((InterfaceC0980q) list.get(0));
                if (!(interfaceC0980qB4 instanceof C0973p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0896f.r() == 0) {
                    return InterfaceC0980q.N;
                }
                b(c0896f, c1, (C0973p) interfaceC0980qB4, null, null);
                return InterfaceC0980q.N;
            case 4:
                C0883d2.j("indexOf", 2, list);
                InterfaceC0980q interfaceC0980qB5 = InterfaceC0980q.N;
                if (!list.isEmpty()) {
                    interfaceC0980qB5 = c1.b((InterfaceC0980q) list.get(0));
                }
                if (list.size() > 1) {
                    dA = C0883d2.a(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue());
                    if (dA >= c0896f.s()) {
                        return new C0920i(Double.valueOf(-1.0d));
                    }
                    if (dA < 0.0d) {
                        dA += (double) c0896f.s();
                    }
                } else {
                    dA = 0.0d;
                }
                Iterator itV3 = c0896f.v();
                while (itV3.hasNext()) {
                    int iIntValue = ((Integer) itV3.next()).intValue();
                    double d2 = iIntValue;
                    if (d2 >= dA && C0883d2.l(c0896f.t(iIntValue), interfaceC0980qB5)) {
                        return new C0920i(Double.valueOf(d2));
                    }
                }
                return new C0920i(Double.valueOf(-1.0d));
            case 5:
                C0883d2.j("join", 1, list);
                if (c0896f.s() == 0) {
                    return InterfaceC0980q.U;
                }
                if (list.isEmpty()) {
                    strA = ",";
                } else {
                    InterfaceC0980q interfaceC0980qB6 = c1.b((InterfaceC0980q) list.get(0));
                    strA = ((interfaceC0980qB6 instanceof C0966o) || (interfaceC0980qB6 instanceof C1014v)) ? "" : interfaceC0980qB6.a();
                }
                return new C1007u(c0896f.u(strA));
            case 6:
                C0883d2.j("lastIndexOf", 2, list);
                InterfaceC0980q interfaceC0980qB7 = InterfaceC0980q.N;
                if (!list.isEmpty()) {
                    interfaceC0980qB7 = c1.b((InterfaceC0980q) list.get(0));
                }
                double dS = c0896f.s() - 1;
                if (list.size() > 1) {
                    InterfaceC0980q interfaceC0980qB8 = c1.b((InterfaceC0980q) list.get(1));
                    dS = Double.isNaN(interfaceC0980qB8.b().doubleValue()) ? c0896f.s() - 1 : C0883d2.a(interfaceC0980qB8.b().doubleValue());
                    d = 0.0d;
                    if (dS < 0.0d) {
                        dS += (double) c0896f.s();
                    }
                } else {
                    d = 0.0d;
                }
                if (dS < d) {
                    return new C0920i(Double.valueOf(-1.0d));
                }
                for (int iMin = (int) Math.min(c0896f.s(), dS); iMin >= 0; iMin--) {
                    if (c0896f.D(iMin) && C0883d2.l(c0896f.t(iMin), interfaceC0980qB7)) {
                        return new C0920i(Double.valueOf(iMin));
                    }
                }
                return new C0920i(Double.valueOf(-1.0d));
            case 7:
                C0883d2.h("map", 1, list);
                InterfaceC0980q interfaceC0980qB9 = c1.b((InterfaceC0980q) list.get(0));
                if (interfaceC0980qB9 instanceof C0973p) {
                    return c0896f.s() == 0 ? new C0896f() : b(c0896f, c1, (C0973p) interfaceC0980qB9, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 8:
                C0883d2.h("pop", 0, list);
                int iS2 = c0896f.s();
                if (iS2 == 0) {
                    return InterfaceC0980q.N;
                }
                int i = iS2 - 1;
                InterfaceC0980q interfaceC0980qT = c0896f.t(i);
                c0896f.z(i);
                return interfaceC0980qT;
            case 9:
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c0896f.C(c0896f.s(), c1.b((InterfaceC0980q) it2.next()));
                    }
                }
                return new C0920i(Double.valueOf(c0896f.s()));
            case 10:
                return c(c0896f, c1, list, true);
            case 11:
                return c(c0896f, c1, list, false);
            case 12:
                C0883d2.h("reverse", 0, list);
                int iS3 = c0896f.s();
                if (iS3 != 0) {
                    for (int i2 = 0; i2 < iS3 / 2; i2++) {
                        if (c0896f.D(i2)) {
                            InterfaceC0980q interfaceC0980qT2 = c0896f.t(i2);
                            c0896f.C(i2, null);
                            int i3 = (iS3 - 1) - i2;
                            if (c0896f.D(i3)) {
                                c0896f.C(i2, c0896f.t(i3));
                            }
                            c0896f.C(i3, interfaceC0980qT2);
                        }
                    }
                }
                return c0896f;
            case 13:
                C0883d2.h("shift", 0, list);
                if (c0896f.s() == 0) {
                    return InterfaceC0980q.N;
                }
                InterfaceC0980q interfaceC0980qT3 = c0896f.t(0);
                c0896f.z(0);
                return interfaceC0980qT3;
            case 14:
                C0883d2.j("slice", 2, list);
                if (list.isEmpty()) {
                    return c0896f.d();
                }
                double dS2 = c0896f.s();
                double dA2 = C0883d2.a(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue());
                double dMax = dA2 < 0.0d ? Math.max(dA2 + dS2, 0.0d) : Math.min(dA2, dS2);
                if (list.size() == 2) {
                    double dA3 = C0883d2.a(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue());
                    dS2 = dA3 < 0.0d ? Math.max(dS2 + dA3, 0.0d) : Math.min(dS2, dA3);
                }
                C0896f c0896f6 = new C0896f();
                for (int i4 = (int) dMax; i4 < dS2; i4++) {
                    c0896f6.C(c0896f6.s(), c0896f.t(i4));
                }
                return c0896f6;
            case 15:
                C0883d2.h("some", 1, list);
                InterfaceC0980q interfaceC0980qB10 = c1.b((InterfaceC0980q) list.get(0));
                if (!(interfaceC0980qB10 instanceof AbstractC0928j)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0896f.s() == 0) {
                    return InterfaceC0980q.T;
                }
                AbstractC0928j abstractC0928j2 = (AbstractC0928j) interfaceC0980qB10;
                Iterator itV4 = c0896f.v();
                while (itV4.hasNext()) {
                    int iIntValue2 = ((Integer) itV4.next()).intValue();
                    if (c0896f.D(iIntValue2) && abstractC0928j2.c(c1, Arrays.asList(c0896f.t(iIntValue2), new C0920i(Double.valueOf(iIntValue2)), c0896f)).h().booleanValue()) {
                        return InterfaceC0980q.S;
                    }
                }
                return InterfaceC0980q.T;
            case 16:
                C0883d2.j("sort", 1, list);
                if (c0896f.s() >= 2) {
                    List listW = c0896f.w();
                    if (!list.isEmpty()) {
                        InterfaceC0980q interfaceC0980qB11 = c1.b((InterfaceC0980q) list.get(0));
                        if (!(interfaceC0980qB11 instanceof AbstractC0928j)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        abstractC0928j = (AbstractC0928j) interfaceC0980qB11;
                    }
                    Collections.sort(listW, new C(abstractC0928j, c1));
                    c0896f.x();
                    Iterator it3 = listW.iterator();
                    int i9 = 0;
                    while (it3.hasNext()) {
                        c0896f.C(i9, (InterfaceC0980q) it3.next());
                        i9++;
                    }
                }
                return c0896f;
            case 17:
                if (list.isEmpty()) {
                    return new C0896f();
                }
                int iA = (int) C0883d2.a(c1.b((InterfaceC0980q) list.get(0)).b().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + c0896f.s());
                } else if (iA > c0896f.s()) {
                    iA = c0896f.s();
                }
                int iS4 = c0896f.s();
                C0896f c0896f7 = new C0896f();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) C0883d2.a(c1.b((InterfaceC0980q) list.get(1)).b().doubleValue()));
                    if (iMax > 0) {
                        for (int i10 = iA; i10 < Math.min(iS4, iA + iMax); i10++) {
                            c0896f7.C(c0896f7.s(), c0896f.t(iA));
                            c0896f.z(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i11 = 2; i11 < list.size(); i11++) {
                            InterfaceC0980q interfaceC0980qB12 = c1.b((InterfaceC0980q) list.get(i11));
                            if (interfaceC0980qB12 instanceof C0912h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            c0896f.y((iA + i11) - 2, interfaceC0980qB12);
                        }
                    }
                } else {
                    while (iA < iS4) {
                        c0896f7.C(c0896f7.s(), c0896f.t(iA));
                        c0896f.C(iA, null);
                        iA++;
                    }
                }
                return c0896f7;
            case 18:
                C0883d2.h("toString", 0, list);
                return new C1007u(c0896f.u(","));
            case 19:
                if (list.isEmpty()) {
                    c0896f2 = c0896f;
                } else {
                    C0896f c0896f8 = new C0896f();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        InterfaceC0980q interfaceC0980qB13 = c1.b((InterfaceC0980q) it4.next());
                        if (interfaceC0980qB13 instanceof C0912h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        c0896f8.C(c0896f8.s(), interfaceC0980qB13);
                    }
                    int iS5 = c0896f8.s();
                    Iterator itV5 = c0896f.v();
                    while (itV5.hasNext()) {
                        Integer num2 = (Integer) itV5.next();
                        c0896f8.C(num2.intValue() + iS5, c0896f.t(num2.intValue()));
                    }
                    c0896f2 = c0896f;
                    c0896f2.x();
                    Iterator itV6 = c0896f8.v();
                    while (itV6.hasNext()) {
                        Integer num3 = (Integer) itV6.next();
                        c0896f2.C(num3.intValue(), c0896f8.t(num3.intValue()));
                    }
                }
                return new C0920i(Double.valueOf(c0896f2.s()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static C0896f b(C0896f c0896f, C1 c1, AbstractC0928j abstractC0928j, Boolean bool, Boolean bool2) {
        C0896f c0896f2 = new C0896f();
        Iterator itV = c0896f.v();
        while (itV.hasNext()) {
            int iIntValue = ((Integer) itV.next()).intValue();
            if (c0896f.D(iIntValue)) {
                InterfaceC0980q interfaceC0980qC = abstractC0928j.c(c1, Arrays.asList(c0896f.t(iIntValue), new C0920i(Double.valueOf(iIntValue)), c0896f));
                if (interfaceC0980qC.h().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC0980qC.h().equals(bool2)) {
                    c0896f2.C(iIntValue, interfaceC0980qC);
                }
            }
        }
        return c0896f2;
    }

    private static InterfaceC0980q c(C0896f c0896f, C1 c1, List list, boolean z) {
        InterfaceC0980q interfaceC0980qC;
        C0883d2.i("reduce", 1, list);
        C0883d2.j("reduce", 2, list);
        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
        if (!(interfaceC0980qB instanceof AbstractC0928j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC0980qC = c1.b((InterfaceC0980q) list.get(1));
            if (interfaceC0980qC instanceof C0912h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c0896f.s() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC0980qC = null;
        }
        AbstractC0928j abstractC0928j = (AbstractC0928j) interfaceC0980qB;
        int iS = c0896f.s();
        int i = z ? 0 : iS - 1;
        int i2 = z ? iS - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (interfaceC0980qC == null) {
            interfaceC0980qC = c0896f.t(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (c0896f.D(i)) {
                interfaceC0980qC = abstractC0928j.c(c1, Arrays.asList(interfaceC0980qC, c0896f.t(i), new C0920i(Double.valueOf(i)), c0896f));
                if (interfaceC0980qC instanceof C0912h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return interfaceC0980qC;
    }
}
