package com.google.crypto.tink.shaded.protobuf;

import com.google.protobuf.Field;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class v0<T> implements g1<T> {
    private static final int[] r = new int[0];
    private static final Unsafe s = q1.D();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final s0 e;
    private final boolean f;
    private final boolean g;
    private final b1 h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final x0 m;
    private final g0 n;
    private final n1<?, ?> o;
    private final q<?> p;
    private final n0 q;

    private v0(int[] iArr, Object[] objArr, int i, int i2, s0 s0Var, b1 b1Var, boolean z, int[] iArr2, int i3, int i4, x0 x0Var, g0 g0Var, n1<?, ?> n1Var, q<?> qVar, n0 n0Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = s0Var instanceof y;
        this.h = b1Var;
        this.f = qVar != null && qVar.e(s0Var);
        this.i = z;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = x0Var;
        this.n = g0Var;
        this.o = n1Var;
        this.p = qVar;
        this.e = s0Var;
        this.q = n0Var;
    }

    private static boolean A(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean B(Object obj, int i, int i2) {
        List list = (List) q1.C(obj, T(i));
        if (list.isEmpty()) {
            return true;
        }
        g1 g1VarS = s(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!g1VarS.b(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    private boolean C(T t, int i, int i2) {
        if (this.q.g(q1.C(t, T(i))).isEmpty()) {
            return true;
        }
        this.q.b(r(i2));
        throw null;
    }

    private static boolean D(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof y) {
            return ((y) obj).A();
        }
        return true;
    }

    private boolean E(T t, T t2, int i) {
        long jF0 = f0(i) & 1048575;
        return q1.z(t, jF0) == q1.z(t2, jF0);
    }

    private boolean F(T t, int i, int i2) {
        return q1.z(t, (long) (f0(i2) & 1048575)) == i;
    }

    private static boolean G(int i) {
        return (i & 268435456) != 0;
    }

    private static <T> long H(T t, long j) {
        return q1.A(t, j);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.u.b<ET>> void I(com.google.crypto.tink.shaded.protobuf.n1<UT, UB> r18, com.google.crypto.tink.shaded.protobuf.q<ET> r19, T r20, com.google.crypto.tink.shaded.protobuf.f1 r21, com.google.crypto.tink.shaded.protobuf.p r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.v0.I(com.google.crypto.tink.shaded.protobuf.n1, com.google.crypto.tink.shaded.protobuf.q, java.lang.Object, com.google.crypto.tink.shaded.protobuf.f1, com.google.crypto.tink.shaded.protobuf.p):void");
    }

    private final <K, V> void J(Object obj, int i, Object obj2, p pVar, f1 f1Var) throws IOException {
        long jT = T(r0(i));
        Object objC = q1.C(obj, jT);
        if (objC == null) {
            objC = this.q.f(obj2);
            q1.R(obj, jT, objC);
        } else if (this.q.h(objC)) {
            Object objF = this.q.f(obj2);
            this.q.a(objF, objC);
            q1.R(obj, jT, objF);
            objC = objF;
        }
        Map<?, ?> mapE = this.q.e(objC);
        this.q.b(obj2);
        f1Var.K(mapE, null, pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K(T t, T t2, int i) {
        if (x(t2, i)) {
            long jT = T(r0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(t2, jT);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + S(i) + " is present but null: " + t2);
            }
            g1 g1VarS = s(i);
            if (!x(t, i)) {
                if (D(object)) {
                    Object objNewInstance = g1VarS.newInstance();
                    g1VarS.a(objNewInstance, object);
                    unsafe.putObject(t, jT, objNewInstance);
                } else {
                    unsafe.putObject(t, jT, object);
                }
                l0(t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jT);
            if (!D(object2)) {
                Object objNewInstance2 = g1VarS.newInstance();
                g1VarS.a(objNewInstance2, object2);
                unsafe.putObject(t, jT, objNewInstance2);
                object2 = objNewInstance2;
            }
            g1VarS.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L(T t, T t2, int i) {
        int iS = S(i);
        if (F(t2, iS, i)) {
            long jT = T(r0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(t2, jT);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + S(i) + " is present but null: " + t2);
            }
            g1 g1VarS = s(i);
            if (!F(t, iS, i)) {
                if (D(object)) {
                    Object objNewInstance = g1VarS.newInstance();
                    g1VarS.a(objNewInstance, object);
                    unsafe.putObject(t, jT, objNewInstance);
                } else {
                    unsafe.putObject(t, jT, object);
                }
                m0(t, iS, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jT);
            if (!D(object2)) {
                Object objNewInstance2 = g1VarS.newInstance();
                g1VarS.a(objNewInstance2, object2);
                unsafe.putObject(t, jT, objNewInstance2);
                object2 = objNewInstance2;
            }
            g1VarS.a(object2, object);
        }
    }

    private void M(T t, T t2, int i) {
        int iR0 = r0(i);
        long jT = T(iR0);
        int iS = S(i);
        switch (q0(iR0)) {
            case UNKNOWN_PREFIX_VALUE:
                if (x(t2, i)) {
                    q1.N(t, jT, q1.x(t2, jT));
                    l0(t, i);
                }
                break;
            case 1:
                if (x(t2, i)) {
                    q1.O(t, jT, q1.y(t2, jT));
                    l0(t, i);
                }
                break;
            case 2:
                if (x(t2, i)) {
                    q1.Q(t, jT, q1.A(t2, jT));
                    l0(t, i);
                }
                break;
            case 3:
                if (x(t2, i)) {
                    q1.Q(t, jT, q1.A(t2, jT));
                    l0(t, i);
                }
                break;
            case 4:
                if (x(t2, i)) {
                    q1.P(t, jT, q1.z(t2, jT));
                    l0(t, i);
                }
                break;
            case 5:
                if (x(t2, i)) {
                    q1.Q(t, jT, q1.A(t2, jT));
                    l0(t, i);
                }
                break;
            case 6:
                if (x(t2, i)) {
                    q1.P(t, jT, q1.z(t2, jT));
                    l0(t, i);
                }
                break;
            case 7:
                if (x(t2, i)) {
                    q1.H(t, jT, q1.r(t2, jT));
                    l0(t, i);
                }
                break;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                if (x(t2, i)) {
                    q1.R(t, jT, q1.C(t2, jT));
                    l0(t, i);
                }
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                K(t, t2, i);
                break;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                if (x(t2, i)) {
                    q1.R(t, jT, q1.C(t2, jT));
                    l0(t, i);
                }
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                if (x(t2, i)) {
                    q1.P(t, jT, q1.z(t2, jT));
                    l0(t, i);
                }
                break;
            case 12:
                if (x(t2, i)) {
                    q1.P(t, jT, q1.z(t2, jT));
                    l0(t, i);
                }
                break;
            case 13:
                if (x(t2, i)) {
                    q1.P(t, jT, q1.z(t2, jT));
                    l0(t, i);
                }
                break;
            case 14:
                if (x(t2, i)) {
                    q1.Q(t, jT, q1.A(t2, jT));
                    l0(t, i);
                }
                break;
            case 15:
                if (x(t2, i)) {
                    q1.P(t, jT, q1.z(t2, jT));
                    l0(t, i);
                }
                break;
            case 16:
                if (x(t2, i)) {
                    q1.Q(t, jT, q1.A(t2, jT));
                    l0(t, i);
                }
                break;
            case 17:
                K(t, t2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.n.a(t, t2, jT);
                break;
            case 50:
                i1.F(this.q, t, t2, jT);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (F(t2, iS, i)) {
                    q1.R(t, jT, q1.C(t2, jT));
                    m0(t, iS, i);
                }
                break;
            case 60:
                L(t, t2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (F(t2, iS, i)) {
                    q1.R(t, jT, q1.C(t2, jT));
                    m0(t, iS, i);
                }
                break;
            case 68:
                L(t, t2, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object N(T t, int i) {
        g1 g1VarS = s(i);
        long jT = T(r0(i));
        if (!x(t, i)) {
            return g1VarS.newInstance();
        }
        Object object = s.getObject(t, jT);
        if (D(object)) {
            return object;
        }
        Object objNewInstance = g1VarS.newInstance();
        if (object != null) {
            g1VarS.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object O(T t, int i, int i2) {
        g1 g1VarS = s(i2);
        if (!F(t, i, i2)) {
            return g1VarS.newInstance();
        }
        Object object = s.getObject(t, T(r0(i2)));
        if (D(object)) {
            return object;
        }
        Object objNewInstance = g1VarS.newInstance();
        if (object != null) {
            g1VarS.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> v0<T> P(Class<T> cls, q0 q0Var, x0 x0Var, g0 g0Var, n1<?, ?> n1Var, q<?> qVar, n0 n0Var) {
        return q0Var instanceof e1 ? R((e1) q0Var, x0Var, g0Var, n1Var, qVar, n0Var) : Q((k1) q0Var, x0Var, g0Var, n1Var, qVar, n0Var);
    }

    static <T> v0<T> Q(k1 k1Var, x0 x0Var, g0 g0Var, n1<?, ?> n1Var, q<?> qVar, n0 n0Var) {
        t[] tVarArrE = k1Var.e();
        if (tVarArrE.length != 0) {
            t tVar = tVarArrE[0];
            throw null;
        }
        int length = tVarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (tVarArrE.length > 0) {
            t tVar2 = tVarArrE[0];
            throw null;
        }
        int[] iArrD = k1Var.d();
        if (iArrD == null) {
            iArrD = r;
        }
        if (tVarArrE.length > 0) {
            t tVar3 = tVarArrE[0];
            throw null;
        }
        int[] iArr2 = r;
        int[] iArr3 = r;
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new v0<>(iArr, objArr, 0, 0, k1Var.b(), k1Var.c(), true, iArr4, iArrD.length, iArrD.length + iArr2.length, x0Var, g0Var, n1Var, qVar, n0Var);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static <T> v0<T> R(e1 e1Var, x0 x0Var, g0 g0Var, n1<?, ?> n1Var, q<?> qVar, n0 n0Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int iObjectFieldOffset3;
        int i22;
        java.lang.reflect.Field fieldK0;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        java.lang.reflect.Field fieldK1;
        int i26;
        Object obj2;
        java.lang.reflect.Field fieldK2;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        String strE = e1Var.e();
        int length = strE.length();
        char c = 55296;
        if (strE.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (strE.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = strE.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                cCharAt13 = strE.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i30;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            iCharAt = 0;
            i3 = 0;
            i7 = 0;
            i2 = 0;
            i6 = 0;
            iArr = r;
            i5 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = strE.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i15 = i35 + 1;
                    cCharAt8 = strE.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i15;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i15;
            }
            int i38 = i35 + 1;
            int iCharAt4 = strE.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt7 = strE.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt5 = strE.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt6 = strE.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt6 = strE.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt5 = strE.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            iCharAt = strE.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt4 = strE.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            int iCharAt7 = strE.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt3 = strE.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt8 = strE.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt2 = strE.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int iCharAt9 = strE.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt = strE.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i2 = (iCharAt3 * 2) + iCharAt4;
            int i59 = iCharAt7;
            i3 = iCharAt5;
            i4 = i59;
            i5 = iCharAt3;
            iArr = iArr2;
            i6 = iCharAt9;
            i32 = i56;
            i7 = iCharAt6;
        }
        Unsafe unsafe = s;
        Object[] objArrD = e1Var.d();
        Class<?> cls = e1Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i60 = i6 + i4;
        int i61 = i60;
        int i62 = i6;
        int i63 = 0;
        int i64 = 0;
        while (i32 < length) {
            int i65 = i32 + 1;
            int iCharAt10 = strE.charAt(i32);
            if (iCharAt10 >= c) {
                int i66 = iCharAt10 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i29 = i67 + 1;
                    cCharAt12 = strE.charAt(i67);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i66 |= (cCharAt12 & 8191) << i68;
                    i68 += 13;
                    i67 = i29;
                }
                iCharAt10 = i66 | (cCharAt12 << i68);
                i16 = i29;
            } else {
                i16 = i65;
            }
            int i69 = i16 + 1;
            int iCharAt11 = strE.charAt(i16);
            if (iCharAt11 >= c) {
                int i70 = iCharAt11 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i28 = i71 + 1;
                    cCharAt11 = strE.charAt(i71);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i28;
                }
                iCharAt11 = i70 | (cCharAt11 << i72);
                i17 = i28;
            } else {
                i17 = i69;
            }
            int i73 = iCharAt11 & 255;
            int i74 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int[] iArr4 = iArr3;
            if (i73 >= 51) {
                int i75 = i17 + 1;
                int iCharAt12 = strE.charAt(i17);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i76 = iCharAt12 & 8191;
                    int i77 = 13;
                    while (true) {
                        i27 = i75 + 1;
                        cCharAt10 = strE.charAt(i75);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i76 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i75 = i27;
                        c2 = 55296;
                    }
                    iCharAt12 = i76 | (cCharAt10 << i77);
                    i75 = i27;
                }
                int i78 = i73 - 51;
                int i79 = i75;
                if (i78 == 9 || i78 == 17) {
                    i24 = i2 + 1;
                    objArr[((i64 / 3) * 2) + 1] = objArrD[i2];
                } else {
                    if (i78 == 12 && (e1Var.c().equals(b1.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i24 = i2 + 1;
                        objArr[((i64 / 3) * 2) + 1] = objArrD[i2];
                    }
                    i25 = iCharAt12 * 2;
                    obj = objArrD[i25];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldK1 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldK1 = k0(cls, (String) obj);
                        objArrD[i25] = fieldK1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldK1);
                    i26 = i25 + 1;
                    obj2 = objArrD[i26];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldK2 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldK2 = k0(cls, (String) obj2);
                        objArrD[i26] = fieldK2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldK2);
                    i22 = iObjectFieldOffset4;
                    i21 = 0;
                    i18 = iCharAt10;
                    i32 = i79;
                }
                i2 = i24;
                i25 = iCharAt12 * 2;
                obj = objArrD[i25];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldK1 = (java.lang.reflect.Field) obj;
                } else {
                    fieldK1 = k0(cls, (String) obj);
                    objArrD[i25] = fieldK1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldK1);
                i26 = i25 + 1;
                obj2 = objArrD[i26];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldK2 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldK2 = k0(cls, (String) obj2);
                    objArrD[i26] = fieldK2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldK2);
                i22 = iObjectFieldOffset5;
                i21 = 0;
                i18 = iCharAt10;
                i32 = i79;
            } else {
                int i80 = i2 + 1;
                java.lang.reflect.Field fieldK3 = k0(cls, (String) objArrD[i2]);
                if (i73 == 9 || i73 == 17) {
                    i18 = iCharAt10;
                    objArr[((i64 / 3) * 2) + 1] = fieldK3.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i18 = iCharAt10;
                        i23 = i2 + 2;
                        objArr[((i64 / 3) * 2) + 1] = objArrD[i80];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i18 = iCharAt10;
                        if (e1Var.c() == b1.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i23 = i2 + 2;
                            objArr[((i64 / 3) * 2) + 1] = objArrD[i80];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK3);
                        if ((iCharAt11 & 4096) != 0 || i73 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        } else {
                            int i81 = i17 + 1;
                            int iCharAt13 = strE.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i82 = iCharAt13 & 8191;
                                int i83 = 13;
                                while (true) {
                                    i20 = i81 + 1;
                                    cCharAt9 = strE.charAt(i81);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i82 |= (cCharAt9 & 8191) << i83;
                                    i83 += 13;
                                    i81 = i20;
                                }
                                iCharAt13 = i82 | (cCharAt9 << i83);
                            } else {
                                i20 = i81;
                            }
                            int i84 = (i5 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i84];
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldK0 = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldK0 = k0(cls, (String) obj3);
                                objArrD[i84] = fieldK0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK0);
                            i21 = iCharAt13 % 32;
                        }
                        int i85 = iObjectFieldOffset2;
                        if (i73 >= 18 && i73 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        iObjectFieldOffset3 = i85;
                        i22 = iObjectFieldOffset;
                        i2 = i19;
                        i32 = i20;
                    } else {
                        if (i73 == 50) {
                            int i86 = i62 + 1;
                            iArr[i62] = i64;
                            int i87 = (i64 / 3) * 2;
                            int i88 = i2 + 2;
                            objArr[i87] = objArrD[i80];
                            if ((iCharAt11 & 2048) != 0) {
                                i19 = i2 + 3;
                                objArr[i87 + 1] = objArrD[i88];
                                i18 = iCharAt10;
                                i62 = i86;
                            } else {
                                i19 = i88;
                                i62 = i86;
                                i18 = iCharAt10;
                            }
                        } else {
                            i18 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK3);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i17;
                            i21 = 0;
                        }
                        int i89 = iObjectFieldOffset2;
                        if (i73 >= 18) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        iObjectFieldOffset3 = i89;
                        i22 = iObjectFieldOffset;
                        i2 = i19;
                        i32 = i20;
                    }
                    i19 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK3);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i17;
                        i21 = 0;
                    }
                    int i810 = iObjectFieldOffset2;
                    if (i73 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                    iObjectFieldOffset3 = i810;
                    i22 = iObjectFieldOffset;
                    i2 = i19;
                    i32 = i20;
                }
                i19 = i80;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK3);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i17;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i17;
                    i21 = 0;
                }
                int i811 = iObjectFieldOffset2;
                if (i73 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                iObjectFieldOffset3 = i811;
                i22 = iObjectFieldOffset;
                i2 = i19;
                i32 = i20;
            }
            int i90 = i64 + 1;
            iArr4[i64] = i18;
            int i91 = i64 + 2;
            int i92 = iObjectFieldOffset3;
            iArr4[i90] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i73 << 20) | i22;
            i64 += 3;
            iArr4[i91] = (i21 << 20) | i92;
            length = i74;
            iArr3 = iArr4;
            strE = strE;
            c = 55296;
        }
        return new v0<>(iArr3, objArr, i3, i7, e1Var.b(), e1Var.c(), false, iArr, i6, i60, x0Var, g0Var, n1Var, qVar, n0Var);
    }

    private int S(int i) {
        return this.a[i];
    }

    private static long T(int i) {
        return i & 1048575;
    }

    private static <T> boolean U(T t, long j) {
        return ((Boolean) q1.C(t, j)).booleanValue();
    }

    private static <T> double V(T t, long j) {
        return ((Double) q1.C(t, j)).doubleValue();
    }

    private static <T> float W(T t, long j) {
        return ((Float) q1.C(t, j)).floatValue();
    }

    private static <T> int X(T t, long j) {
        return ((Integer) q1.C(t, j)).intValue();
    }

    private static <T> long Y(T t, long j) {
        return ((Long) q1.C(t, j)).longValue();
    }

    private <K, V> int Z(T t, byte[] bArr, int i, int i2, int i3, long j, e.b bVar) throws IOException {
        Unsafe unsafe = s;
        Object objR = r(i3);
        Object object = unsafe.getObject(t, j);
        if (this.q.h(object)) {
            Object objF = this.q.f(objR);
            this.q.a(objF, object);
            unsafe.putObject(t, j, objF);
            object = objF;
        }
        this.q.b(objR);
        return k(bArr, i, i2, null, this.q.e(object), bVar);
    }

    private int b0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, e.b bVar) throws IOException {
        Unsafe unsafe = s;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(e.e(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(e.m(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM = e.M(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(bVar.b));
                unsafe.putInt(t, j2, i4);
                return iM;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iJ = e.J(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(bVar.a));
                unsafe.putInt(t, j2, i4);
                return iJ;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(e.k(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(e.i(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = e.M(bArr, i, bVar);
                unsafe.putObject(t, j, Boolean.valueOf(bVar.b != 0));
                unsafe.putInt(t, j2, i4);
                return iM2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = e.J(bArr, i, bVar);
                int i13 = bVar.a;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !r1.m(bArr, iJ2, iJ2 + i13)) {
                        throw b0.d();
                    }
                    unsafe.putObject(t, j, new String(bArr, iJ2, i13, a0.b));
                    iJ2 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return iJ2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objO = O(t, i4, i8);
                int iP = e.P(objO, s(i8), bArr, i, i2, bVar);
                p0(t, i4, i8, objO);
                return iP;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iC = e.c(bArr, i, bVar);
                unsafe.putObject(t, j, bVar.c);
                unsafe.putInt(t, j2, i4);
                return iC;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = e.J(bArr, i, bVar);
                int i14 = bVar.a;
                a0.e eVarQ = q(i8);
                if (eVarQ != null && !eVarQ.a(i14)) {
                    t(t).n(i3, Long.valueOf(i14));
                    return iJ3;
                }
                unsafe.putObject(t, j, Integer.valueOf(i14));
                unsafe.putInt(t, j2, i4);
                return iJ3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = e.J(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(i.c(bVar.a)));
                unsafe.putInt(t, j2, i4);
                return iJ4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = e.M(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(i.d(bVar.b)));
                unsafe.putInt(t, j2, i4);
                return iM3;
            case 68:
                if (i5 == 3) {
                    Object objO2 = O(t, i4, i8);
                    int iO = e.O(objO2, s(i8), bArr, i, i2, (i3 & (-8)) | 4, bVar);
                    p0(t, i4, i8, objO2);
                    return iO;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int c0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, e.b bVar) throws IOException {
        int iK;
        Unsafe unsafe = s;
        a0.i iVarB = (a0.i) unsafe.getObject(t, j2);
        if (!iVarB.l()) {
            int size = iVarB.size();
            iVarB = iVarB.b(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, iVarB);
        }
        a0.i iVar = iVarB;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return e.t(bArr, i, iVar, bVar);
                }
                if (i5 == 1) {
                    return e.f(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return e.w(bArr, i, iVar, bVar);
                }
                if (i5 == 5) {
                    return e.n(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return e.A(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.N(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return e.z(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.K(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return e.v(bArr, i, iVar, bVar);
                }
                if (i5 == 1) {
                    return e.l(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return e.u(bArr, i, iVar, bVar);
                }
                if (i5 == 5) {
                    return e.j(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return e.s(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.b(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? e.E(i3, bArr, i, i2, iVar, bVar) : e.F(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return e.r(s(i6), i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return e.d(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iK = e.K(i3, bArr, i, i2, iVar, bVar);
                    }
                    return i;
                }
                iK = e.z(bArr, i, iVar, bVar);
                i1.A(t, i4, iVar, q(i6), null, this.o);
                return iK;
            case 33:
            case 47:
                if (i5 == 2) {
                    return e.x(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.B(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return e.y(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.C(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return e.p(s(i6), i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            default:
                return i;
        }
    }

    private int d0(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return n0(i, 0);
    }

    private int e0(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return n0(i, i2);
    }

    private int f0(int i) {
        return this.a[i + 2];
    }

    private <E> void g0(Object obj, long j, f1 f1Var, g1<E> g1Var, p pVar) throws IOException {
        f1Var.O(this.n.c(obj, j), g1Var, pVar);
    }

    private boolean h(T t, T t2, int i) {
        return x(t, i) == x(t2, i);
    }

    private <E> void h0(Object obj, int i, f1 f1Var, g1<E> g1Var, p pVar) throws IOException {
        f1Var.L(this.n.c(obj, T(i)), g1Var, pVar);
    }

    private static <T> boolean i(T t, long j) {
        return q1.r(t, j);
    }

    private void i0(Object obj, int i, f1 f1Var) throws IOException {
        if (w(i)) {
            q1.R(obj, T(i), f1Var.H());
        } else if (this.g) {
            q1.R(obj, T(i), f1Var.F());
        } else {
            q1.R(obj, T(i), f1Var.g());
        }
    }

    private static void j(Object obj) {
        if (D(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private void j0(Object obj, int i, f1 f1Var) throws IOException {
        if (w(i)) {
            f1Var.z(this.n.c(obj, T(i)));
        } else {
            f1Var.n(this.n.c(obj, T(i)));
        }
    }

    private <K, V> int k(byte[] bArr, int i, int i2, l0.a<K, V> aVar, Map<K, V> map, e.b bVar) throws IOException {
        int iJ = e.J(bArr, i, bVar);
        int i3 = bVar.a;
        if (i3 < 0 || i3 > i2 - iJ) {
            throw b0.m();
        }
        throw null;
    }

    private static java.lang.reflect.Field k0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static <T> double l(T t, long j) {
        return q1.x(t, j);
    }

    private void l0(T t, int i) {
        int iF0 = f0(i);
        long j = 1048575 & iF0;
        if (j == 1048575) {
            return;
        }
        q1.P(t, j, (1 << (iF0 >>> 20)) | q1.z(t, j));
    }

    private boolean m(T t, T t2, int i) {
        int iR0 = r0(i);
        long jT = T(iR0);
        switch (q0(iR0)) {
            case UNKNOWN_PREFIX_VALUE:
                return h(t, t2, i) && Double.doubleToLongBits(q1.x(t, jT)) == Double.doubleToLongBits(q1.x(t2, jT));
            case 1:
                return h(t, t2, i) && Float.floatToIntBits(q1.y(t, jT)) == Float.floatToIntBits(q1.y(t2, jT));
            case 2:
                return h(t, t2, i) && q1.A(t, jT) == q1.A(t2, jT);
            case 3:
                return h(t, t2, i) && q1.A(t, jT) == q1.A(t2, jT);
            case 4:
                return h(t, t2, i) && q1.z(t, jT) == q1.z(t2, jT);
            case 5:
                return h(t, t2, i) && q1.A(t, jT) == q1.A(t2, jT);
            case 6:
                return h(t, t2, i) && q1.z(t, jT) == q1.z(t2, jT);
            case 7:
                return h(t, t2, i) && q1.r(t, jT) == q1.r(t2, jT);
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return h(t, t2, i) && i1.I(q1.C(t, jT), q1.C(t2, jT));
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return h(t, t2, i) && i1.I(q1.C(t, jT), q1.C(t2, jT));
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return h(t, t2, i) && i1.I(q1.C(t, jT), q1.C(t2, jT));
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return h(t, t2, i) && q1.z(t, jT) == q1.z(t2, jT);
            case 12:
                return h(t, t2, i) && q1.z(t, jT) == q1.z(t2, jT);
            case 13:
                return h(t, t2, i) && q1.z(t, jT) == q1.z(t2, jT);
            case 14:
                return h(t, t2, i) && q1.A(t, jT) == q1.A(t2, jT);
            case 15:
                return h(t, t2, i) && q1.z(t, jT) == q1.z(t2, jT);
            case 16:
                return h(t, t2, i) && q1.A(t, jT) == q1.A(t2, jT);
            case 17:
                return h(t, t2, i) && i1.I(q1.C(t, jT), q1.C(t2, jT));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return i1.I(q1.C(t, jT), q1.C(t2, jT));
            case 50:
                return i1.I(q1.C(t, jT), q1.C(t2, jT));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return E(t, t2, i) && i1.I(q1.C(t, jT), q1.C(t2, jT));
            default:
                return true;
        }
    }

    private void m0(T t, int i, int i2) {
        q1.P(t, f0(i2) & 1048575, i);
    }

    private <UT, UB> UB n(Object obj, int i, UB ub, n1<UT, UB> n1Var, Object obj2) {
        a0.e eVarQ;
        int iS = S(i);
        Object objC = q1.C(obj, T(r0(i)));
        return (objC == null || (eVarQ = q(i)) == null) ? ub : (UB) o(i, iS, this.q.e(objC), eVarQ, ub, n1Var, obj2);
    }

    private int n0(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iS = S(i4);
            if (i == iS) {
                return i4;
            }
            if (i < iS) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private <K, V, UT, UB> UB o(int i, int i2, Map<K, V> map, a0.e eVar, UB ub, n1<UT, UB> n1Var, Object obj) {
        this.q.b(r(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = n1Var.f(obj);
                }
                h.C0030h c0030hN = h.n(l0.b(null, next.getKey(), next.getValue()));
                try {
                    l0.d(c0030hN.b(), null, next.getKey(), next.getValue());
                    n1Var.d(ub, i2, c0030hN.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private void o0(T t, int i, Object obj) {
        s.putObject(t, T(r0(i)), obj);
        l0(t, i);
    }

    private static <T> float p(T t, long j) {
        return q1.y(t, j);
    }

    private void p0(T t, int i, int i2, Object obj) {
        s.putObject(t, T(r0(i2)), obj);
        m0(t, i, i2);
    }

    private a0.e q(int i) {
        return (a0.e) this.b[((i / 3) * 2) + 1];
    }

    private static int q0(int i) {
        return (i & 267386880) >>> 20;
    }

    private Object r(int i) {
        return this.b[(i / 3) * 2];
    }

    private int r0(int i) {
        return this.a[i + 1];
    }

    private g1 s(int i) {
        int i2 = (i / 3) * 2;
        g1 g1Var = (g1) this.b[i2];
        if (g1Var != null) {
            return g1Var;
        }
        g1<T> g1VarC = c1.a().c((Class) this.b[i2 + 1]);
        this.b[i2] = g1VarC;
        return g1VarC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void s0(T t, t1 t1Var) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        v0<T> v0Var = this;
        if (v0Var.f) {
            u<T> uVarC = v0Var.p.c(t);
            if (uVarC.m()) {
                entry = null;
                it = null;
            } else {
                Iterator itS = uVarC.s();
                entry = (Map.Entry) itS.next();
                it = itS;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = v0Var.a.length;
        Unsafe unsafe = s;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iR0 = v0Var.r0(i5);
            int iS = v0Var.S(i5);
            int iQ0 = q0(iR0);
            if (iQ0 <= 17) {
                int i7 = v0Var.a[i5 + 2];
                z = true;
                int i8 = i7 & 1048575;
                if (i8 != i4) {
                    i6 = i8 == 1048575 ? 0 : unsafe.getInt(t, i8);
                    i4 = i8;
                }
                i = i4;
                i2 = i6;
                i3 = 1 << (i7 >>> 20);
            } else {
                z = true;
                i = i4;
                i2 = i6;
                i3 = 0;
            }
            while (entry != null && v0Var.p.a(entry) <= iS) {
                v0Var.p.j(t1Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jT = T(iR0);
            switch (iQ0) {
                case UNKNOWN_PREFIX_VALUE:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.z(iS, l(t, jT));
                    }
                    break;
                case 1:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.F(iS, p(t, jT));
                    }
                    v0Var = this;
                    break;
                case 2:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.C(iS, unsafe.getLong(t, jT));
                    }
                    v0Var = this;
                    break;
                case 3:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.e(iS, unsafe.getLong(t, jT));
                    }
                    v0Var = this;
                    break;
                case 4:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.g(iS, unsafe.getInt(t, jT));
                    }
                    v0Var = this;
                    break;
                case 5:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.m(iS, unsafe.getLong(t, jT));
                    }
                    v0Var = this;
                    break;
                case 6:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.c(iS, unsafe.getInt(t, jT));
                    }
                    v0Var = this;
                    break;
                case 7:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.n(iS, i(t, jT));
                    }
                    v0Var = this;
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        v0Var.v0(iS, unsafe.getObject(t, jT), t1Var);
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.M(iS, unsafe.getObject(t, jT), v0Var.s(i5));
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.O(iS, (h) unsafe.getObject(t, jT));
                    }
                    v0Var = this;
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.k(iS, unsafe.getInt(t, jT));
                    }
                    v0Var = this;
                    break;
                case 12:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.G(iS, unsafe.getInt(t, jT));
                    }
                    v0Var = this;
                    break;
                case 13:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.o(iS, unsafe.getInt(t, jT));
                    }
                    v0Var = this;
                    break;
                case 14:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.w(iS, unsafe.getLong(t, jT));
                    }
                    v0Var = this;
                    break;
                case 15:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.I(iS, unsafe.getInt(t, jT));
                    }
                    v0Var = this;
                    break;
                case 16:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.j(iS, unsafe.getLong(t, jT));
                    }
                    v0Var = this;
                    break;
                case 17:
                    if (v0Var.y(t, i5, i, i2, i3)) {
                        t1Var.K(iS, unsafe.getObject(t, jT), v0Var.s(i5));
                    }
                    break;
                case 18:
                    i1.O(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 19:
                    i1.S(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 20:
                    i1.V(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 21:
                    i1.d0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 22:
                    i1.U(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 23:
                    i1.R(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 24:
                    i1.Q(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 25:
                    i1.M(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 26:
                    i1.b0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var);
                    break;
                case 27:
                    i1.W(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, v0Var.s(i5));
                    break;
                case 28:
                    i1.N(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var);
                    break;
                case 29:
                    z2 = false;
                    i1.c0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 30:
                    z2 = false;
                    i1.P(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 31:
                    z2 = false;
                    i1.X(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 32:
                    z2 = false;
                    i1.Y(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 33:
                    z2 = false;
                    i1.Z(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 34:
                    z2 = false;
                    i1.a0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, false);
                    break;
                case 35:
                    i1.O(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 36:
                    i1.S(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 37:
                    i1.V(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 38:
                    i1.d0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 39:
                    i1.U(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 40:
                    i1.R(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 41:
                    i1.Q(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 42:
                    i1.M(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 43:
                    i1.c0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 44:
                    i1.P(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 45:
                    i1.X(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 46:
                    i1.Y(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 47:
                    i1.Z(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 48:
                    i1.a0(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, z);
                    break;
                case 49:
                    i1.T(v0Var.S(i5), (List) unsafe.getObject(t, jT), t1Var, v0Var.s(i5));
                    break;
                case 50:
                    v0Var.u0(t1Var, iS, unsafe.getObject(t, jT), i5);
                    break;
                case 51:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.z(iS, V(t, jT));
                    }
                    break;
                case 52:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.F(iS, W(t, jT));
                    }
                    break;
                case 53:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.C(iS, Y(t, jT));
                    }
                    break;
                case 54:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.e(iS, Y(t, jT));
                    }
                    break;
                case 55:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.g(iS, X(t, jT));
                    }
                    break;
                case 56:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.m(iS, Y(t, jT));
                    }
                    break;
                case 57:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.c(iS, X(t, jT));
                    }
                    break;
                case 58:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.n(iS, U(t, jT));
                    }
                    break;
                case 59:
                    if (v0Var.F(t, iS, i5)) {
                        v0Var.v0(iS, unsafe.getObject(t, jT), t1Var);
                    }
                    break;
                case 60:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.M(iS, unsafe.getObject(t, jT), v0Var.s(i5));
                    }
                    break;
                case 61:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.O(iS, (h) unsafe.getObject(t, jT));
                    }
                    break;
                case 62:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.k(iS, X(t, jT));
                    }
                    break;
                case 63:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.G(iS, X(t, jT));
                    }
                    break;
                case 64:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.o(iS, X(t, jT));
                    }
                    break;
                case 65:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.w(iS, Y(t, jT));
                    }
                    break;
                case 66:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.I(iS, X(t, jT));
                    }
                    break;
                case 67:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.j(iS, Y(t, jT));
                    }
                    break;
                case 68:
                    if (v0Var.F(t, iS, i5)) {
                        t1Var.K(iS, unsafe.getObject(t, jT), v0Var.s(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i6 = i2;
            i4 = i;
            entry = entry;
        }
        while (entry != null) {
            v0Var.p.j(t1Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        v0Var.w0(v0Var.o, t, t1Var);
    }

    static o1 t(Object obj) {
        y yVar = (y) obj;
        o1 o1Var = yVar.unknownFields;
        if (o1Var != o1.c()) {
            return o1Var;
        }
        o1 o1VarK = o1.k();
        yVar.unknownFields = o1VarK;
        return o1VarK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void t0(T t, t1 t1Var) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        w0(this.o, t, t1Var);
        if (this.f) {
            u<T> uVarC = this.p.c(t);
            if (uVarC.m()) {
                itG = null;
                entry = null;
            } else {
                itG = uVarC.g();
                entry = (Map.Entry) itG.next();
            }
        } else {
            itG = null;
            entry = null;
        }
        for (int length = this.a.length - 3; length >= 0; length -= 3) {
            int iR0 = r0(length);
            int iS = S(length);
            while (entry != null && this.p.a(entry) > iS) {
                this.p.j(t1Var, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (q0(iR0)) {
                case UNKNOWN_PREFIX_VALUE:
                    if (x(t, length)) {
                        t1Var.z(iS, l(t, T(iR0)));
                    }
                    break;
                case 1:
                    if (x(t, length)) {
                        t1Var.F(iS, p(t, T(iR0)));
                    }
                    break;
                case 2:
                    if (x(t, length)) {
                        t1Var.C(iS, H(t, T(iR0)));
                    }
                    break;
                case 3:
                    if (x(t, length)) {
                        t1Var.e(iS, H(t, T(iR0)));
                    }
                    break;
                case 4:
                    if (x(t, length)) {
                        t1Var.g(iS, v(t, T(iR0)));
                    }
                    break;
                case 5:
                    if (x(t, length)) {
                        t1Var.m(iS, H(t, T(iR0)));
                    }
                    break;
                case 6:
                    if (x(t, length)) {
                        t1Var.c(iS, v(t, T(iR0)));
                    }
                    break;
                case 7:
                    if (x(t, length)) {
                        t1Var.n(iS, i(t, T(iR0)));
                    }
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if (x(t, length)) {
                        v0(iS, q1.C(t, T(iR0)), t1Var);
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if (x(t, length)) {
                        t1Var.M(iS, q1.C(t, T(iR0)), s(length));
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if (x(t, length)) {
                        t1Var.O(iS, (h) q1.C(t, T(iR0)));
                    }
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if (x(t, length)) {
                        t1Var.k(iS, v(t, T(iR0)));
                    }
                    break;
                case 12:
                    if (x(t, length)) {
                        t1Var.G(iS, v(t, T(iR0)));
                    }
                    break;
                case 13:
                    if (x(t, length)) {
                        t1Var.o(iS, v(t, T(iR0)));
                    }
                    break;
                case 14:
                    if (x(t, length)) {
                        t1Var.w(iS, H(t, T(iR0)));
                    }
                    break;
                case 15:
                    if (x(t, length)) {
                        t1Var.I(iS, v(t, T(iR0)));
                    }
                    break;
                case 16:
                    if (x(t, length)) {
                        t1Var.j(iS, H(t, T(iR0)));
                    }
                    break;
                case 17:
                    if (x(t, length)) {
                        t1Var.K(iS, q1.C(t, T(iR0)), s(length));
                    }
                    break;
                case 18:
                    i1.O(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 19:
                    i1.S(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 20:
                    i1.V(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 21:
                    i1.d0(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 22:
                    i1.U(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 23:
                    i1.R(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 24:
                    i1.Q(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 25:
                    i1.M(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 26:
                    i1.b0(S(length), (List) q1.C(t, T(iR0)), t1Var);
                    break;
                case 27:
                    i1.W(S(length), (List) q1.C(t, T(iR0)), t1Var, s(length));
                    break;
                case 28:
                    i1.N(S(length), (List) q1.C(t, T(iR0)), t1Var);
                    break;
                case 29:
                    i1.c0(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 30:
                    i1.P(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 31:
                    i1.X(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 32:
                    i1.Y(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 33:
                    i1.Z(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 34:
                    i1.a0(S(length), (List) q1.C(t, T(iR0)), t1Var, false);
                    break;
                case 35:
                    i1.O(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 36:
                    i1.S(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 37:
                    i1.V(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 38:
                    i1.d0(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 39:
                    i1.U(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 40:
                    i1.R(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 41:
                    i1.Q(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 42:
                    i1.M(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 43:
                    i1.c0(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 44:
                    i1.P(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 45:
                    i1.X(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 46:
                    i1.Y(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 47:
                    i1.Z(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 48:
                    i1.a0(S(length), (List) q1.C(t, T(iR0)), t1Var, true);
                    break;
                case 49:
                    i1.T(S(length), (List) q1.C(t, T(iR0)), t1Var, s(length));
                    break;
                case 50:
                    u0(t1Var, iS, q1.C(t, T(iR0)), length);
                    break;
                case 51:
                    if (F(t, iS, length)) {
                        t1Var.z(iS, V(t, T(iR0)));
                    }
                    break;
                case 52:
                    if (F(t, iS, length)) {
                        t1Var.F(iS, W(t, T(iR0)));
                    }
                    break;
                case 53:
                    if (F(t, iS, length)) {
                        t1Var.C(iS, Y(t, T(iR0)));
                    }
                    break;
                case 54:
                    if (F(t, iS, length)) {
                        t1Var.e(iS, Y(t, T(iR0)));
                    }
                    break;
                case 55:
                    if (F(t, iS, length)) {
                        t1Var.g(iS, X(t, T(iR0)));
                    }
                    break;
                case 56:
                    if (F(t, iS, length)) {
                        t1Var.m(iS, Y(t, T(iR0)));
                    }
                    break;
                case 57:
                    if (F(t, iS, length)) {
                        t1Var.c(iS, X(t, T(iR0)));
                    }
                    break;
                case 58:
                    if (F(t, iS, length)) {
                        t1Var.n(iS, U(t, T(iR0)));
                    }
                    break;
                case 59:
                    if (F(t, iS, length)) {
                        v0(iS, q1.C(t, T(iR0)), t1Var);
                    }
                    break;
                case 60:
                    if (F(t, iS, length)) {
                        t1Var.M(iS, q1.C(t, T(iR0)), s(length));
                    }
                    break;
                case 61:
                    if (F(t, iS, length)) {
                        t1Var.O(iS, (h) q1.C(t, T(iR0)));
                    }
                    break;
                case 62:
                    if (F(t, iS, length)) {
                        t1Var.k(iS, X(t, T(iR0)));
                    }
                    break;
                case 63:
                    if (F(t, iS, length)) {
                        t1Var.G(iS, X(t, T(iR0)));
                    }
                    break;
                case 64:
                    if (F(t, iS, length)) {
                        t1Var.o(iS, X(t, T(iR0)));
                    }
                    break;
                case 65:
                    if (F(t, iS, length)) {
                        t1Var.w(iS, Y(t, T(iR0)));
                    }
                    break;
                case 66:
                    if (F(t, iS, length)) {
                        t1Var.I(iS, X(t, T(iR0)));
                    }
                    break;
                case 67:
                    if (F(t, iS, length)) {
                        t1Var.j(iS, Y(t, T(iR0)));
                    }
                    break;
                case 68:
                    if (F(t, iS, length)) {
                        t1Var.K(iS, q1.C(t, T(iR0)), s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(t1Var, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private <UT, UB> int u(n1<UT, UB> n1Var, T t) {
        return n1Var.h(n1Var.g(t));
    }

    private <K, V> void u0(t1 t1Var, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            this.q.b(r(i2));
            t1Var.J(i, null, this.q.g(obj));
        }
    }

    private static <T> int v(T t, long j) {
        return q1.z(t, j);
    }

    private void v0(int i, Object obj, t1 t1Var) throws IOException {
        if (obj instanceof String) {
            t1Var.d(i, (String) obj);
        } else {
            t1Var.O(i, (h) obj);
        }
    }

    private static boolean w(int i) {
        return (i & 536870912) != 0;
    }

    private <UT, UB> void w0(n1<UT, UB> n1Var, T t, t1 t1Var) throws IOException {
        n1Var.t(n1Var.g(t), t1Var);
    }

    private boolean x(T t, int i) {
        boolean zEquals;
        int iF0 = f0(i);
        long j = 1048575 & iF0;
        if (j != 1048575) {
            return ((1 << (iF0 >>> 20)) & q1.z(t, j)) != 0;
        }
        int iR0 = r0(i);
        long jT = T(iR0);
        switch (q0(iR0)) {
            case UNKNOWN_PREFIX_VALUE:
                return Double.doubleToRawLongBits(q1.x(t, jT)) != 0;
            case 1:
                return Float.floatToRawIntBits(q1.y(t, jT)) != 0;
            case 2:
                return q1.A(t, jT) != 0;
            case 3:
                return q1.A(t, jT) != 0;
            case 4:
                return q1.z(t, jT) != 0;
            case 5:
                return q1.A(t, jT) != 0;
            case 6:
                return q1.z(t, jT) != 0;
            case 7:
                return q1.r(t, jT);
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                Object objC = q1.C(t, jT);
                if (objC instanceof String) {
                    zEquals = ((String) objC).isEmpty();
                } else {
                    if (!(objC instanceof h)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = h.b.equals(objC);
                }
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return q1.C(t, jT) != null;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                zEquals = h.b.equals(q1.C(t, jT));
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return q1.z(t, jT) != 0;
            case 12:
                return q1.z(t, jT) != 0;
            case 13:
                return q1.z(t, jT) != 0;
            case 14:
                return q1.A(t, jT) != 0;
            case 15:
                return q1.z(t, jT) != 0;
            case 16:
                return q1.A(t, jT) != 0;
            case 17:
                return q1.C(t, jT) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean y(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return x(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean z(Object obj, int i, g1 g1Var) {
        return g1Var.b(q1.C(obj, T(i)));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void a(T t, T t2) {
        j(t);
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            M(t, t2, i);
        }
        i1.G(this.o, t, t2);
        if (this.f) {
            i1.E(this.p, t, t2);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    int a0(T r27, byte[] r28, int r29, int r30, int r31, com.google.crypto.tink.shaded.protobuf.e.b r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.v0.a0(java.lang.Object, byte[], int, int, int, com.google.crypto.tink.shaded.protobuf.e$b):int");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public final boolean b(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.k) {
            int i6 = this.j[i4];
            int iS = this.S(i6);
            int iR0 = this.r0(i6);
            int i7 = this.a[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = s.getInt(t, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            v0<T> v0Var = this;
            T t2 = t;
            if (G(iR0) && !v0Var.y(t2, i6, i, i2, i9)) {
                return false;
            }
            int iQ0 = q0(iR0);
            if (iQ0 == 9 || iQ0 == 17) {
                if (v0Var.y(t2, i6, i, i2, i9) && !z(t2, iR0, v0Var.s(i6))) {
                    return false;
                }
            } else if (iQ0 == 27) {
                if (!v0Var.B(t2, iR0, i6)) {
                    return false;
                }
            } else if (iQ0 == 60 || iQ0 == 68) {
                if (v0Var.F(t2, iS, i6) && !z(t2, iR0, v0Var.s(i6))) {
                    return false;
                }
            } else if (iQ0 != 49) {
                if (iQ0 == 50 && !v0Var.C(t2, iR0, i6)) {
                    return false;
                }
            } else if (!v0Var.B(t2, iR0, i6)) {
                return false;
            }
            i4++;
            this = v0Var;
            t = t2;
            i3 = i;
            i5 = i2;
        }
        v0<T> v0Var2 = this;
        return !v0Var2.f || v0Var2.p.c(t).o();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void c(T t) {
        if (D(t)) {
            if (t instanceof y) {
                y yVar = (y) t;
                yVar.l();
                yVar.k();
                yVar.C();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iR0 = r0(i);
                long jT = T(iR0);
                int iQ0 = q0(iR0);
                if (iQ0 != 9) {
                    if (iQ0 != 60 && iQ0 != 68) {
                        switch (iQ0) {
                            case 17:
                                if (x(t, i)) {
                                    s(i).c(s.getObject(t, jT));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.n.b(t, jT);
                                break;
                            case 50:
                                Unsafe unsafe = s;
                                Object object = unsafe.getObject(t, jT);
                                if (object != null) {
                                    unsafe.putObject(t, jT, this.q.c(object));
                                }
                                break;
                        }
                    } else if (F(t, S(i), i)) {
                        s(i).c(s.getObject(t, jT));
                    }
                } else if (x(t, i)) {
                    s(i).c(s.getObject(t, jT));
                }
            }
            this.o.j(t);
            if (this.f) {
                this.p.f(t);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
  0x0552: PHI (r0v5 com.google.crypto.tink.shaded.protobuf.v0<T>) = 
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v27 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v33 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
  (r0v1 com.google.crypto.tink.shaded.protobuf.v0<T>)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0552: PHI (r1v2 T) = 
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v3 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
  (r1v1 T)
 binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public int d(T t) {
        int i;
        int i2;
        int iQ;
        int iX;
        int i3;
        int iT;
        int iV;
        v0<T> v0Var = this;
        T t2 = t;
        Unsafe unsafe = s;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (i5 < v0Var.a.length) {
            int iR0 = v0Var.r0(i5);
            int iQ0 = q0(iR0);
            int iS = v0Var.S(i5);
            int i9 = v0Var.a[i5 + 2];
            int i10 = i9 & i4;
            if (iQ0 <= 17) {
                if (i10 != i8) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(t2, i10);
                    i8 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = i7;
            long jT = T(iR0);
            if (iQ0 < v.DOUBLE_LIST_PACKED.id() || iQ0 > v.SINT64_LIST_PACKED.id()) {
                i10 = 0;
            }
            switch (iQ0) {
                case UNKNOWN_PREFIX_VALUE:
                    if (!v0Var.y(t2, i5, i8, i6, i)) {
                        i7 = i11;
                    } else {
                        i2 = k.i(iS, 0.0d);
                        i7 = i11 + i2;
                    }
                    break;
                case 1:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iQ = k.q(iS, 0.0f);
                        i7 = i11 + iQ;
                        v0Var = this;
                        t2 = t;
                    }
                    v0Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 2:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.x(iS, unsafe.getLong(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 3:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.W(iS, unsafe.getLong(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 4:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.v(iS, unsafe.getInt(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 5:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iQ = k.o(iS, 0L);
                        i7 = i11 + iQ;
                        v0Var = this;
                        t2 = t;
                    }
                    v0Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 6:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iQ = k.m(iS, 0);
                        i7 = i11 + iQ;
                        v0Var = this;
                        t2 = t;
                    }
                    v0Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 7:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iQ = k.d(iS, true);
                        i7 = i11 + iQ;
                        v0Var = this;
                        t2 = t;
                    }
                    v0Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        Object object = unsafe.getObject(t2, jT);
                        iX = object instanceof h ? k.g(iS, (h) object) : k.R(iS, (String) object);
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if (!v0Var.y(t2, i5, i8, i6, i)) {
                        i7 = i11;
                    } else {
                        i2 = i1.o(iS, unsafe.getObject(t2, jT), v0Var.s(i5));
                        i7 = i11 + i2;
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.g(iS, (h) unsafe.getObject(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.U(iS, unsafe.getInt(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 12:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.k(iS, unsafe.getInt(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 13:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iQ = k.J(iS, 0);
                        i7 = i11 + iQ;
                        v0Var = this;
                        t2 = t;
                    }
                    v0Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 14:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iQ = k.L(iS, 0L);
                        i7 = i11 + iQ;
                        v0Var = this;
                        t2 = t;
                    }
                    v0Var = this;
                    t2 = t;
                    i7 = i11;
                    break;
                case 15:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.N(iS, unsafe.getInt(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 16:
                    if (v0Var.y(t2, i5, i8, i6, i)) {
                        iX = k.P(iS, unsafe.getLong(t2, jT));
                        i7 = i11 + iX;
                        v0Var = this;
                    }
                    v0Var = this;
                    i7 = i11;
                    break;
                case 17:
                    if (!v0Var.y(t2, i5, i8, i6, i)) {
                        i7 = i11;
                    } else {
                        i2 = k.s(iS, (s0) unsafe.getObject(t2, jT), v0Var.s(i5));
                        i7 = i11 + i2;
                    }
                    break;
                case 18:
                    i2 = i1.h(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 19:
                    i2 = i1.f(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 20:
                    i2 = i1.m(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 21:
                    i2 = i1.x(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 22:
                    i2 = i1.k(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 23:
                    i2 = i1.h(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 24:
                    i2 = i1.f(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 25:
                    i2 = i1.a(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 26:
                    i2 = i1.u(iS, (List) unsafe.getObject(t2, jT));
                    i7 = i11 + i2;
                    break;
                case 27:
                    i2 = i1.p(iS, (List) unsafe.getObject(t2, jT), v0Var.s(i5));
                    i7 = i11 + i2;
                    break;
                case 28:
                    i2 = i1.c(iS, (List) unsafe.getObject(t2, jT));
                    i7 = i11 + i2;
                    break;
                case 29:
                    i2 = i1.v(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 30:
                    i2 = i1.d(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 31:
                    i2 = i1.f(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 32:
                    i2 = i1.h(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 33:
                    i2 = i1.q(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 34:
                    i2 = i1.s(iS, (List) unsafe.getObject(t2, jT), false);
                    i7 = i11 + i2;
                    break;
                case 35:
                    i3 = i1.i((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 36:
                    i3 = i1.g((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 37:
                    i3 = i1.n((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 38:
                    i3 = i1.y((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 39:
                    i3 = i1.l((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 40:
                    i3 = i1.i((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 41:
                    i3 = i1.g((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 42:
                    i3 = i1.b((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 43:
                    i3 = i1.w((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 44:
                    i3 = i1.e((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 45:
                    i3 = i1.g((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 46:
                    i3 = i1.i((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 47:
                    i3 = i1.r((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 48:
                    i3 = i1.t((List) unsafe.getObject(t2, jT));
                    if (i3 <= 0) {
                        i7 = i11;
                    } else {
                        if (v0Var.i) {
                            unsafe.putInt(t2, i10, i3);
                        }
                        iT = k.T(iS);
                        iV = k.V(i3);
                        i7 = i11 + iT + iV + i3;
                    }
                    break;
                case 49:
                    i2 = i1.j(iS, (List) unsafe.getObject(t2, jT), v0Var.s(i5));
                    i7 = i11 + i2;
                    break;
                case 50:
                    i2 = v0Var.q.d(iS, unsafe.getObject(t2, jT), v0Var.r(i5));
                    i7 = i11 + i2;
                    break;
                case 51:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.i(iS, 0.0d);
                        i7 = i11 + i2;
                    }
                    break;
                case 52:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.q(iS, 0.0f);
                        i7 = i11 + i2;
                    }
                    break;
                case 53:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.x(iS, Y(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 54:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.W(iS, Y(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 55:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.v(iS, X(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 56:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.o(iS, 0L);
                        i7 = i11 + i2;
                    }
                    break;
                case 57:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.m(iS, 0);
                        i7 = i11 + i2;
                    }
                    break;
                case 58:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.d(iS, true);
                        i7 = i11 + i2;
                    }
                    break;
                case 59:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        Object object2 = unsafe.getObject(t2, jT);
                        i2 = object2 instanceof h ? k.g(iS, (h) object2) : k.R(iS, (String) object2);
                        i7 = i11 + i2;
                    }
                    break;
                case 60:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = i1.o(iS, unsafe.getObject(t2, jT), v0Var.s(i5));
                        i7 = i11 + i2;
                    }
                    break;
                case 61:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.g(iS, (h) unsafe.getObject(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 62:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.U(iS, X(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 63:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.k(iS, X(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 64:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.J(iS, 0);
                        i7 = i11 + i2;
                    }
                    break;
                case 65:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.L(iS, 0L);
                        i7 = i11 + i2;
                    }
                    break;
                case 66:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.N(iS, X(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 67:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.P(iS, Y(t2, jT));
                        i7 = i11 + i2;
                    }
                    break;
                case 68:
                    if (!v0Var.F(t2, iS, i5)) {
                        i7 = i11;
                    } else {
                        i2 = k.s(iS, (s0) unsafe.getObject(t2, jT), v0Var.s(i5));
                        i7 = i11 + i2;
                    }
                    break;
                default:
                    i7 = i11;
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        int iU = i7 + v0Var.u(v0Var.o, t2);
        return v0Var.f ? iU + v0Var.p.c(t2).l() : iU;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void e(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        a0(t, bArr, i, i2, 0, bVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public boolean equals(T t, T t2) {
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            if (!m(t, t2, i)) {
                return false;
            }
        }
        if (!this.o.g(t).equals(this.o.g(t2))) {
            return false;
        }
        if (this.f) {
            return this.p.c(t).equals(this.p.c(t2));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void f(T t, f1 f1Var, p pVar) throws IOException {
        pVar.getClass();
        j(t);
        I(this.o, this.p, t, f1Var, pVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public void g(T t, t1 t1Var) throws IOException {
        if (t1Var.B() == t1.a.DESCENDING) {
            t0(t, t1Var);
        } else {
            s0(t, t1Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public int hashCode(T t) {
        int i;
        int iF;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iR0 = r0(i3);
            int iS = S(i3);
            long jT = T(iR0);
            int iHashCode = 37;
            switch (q0(iR0)) {
                case UNKNOWN_PREFIX_VALUE:
                    i = i2 * 53;
                    iF = a0.f(Double.doubleToLongBits(q1.x(t, jT)));
                    i2 = i + iF;
                    break;
                case 1:
                    i = i2 * 53;
                    iF = Float.floatToIntBits(q1.y(t, jT));
                    i2 = i + iF;
                    break;
                case 2:
                    i = i2 * 53;
                    iF = a0.f(q1.A(t, jT));
                    i2 = i + iF;
                    break;
                case 3:
                    i = i2 * 53;
                    iF = a0.f(q1.A(t, jT));
                    i2 = i + iF;
                    break;
                case 4:
                    i = i2 * 53;
                    iF = q1.z(t, jT);
                    i2 = i + iF;
                    break;
                case 5:
                    i = i2 * 53;
                    iF = a0.f(q1.A(t, jT));
                    i2 = i + iF;
                    break;
                case 6:
                    i = i2 * 53;
                    iF = q1.z(t, jT);
                    i2 = i + iF;
                    break;
                case 7:
                    i = i2 * 53;
                    iF = a0.c(q1.r(t, jT));
                    i2 = i + iF;
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    i = i2 * 53;
                    iF = ((String) q1.C(t, jT)).hashCode();
                    i2 = i + iF;
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    Object objC = q1.C(t, jT);
                    if (objC != null) {
                        iHashCode = objC.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    i = i2 * 53;
                    iF = q1.C(t, jT).hashCode();
                    i2 = i + iF;
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    i = i2 * 53;
                    iF = q1.z(t, jT);
                    i2 = i + iF;
                    break;
                case 12:
                    i = i2 * 53;
                    iF = q1.z(t, jT);
                    i2 = i + iF;
                    break;
                case 13:
                    i = i2 * 53;
                    iF = q1.z(t, jT);
                    i2 = i + iF;
                    break;
                case 14:
                    i = i2 * 53;
                    iF = a0.f(q1.A(t, jT));
                    i2 = i + iF;
                    break;
                case 15:
                    i = i2 * 53;
                    iF = q1.z(t, jT);
                    i2 = i + iF;
                    break;
                case 16:
                    i = i2 * 53;
                    iF = a0.f(q1.A(t, jT));
                    i2 = i + iF;
                    break;
                case 17:
                    Object objC2 = q1.C(t, jT);
                    if (objC2 != null) {
                        iHashCode = objC2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iF = q1.C(t, jT).hashCode();
                    i2 = i + iF;
                    break;
                case 50:
                    i = i2 * 53;
                    iF = q1.C(t, jT).hashCode();
                    i2 = i + iF;
                    break;
                case 51:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.f(Double.doubleToLongBits(V(t, jT)));
                        i2 = i + iF;
                    }
                    break;
                case 52:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = Float.floatToIntBits(W(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 53:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.f(Y(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 54:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.f(Y(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 55:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = X(t, jT);
                        i2 = i + iF;
                    }
                    break;
                case 56:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.f(Y(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 57:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = X(t, jT);
                        i2 = i + iF;
                    }
                    break;
                case 58:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.c(U(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 59:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = ((String) q1.C(t, jT)).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 60:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = q1.C(t, jT).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 61:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = q1.C(t, jT).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 62:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = X(t, jT);
                        i2 = i + iF;
                    }
                    break;
                case 63:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = X(t, jT);
                        i2 = i + iF;
                    }
                    break;
                case 64:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = X(t, jT);
                        i2 = i + iF;
                    }
                    break;
                case 65:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.f(Y(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 66:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = X(t, jT);
                        i2 = i + iF;
                    }
                    break;
                case 67:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = a0.f(Y(t, jT));
                        i2 = i + iF;
                    }
                    break;
                case 68:
                    if (F(t, iS, i3)) {
                        i = i2 * 53;
                        iF = q1.C(t, jT).hashCode();
                        i2 = i + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.o.g(t).hashCode();
        return this.f ? (iHashCode2 * 53) + this.p.c(t).hashCode() : iHashCode2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g1
    public T newInstance() {
        return (T) this.m.newInstance(this.e);
    }
}
