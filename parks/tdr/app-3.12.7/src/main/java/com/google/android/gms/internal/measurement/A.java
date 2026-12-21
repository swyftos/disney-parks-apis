package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A extends AbstractC2817x {
    protected A() {
        this.f27702a.add(N.APPLY);
        this.f27702a.add(N.BLOCK);
        this.f27702a.add(N.BREAK);
        this.f27702a.add(N.CASE);
        this.f27702a.add(N.DEFAULT);
        this.f27702a.add(N.CONTINUE);
        this.f27702a.add(N.DEFINE_FUNCTION);
        this.f27702a.add(N.FN);
        this.f27702a.add(N.IF);
        this.f27702a.add(N.QUOTE);
        this.f27702a.add(N.RETURN);
        this.f27702a.add(N.SWITCH);
        this.f27702a.add(N.TERNARY);
    }

    private static InterfaceC2769q c(C1 c10, List list) {
        C2672d2.i(N.FN.name(), 2, list);
        InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
        InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(1));
        if (!(interfaceC2769qB2 instanceof C2685f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", interfaceC2769qB2.getClass().getCanonicalName()));
        }
        List listW = ((C2685f) interfaceC2769qB2).w();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C2762p(interfaceC2769qB.a(), listW, arrayList, c10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        N n10 = N.ADD;
        int iOrdinal = C2672d2.e(str).ordinal();
        if (iOrdinal == 2) {
            C2672d2.h(N.APPLY.name(), 3, list);
            InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
            String strA = c10.b((InterfaceC2769q) list.get(1)).a();
            InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(2));
            if (!(interfaceC2769qB2 instanceof C2685f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", interfaceC2769qB2.getClass().getCanonicalName()));
            }
            if (strA.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC2769qB.j(strA, c10, ((C2685f) interfaceC2769qB2).w());
        }
        if (iOrdinal == 15) {
            C2672d2.h(N.BREAK.name(), 0, list);
            return InterfaceC2769q.f27559P;
        }
        if (iOrdinal == 25) {
            return c(c10, list);
        }
        if (iOrdinal == 41) {
            C2672d2.i(N.IF.name(), 2, list);
            InterfaceC2769q interfaceC2769qB3 = c10.b((InterfaceC2769q) list.get(0));
            InterfaceC2769q interfaceC2769qB4 = c10.b((InterfaceC2769q) list.get(1));
            InterfaceC2769q interfaceC2769qB5 = list.size() > 2 ? c10.b((InterfaceC2769q) list.get(2)) : null;
            InterfaceC2769q interfaceC2769q = InterfaceC2769q.f27557N;
            InterfaceC2769q interfaceC2769qC = interfaceC2769qB3.h().booleanValue() ? c10.c((C2685f) interfaceC2769qB4) : interfaceC2769qB5 != null ? c10.c((C2685f) interfaceC2769qB5) : interfaceC2769q;
            return interfaceC2769qC instanceof C2701h ? interfaceC2769qC : interfaceC2769q;
        }
        if (iOrdinal == 54) {
            return new C2685f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return InterfaceC2769q.f27561R;
            }
            C2672d2.h(N.RETURN.name(), 1, list);
            return new C2701h("return", c10.b((InterfaceC2769q) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                C2672d2.i(N.DEFINE_FUNCTION.name(), 2, list);
                InterfaceC2769q interfaceC2769qC2 = c(c10, list);
                AbstractC2717j abstractC2717j = (AbstractC2717j) interfaceC2769qC2;
                if (abstractC2717j.e() == null) {
                    c10.g("", interfaceC2769qC2);
                    return interfaceC2769qC2;
                }
                c10.g(abstractC2717j.e(), interfaceC2769qC2);
                return interfaceC2769qC2;
            }
            if (iOrdinal == 60) {
                C2672d2.h(N.SWITCH.name(), 3, list);
                InterfaceC2769q interfaceC2769qB6 = c10.b((InterfaceC2769q) list.get(0));
                InterfaceC2769q interfaceC2769qB7 = c10.b((InterfaceC2769q) list.get(1));
                InterfaceC2769q interfaceC2769qB8 = c10.b((InterfaceC2769q) list.get(2));
                if (!(interfaceC2769qB7 instanceof C2685f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC2769qB8 instanceof C2685f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C2685f c2685f = (C2685f) interfaceC2769qB7;
                C2685f c2685f2 = (C2685f) interfaceC2769qB8;
                boolean z10 = false;
                for (int i10 = 0; i10 < c2685f.s(); i10++) {
                    if (z10 || interfaceC2769qB6.equals(c10.b(c2685f.t(i10)))) {
                        InterfaceC2769q interfaceC2769qB9 = c10.b(c2685f2.t(i10));
                        if (interfaceC2769qB9 instanceof C2701h) {
                            return ((C2701h) interfaceC2769qB9).e().equals("break") ? InterfaceC2769q.f27557N : interfaceC2769qB9;
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (c2685f.s() + 1 == c2685f2.s()) {
                    InterfaceC2769q interfaceC2769qB10 = c10.b(c2685f2.t(c2685f.s()));
                    if (interfaceC2769qB10 instanceof C2701h) {
                        String strE = ((C2701h) interfaceC2769qB10).e();
                        if (strE.equals("return") || strE.equals("continue")) {
                            return interfaceC2769qB10;
                        }
                    }
                }
                return InterfaceC2769q.f27557N;
            }
            if (iOrdinal == 61) {
                C2672d2.h(N.TERNARY.name(), 3, list);
                return c10.b((InterfaceC2769q) list.get(0)).h().booleanValue() ? c10.b((InterfaceC2769q) list.get(1)) : c10.b((InterfaceC2769q) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return c10.a().c(new C2685f(list));
                case 12:
                    C2672d2.h(N.BREAK.name(), 0, list);
                    return InterfaceC2769q.f27560Q;
                case 13:
                    break;
                default:
                    return super.b(str);
            }
        }
        if (list.isEmpty()) {
            return InterfaceC2769q.f27557N;
        }
        InterfaceC2769q interfaceC2769qB11 = c10.b((InterfaceC2769q) list.get(0));
        return interfaceC2769qB11 instanceof C2685f ? c10.c((C2685f) interfaceC2769qB11) : InterfaceC2769q.f27557N;
    }
}
