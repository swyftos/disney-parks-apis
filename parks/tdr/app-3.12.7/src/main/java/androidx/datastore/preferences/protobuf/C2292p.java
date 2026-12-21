package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2292p extends AbstractC2291o<AbstractC2298w.d> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p$a */
    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18219a;

        static {
            int[] iArr = new int[q0.b.values().length];
            f18219a = iArr;
            try {
                iArr[q0.b.f18227c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18219a[q0.b.f18228d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18219a[q0.b.f18229e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18219a[q0.b.f18230f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18219a[q0.b.f18231g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18219a[q0.b.f18232h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18219a[q0.b.f18233i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18219a[q0.b.f18234j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18219a[q0.b.f18239o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18219a[q0.b.f18241q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18219a[q0.b.f18242r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18219a[q0.b.f18243s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18219a[q0.b.f18244t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18219a[q0.b.f18240p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18219a[q0.b.f18238n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18219a[q0.b.f18235k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18219a[q0.b.f18236l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f18219a[q0.b.f18237m.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    C2292p() {
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    int a(Map.Entry<?, ?> entry) {
        return ((AbstractC2298w.d) entry.getKey()).getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    Object b(C2290n c2290n, P p10, int i10) {
        return c2290n.a(p10, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    C2294s<AbstractC2298w.d> c(Object obj) {
        return ((AbstractC2298w.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    C2294s<AbstractC2298w.d> d(Object obj) {
        return ((AbstractC2298w.c) obj).P();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    boolean e(P p10) {
        return p10 instanceof AbstractC2298w.c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    void f(Object obj) {
        c(obj).u();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    <UT, UB> UB g(Object obj, e0 e0Var, Object obj2, C2290n c2290n, C2294s<AbstractC2298w.d> c2294s, UB ub2, l0<UT, UB> l0Var) throws IOException {
        Object objI;
        ArrayList arrayList;
        AbstractC2298w.e eVar = (AbstractC2298w.e) obj2;
        int iC = eVar.c();
        if (eVar.f18347b.isRepeated() && eVar.f18347b.isPacked()) {
            switch (a.f18219a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    e0Var.N(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    e0Var.I(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    e0Var.h(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    e0Var.f(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    e0Var.A(arrayList);
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    arrayList = new ArrayList();
                    e0Var.r(arrayList);
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    arrayList = new ArrayList();
                    e0Var.D(arrayList);
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    arrayList = new ArrayList();
                    e0Var.m(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    e0Var.w(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    e0Var.b(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    e0Var.z(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    e0Var.t(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    e0Var.c(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    e0Var.j(arrayList);
                    eVar.f18347b.b();
                    ub2 = (UB) h0.z(obj, iC, arrayList, null, ub2, l0Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f18347b.getLiteType());
            }
            c2294s.y(eVar.f18347b, arrayList);
            return ub2;
        }
        Object objG = null;
        if (eVar.a() == q0.b.f18240p) {
            e0Var.p();
            eVar.f18347b.b();
            throw null;
        }
        int[] iArr = a.f18219a;
        switch (iArr[eVar.a().ordinal()]) {
            case 1:
                objG = Double.valueOf(e0Var.readDouble());
                break;
            case 2:
                objG = Float.valueOf(e0Var.readFloat());
                break;
            case 3:
                objG = Long.valueOf(e0Var.O());
                break;
            case 4:
                objG = Long.valueOf(e0Var.u());
                break;
            case 5:
                objG = Integer.valueOf(e0Var.p());
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                objG = Long.valueOf(e0Var.a());
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                objG = Integer.valueOf(e0Var.x());
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                objG = Boolean.valueOf(e0Var.d());
                break;
            case 9:
                objG = Integer.valueOf(e0Var.g());
                break;
            case 10:
                objG = Integer.valueOf(e0Var.L());
                break;
            case 11:
                objG = Long.valueOf(e0Var.e());
                break;
            case 12:
                objG = Integer.valueOf(e0Var.l());
                break;
            case 13:
                objG = Long.valueOf(e0Var.E());
                break;
            case 14:
                throw new IllegalStateException("Shouldn't reach here.");
            case 15:
                objG = e0Var.o();
                break;
            case 16:
                objG = e0Var.F();
                break;
            case 17:
                if (!eVar.d()) {
                    Object objI2 = c2294s.i(eVar.f18347b);
                    if (objI2 instanceof AbstractC2298w) {
                        f0 f0VarD = b0.a().d(objI2);
                        if (!((AbstractC2298w) objI2).B()) {
                            Object objF = f0VarD.f();
                            f0VarD.a(objF, objI2);
                            c2294s.y(eVar.f18347b, objF);
                            objI2 = objF;
                        }
                        e0Var.C(objI2, f0VarD, c2290n);
                        return ub2;
                    }
                }
                objG = e0Var.y(eVar.b().getClass(), c2290n);
                break;
            case 18:
                if (!eVar.d()) {
                    Object objI3 = c2294s.i(eVar.f18347b);
                    if (objI3 instanceof AbstractC2298w) {
                        f0 f0VarD2 = b0.a().d(objI3);
                        if (!((AbstractC2298w) objI3).B()) {
                            Object objF2 = f0VarD2.f();
                            f0VarD2.a(objF2, objI3);
                            c2294s.y(eVar.f18347b, objF2);
                            objI3 = objF2;
                        }
                        e0Var.i(objI3, f0VarD2, c2290n);
                        return ub2;
                    }
                }
                objG = e0Var.v(eVar.b().getClass(), c2290n);
                break;
        }
        if (eVar.d()) {
            c2294s.a(eVar.f18347b, objG);
            return ub2;
        }
        int i10 = iArr[eVar.a().ordinal()];
        if ((i10 == 17 || i10 == 18) && (objI = c2294s.i(eVar.f18347b)) != null) {
            objG = C2300y.g(objI, objG);
        }
        c2294s.y(eVar.f18347b, objG);
        return ub2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    void h(e0 e0Var, Object obj, C2290n c2290n, C2294s<AbstractC2298w.d> c2294s) throws IOException {
        AbstractC2298w.e eVar = (AbstractC2298w.e) obj;
        c2294s.y(eVar.f18347b, e0Var.v(eVar.b().getClass(), c2290n));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    void i(AbstractC2283g abstractC2283g, Object obj, C2290n c2290n, C2294s<AbstractC2298w.d> c2294s) throws IOException {
        AbstractC2298w.e eVar = (AbstractC2298w.e) obj;
        P.a aVarNewBuilderForType = eVar.b().newBuilderForType();
        AbstractC2284h abstractC2284hU = abstractC2283g.u();
        aVarNewBuilderForType.I(abstractC2284hU, c2290n);
        c2294s.y(eVar.f18347b, aVarNewBuilderForType.H());
        abstractC2284hU.a(0);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2291o
    void j(r0 r0Var, Map.Entry<?, ?> entry) throws IOException {
        AbstractC2298w.d dVar = (AbstractC2298w.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f18219a[dVar.getLiteType().ordinal()]) {
                case 1:
                    r0Var.u(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    r0Var.H(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    r0Var.A(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    r0Var.g(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    r0Var.i(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    r0Var.x(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    r0Var.c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    r0Var.B(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    r0Var.t(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    r0Var.C(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    r0Var.k(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    r0Var.N(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    r0Var.p(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    r0Var.i(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    r0Var.j(dVar.getNumber(), (AbstractC2283g) entry.getValue());
                    break;
                case 16:
                    r0Var.f(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    r0Var.s(dVar.getNumber(), entry.getValue(), b0.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    r0Var.m(dVar.getNumber(), entry.getValue(), b0.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f18219a[dVar.getLiteType().ordinal()]) {
            case 1:
                h0.O(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 2:
                h0.S(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 3:
                h0.V(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 4:
                h0.d0(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 5:
                h0.U(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                h0.R(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                h0.Q(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                h0.M(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 9:
                h0.c0(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 10:
                h0.X(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 11:
                h0.Y(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 12:
                h0.Z(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 13:
                h0.a0(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 14:
                h0.U(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case 15:
                h0.N(dVar.getNumber(), (List) entry.getValue(), r0Var);
                break;
            case 16:
                h0.b0(dVar.getNumber(), (List) entry.getValue(), r0Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    h0.T(dVar.getNumber(), (List) entry.getValue(), r0Var, b0.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    h0.W(dVar.getNumber(), (List) entry.getValue(), r0Var, b0.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
