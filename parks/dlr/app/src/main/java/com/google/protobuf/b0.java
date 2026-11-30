package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class b0 extends a0<q.g> {
    private static final long a = k();
    public static final /* synthetic */ int b = 0;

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

    b0() {
    }

    private static <T> long k() {
        try {
            return c3.M(k0.e.class.getDeclaredField("b"));
        } catch (Throwable unused) {
            throw new IllegalStateException("Unable to lookup extension field offset");
        }
    }

    @Override // com.google.protobuf.a0
    int a(Map.Entry<?, ?> entry) {
        return ((q.g) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.a0
    Object b(z zVar, k1 k1Var, int i) {
        return ((x) zVar).d(((h1) k1Var).getDescriptorForType(), i);
    }

    @Override // com.google.protobuf.a0
    public f0<q.g> c(Object obj) {
        return (f0) c3.G(obj, a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.a0
    f0<q.g> d(Object obj) {
        f0<q.g> f0VarC = c(obj);
        if (!f0VarC.A()) {
            return f0VarC;
        }
        f0 f0VarClone = f0VarC.clone();
        l(obj, f0VarClone);
        return f0VarClone;
    }

    @Override // com.google.protobuf.a0
    boolean e(k1 k1Var) {
        return k1Var instanceof k0.e;
    }

    @Override // com.google.protobuf.a0
    void f(Object obj) {
        c(obj).G();
    }

    @Override // com.google.protobuf.a0
    <UT, UB> UB g(Object obj, f2 f2Var, Object obj2, z zVar, f0<q.g> f0Var, UB ub, w2<UT, UB> w2Var) throws IOException {
        Object objValueOf;
        Object objR;
        ArrayList arrayList;
        ArrayList arrayList2;
        x.b bVar = (x.b) obj2;
        int number = bVar.a.getNumber();
        if (!bVar.a.isRepeated() || !bVar.a.isPacked()) {
            if (bVar.a.getLiteType() != e3.b.ENUM) {
                switch (a.a[bVar.a.getLiteType().ordinal()]) {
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
                        objValueOf = f2Var.O(bVar.b.getClass(), zVar);
                        break;
                    case TYPE_SINT64_VALUE:
                        objValueOf = f2Var.P(bVar.b.getClass(), zVar);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int iA = f2Var.A();
                objValueOf = bVar.a.p().findValueByNumber(iA);
                if (objValueOf == null) {
                    return (UB) k2.K(obj, number, iA, ub, w2Var);
                }
            }
            if (bVar.a.isRepeated()) {
                f0Var.g(bVar.a, objValueOf);
                return ub;
            }
            int i = a.a[bVar.a.getLiteType().ordinal()];
            if ((i == 17 || i == 18) && (objR = f0Var.r(bVar.a)) != null) {
                objValueOf = m0.j(objR, objValueOf);
            }
            f0Var.M(bVar.a, objValueOf);
            return ub;
        }
        switch (a.a[bVar.a.getLiteType().ordinal()]) {
            case 1:
                arrayList = new ArrayList();
                f2Var.r(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 2:
                arrayList = new ArrayList();
                f2Var.o(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 3:
                arrayList = new ArrayList();
                f2Var.x(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 4:
                arrayList = new ArrayList();
                f2Var.w(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 5:
                arrayList = new ArrayList();
                f2Var.k(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 6:
                arrayList = new ArrayList();
                f2Var.B(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 7:
                arrayList = new ArrayList();
                f2Var.l(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 8:
                arrayList = new ArrayList();
                f2Var.f(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 9:
                arrayList = new ArrayList();
                f2Var.C(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 10:
                arrayList = new ArrayList();
                f2Var.u(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case TYPE_MESSAGE_VALUE:
                arrayList = new ArrayList();
                f2Var.j(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case TYPE_BYTES_VALUE:
                arrayList = new ArrayList();
                f2Var.h(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case TYPE_UINT32_VALUE:
                arrayList = new ArrayList();
                f2Var.a(arrayList);
                arrayList2 = arrayList;
                f0Var.M(bVar.a, arrayList2);
                return ub;
            case 14:
                ArrayList arrayList3 = new ArrayList();
                f2Var.y(arrayList3);
                arrayList2 = new ArrayList();
                Iterator<Integer> it = arrayList3.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    q.f fVarFindValueByNumber = bVar.a.p().findValueByNumber(iIntValue);
                    if (fVarFindValueByNumber != null) {
                        arrayList2.add(fVarFindValueByNumber);
                    } else {
                        ub = (UB) k2.K(obj, number, iIntValue, ub, w2Var);
                    }
                }
                f0Var.M(bVar.a, arrayList2);
                return ub;
            default:
                throw new IllegalStateException("Type cannot be packed: " + bVar.a.getLiteType());
        }
    }

    @Override // com.google.protobuf.a0
    void h(f2 f2Var, Object obj, z zVar, f0<q.g> f0Var) throws IOException {
        x.b bVar = (x.b) obj;
        if (!z.c()) {
            f0Var.M(bVar.a, new r0(bVar.b, zVar, f2Var.g()));
        } else {
            f0Var.M(bVar.a, f2Var.P(bVar.b.getClass(), zVar));
        }
    }

    @Override // com.google.protobuf.a0
    void i(j jVar, Object obj, z zVar, f0<q.g> f0Var) throws IOException {
        x.b bVar = (x.b) obj;
        h1 h1VarBuildPartial = bVar.b.newBuilderForType().buildPartial();
        if (!z.c()) {
            f0Var.M(bVar.a, new r0(bVar.b, zVar, jVar));
            return;
        }
        g gVarQ = g.Q(ByteBuffer.wrap(jVar.H()), true);
        b2.a().b(h1VarBuildPartial, gVarQ, zVar);
        f0Var.M(bVar.a, h1VarBuildPartial);
        if (gVarQ.m() != Integer.MAX_VALUE) {
            throw n0.b();
        }
    }

    @Override // com.google.protobuf.a0
    void j(f3 f3Var, Map.Entry<?, ?> entry) throws IOException {
        q.g gVar = (q.g) entry.getKey();
        if (!gVar.isRepeated()) {
            switch (a.a[gVar.getLiteType().ordinal()]) {
                case 1:
                    f3Var.z(gVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    f3Var.F(gVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    f3Var.C(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    f3Var.e(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    f3Var.g(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    f3Var.m(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    f3Var.c(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    f3Var.n(gVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    f3Var.k(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    f3Var.o(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case TYPE_MESSAGE_VALUE:
                    f3Var.w(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case TYPE_BYTES_VALUE:
                    f3Var.I(gVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case TYPE_UINT32_VALUE:
                    f3Var.j(gVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    f3Var.g(gVar.getNumber(), ((q.f) entry.getValue()).getNumber());
                    break;
                case TYPE_SFIXED32_VALUE:
                    f3Var.K(gVar.getNumber(), (j) entry.getValue());
                    break;
                case 16:
                    f3Var.d(gVar.getNumber(), (String) entry.getValue());
                    break;
                case TYPE_SINT32_VALUE:
                    f3Var.S(gVar.getNumber(), entry.getValue());
                    break;
                case TYPE_SINT64_VALUE:
                    f3Var.R(gVar.getNumber(), entry.getValue());
                    break;
            }
        }
        switch (a.a[gVar.getLiteType().ordinal()]) {
            case 1:
                k2.Q(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 2:
                k2.U(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 3:
                k2.Y(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 4:
                k2.h0(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 5:
                k2.X(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 6:
                k2.T(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 7:
                k2.S(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 8:
                k2.O(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 9:
                k2.g0(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 10:
                k2.b0(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case TYPE_MESSAGE_VALUE:
                k2.c0(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case TYPE_BYTES_VALUE:
                k2.d0(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case TYPE_UINT32_VALUE:
                k2.e0(gVar.getNumber(), (List) entry.getValue(), f3Var, gVar.isPacked());
                break;
            case 14:
                List list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((q.f) it.next()).getNumber()));
                }
                k2.X(gVar.getNumber(), arrayList, f3Var, gVar.isPacked());
                break;
            case TYPE_SFIXED32_VALUE:
                k2.P(gVar.getNumber(), (List) entry.getValue(), f3Var);
                break;
            case 16:
                k2.f0(gVar.getNumber(), (List) entry.getValue(), f3Var);
                break;
            case TYPE_SINT32_VALUE:
                k2.V(gVar.getNumber(), (List) entry.getValue(), f3Var);
                break;
            case TYPE_SINT64_VALUE:
                k2.Z(gVar.getNumber(), (List) entry.getValue(), f3Var);
                break;
        }
    }

    void l(Object obj, f0<q.g> f0Var) {
        c3.X(obj, a, f0Var);
    }
}
