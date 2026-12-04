package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A extends AbstractC1028x {
    protected A() {
        this.a.add(N.APPLY);
        this.a.add(N.BLOCK);
        this.a.add(N.BREAK);
        this.a.add(N.CASE);
        this.a.add(N.DEFAULT);
        this.a.add(N.CONTINUE);
        this.a.add(N.DEFINE_FUNCTION);
        this.a.add(N.FN);
        this.a.add(N.IF);
        this.a.add(N.QUOTE);
        this.a.add(N.RETURN);
        this.a.add(N.SWITCH);
        this.a.add(N.TERNARY);
    }

    private static InterfaceC0980q c(C1 c1, List list) {
        C0883d2.i(N.FN.name(), 2, list);
        InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
        InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(1));
        if (!(interfaceC0980qB2 instanceof C0896f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", interfaceC0980qB2.getClass().getCanonicalName()));
        }
        List listW = ((C0896f) interfaceC0980qB2).w();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C0973p(interfaceC0980qB.a(), listW, arrayList, c1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        N n = N.ADD;
        int iOrdinal = C0883d2.e(str).ordinal();
        if (iOrdinal == 2) {
            C0883d2.h(N.APPLY.name(), 3, list);
            InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
            String strA = c1.b((InterfaceC0980q) list.get(1)).a();
            InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(2));
            if (!(interfaceC0980qB2 instanceof C0896f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", interfaceC0980qB2.getClass().getCanonicalName()));
            }
            if (strA.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC0980qB.j(strA, c1, ((C0896f) interfaceC0980qB2).w());
        }
        if (iOrdinal == 15) {
            C0883d2.h(N.BREAK.name(), 0, list);
            return InterfaceC0980q.P;
        }
        if (iOrdinal == 25) {
            return c(c1, list);
        }
        if (iOrdinal == 41) {
            C0883d2.i(N.IF.name(), 2, list);
            InterfaceC0980q interfaceC0980qB3 = c1.b((InterfaceC0980q) list.get(0));
            InterfaceC0980q interfaceC0980qB4 = c1.b((InterfaceC0980q) list.get(1));
            InterfaceC0980q interfaceC0980qB5 = list.size() > 2 ? c1.b((InterfaceC0980q) list.get(2)) : null;
            InterfaceC0980q interfaceC0980q = InterfaceC0980q.N;
            InterfaceC0980q interfaceC0980qC = interfaceC0980qB3.h().booleanValue() ? c1.c((C0896f) interfaceC0980qB4) : interfaceC0980qB5 != null ? c1.c((C0896f) interfaceC0980qB5) : interfaceC0980q;
            return interfaceC0980qC instanceof C0912h ? interfaceC0980qC : interfaceC0980q;
        }
        if (iOrdinal == 54) {
            return new C0896f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return InterfaceC0980q.R;
            }
            C0883d2.h(N.RETURN.name(), 1, list);
            return new C0912h("return", c1.b((InterfaceC0980q) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                C0883d2.i(N.DEFINE_FUNCTION.name(), 2, list);
                InterfaceC0980q interfaceC0980qC2 = c(c1, list);
                AbstractC0928j abstractC0928j = (AbstractC0928j) interfaceC0980qC2;
                if (abstractC0928j.e() == null) {
                    c1.g("", interfaceC0980qC2);
                    return interfaceC0980qC2;
                }
                c1.g(abstractC0928j.e(), interfaceC0980qC2);
                return interfaceC0980qC2;
            }
            if (iOrdinal == 60) {
                C0883d2.h(N.SWITCH.name(), 3, list);
                InterfaceC0980q interfaceC0980qB6 = c1.b((InterfaceC0980q) list.get(0));
                InterfaceC0980q interfaceC0980qB7 = c1.b((InterfaceC0980q) list.get(1));
                InterfaceC0980q interfaceC0980qB8 = c1.b((InterfaceC0980q) list.get(2));
                if (!(interfaceC0980qB7 instanceof C0896f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC0980qB8 instanceof C0896f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C0896f c0896f = (C0896f) interfaceC0980qB7;
                C0896f c0896f2 = (C0896f) interfaceC0980qB8;
                boolean z = false;
                for (int i = 0; i < c0896f.s(); i++) {
                    if (z || interfaceC0980qB6.equals(c1.b(c0896f.t(i)))) {
                        InterfaceC0980q interfaceC0980qB9 = c1.b(c0896f2.t(i));
                        if (interfaceC0980qB9 instanceof C0912h) {
                            return ((C0912h) interfaceC0980qB9).e().equals("break") ? InterfaceC0980q.N : interfaceC0980qB9;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (c0896f.s() + 1 == c0896f2.s()) {
                    InterfaceC0980q interfaceC0980qB10 = c1.b(c0896f2.t(c0896f.s()));
                    if (interfaceC0980qB10 instanceof C0912h) {
                        String strE = ((C0912h) interfaceC0980qB10).e();
                        if (strE.equals("return") || strE.equals("continue")) {
                            return interfaceC0980qB10;
                        }
                    }
                }
                return InterfaceC0980q.N;
            }
            if (iOrdinal == 61) {
                C0883d2.h(N.TERNARY.name(), 3, list);
                return c1.b((InterfaceC0980q) list.get(0)).h().booleanValue() ? c1.b((InterfaceC0980q) list.get(1)) : c1.b((InterfaceC0980q) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return c1.a().c(new C0896f(list));
                case 12:
                    C0883d2.h(N.BREAK.name(), 0, list);
                    return InterfaceC0980q.Q;
                case 13:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return InterfaceC0980q.N;
        }
        InterfaceC0980q interfaceC0980qB11 = c1.b((InterfaceC0980q) list.get(0));
        return interfaceC0980qB11 instanceof C0896f ? c1.c((C0896f) interfaceC0980qB11) : InterfaceC0980q.N;
    }
}
