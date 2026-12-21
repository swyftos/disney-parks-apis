package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J extends AbstractC2817x {
    protected J() {
        this.f27702a.add(N.FOR_IN);
        this.f27702a.add(N.FOR_IN_CONST);
        this.f27702a.add(N.FOR_IN_LET);
        this.f27702a.add(N.FOR_LET);
        this.f27702a.add(N.FOR_OF);
        this.f27702a.add(N.FOR_OF_CONST);
        this.f27702a.add(N.FOR_OF_LET);
        this.f27702a.add(N.WHILE);
    }

    private static InterfaceC2769q c(H h10, Iterator it, InterfaceC2769q interfaceC2769q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC2769q interfaceC2769qC = h10.a((InterfaceC2769q) it.next()).c((C2685f) interfaceC2769q);
                if (interfaceC2769qC instanceof C2701h) {
                    C2701h c2701h = (C2701h) interfaceC2769qC;
                    if ("break".equals(c2701h.e())) {
                        return InterfaceC2769q.f27557N;
                    }
                    if ("return".equals(c2701h.e())) {
                        return c2701h;
                    }
                }
            }
        }
        return InterfaceC2769q.f27557N;
    }

    private static InterfaceC2769q d(H h10, InterfaceC2769q interfaceC2769q, InterfaceC2769q interfaceC2769q2) {
        return c(h10, interfaceC2769q.n(), interfaceC2769q2);
    }

    private static InterfaceC2769q e(H h10, InterfaceC2769q interfaceC2769q, InterfaceC2769q interfaceC2769q2) {
        if (interfaceC2769q instanceof Iterable) {
            return c(h10, ((Iterable) interfaceC2769q).iterator(), interfaceC2769q2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        N n10 = N.ADD;
        int iOrdinal = C2672d2.e(str).ordinal();
        if (iOrdinal == 65) {
            C2672d2.h(N.WHILE.name(), 4, list);
            InterfaceC2769q interfaceC2769q = (InterfaceC2769q) list.get(0);
            InterfaceC2769q interfaceC2769q2 = (InterfaceC2769q) list.get(1);
            InterfaceC2769q interfaceC2769q3 = (InterfaceC2769q) list.get(2);
            InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(3));
            if (c10.b(interfaceC2769q3).h().booleanValue()) {
                InterfaceC2769q interfaceC2769qC = c10.c((C2685f) interfaceC2769qB);
                if (interfaceC2769qC instanceof C2701h) {
                    C2701h c2701h = (C2701h) interfaceC2769qC;
                    if ("break".equals(c2701h.e())) {
                        return InterfaceC2769q.f27557N;
                    }
                    if ("return".equals(c2701h.e())) {
                        return c2701h;
                    }
                }
            }
            while (c10.b(interfaceC2769q).h().booleanValue()) {
                InterfaceC2769q interfaceC2769qC2 = c10.c((C2685f) interfaceC2769qB);
                if (interfaceC2769qC2 instanceof C2701h) {
                    C2701h c2701h2 = (C2701h) interfaceC2769qC2;
                    if ("break".equals(c2701h2.e())) {
                        return InterfaceC2769q.f27557N;
                    }
                    if ("return".equals(c2701h2.e())) {
                        return c2701h2;
                    }
                }
                c10.b(interfaceC2769q2);
            }
            return InterfaceC2769q.f27557N;
        }
        switch (iOrdinal) {
            case 26:
                C2672d2.h(N.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C2796u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return d(new I(c10, ((InterfaceC2769q) list.get(0)).a()), c10.b((InterfaceC2769q) list.get(1)), c10.b((InterfaceC2769q) list.get(2)));
            case 27:
                C2672d2.h(N.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C2796u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return d(new F(c10, ((InterfaceC2769q) list.get(0)).a()), c10.b((InterfaceC2769q) list.get(1)), c10.b((InterfaceC2769q) list.get(2)));
            case 28:
                C2672d2.h(N.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C2796u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return d(new G(c10, ((InterfaceC2769q) list.get(0)).a()), c10.b((InterfaceC2769q) list.get(1)), c10.b((InterfaceC2769q) list.get(2)));
            case 29:
                C2672d2.h(N.FOR_LET.name(), 4, list);
                InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(0));
                if (!(interfaceC2769qB2 instanceof C2685f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C2685f c2685f = (C2685f) interfaceC2769qB2;
                InterfaceC2769q interfaceC2769q4 = (InterfaceC2769q) list.get(1);
                InterfaceC2769q interfaceC2769q5 = (InterfaceC2769q) list.get(2);
                InterfaceC2769q interfaceC2769qB3 = c10.b((InterfaceC2769q) list.get(3));
                C1 c1A = c10.a();
                for (int i10 = 0; i10 < c2685f.s(); i10++) {
                    String strA = c2685f.t(i10).a();
                    c1A.g(strA, c10.d(strA));
                }
                while (c10.b(interfaceC2769q4).h().booleanValue()) {
                    InterfaceC2769q interfaceC2769qC3 = c10.c((C2685f) interfaceC2769qB3);
                    if (interfaceC2769qC3 instanceof C2701h) {
                        C2701h c2701h3 = (C2701h) interfaceC2769qC3;
                        if ("break".equals(c2701h3.e())) {
                            return InterfaceC2769q.f27557N;
                        }
                        if ("return".equals(c2701h3.e())) {
                            return c2701h3;
                        }
                    }
                    C1 c1A2 = c10.a();
                    for (int i11 = 0; i11 < c2685f.s(); i11++) {
                        String strA2 = c2685f.t(i11).a();
                        c1A2.g(strA2, c1A.d(strA2));
                    }
                    c1A2.b(interfaceC2769q5);
                    c1A = c1A2;
                }
                return InterfaceC2769q.f27557N;
            case 30:
                C2672d2.h(N.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C2796u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return e(new I(c10, ((InterfaceC2769q) list.get(0)).a()), c10.b((InterfaceC2769q) list.get(1)), c10.b((InterfaceC2769q) list.get(2)));
            case 31:
                C2672d2.h(N.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C2796u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return e(new F(c10, ((InterfaceC2769q) list.get(0)).a()), c10.b((InterfaceC2769q) list.get(1)), c10.b((InterfaceC2769q) list.get(2)));
            case 32:
                C2672d2.h(N.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C2796u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return e(new G(c10, ((InterfaceC2769q) list.get(0)).a()), c10.b((InterfaceC2769q) list.get(1)), c10.b((InterfaceC2769q) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
