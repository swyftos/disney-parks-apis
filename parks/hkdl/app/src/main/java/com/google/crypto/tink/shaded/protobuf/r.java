package com.google.crypto.tink.shaded.protobuf;

import com.google.protobuf.Field;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class r extends q<y.d> {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s1.b.values().length];
            a = iArr;
            try {
                iArr[s1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[s1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[s1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[s1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[s1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[s1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[s1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[s1.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[s1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[s1.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[s1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[s1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[s1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[s1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[s1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[s1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[s1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    r() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    int a(Map.Entry<?, ?> entry) {
        return ((y.d) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    Object b(p pVar, s0 s0Var, int i) {
        return pVar.a(s0Var, i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    u<y.d> c(Object obj) {
        return ((y.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    u<y.d> d(Object obj) {
        return ((y.c) obj).Q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    boolean e(s0 s0Var) {
        return s0Var instanceof y.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    void f(Object obj) {
        c(obj).t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    <UT, UB> UB g(Object obj, f1 f1Var, Object obj2, p pVar, u<y.d> uVar, UB ub, n1<UT, UB> n1Var) throws IOException {
        Object objValueOf;
        Object objI;
        ArrayList arrayList;
        y.e eVar = (y.e) obj2;
        int iC = eVar.c();
        if (eVar.b.isRepeated() && eVar.b.isPacked()) {
            switch (a.a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    f1Var.r(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    f1Var.o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    f1Var.x(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    f1Var.w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    f1Var.k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    f1Var.B(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    f1Var.l(arrayList);
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    arrayList = new ArrayList();
                    f1Var.f(arrayList);
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    arrayList = new ArrayList();
                    f1Var.C(arrayList);
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    arrayList = new ArrayList();
                    f1Var.u(arrayList);
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    arrayList = new ArrayList();
                    f1Var.j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    f1Var.h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    f1Var.a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    f1Var.y(arrayList);
                    ub = (UB) i1.z(obj, iC, arrayList, eVar.b.c(), ub, n1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.b.getLiteType());
            }
            uVar.x(eVar.b, arrayList);
            return ub;
        }
        if (eVar.a() != s1.b.ENUM) {
            switch (a.a[eVar.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(f1Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(f1Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(f1Var.s());
                    break;
                case 4:
                    objValueOf = Long.valueOf(f1Var.i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(f1Var.A());
                    break;
                case 6:
                    objValueOf = Long.valueOf(f1Var.t());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(f1Var.D());
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    objValueOf = Boolean.valueOf(f1Var.v());
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    objValueOf = Integer.valueOf(f1Var.c());
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    objValueOf = Integer.valueOf(f1Var.G());
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    objValueOf = Long.valueOf(f1Var.b());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(f1Var.e());
                    break;
                case 13:
                    objValueOf = Long.valueOf(f1Var.E());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = f1Var.g();
                    break;
                case 16:
                    objValueOf = f1Var.F();
                    break;
                case 17:
                    if (!eVar.d()) {
                        Object objI2 = uVar.i(eVar.b);
                        if (objI2 instanceof y) {
                            g1 g1VarD = c1.a().d(objI2);
                            if (!((y) objI2).A()) {
                                Object objNewInstance = g1VarD.newInstance();
                                g1VarD.a(objNewInstance, objI2);
                                uVar.x(eVar.b, objNewInstance);
                                objI2 = objNewInstance;
                            }
                            f1Var.I(objI2, g1VarD, pVar);
                            return ub;
                        }
                    }
                    objValueOf = f1Var.J(eVar.b().getClass(), pVar);
                    break;
                case 18:
                    if (!eVar.d()) {
                        Object objI3 = uVar.i(eVar.b);
                        if (objI3 instanceof y) {
                            g1 g1VarD2 = c1.a().d(objI3);
                            if (!((y) objI3).A()) {
                                Object objNewInstance2 = g1VarD2.newInstance();
                                g1VarD2.a(objNewInstance2, objI3);
                                uVar.x(eVar.b, objNewInstance2);
                                objI3 = objNewInstance2;
                            }
                            f1Var.M(objI3, g1VarD2, pVar);
                            return ub;
                        }
                    }
                    objValueOf = f1Var.N(eVar.b().getClass(), pVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iA = f1Var.A();
            if (eVar.b.c().findValueByNumber(iA) == null) {
                return (UB) i1.J(obj, iC, iA, ub, n1Var);
            }
            objValueOf = Integer.valueOf(iA);
        }
        if (eVar.d()) {
            uVar.a(eVar.b, objValueOf);
            return ub;
        }
        int i = a.a[eVar.a().ordinal()];
        if ((i == 17 || i == 18) && (objI = uVar.i(eVar.b)) != null) {
            objValueOf = a0.g(objI, objValueOf);
        }
        uVar.x(eVar.b, objValueOf);
        return ub;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    void h(f1 f1Var, Object obj, p pVar, u<y.d> uVar) throws IOException {
        y.e eVar = (y.e) obj;
        uVar.x(eVar.b, f1Var.N(eVar.b().getClass(), pVar));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    void i(h hVar, Object obj, p pVar, u<y.d> uVar) throws IOException {
        y.e eVar = (y.e) obj;
        s0.a aVarNewBuilderForType = eVar.b().newBuilderForType();
        i iVarO = hVar.o();
        aVarNewBuilderForType.j0(iVarO, pVar);
        uVar.x(eVar.b, aVarNewBuilderForType.f());
        iVarO.a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.q
    void j(t1 t1Var, Map.Entry<?, ?> entry) throws IOException {
        y.d dVar = (y.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.a[dVar.getLiteType().ordinal()]) {
                case 1:
                    t1Var.z(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    t1Var.F(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    t1Var.C(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    t1Var.e(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    t1Var.g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    t1Var.m(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    t1Var.c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    t1Var.n(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    t1Var.k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    t1Var.o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    t1Var.w(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    t1Var.I(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    t1Var.j(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    t1Var.g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    t1Var.O(dVar.getNumber(), (h) entry.getValue());
                    break;
                case 16:
                    t1Var.d(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    t1Var.K(dVar.getNumber(), entry.getValue(), c1.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    t1Var.M(dVar.getNumber(), entry.getValue(), c1.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.a[dVar.getLiteType().ordinal()]) {
            case 1:
                i1.O(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 2:
                i1.S(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 3:
                i1.V(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 4:
                i1.d0(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 5:
                i1.U(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 6:
                i1.R(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 7:
                i1.Q(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                i1.M(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                i1.c0(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                i1.X(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                i1.Y(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 12:
                i1.Z(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 13:
                i1.a0(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 14:
                i1.U(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case 15:
                i1.N(dVar.getNumber(), (List) entry.getValue(), t1Var);
                break;
            case 16:
                i1.b0(dVar.getNumber(), (List) entry.getValue(), t1Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    i1.T(dVar.getNumber(), (List) entry.getValue(), t1Var, c1.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    i1.W(dVar.getNumber(), (List) entry.getValue(), t1Var, c1.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
