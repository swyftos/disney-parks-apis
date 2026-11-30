package com.snap.camerakit.internal;

import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class uc2 {
    public static final Class a;
    public static final c43 b;
    public static final c43 c;
    public static final c43 d;

    static {
        Class<com.google.protobuf.k0> cls;
        try {
            cls = com.google.protobuf.k0.class;
            int i = com.google.protobuf.k0.a;
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = e(false);
        c = e(true);
        d = new c43();
    }

    public static int A(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) * size) + y(list);
    }

    public static int B(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a31) {
            a31 a31Var = (a31) list;
            if (size <= 0) {
                return 0;
            }
            a31Var.f(0);
            throw null;
        }
        int iH = 0;
        for (int i = 0; i < size; i++) {
            iH += l26.h(((Long) list.get(i)).longValue());
        }
        return iH;
    }

    public static void C(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                l26 l26Var = hVar.a;
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                l26Var.getClass();
                l26Var.H(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3 += 4;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            l26 l26Var2 = hVar.a;
            float fFloatValue2 = ((Float) list.get(i2)).floatValue();
            l26Var2.getClass();
            l26Var2.S(Float.floatToRawIntBits(fFloatValue2));
            i2++;
        }
    }

    public static int D(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (l26.P(i) * list.size()) + B(list);
    }

    public static int E(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q61)) {
            int iQ = 0;
            while (i < size) {
                iQ += l26.Q(l26.R(((Integer) list.get(i)).intValue()));
                i++;
            }
            return iQ;
        }
        q61 q61Var = (q61) list;
        int iQ2 = 0;
        while (i < size) {
            q61Var.f(i);
            iQ2 += l26.Q(l26.R(q61Var.b[i]));
            i++;
        }
        return iQ2;
    }

    public static void F(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.K(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue = ((Integer) list.get(i3)).intValue();
            iQ += iIntValue >= 0 ? l26.Q(iIntValue) : 10;
        }
        hVar.a.U(iQ);
        while (i2 < list.size()) {
            hVar.a.T(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static int G(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) * size) + E(list);
    }

    public static int H(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a31) {
            a31 a31Var = (a31) list;
            if (size <= 0) {
                return 0;
            }
            a31Var.f(0);
            throw null;
        }
        int iH = 0;
        for (int i = 0; i < size; i++) {
            iH += l26.h(l26.s(((Long) list.get(i)).longValue()));
        }
        return iH;
    }

    public static void I(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.I(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += l26.h(((Long) list.get(i3)).longValue());
        }
        hVar.a.U(iH);
        while (i2 < list.size()) {
            hVar.a.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int J(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) * size) + H(list);
    }

    public static int K(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q61)) {
            int iQ = 0;
            while (i < size) {
                iQ += l26.Q(((Integer) list.get(i)).intValue());
                i++;
            }
            return iQ;
        }
        q61 q61Var = (q61) list;
        int iQ2 = 0;
        while (i < size) {
            q61Var.f(i);
            iQ2 += l26.Q(q61Var.b[i]);
            i++;
        }
        return iQ2;
    }

    public static void L(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.H(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3 += 4;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            hVar.a.S(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static int M(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iP = l26.P(i) * size;
        if (!(list instanceof ap4)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                iP = (obj instanceof cy3 ? l26.i((cy3) obj) : l26.j((String) obj)) + iP;
                i2++;
            }
            return iP;
        }
        ap4 ap4Var = (ap4) list;
        while (i2 < size) {
            Object objA = ap4Var.a(i2);
            iP = (objA instanceof cy3 ? l26.i((cy3) objA) : l26.j((String) objA)) + iP;
            i2++;
        }
        return iP;
    }

    public static int N(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof a31) {
            a31 a31Var = (a31) list;
            if (size <= 0) {
                return 0;
            }
            a31Var.f(0);
            throw null;
        }
        int iH = 0;
        for (int i = 0; i < size; i++) {
            iH += l26.h(((Long) list.get(i)).longValue());
        }
        return iH;
    }

    public static void O(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3 += 8;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            hVar.a.B(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int P(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) * size) + K(list);
    }

    public static void Q(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.O(i, l26.R(((Integer) list.get(i2)).intValue()));
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += l26.Q(l26.R(((Integer) list.get(i3)).intValue()));
        }
        hVar.a.U(iQ);
        while (i2 < list.size()) {
            hVar.a.U(l26.R(((Integer) list.get(i2)).intValue()));
            i2++;
        }
    }

    public static int R(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) * size) + N(list);
    }

    public static void S(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.I(i, l26.s(((Long) list.get(i2)).longValue()));
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += l26.h(l26.s(((Long) list.get(i3)).longValue()));
        }
        hVar.a.U(iH);
        while (i2 < list.size()) {
            hVar.a.F(l26.s(((Long) list.get(i2)).longValue()));
            i2++;
        }
    }

    public static void T(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.O(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += l26.Q(((Integer) list.get(i3)).intValue());
        }
        hVar.a.U(iQ);
        while (i2 < list.size()) {
            hVar.a.U(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void U(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.I(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iH = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH += l26.h(((Long) list.get(i3)).longValue());
        }
        hVar.a.U(iH);
        while (i2 < list.size()) {
            hVar.a.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int a(int i, Object obj, f32 f32Var) {
        int iP = l26.P(i);
        int iA = ((t40) obj).a(f32Var);
        return l26.Q(iA) + iA + iP;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) + 1) * size;
    }

    public static int c(int i, List list, f32 f32Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iE += l26.e(i, (t40) list.get(i2), f32Var);
        }
        return iE;
    }

    public static int d(List list) {
        return list.size();
    }

    public static c43 e(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.a3");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (c43) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static Object f(Object obj, int i, List list, Object obj2, c43 c43Var) {
        return obj2;
    }

    public static void g(int i, List list, h hVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            hVar.a.u(i, (cy3) list.get(i2));
        }
    }

    public static void h(int i, List list, h hVar, f32 f32Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            hVar.f(i, list.get(i2), f32Var);
        }
    }

    public static void i(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.l(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3++;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            hVar.a.k(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void j(c43 c43Var, Object obj, Object obj2) {
        c43Var.getClass();
        sm1 sm1Var = (sm1) obj;
        du2 du2VarB = sm1Var.unknownFields;
        du2 du2Var = ((sm1) obj2).unknownFields;
        du2 du2Var2 = du2.f;
        if (!du2Var2.equals(du2Var)) {
            if (du2Var2.equals(du2VarB)) {
                du2VarB = du2.b(du2VarB, du2Var);
            } else {
                du2VarB.getClass();
                if (!du2Var.equals(du2Var2)) {
                    if (!du2VarB.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i = du2VarB.a + du2Var.a;
                    du2VarB.c(i);
                    System.arraycopy(du2Var.b, 0, du2VarB.b, du2VarB.a, du2Var.a);
                    System.arraycopy(du2Var.c, 0, du2VarB.c, du2VarB.a, du2Var.a);
                    du2VarB.a = i;
                }
            }
        }
        sm1Var.unknownFields = du2VarB;
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int l(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = l26.P(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iP += l26.i((cy3) list.get(i2));
        }
        return iP;
    }

    public static int m(int i, List list, f32 f32Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = l26.P(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iA = ((t40) list.get(i2)).a(f32Var);
            iP += l26.Q(iA) + iA;
        }
        return iP;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q61)) {
            int iY = 0;
            while (i < size) {
                iY += l26.y(((Integer) list.get(i)).intValue());
                i++;
            }
            return iY;
        }
        q61 q61Var = (q61) list;
        int iY2 = 0;
        while (i < size) {
            q61Var.f(i);
            iY2 += l26.y(q61Var.b[i]);
            i++;
        }
        return iY2;
    }

    public static void o(int i, List list, h hVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hVar.getClass();
        int i2 = 0;
        if (!(list instanceof ap4)) {
            while (i2 < list.size()) {
                hVar.a.v(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        ap4 ap4Var = (ap4) list;
        while (i2 < list.size()) {
            Object objA = ap4Var.a(i2);
            if (objA instanceof String) {
                hVar.a.v(i, (String) objA);
            } else {
                hVar.a.u(i, (cy3) objA);
            }
            i2++;
        }
    }

    public static void p(int i, List list, h hVar, f32 f32Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            hVar.a.t(i, (t40) list.get(i2), f32Var);
        }
    }

    public static void q(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                l26 l26Var = hVar.a;
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                l26Var.getClass();
                l26Var.E(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3 += 8;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            l26 l26Var2 = hVar.a;
            double dDoubleValue2 = ((Double) list.get(i2)).doubleValue();
            l26Var2.getClass();
            l26Var2.B(Double.doubleToRawLongBits(dDoubleValue2));
            i2++;
        }
    }

    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) * size) + n(list);
    }

    public static int s(List list) {
        return list.size() * 4;
    }

    public static void t(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.K(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += l26.y(((Integer) list.get(i3)).intValue());
        }
        hVar.a.U(iY);
        while (i2 < list.size()) {
            hVar.a.T(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static int u(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) + 4) * size;
    }

    public static int v(List list) {
        return list.size() * 8;
    }

    public static void w(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.H(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3 += 4;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            hVar.a.S(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l26.P(i) + 8) * size;
    }

    public static int y(List list) {
        int iQ;
        int iQ2;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof q61)) {
            int i2 = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                if (iIntValue >= 0) {
                    iQ = l26.Q(iIntValue);
                } else {
                    Logger logger = l26.b;
                    iQ = 10;
                }
                i2 += iQ;
                i++;
            }
            return i2;
        }
        q61 q61Var = (q61) list;
        int i3 = 0;
        while (i < size) {
            q61Var.f(i);
            int i4 = q61Var.b[i];
            if (i4 >= 0) {
                iQ2 = l26.Q(i4);
            } else {
                Logger logger2 = l26.b;
                iQ2 = 10;
            }
            i3 += iQ2;
            i++;
        }
        return i3;
    }

    public static void z(int i, List list, h hVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i2 = 0;
        if (!z) {
            hVar.getClass();
            while (i2 < list.size()) {
                hVar.a.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hVar.a.M(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = l26.b;
            i3 += 8;
        }
        hVar.a.U(i3);
        while (i2 < list.size()) {
            hVar.a.B(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
