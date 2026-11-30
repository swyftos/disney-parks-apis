package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class c0 extends a0<GeneratedMessageLite.c> {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e3.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e3.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e3.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e3.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e3.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e3.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e3.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e3.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e3.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[e3.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[e3.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[e3.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[e3.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[e3.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[e3.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    c0() {
    }

    @Override // com.google.protobuf.a0
    int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.c) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.a0
    Object b(z zVar, k1 k1Var, int i) {
        return zVar.a(k1Var, i);
    }

    @Override // com.google.protobuf.a0
    f0<GeneratedMessageLite.c> c(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.protobuf.a0
    f0<GeneratedMessageLite.c> d(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).a();
    }

    @Override // com.google.protobuf.a0
    boolean e(k1 k1Var) {
        return k1Var instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.a0
    void f(Object obj) {
        c(obj).G();
    }

    @Override // com.google.protobuf.a0
    <UT, UB> UB g(Object obj, f2 f2Var, Object obj2, z zVar, f0<GeneratedMessageLite.c> f0Var, UB ub, w2<UT, UB> w2Var) throws IOException {
        Object objValueOf;
        Object objR;
        ArrayList arrayList;
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj2;
        int iC = dVar.c();
        if (dVar.b.isRepeated() && dVar.b.isPacked()) {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    f2Var.r(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    f2Var.o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    f2Var.x(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    f2Var.w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    f2Var.k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    f2Var.B(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    f2Var.l(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    f2Var.f(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    f2Var.C(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    f2Var.u(arrayList);
                    break;
                case TYPE_MESSAGE_VALUE:
                    arrayList = new ArrayList();
                    f2Var.j(arrayList);
                    break;
                case TYPE_BYTES_VALUE:
                    arrayList = new ArrayList();
                    f2Var.h(arrayList);
                    break;
                case TYPE_UINT32_VALUE:
                    arrayList = new ArrayList();
                    f2Var.a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    f2Var.y(arrayList);
                    ub = (UB) k2.z(obj, iC, arrayList, dVar.b.c(), ub, w2Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + dVar.b.getLiteType());
            }
            f0Var.M(dVar.b, arrayList);
            return ub;
        }
        if (dVar.a() != e3.b.ENUM) {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(f2Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(f2Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(f2Var.s());
                    break;
                case 4:
                    objValueOf = Long.valueOf(f2Var.i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(f2Var.A());
                    break;
                case 6:
                    objValueOf = Long.valueOf(f2Var.t());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(f2Var.D());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(f2Var.v());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(f2Var.c());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(f2Var.G());
                    break;
                case TYPE_MESSAGE_VALUE:
                    objValueOf = Long.valueOf(f2Var.b());
                    break;
                case TYPE_BYTES_VALUE:
                    objValueOf = Integer.valueOf(f2Var.e());
                    break;
                case TYPE_UINT32_VALUE:
                    objValueOf = Long.valueOf(f2Var.E());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case TYPE_SFIXED32_VALUE:
                    objValueOf = f2Var.g();
                    break;
                case 16:
                    objValueOf = f2Var.F();
                    break;
                case TYPE_SINT32_VALUE:
                    if (!dVar.d()) {
                        Object objR2 = f0Var.r(dVar.b);
                        if (objR2 instanceof GeneratedMessageLite) {
                            i2 i2VarE = b2.a().e(objR2);
                            if (!((GeneratedMessageLite) objR2).isMutable()) {
                                Object objNewInstance = i2VarE.newInstance();
                                i2VarE.a(objNewInstance, objR2);
                                f0Var.M(dVar.b, objNewInstance);
                                objR2 = objNewInstance;
                            }
                            f2Var.J(objR2, i2VarE, zVar);
                            return ub;
                        }
                    }
                    objValueOf = f2Var.O(dVar.b().getClass(), zVar);
                    break;
                case TYPE_SINT64_VALUE:
                    if (!dVar.d()) {
                        Object objR3 = f0Var.r(dVar.b);
                        if (objR3 instanceof GeneratedMessageLite) {
                            i2 i2VarE2 = b2.a().e(objR3);
                            if (!((GeneratedMessageLite) objR3).isMutable()) {
                                Object objNewInstance2 = i2VarE2.newInstance();
                                i2VarE2.a(objNewInstance2, objR3);
                                f0Var.M(dVar.b, objNewInstance2);
                                objR3 = objNewInstance2;
                            }
                            f2Var.K(objR3, i2VarE2, zVar);
                            return ub;
                        }
                    }
                    objValueOf = f2Var.P(dVar.b().getClass(), zVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iA = f2Var.A();
            if (dVar.b.c().findValueByNumber(iA) == null) {
                return (UB) k2.K(obj, iC, iA, ub, w2Var);
            }
            objValueOf = Integer.valueOf(iA);
        }
        if (dVar.d()) {
            f0Var.g(dVar.b, objValueOf);
            return ub;
        }
        int i = a.a[dVar.a().ordinal()];
        if ((i == 17 || i == 18) && (objR = f0Var.r(dVar.b)) != null) {
            objValueOf = m0.j(objR, objValueOf);
        }
        f0Var.M(dVar.b, objValueOf);
        return ub;
    }

    @Override // com.google.protobuf.a0
    void h(f2 f2Var, Object obj, z zVar, f0<GeneratedMessageLite.c> f0Var) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        f0Var.M(dVar.b, f2Var.P(dVar.b().getClass(), zVar));
    }

    @Override // com.google.protobuf.a0
    void i(j jVar, Object obj, z zVar, f0<GeneratedMessageLite.c> f0Var) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) obj;
        k1.a aVarNewBuilderForType = dVar.b().newBuilderForType();
        k kVarB = jVar.B();
        aVarNewBuilderForType.mergeFrom(kVarB, zVar);
        f0Var.M(dVar.b, aVarNewBuilderForType.buildPartial());
        kVarB.a(0);
    }

    @Override // com.google.protobuf.a0
    void j(f3 f3Var, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.c cVar = (GeneratedMessageLite.c) entry.getKey();
        if (!cVar.isRepeated()) {
            switch (a.a[cVar.getLiteType().ordinal()]) {
                case 1:
                    f3Var.z(cVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    f3Var.F(cVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    f3Var.C(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    f3Var.e(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    f3Var.g(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    f3Var.m(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    f3Var.c(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    f3Var.n(cVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    f3Var.k(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    f3Var.o(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case TYPE_MESSAGE_VALUE:
                    f3Var.w(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case TYPE_BYTES_VALUE:
                    f3Var.I(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case TYPE_UINT32_VALUE:
                    f3Var.j(cVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    f3Var.g(cVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case TYPE_SFIXED32_VALUE:
                    f3Var.K(cVar.getNumber(), (j) entry.getValue());
                    break;
                case 16:
                    f3Var.d(cVar.getNumber(), (String) entry.getValue());
                    break;
                case TYPE_SINT32_VALUE:
                    f3Var.O(cVar.getNumber(), entry.getValue(), b2.a().d(entry.getValue().getClass()));
                    break;
                case TYPE_SINT64_VALUE:
                    f3Var.Q(cVar.getNumber(), entry.getValue(), b2.a().d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.a[cVar.getLiteType().ordinal()]) {
            case 1:
                k2.Q(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 2:
                k2.U(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 3:
                k2.Y(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 4:
                k2.h0(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 5:
                k2.X(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 6:
                k2.T(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 7:
                k2.S(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 8:
                k2.O(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 9:
                k2.g0(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 10:
                k2.b0(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case TYPE_MESSAGE_VALUE:
                k2.c0(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case TYPE_BYTES_VALUE:
                k2.d0(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case TYPE_UINT32_VALUE:
                k2.e0(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case 14:
                k2.X(cVar.getNumber(), (List) entry.getValue(), f3Var, cVar.isPacked());
                break;
            case TYPE_SFIXED32_VALUE:
                k2.P(cVar.getNumber(), (List) entry.getValue(), f3Var);
                break;
            case 16:
                k2.f0(cVar.getNumber(), (List) entry.getValue(), f3Var);
                break;
            case TYPE_SINT32_VALUE:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    k2.W(cVar.getNumber(), (List) entry.getValue(), f3Var, b2.a().d(list.get(0).getClass()));
                    break;
                }
                break;
            case TYPE_SINT64_VALUE:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    k2.a0(cVar.getNumber(), (List) entry.getValue(), f3Var, b2.a().d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
