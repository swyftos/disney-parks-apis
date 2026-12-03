package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0819p extends AbstractC0818o<AbstractC0825w.d> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p$a */
    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8867a;

        static {
            int[] iArr = new int[q0.b.values().length];
            f8867a = iArr;
            try {
                iArr[q0.b.f8875c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8867a[q0.b.f8876d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8867a[q0.b.f8877e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8867a[q0.b.f8878f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8867a[q0.b.f8879g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8867a[q0.b.f8880h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8867a[q0.b.f8881i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8867a[q0.b.f8882j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8867a[q0.b.f8887o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8867a[q0.b.f8889q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8867a[q0.b.f8890r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8867a[q0.b.f8891s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8867a[q0.b.f8892t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8867a[q0.b.f8888p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8867a[q0.b.f8886n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8867a[q0.b.f8883k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8867a[q0.b.f8884l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8867a[q0.b.f8885m.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    C0819p() {
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    int a(Map.Entry<?, ?> entry) {
        return ((AbstractC0825w.d) entry.getKey()).getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    Object b(C0817n c0817n, P p5, int i5) {
        return c0817n.a(p5, i5);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    C0821s<AbstractC0825w.d> c(Object obj) {
        return ((AbstractC0825w.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    C0821s<AbstractC0825w.d> d(Object obj) {
        return ((AbstractC0825w.c) obj).P();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    boolean e(P p5) {
        return p5 instanceof AbstractC0825w.c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    void f(Object obj) {
        c(obj).u();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    <UT, UB> UB g(Object obj, e0 e0Var, Object obj2, C0817n c0817n, C0821s<AbstractC0825w.d> c0821s, UB ub, l0<UT, UB> l0Var) throws IOException {
        Object objI;
        ArrayList arrayList;
        AbstractC0825w.e eVar = (AbstractC0825w.e) obj2;
        int iC = eVar.c();
        if (eVar.f8995b.isRepeated() && eVar.f8995b.isPacked()) {
            switch (a.f8867a[eVar.a().ordinal()]) {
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
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    arrayList = new ArrayList();
                    e0Var.r(arrayList);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    arrayList = new ArrayList();
                    e0Var.D(arrayList);
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                    eVar.f8995b.b();
                    ub = (UB) h0.z(obj, iC, arrayList, null, ub, l0Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f8995b.getLiteType());
            }
            c0821s.y(eVar.f8995b, arrayList);
            return ub;
        }
        Object objG = null;
        if (eVar.a() == q0.b.f8888p) {
            e0Var.p();
            eVar.f8995b.b();
            throw null;
        }
        int[] iArr = a.f8867a;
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                objG = Long.valueOf(e0Var.a());
                break;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                objG = Integer.valueOf(e0Var.x());
                break;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                    Object objI2 = c0821s.i(eVar.f8995b);
                    if (objI2 instanceof AbstractC0825w) {
                        f0 f0VarD = b0.a().d(objI2);
                        if (!((AbstractC0825w) objI2).B()) {
                            Object objF = f0VarD.f();
                            f0VarD.a(objF, objI2);
                            c0821s.y(eVar.f8995b, objF);
                            objI2 = objF;
                        }
                        e0Var.C(objI2, f0VarD, c0817n);
                        return ub;
                    }
                }
                objG = e0Var.y(eVar.b().getClass(), c0817n);
                break;
            case 18:
                if (!eVar.d()) {
                    Object objI3 = c0821s.i(eVar.f8995b);
                    if (objI3 instanceof AbstractC0825w) {
                        f0 f0VarD2 = b0.a().d(objI3);
                        if (!((AbstractC0825w) objI3).B()) {
                            Object objF2 = f0VarD2.f();
                            f0VarD2.a(objF2, objI3);
                            c0821s.y(eVar.f8995b, objF2);
                            objI3 = objF2;
                        }
                        e0Var.i(objI3, f0VarD2, c0817n);
                        return ub;
                    }
                }
                objG = e0Var.v(eVar.b().getClass(), c0817n);
                break;
        }
        if (eVar.d()) {
            c0821s.a(eVar.f8995b, objG);
            return ub;
        }
        int i5 = iArr[eVar.a().ordinal()];
        if ((i5 == 17 || i5 == 18) && (objI = c0821s.i(eVar.f8995b)) != null) {
            objG = C0827y.g(objI, objG);
        }
        c0821s.y(eVar.f8995b, objG);
        return ub;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    void h(e0 e0Var, Object obj, C0817n c0817n, C0821s<AbstractC0825w.d> c0821s) throws IOException {
        AbstractC0825w.e eVar = (AbstractC0825w.e) obj;
        c0821s.y(eVar.f8995b, e0Var.v(eVar.b().getClass(), c0817n));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    void i(AbstractC0810g abstractC0810g, Object obj, C0817n c0817n, C0821s<AbstractC0825w.d> c0821s) throws IOException {
        AbstractC0825w.e eVar = (AbstractC0825w.e) obj;
        P.a aVarNewBuilderForType = eVar.b().newBuilderForType();
        AbstractC0811h abstractC0811hU = abstractC0810g.u();
        aVarNewBuilderForType.O(abstractC0811hU, c0817n);
        c0821s.y(eVar.f8995b, aVarNewBuilderForType.G());
        abstractC0811hU.a(0);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0818o
    void j(r0 r0Var, Map.Entry<?, ?> entry) throws IOException {
        AbstractC0825w.d dVar = (AbstractC0825w.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f8867a[dVar.getLiteType().ordinal()]) {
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
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    r0Var.x(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    r0Var.c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                    r0Var.j(dVar.getNumber(), (AbstractC0810g) entry.getValue());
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
        switch (a.f8867a[dVar.getLiteType().ordinal()]) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                h0.R(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                h0.Q(dVar.getNumber(), (List) entry.getValue(), r0Var, dVar.isPacked());
                break;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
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
