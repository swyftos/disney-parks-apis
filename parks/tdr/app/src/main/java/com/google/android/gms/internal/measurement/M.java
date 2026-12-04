package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M extends AbstractC1028x {
    protected M() {
        this.a.add(N.ASSIGN);
        this.a.add(N.CONST);
        this.a.add(N.CREATE_ARRAY);
        this.a.add(N.CREATE_OBJECT);
        this.a.add(N.EXPRESSION_LIST);
        this.a.add(N.GET);
        this.a.add(N.GET_INDEX);
        this.a.add(N.GET_PROPERTY);
        this.a.add(N.NULL);
        this.a.add(N.SET_PROPERTY);
        this.a.add(N.TYPEOF);
        this.a.add(N.UNDEFINED);
        this.a.add(N.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        String str2;
        N n = N.ADD;
        int iOrdinal = C0883d2.e(str).ordinal();
        int i = 0;
        if (iOrdinal == 3) {
            C0883d2.h(N.ASSIGN.name(), 2, list);
            InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
            if (!(interfaceC0980qB instanceof C1007u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", interfaceC0980qB.getClass().getCanonicalName()));
            }
            if (!c1.h(interfaceC0980qB.a())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", interfaceC0980qB.a()));
            }
            InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(1));
            c1.g(interfaceC0980qB.a(), interfaceC0980qB2);
            return interfaceC0980qB2;
        }
        if (iOrdinal == 14) {
            C0883d2.i(N.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            while (i < list.size() - 1) {
                InterfaceC0980q interfaceC0980qB3 = c1.b((InterfaceC0980q) list.get(i));
                if (!(interfaceC0980qB3 instanceof C1007u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", interfaceC0980qB3.getClass().getCanonicalName()));
                }
                c1.f(interfaceC0980qB3.a(), c1.b((InterfaceC0980q) list.get(i + 1)));
                i += 2;
            }
            return InterfaceC0980q.N;
        }
        if (iOrdinal == 24) {
            C0883d2.i(N.EXPRESSION_LIST.name(), 1, list);
            InterfaceC0980q interfaceC0980qB4 = InterfaceC0980q.N;
            while (i < list.size()) {
                interfaceC0980qB4 = c1.b((InterfaceC0980q) list.get(i));
                if (interfaceC0980qB4 instanceof C0912h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return interfaceC0980qB4;
        }
        if (iOrdinal == 33) {
            C0883d2.h(N.GET.name(), 1, list);
            InterfaceC0980q interfaceC0980qB5 = c1.b((InterfaceC0980q) list.get(0));
            if (interfaceC0980qB5 instanceof C1007u) {
                return c1.d(interfaceC0980qB5.a());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", interfaceC0980qB5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            C0883d2.h(N.NULL.name(), 0, list);
            return InterfaceC0980q.O;
        }
        if (iOrdinal == 58) {
            C0883d2.h(N.SET_PROPERTY.name(), 3, list);
            InterfaceC0980q interfaceC0980qB6 = c1.b((InterfaceC0980q) list.get(0));
            InterfaceC0980q interfaceC0980qB7 = c1.b((InterfaceC0980q) list.get(1));
            InterfaceC0980q interfaceC0980qB8 = c1.b((InterfaceC0980q) list.get(2));
            if (interfaceC0980qB6 == InterfaceC0980q.N || interfaceC0980qB6 == InterfaceC0980q.O) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", interfaceC0980qB7.a(), interfaceC0980qB6.a()));
            }
            if ((interfaceC0980qB6 instanceof C0896f) && (interfaceC0980qB7 instanceof C0920i)) {
                ((C0896f) interfaceC0980qB6).C(interfaceC0980qB7.b().intValue(), interfaceC0980qB8);
                return interfaceC0980qB8;
            }
            if (interfaceC0980qB6 instanceof InterfaceC0952m) {
                ((InterfaceC0952m) interfaceC0980qB6).i(interfaceC0980qB7.a(), interfaceC0980qB8);
            }
            return interfaceC0980qB8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C0896f();
            }
            C0896f c0896f = new C0896f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC0980q interfaceC0980qB9 = c1.b((InterfaceC0980q) it.next());
                if (interfaceC0980qB9 instanceof C0912h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c0896f.C(i, interfaceC0980qB9);
                i++;
            }
            return c0896f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C0959n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C0959n c0959n = new C0959n();
            while (i < list.size() - 1) {
                InterfaceC0980q interfaceC0980qB10 = c1.b((InterfaceC0980q) list.get(i));
                InterfaceC0980q interfaceC0980qB11 = c1.b((InterfaceC0980q) list.get(i + 1));
                if ((interfaceC0980qB10 instanceof C0912h) || (interfaceC0980qB11 instanceof C0912h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c0959n.i(interfaceC0980qB10.a(), interfaceC0980qB11);
                i += 2;
            }
            return c0959n;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            C0883d2.h(N.GET_PROPERTY.name(), 2, list);
            InterfaceC0980q interfaceC0980qB12 = c1.b((InterfaceC0980q) list.get(0));
            InterfaceC0980q interfaceC0980qB13 = c1.b((InterfaceC0980q) list.get(1));
            if ((interfaceC0980qB12 instanceof C0896f) && C0883d2.k(interfaceC0980qB13)) {
                return ((C0896f) interfaceC0980qB12).t(interfaceC0980qB13.b().intValue());
            }
            if (interfaceC0980qB12 instanceof InterfaceC0952m) {
                return ((InterfaceC0952m) interfaceC0980qB12).k(interfaceC0980qB13.a());
            }
            if (interfaceC0980qB12 instanceof C1007u) {
                if ("length".equals(interfaceC0980qB13.a())) {
                    return new C0920i(Double.valueOf(interfaceC0980qB12.a().length()));
                }
                if (C0883d2.k(interfaceC0980qB13) && interfaceC0980qB13.b().doubleValue() < interfaceC0980qB12.a().length()) {
                    return new C1007u(String.valueOf(interfaceC0980qB12.a().charAt(interfaceC0980qB13.b().intValue())));
                }
            }
            return InterfaceC0980q.N;
        }
        switch (iOrdinal) {
            case 62:
                C0883d2.h(N.TYPEOF.name(), 1, list);
                InterfaceC0980q interfaceC0980qB14 = c1.b((InterfaceC0980q) list.get(0));
                if (interfaceC0980qB14 instanceof C1014v) {
                    str2 = "undefined";
                } else if (interfaceC0980qB14 instanceof C0904g) {
                    str2 = "boolean";
                } else if (interfaceC0980qB14 instanceof C0920i) {
                    str2 = "number";
                } else if (interfaceC0980qB14 instanceof C1007u) {
                    str2 = "string";
                } else if (interfaceC0980qB14 instanceof C0973p) {
                    str2 = "function";
                } else {
                    if ((interfaceC0980qB14 instanceof r) || (interfaceC0980qB14 instanceof C0912h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC0980qB14));
                    }
                    str2 = "object";
                }
                return new C1007u(str2);
            case 63:
                C0883d2.h(N.UNDEFINED.name(), 0, list);
                return InterfaceC0980q.N;
            case 64:
                C0883d2.i(N.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC0980q interfaceC0980qB15 = c1.b((InterfaceC0980q) it2.next());
                    if (!(interfaceC0980qB15 instanceof C1007u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", interfaceC0980qB15.getClass().getCanonicalName()));
                    }
                    c1.e(interfaceC0980qB15.a(), InterfaceC0980q.N);
                }
                return InterfaceC0980q.N;
            default:
                return super.b(str);
        }
    }
}
