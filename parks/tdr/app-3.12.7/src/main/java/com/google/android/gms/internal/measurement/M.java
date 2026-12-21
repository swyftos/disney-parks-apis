package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class M extends AbstractC2817x {
    protected M() {
        this.f27702a.add(N.ASSIGN);
        this.f27702a.add(N.CONST);
        this.f27702a.add(N.CREATE_ARRAY);
        this.f27702a.add(N.CREATE_OBJECT);
        this.f27702a.add(N.EXPRESSION_LIST);
        this.f27702a.add(N.GET);
        this.f27702a.add(N.GET_INDEX);
        this.f27702a.add(N.GET_PROPERTY);
        this.f27702a.add(N.NULL);
        this.f27702a.add(N.SET_PROPERTY);
        this.f27702a.add(N.TYPEOF);
        this.f27702a.add(N.UNDEFINED);
        this.f27702a.add(N.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        String str2;
        N n10 = N.ADD;
        int iOrdinal = C2672d2.e(str).ordinal();
        int i10 = 0;
        if (iOrdinal == 3) {
            C2672d2.h(N.ASSIGN.name(), 2, list);
            InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(0));
            if (!(interfaceC2769qB instanceof C2796u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", interfaceC2769qB.getClass().getCanonicalName()));
            }
            if (!c10.h(interfaceC2769qB.a())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", interfaceC2769qB.a()));
            }
            InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(1));
            c10.g(interfaceC2769qB.a(), interfaceC2769qB2);
            return interfaceC2769qB2;
        }
        if (iOrdinal == 14) {
            C2672d2.i(N.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            while (i10 < list.size() - 1) {
                InterfaceC2769q interfaceC2769qB3 = c10.b((InterfaceC2769q) list.get(i10));
                if (!(interfaceC2769qB3 instanceof C2796u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", interfaceC2769qB3.getClass().getCanonicalName()));
                }
                c10.f(interfaceC2769qB3.a(), c10.b((InterfaceC2769q) list.get(i10 + 1)));
                i10 += 2;
            }
            return InterfaceC2769q.f27557N;
        }
        if (iOrdinal == 24) {
            C2672d2.i(N.EXPRESSION_LIST.name(), 1, list);
            InterfaceC2769q interfaceC2769qB4 = InterfaceC2769q.f27557N;
            while (i10 < list.size()) {
                interfaceC2769qB4 = c10.b((InterfaceC2769q) list.get(i10));
                if (interfaceC2769qB4 instanceof C2701h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i10++;
            }
            return interfaceC2769qB4;
        }
        if (iOrdinal == 33) {
            C2672d2.h(N.GET.name(), 1, list);
            InterfaceC2769q interfaceC2769qB5 = c10.b((InterfaceC2769q) list.get(0));
            if (interfaceC2769qB5 instanceof C2796u) {
                return c10.d(interfaceC2769qB5.a());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", interfaceC2769qB5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            C2672d2.h(N.NULL.name(), 0, list);
            return InterfaceC2769q.f27558O;
        }
        if (iOrdinal == 58) {
            C2672d2.h(N.SET_PROPERTY.name(), 3, list);
            InterfaceC2769q interfaceC2769qB6 = c10.b((InterfaceC2769q) list.get(0));
            InterfaceC2769q interfaceC2769qB7 = c10.b((InterfaceC2769q) list.get(1));
            InterfaceC2769q interfaceC2769qB8 = c10.b((InterfaceC2769q) list.get(2));
            if (interfaceC2769qB6 == InterfaceC2769q.f27557N || interfaceC2769qB6 == InterfaceC2769q.f27558O) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", interfaceC2769qB7.a(), interfaceC2769qB6.a()));
            }
            if ((interfaceC2769qB6 instanceof C2685f) && (interfaceC2769qB7 instanceof C2709i)) {
                ((C2685f) interfaceC2769qB6).C(interfaceC2769qB7.b().intValue(), interfaceC2769qB8);
                return interfaceC2769qB8;
            }
            if (interfaceC2769qB6 instanceof InterfaceC2741m) {
                ((InterfaceC2741m) interfaceC2769qB6).i(interfaceC2769qB7.a(), interfaceC2769qB8);
            }
            return interfaceC2769qB8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C2685f();
            }
            C2685f c2685f = new C2685f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC2769q interfaceC2769qB9 = c10.b((InterfaceC2769q) it.next());
                if (interfaceC2769qB9 instanceof C2701h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c2685f.C(i10, interfaceC2769qB9);
                i10++;
            }
            return c2685f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C2748n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C2748n c2748n = new C2748n();
            while (i10 < list.size() - 1) {
                InterfaceC2769q interfaceC2769qB10 = c10.b((InterfaceC2769q) list.get(i10));
                InterfaceC2769q interfaceC2769qB11 = c10.b((InterfaceC2769q) list.get(i10 + 1));
                if ((interfaceC2769qB10 instanceof C2701h) || (interfaceC2769qB11 instanceof C2701h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c2748n.i(interfaceC2769qB10.a(), interfaceC2769qB11);
                i10 += 2;
            }
            return c2748n;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            C2672d2.h(N.GET_PROPERTY.name(), 2, list);
            InterfaceC2769q interfaceC2769qB12 = c10.b((InterfaceC2769q) list.get(0));
            InterfaceC2769q interfaceC2769qB13 = c10.b((InterfaceC2769q) list.get(1));
            if ((interfaceC2769qB12 instanceof C2685f) && C2672d2.k(interfaceC2769qB13)) {
                return ((C2685f) interfaceC2769qB12).t(interfaceC2769qB13.b().intValue());
            }
            if (interfaceC2769qB12 instanceof InterfaceC2741m) {
                return ((InterfaceC2741m) interfaceC2769qB12).k(interfaceC2769qB13.a());
            }
            if (interfaceC2769qB12 instanceof C2796u) {
                if ("length".equals(interfaceC2769qB13.a())) {
                    return new C2709i(Double.valueOf(interfaceC2769qB12.a().length()));
                }
                if (C2672d2.k(interfaceC2769qB13) && interfaceC2769qB13.b().doubleValue() < interfaceC2769qB12.a().length()) {
                    return new C2796u(String.valueOf(interfaceC2769qB12.a().charAt(interfaceC2769qB13.b().intValue())));
                }
            }
            return InterfaceC2769q.f27557N;
        }
        switch (iOrdinal) {
            case 62:
                C2672d2.h(N.TYPEOF.name(), 1, list);
                InterfaceC2769q interfaceC2769qB14 = c10.b((InterfaceC2769q) list.get(0));
                if (interfaceC2769qB14 instanceof C2803v) {
                    str2 = "undefined";
                } else if (interfaceC2769qB14 instanceof C2693g) {
                    str2 = "boolean";
                } else if (interfaceC2769qB14 instanceof C2709i) {
                    str2 = "number";
                } else if (interfaceC2769qB14 instanceof C2796u) {
                    str2 = "string";
                } else if (interfaceC2769qB14 instanceof C2762p) {
                    str2 = "function";
                } else {
                    if ((interfaceC2769qB14 instanceof r) || (interfaceC2769qB14 instanceof C2701h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC2769qB14));
                    }
                    str2 = "object";
                }
                return new C2796u(str2);
            case 63:
                C2672d2.h(N.UNDEFINED.name(), 0, list);
                return InterfaceC2769q.f27557N;
            case 64:
                C2672d2.i(N.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC2769q interfaceC2769qB15 = c10.b((InterfaceC2769q) it2.next());
                    if (!(interfaceC2769qB15 instanceof C2796u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", interfaceC2769qB15.getClass().getCanonicalName()));
                    }
                    c10.e(interfaceC2769qB15.a(), InterfaceC2769q.f27557N);
                }
                return InterfaceC2769q.f27557N;
            default:
                return super.b(str);
        }
    }
}
