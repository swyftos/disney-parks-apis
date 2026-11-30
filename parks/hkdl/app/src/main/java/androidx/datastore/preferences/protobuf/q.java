package androidx.datastore.preferences.protobuf;

import com.baidu.location.LocationClient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class q extends p<x.d> {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7826a;

        static {
            int[] iArr = new int[s1.b.values().length];
            f7826a = iArr;
            try {
                iArr[s1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7826a[s1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7826a[s1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7826a[s1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7826a[s1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7826a[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7826a[s1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7826a[s1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7826a[s1.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7826a[s1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7826a[s1.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7826a[s1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7826a[s1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7826a[s1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7826a[s1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7826a[s1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7826a[s1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f7826a[s1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    q() {
    }

    @Override // androidx.datastore.preferences.protobuf.p
    int a(Map.Entry<?, ?> entry) {
        return ((x.d) entry.getKey()).getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.p
    Object b(o oVar, r0 r0Var, int i6) {
        return oVar.a(r0Var, i6);
    }

    @Override // androidx.datastore.preferences.protobuf.p
    t<x.d> c(Object obj) {
        return ((x.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.p
    t<x.d> d(Object obj) {
        return ((x.c) obj).N();
    }

    @Override // androidx.datastore.preferences.protobuf.p
    boolean e(r0 r0Var) {
        return r0Var instanceof x.c;
    }

    @Override // androidx.datastore.preferences.protobuf.p
    void f(Object obj) {
        c(obj).u();
    }

    @Override // androidx.datastore.preferences.protobuf.p
    <UT, UB> UB g(Object obj, f1 f1Var, Object obj2, o oVar, t<x.d> tVar, UB ub, n1<UT, UB> n1Var) throws IOException {
        Object objI;
        ArrayList arrayList;
        x.e eVar = (x.e) obj2;
        int iC = eVar.c();
        if (eVar.f7899b.isRepeated() && eVar.f7899b.isPacked()) {
            switch (a.f7826a[eVar.a().ordinal()]) {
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
                case 8:
                    arrayList = new ArrayList();
                    f1Var.f(arrayList);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    arrayList = new ArrayList();
                    f1Var.C(arrayList);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    arrayList = new ArrayList();
                    f1Var.u(arrayList);
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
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
                    eVar.f7899b.c();
                    ub = (UB) i1.z(obj, iC, arrayList, null, ub, n1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f7899b.getLiteType());
            }
            tVar.y(eVar.f7899b, arrayList);
            return ub;
        }
        Object objG = null;
        if (eVar.a() == s1.b.ENUM) {
            f1Var.A();
            eVar.f7899b.c();
            throw null;
        }
        int[] iArr = a.f7826a;
        switch (iArr[eVar.a().ordinal()]) {
            case 1:
                objG = Double.valueOf(f1Var.readDouble());
                break;
            case 2:
                objG = Float.valueOf(f1Var.readFloat());
                break;
            case 3:
                objG = Long.valueOf(f1Var.s());
                break;
            case 4:
                objG = Long.valueOf(f1Var.i());
                break;
            case 5:
                objG = Integer.valueOf(f1Var.A());
                break;
            case 6:
                objG = Long.valueOf(f1Var.t());
                break;
            case 7:
                objG = Integer.valueOf(f1Var.D());
                break;
            case 8:
                objG = Boolean.valueOf(f1Var.v());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                objG = Integer.valueOf(f1Var.c());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                objG = Integer.valueOf(f1Var.G());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                objG = Long.valueOf(f1Var.b());
                break;
            case 12:
                objG = Integer.valueOf(f1Var.e());
                break;
            case 13:
                objG = Long.valueOf(f1Var.E());
                break;
            case 14:
                throw new IllegalStateException("Shouldn't reach here.");
            case 15:
                objG = f1Var.g();
                break;
            case 16:
                objG = f1Var.F();
                break;
            case 17:
                if (!eVar.d()) {
                    Object objI2 = tVar.i(eVar.f7899b);
                    if (objI2 instanceof x) {
                        g1 g1VarD = c1.a().d(objI2);
                        if (!((x) objI2).B()) {
                            Object objNewInstance = g1VarD.newInstance();
                            g1VarD.a(objNewInstance, objI2);
                            tVar.y(eVar.f7899b, objNewInstance);
                            objI2 = objNewInstance;
                        }
                        f1Var.N(objI2, g1VarD, oVar);
                        return ub;
                    }
                }
                objG = f1Var.L(eVar.b().getClass(), oVar);
                break;
            case 18:
                if (!eVar.d()) {
                    Object objI3 = tVar.i(eVar.f7899b);
                    if (objI3 instanceof x) {
                        g1 g1VarD2 = c1.a().d(objI3);
                        if (!((x) objI3).B()) {
                            Object objNewInstance2 = g1VarD2.newInstance();
                            g1VarD2.a(objNewInstance2, objI3);
                            tVar.y(eVar.f7899b, objNewInstance2);
                            objI3 = objNewInstance2;
                        }
                        f1Var.J(objI3, g1VarD2, oVar);
                        return ub;
                    }
                }
                objG = f1Var.I(eVar.b().getClass(), oVar);
                break;
        }
        if (eVar.d()) {
            tVar.a(eVar.f7899b, objG);
            return ub;
        }
        int i6 = iArr[eVar.a().ordinal()];
        if ((i6 == 17 || i6 == 18) && (objI = tVar.i(eVar.f7899b)) != null) {
            objG = z.g(objI, objG);
        }
        tVar.y(eVar.f7899b, objG);
        return ub;
    }

    @Override // androidx.datastore.preferences.protobuf.p
    void h(f1 f1Var, Object obj, o oVar, t<x.d> tVar) throws IOException {
        x.e eVar = (x.e) obj;
        tVar.y(eVar.f7899b, f1Var.I(eVar.b().getClass(), oVar));
    }

    @Override // androidx.datastore.preferences.protobuf.p
    void i(g gVar, Object obj, o oVar, t<x.d> tVar) throws IOException {
        x.e eVar = (x.e) obj;
        r0.a aVarNewBuilderForType = eVar.b().newBuilderForType();
        h hVarO = gVar.o();
        aVarNewBuilderForType.a0(hVarO, oVar);
        tVar.y(eVar.f7899b, aVarNewBuilderForType.f());
        hVarO.a(0);
    }

    @Override // androidx.datastore.preferences.protobuf.p
    void j(t1 t1Var, Map.Entry<?, ?> entry) throws IOException {
        x.d dVar = (x.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f7826a[dVar.getLiteType().ordinal()]) {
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
                case 8:
                    t1Var.n(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    t1Var.k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    t1Var.o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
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
                    t1Var.J(dVar.getNumber(), (g) entry.getValue());
                    break;
                case 16:
                    t1Var.d(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    t1Var.N(dVar.getNumber(), entry.getValue(), c1.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    t1Var.K(dVar.getNumber(), entry.getValue(), c1.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f7826a[dVar.getLiteType().ordinal()]) {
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
            case 8:
                i1.M(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                i1.c0(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                i1.X(dVar.getNumber(), (List) entry.getValue(), t1Var, dVar.isPacked());
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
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
