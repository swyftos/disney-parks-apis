package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J extends AbstractC1028x {
    protected J() {
        this.a.add(N.FOR_IN);
        this.a.add(N.FOR_IN_CONST);
        this.a.add(N.FOR_IN_LET);
        this.a.add(N.FOR_LET);
        this.a.add(N.FOR_OF);
        this.a.add(N.FOR_OF_CONST);
        this.a.add(N.FOR_OF_LET);
        this.a.add(N.WHILE);
    }

    private static InterfaceC0980q c(H h, Iterator it, InterfaceC0980q interfaceC0980q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC0980q interfaceC0980qC = h.a((InterfaceC0980q) it.next()).c((C0896f) interfaceC0980q);
                if (interfaceC0980qC instanceof C0912h) {
                    C0912h c0912h = (C0912h) interfaceC0980qC;
                    if ("break".equals(c0912h.e())) {
                        return InterfaceC0980q.N;
                    }
                    if ("return".equals(c0912h.e())) {
                        return c0912h;
                    }
                }
            }
        }
        return InterfaceC0980q.N;
    }

    private static InterfaceC0980q d(H h, InterfaceC0980q interfaceC0980q, InterfaceC0980q interfaceC0980q2) {
        return c(h, interfaceC0980q.n(), interfaceC0980q2);
    }

    private static InterfaceC0980q e(H h, InterfaceC0980q interfaceC0980q, InterfaceC0980q interfaceC0980q2) {
        if (interfaceC0980q instanceof Iterable) {
            return c(h, ((Iterable) interfaceC0980q).iterator(), interfaceC0980q2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        N n = N.ADD;
        int iOrdinal = C0883d2.e(str).ordinal();
        if (iOrdinal == 65) {
            C0883d2.h(N.WHILE.name(), 4, list);
            InterfaceC0980q interfaceC0980q = (InterfaceC0980q) list.get(0);
            InterfaceC0980q interfaceC0980q2 = (InterfaceC0980q) list.get(1);
            InterfaceC0980q interfaceC0980q3 = (InterfaceC0980q) list.get(2);
            InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(3));
            if (c1.b(interfaceC0980q3).h().booleanValue()) {
                InterfaceC0980q interfaceC0980qC = c1.c((C0896f) interfaceC0980qB);
                if (interfaceC0980qC instanceof C0912h) {
                    C0912h c0912h = (C0912h) interfaceC0980qC;
                    if ("break".equals(c0912h.e())) {
                        return InterfaceC0980q.N;
                    }
                    if ("return".equals(c0912h.e())) {
                        return c0912h;
                    }
                }
            }
            while (c1.b(interfaceC0980q).h().booleanValue()) {
                InterfaceC0980q interfaceC0980qC2 = c1.c((C0896f) interfaceC0980qB);
                if (interfaceC0980qC2 instanceof C0912h) {
                    C0912h c0912h2 = (C0912h) interfaceC0980qC2;
                    if ("break".equals(c0912h2.e())) {
                        return InterfaceC0980q.N;
                    }
                    if ("return".equals(c0912h2.e())) {
                        return c0912h2;
                    }
                }
                c1.b(interfaceC0980q2);
            }
            return InterfaceC0980q.N;
        }
        switch (iOrdinal) {
            case 26:
                C0883d2.h(N.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C1007u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return d(new I(c1, ((InterfaceC0980q) list.get(0)).a()), c1.b((InterfaceC0980q) list.get(1)), c1.b((InterfaceC0980q) list.get(2)));
            case 27:
                C0883d2.h(N.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C1007u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return d(new F(c1, ((InterfaceC0980q) list.get(0)).a()), c1.b((InterfaceC0980q) list.get(1)), c1.b((InterfaceC0980q) list.get(2)));
            case 28:
                C0883d2.h(N.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C1007u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return d(new G(c1, ((InterfaceC0980q) list.get(0)).a()), c1.b((InterfaceC0980q) list.get(1)), c1.b((InterfaceC0980q) list.get(2)));
            case 29:
                C0883d2.h(N.FOR_LET.name(), 4, list);
                InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(0));
                if (!(interfaceC0980qB2 instanceof C0896f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C0896f c0896f = (C0896f) interfaceC0980qB2;
                InterfaceC0980q interfaceC0980q4 = (InterfaceC0980q) list.get(1);
                InterfaceC0980q interfaceC0980q5 = (InterfaceC0980q) list.get(2);
                InterfaceC0980q interfaceC0980qB3 = c1.b((InterfaceC0980q) list.get(3));
                C1 c1A = c1.a();
                for (int i = 0; i < c0896f.s(); i++) {
                    String strA = c0896f.t(i).a();
                    c1A.g(strA, c1.d(strA));
                }
                while (c1.b(interfaceC0980q4).h().booleanValue()) {
                    InterfaceC0980q interfaceC0980qC3 = c1.c((C0896f) interfaceC0980qB3);
                    if (interfaceC0980qC3 instanceof C0912h) {
                        C0912h c0912h3 = (C0912h) interfaceC0980qC3;
                        if ("break".equals(c0912h3.e())) {
                            return InterfaceC0980q.N;
                        }
                        if ("return".equals(c0912h3.e())) {
                            return c0912h3;
                        }
                    }
                    C1 c1A2 = c1.a();
                    for (int i2 = 0; i2 < c0896f.s(); i2++) {
                        String strA2 = c0896f.t(i2).a();
                        c1A2.g(strA2, c1A.d(strA2));
                    }
                    c1A2.b(interfaceC0980q5);
                    c1A = c1A2;
                }
                return InterfaceC0980q.N;
            case 30:
                C0883d2.h(N.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C1007u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return e(new I(c1, ((InterfaceC0980q) list.get(0)).a()), c1.b((InterfaceC0980q) list.get(1)), c1.b((InterfaceC0980q) list.get(2)));
            case 31:
                C0883d2.h(N.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C1007u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return e(new F(c1, ((InterfaceC0980q) list.get(0)).a()), c1.b((InterfaceC0980q) list.get(1)), c1.b((InterfaceC0980q) list.get(2)));
            case 32:
                C0883d2.h(N.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C1007u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return e(new G(c1, ((InterfaceC0980q) list.get(0)).a()), c1.b((InterfaceC0980q) list.get(1)), c1.b((InterfaceC0980q) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
