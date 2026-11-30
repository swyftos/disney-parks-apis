package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class r extends q<GeneratedMessageLite.c> {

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

    @Override // com.google.protobuf.q
    int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.c) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.q
    Object b(p pVar, q0 q0Var, int i) {
        return pVar.a(q0Var, i);
    }

    @Override // com.google.protobuf.q
    u<GeneratedMessageLite.c> c(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.protobuf.q
    u<GeneratedMessageLite.c> d(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).a();
    }

    @Override // com.google.protobuf.q
    boolean e(q0 q0Var) {
        return q0Var instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.q
    void f(Object obj) {
        c(obj).u();
    }

    @Override // com.google.protobuf.q
    <UT, UB> UB g(Object obj, e1 e1Var, Object obj2, p pVar, u<GeneratedMessageLite.c> uVar, UB ub, m1<UT, UB> m1Var) throws IOException {
        Object objValueOf;
        Object objI;
        ArrayList arrayList;
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj2;
        int iC = dVar.c();
        if (dVar.b.isRepeated() && dVar.b.isPacked()) {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    e1Var.r(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    e1Var.o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    e1Var.x(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    e1Var.w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    e1Var.k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    e1Var.B(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    e1Var.l(arrayList);
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    arrayList = new ArrayList();
                    e1Var.f(arrayList);
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    arrayList = new ArrayList();
                    e1Var.C(arrayList);
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    arrayList = new ArrayList();
                    e1Var.u(arrayList);
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    arrayList = new ArrayList();
                    e1Var.j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    e1Var.h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    e1Var.a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    e1Var.y(arrayList);
                    ub = (UB) h1.z(obj, iC, arrayList, dVar.b.c(), ub, m1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + dVar.b.getLiteType());
            }
            uVar.y(dVar.b, arrayList);
            return ub;
        }
        if (dVar.a() != s1.b.ENUM) {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(e1Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(e1Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(e1Var.s());
                    break;
                case 4:
                    objValueOf = Long.valueOf(e1Var.i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(e1Var.A());
                    break;
                case 6:
                    objValueOf = Long.valueOf(e1Var.t());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(e1Var.D());
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    objValueOf = Boolean.valueOf(e1Var.v());
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    objValueOf = Integer.valueOf(e1Var.c());
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    objValueOf = Integer.valueOf(e1Var.G());
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    objValueOf = Long.valueOf(e1Var.b());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(e1Var.e());
                    break;
                case 13:
                    objValueOf = Long.valueOf(e1Var.E());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = e1Var.g();
                    break;
                case 16:
                    objValueOf = e1Var.F();
                    break;
                case 17:
                    if (!dVar.d()) {
                        Object objI2 = uVar.i(dVar.b);
                        if (objI2 instanceof GeneratedMessageLite) {
                            f1 f1VarD = b1.a().d(objI2);
                            if (!((GeneratedMessageLite) objI2).isMutable()) {
                                Object objNewInstance = f1VarD.newInstance();
                                f1VarD.a(objNewInstance, objI2);
                                uVar.y(dVar.b, objNewInstance);
                                objI2 = objNewInstance;
                            }
                            e1Var.J(objI2, f1VarD, pVar);
                            return ub;
                        }
                    }
                    objValueOf = e1Var.N(dVar.b().getClass(), pVar);
                    break;
                case 18:
                    if (!dVar.d()) {
                        Object objI3 = uVar.i(dVar.b);
                        if (objI3 instanceof GeneratedMessageLite) {
                            f1 f1VarD2 = b1.a().d(objI3);
                            if (!((GeneratedMessageLite) objI3).isMutable()) {
                                Object objNewInstance2 = f1VarD2.newInstance();
                                f1VarD2.a(objNewInstance2, objI3);
                                uVar.y(dVar.b, objNewInstance2);
                                objI3 = objNewInstance2;
                            }
                            e1Var.K(objI3, f1VarD2, pVar);
                            return ub;
                        }
                    }
                    objValueOf = e1Var.O(dVar.b().getClass(), pVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iA = e1Var.A();
            if (dVar.b.c().findValueByNumber(iA) == null) {
                return (UB) h1.L(obj, iC, iA, ub, m1Var);
            }
            objValueOf = Integer.valueOf(iA);
        }
        if (dVar.d()) {
            uVar.a(dVar.b, objValueOf);
            return ub;
        }
        int i = a.a[dVar.a().ordinal()];
        if ((i == 17 || i == 18) && (objI = uVar.i(dVar.b)) != null) {
            objValueOf = z.h(objI, objValueOf);
        }
        uVar.y(dVar.b, objValueOf);
        return ub;
    }

    @Override // com.google.protobuf.q
    void h(e1 e1Var, Object obj, p pVar, u<GeneratedMessageLite.c> uVar) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        uVar.y(dVar.b, e1Var.O(dVar.b().getClass(), pVar));
    }

    @Override // com.google.protobuf.q
    void i(h hVar, Object obj, p pVar, u<GeneratedMessageLite.c> uVar) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        q0.a aVarNewBuilderForType = dVar.b().newBuilderForType();
        i iVarQ = hVar.q();
        aVarNewBuilderForType.X(iVarQ, pVar);
        uVar.y(dVar.b, aVarNewBuilderForType.f());
        iVarQ.a(0);
    }

    @Override // com.google.protobuf.q
    void j(t1 t1Var, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) entry.getKey();
        if (!cVar.isRepeated()) {
            switch (a.a[cVar.getLiteType().ordinal()]) {
                case 1:
                    t1Var.z(cVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    t1Var.F(cVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    t1Var.C(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    t1Var.e(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    t1Var.g(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    t1Var.m(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    t1Var.c(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    t1Var.n(cVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    t1Var.k(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    t1Var.o(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    t1Var.w(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    t1Var.I(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    t1Var.j(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    t1Var.g(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    t1Var.J(cVar.getNumber(), (h) entry.getValue());
                    break;
                case 16:
                    t1Var.d(cVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    t1Var.M(cVar.getNumber(), entry.getValue(), b1.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    t1Var.O(cVar.getNumber(), entry.getValue(), b1.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.a[cVar.getLiteType().ordinal()]) {
            case 1:
                h1.P(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 2:
                h1.T(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 3:
                h1.W(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 4:
                h1.e0(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 5:
                h1.V(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 6:
                h1.S(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 7:
                h1.R(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                h1.N(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                h1.d0(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                h1.Y(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                h1.Z(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 12:
                h1.a0(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 13:
                h1.b0(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 14:
                h1.V(cVar.getNumber(), (List) entry.getValue(), t1Var, cVar.isPacked());
                break;
            case 15:
                h1.O(cVar.getNumber(), (List) entry.getValue(), t1Var);
                break;
            case 16:
                h1.c0(cVar.getNumber(), (List) entry.getValue(), t1Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    h1.U(cVar.getNumber(), (List) entry.getValue(), t1Var, b1.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    h1.X(cVar.getNumber(), (List) entry.getValue(), t1Var, b1.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
