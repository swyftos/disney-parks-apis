package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class t0<T> implements f1<T> {
    private static final int[] r = new int[0];
    private static final Unsafe s = q1.D();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final q0 e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final v0 m;
    private final g0 n;
    private final m1<?, ?> o;
    private final q<?> p;
    private final l0 q;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s1.b.values().length];
            a = iArr;
            try {
                iArr[s1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[s1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[s1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[s1.b.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[s1.b.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[s1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[s1.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[s1.b.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[s1.b.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[s1.b.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[s1.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[s1.b.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[s1.b.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[s1.b.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[s1.b.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[s1.b.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[s1.b.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private t0(int[] iArr, Object[] objArr, int i, int i2, q0 q0Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, v0 v0Var, g0 g0Var, m1<?, ?> m1Var, q<?> qVar, l0 l0Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = q0Var instanceof GeneratedMessageLite;
        this.h = z;
        this.f = qVar != null && qVar.e(q0Var);
        this.i = z2;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = v0Var;
        this.n = g0Var;
        this.o = m1Var;
        this.p = qVar;
        this.e = q0Var;
        this.q = l0Var;
    }

    private boolean A(T t, int i) {
        boolean zEquals;
        int iJ0 = j0(i);
        long j = 1048575 & iJ0;
        if (j != 1048575) {
            return ((1 << (iJ0 >>> 20)) & q1.z(t, j)) != 0;
        }
        int iV0 = v0(i);
        long jW = W(iV0);
        switch (u0(iV0)) {
            case UNKNOWN_PREFIX_VALUE:
                return Double.doubleToRawLongBits(q1.x(t, jW)) != 0;
            case 1:
                return Float.floatToRawIntBits(q1.y(t, jW)) != 0;
            case 2:
                return q1.A(t, jW) != 0;
            case 3:
                return q1.A(t, jW) != 0;
            case 4:
                return q1.z(t, jW) != 0;
            case 5:
                return q1.A(t, jW) != 0;
            case 6:
                return q1.z(t, jW) != 0;
            case 7:
                return q1.r(t, jW);
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                Object objC = q1.C(t, jW);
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
                return q1.C(t, jW) != null;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                zEquals = h.b.equals(q1.C(t, jW));
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return q1.z(t, jW) != 0;
            case 12:
                return q1.z(t, jW) != 0;
            case 13:
                return q1.z(t, jW) != 0;
            case 14:
                return q1.A(t, jW) != 0;
            case 15:
                return q1.z(t, jW) != 0;
            case 16:
                return q1.A(t, jW) != 0;
            case 17:
                return q1.C(t, jW) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private void A0(int i, Object obj, t1 t1Var) throws IOException {
        if (obj instanceof String) {
            t1Var.d(i, (String) obj);
        } else {
            t1Var.J(i, (h) obj);
        }
    }

    private boolean B(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return A(t, i);
        }
        return (i3 & i4) != 0;
    }

    private <UT, UB> void B0(m1<UT, UB> m1Var, T t, t1 t1Var) throws IOException {
        m1Var.t(m1Var.g(t), t1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean C(Object obj, int i, f1 f1Var) {
        return f1Var.b(q1.C(obj, W(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean D(Object obj, int i, int i2) {
        List list = (List) q1.C(obj, W(i));
        if (list.isEmpty()) {
            return true;
        }
        f1 f1VarT = t(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!f1VarT.b(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.f1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private boolean E(T t, int i, int i2) {
        Map<?, ?> mapG = this.q.g(q1.C(t, W(i)));
        if (mapG.isEmpty()) {
            return true;
        }
        if (this.q.b(s(i2)).c.getJavaType() != s1.c.MESSAGE) {
            return true;
        }
        ?? C = 0;
        for (Object obj : mapG.values()) {
            if (C == 0) {
                C = C;
                C = b1.a().c(obj.getClass());
            }
            C = C;
            if (!C.b(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean F(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean G(T t, T t2, int i) {
        long jJ0 = j0(i) & 1048575;
        return q1.z(t, jJ0) == q1.z(t2, jJ0);
    }

    private boolean H(T t, int i, int i2) {
        return q1.z(t, (long) (j0(i2) & 1048575)) == i;
    }

    private static boolean I(int i) {
        return (i & 268435456) != 0;
    }

    private static List<?> J(Object obj, long j) {
        return (List) q1.C(obj, j);
    }

    private static <T> long K(T t, long j) {
        return q1.A(t, j);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends com.google.protobuf.u.b<ET>> void L(com.google.protobuf.m1<UT, UB> r17, com.google.protobuf.q<ET> r18, T r19, com.google.protobuf.e1 r20, com.google.protobuf.p r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.t0.L(com.google.protobuf.m1, com.google.protobuf.q, java.lang.Object, com.google.protobuf.e1, com.google.protobuf.p):void");
    }

    private final <K, V> void M(Object obj, int i, Object obj2, p pVar, e1 e1Var) throws IOException {
        long jW = W(v0(i));
        Object objC = q1.C(obj, jW);
        if (objC == null) {
            objC = this.q.f(obj2);
            q1.R(obj, jW, objC);
        } else if (this.q.h(objC)) {
            Object objF = this.q.f(obj2);
            this.q.a(objF, objC);
            q1.R(obj, jW, objF);
            objC = objF;
        }
        e1Var.I(this.q.e(objC), this.q.b(obj2), pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N(T t, T t2, int i) {
        if (A(t2, i)) {
            long jW = W(v0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(t2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + V(i) + " is present but null: " + t2);
            }
            f1 f1VarT = t(i);
            if (!A(t, i)) {
                if (F(object)) {
                    Object objNewInstance = f1VarT.newInstance();
                    f1VarT.a(objNewInstance, object);
                    unsafe.putObject(t, jW, objNewInstance);
                } else {
                    unsafe.putObject(t, jW, object);
                }
                p0(t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jW);
            if (!F(object2)) {
                Object objNewInstance2 = f1VarT.newInstance();
                f1VarT.a(objNewInstance2, object2);
                unsafe.putObject(t, jW, objNewInstance2);
                object2 = objNewInstance2;
            }
            f1VarT.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O(T t, T t2, int i) {
        int iV = V(i);
        if (H(t2, iV, i)) {
            long jW = W(v0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(t2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + V(i) + " is present but null: " + t2);
            }
            f1 f1VarT = t(i);
            if (!H(t, iV, i)) {
                if (F(object)) {
                    Object objNewInstance = f1VarT.newInstance();
                    f1VarT.a(objNewInstance, object);
                    unsafe.putObject(t, jW, objNewInstance);
                } else {
                    unsafe.putObject(t, jW, object);
                }
                q0(t, iV, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jW);
            if (!F(object2)) {
                Object objNewInstance2 = f1VarT.newInstance();
                f1VarT.a(objNewInstance2, object2);
                unsafe.putObject(t, jW, objNewInstance2);
                object2 = objNewInstance2;
            }
            f1VarT.a(object2, object);
        }
    }

    private void P(T t, T t2, int i) {
        int iV0 = v0(i);
        long jW = W(iV0);
        int iV = V(i);
        switch (u0(iV0)) {
            case UNKNOWN_PREFIX_VALUE:
                if (A(t2, i)) {
                    q1.N(t, jW, q1.x(t2, jW));
                    p0(t, i);
                }
                break;
            case 1:
                if (A(t2, i)) {
                    q1.O(t, jW, q1.y(t2, jW));
                    p0(t, i);
                }
                break;
            case 2:
                if (A(t2, i)) {
                    q1.Q(t, jW, q1.A(t2, jW));
                    p0(t, i);
                }
                break;
            case 3:
                if (A(t2, i)) {
                    q1.Q(t, jW, q1.A(t2, jW));
                    p0(t, i);
                }
                break;
            case 4:
                if (A(t2, i)) {
                    q1.P(t, jW, q1.z(t2, jW));
                    p0(t, i);
                }
                break;
            case 5:
                if (A(t2, i)) {
                    q1.Q(t, jW, q1.A(t2, jW));
                    p0(t, i);
                }
                break;
            case 6:
                if (A(t2, i)) {
                    q1.P(t, jW, q1.z(t2, jW));
                    p0(t, i);
                }
                break;
            case 7:
                if (A(t2, i)) {
                    q1.H(t, jW, q1.r(t2, jW));
                    p0(t, i);
                }
                break;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                if (A(t2, i)) {
                    q1.R(t, jW, q1.C(t2, jW));
                    p0(t, i);
                }
                break;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                N(t, t2, i);
                break;
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                if (A(t2, i)) {
                    q1.R(t, jW, q1.C(t2, jW));
                    p0(t, i);
                }
                break;
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                if (A(t2, i)) {
                    q1.P(t, jW, q1.z(t2, jW));
                    p0(t, i);
                }
                break;
            case 12:
                if (A(t2, i)) {
                    q1.P(t, jW, q1.z(t2, jW));
                    p0(t, i);
                }
                break;
            case 13:
                if (A(t2, i)) {
                    q1.P(t, jW, q1.z(t2, jW));
                    p0(t, i);
                }
                break;
            case 14:
                if (A(t2, i)) {
                    q1.Q(t, jW, q1.A(t2, jW));
                    p0(t, i);
                }
                break;
            case 15:
                if (A(t2, i)) {
                    q1.P(t, jW, q1.z(t2, jW));
                    p0(t, i);
                }
                break;
            case 16:
                if (A(t2, i)) {
                    q1.Q(t, jW, q1.A(t2, jW));
                    p0(t, i);
                }
                break;
            case 17:
                N(t, t2, i);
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
                this.n.d(t, t2, jW);
                break;
            case 50:
                h1.F(this.q, t, t2, jW);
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
                if (H(t2, iV, i)) {
                    q1.R(t, jW, q1.C(t2, jW));
                    q0(t, iV, i);
                }
                break;
            case 60:
                O(t, t2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (H(t2, iV, i)) {
                    q1.R(t, jW, q1.C(t2, jW));
                    q0(t, iV, i);
                }
                break;
            case 68:
                O(t, t2, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object Q(T t, int i) {
        f1 f1VarT = t(i);
        long jW = W(v0(i));
        if (!A(t, i)) {
            return f1VarT.newInstance();
        }
        Object object = s.getObject(t, jW);
        if (F(object)) {
            return object;
        }
        Object objNewInstance = f1VarT.newInstance();
        if (object != null) {
            f1VarT.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object R(T t, int i, int i2) {
        f1 f1VarT = t(i2);
        if (!H(t, i, i2)) {
            return f1VarT.newInstance();
        }
        Object object = s.getObject(t, W(v0(i2)));
        if (F(object)) {
            return object;
        }
        Object objNewInstance = f1VarT.newInstance();
        if (object != null) {
            f1VarT.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> t0<T> S(Class<T> cls, o0 o0Var, v0 v0Var, g0 g0Var, m1<?, ?> m1Var, q<?> qVar, l0 l0Var) {
        return o0Var instanceof d1 ? U((d1) o0Var, v0Var, g0Var, m1Var, qVar, l0Var) : T((j1) o0Var, v0Var, g0Var, m1Var, qVar, l0Var);
    }

    static <T> t0<T> T(j1 j1Var, v0 v0Var, g0 g0Var, m1<?, ?> m1Var, q<?> qVar, l0 l0Var) {
        boolean z = j1Var.c() == a1.PROTO3;
        t[] tVarArrE = j1Var.e();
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
        int[] iArrD = j1Var.d();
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
        return new t0<>(iArr, objArr, 0, 0, j1Var.b(), z, true, iArr4, iArrD.length, iArrD.length + iArr2.length, v0Var, g0Var, m1Var, qVar, l0Var);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0257  */
    /* JADX WARN: Code duplicated, block: B:124:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0275  */
    /* JADX WARN: Code duplicated, block: B:128:0x0278  */
    /* JADX WARN: Code duplicated, block: B:176:0x0365  */
    static <T> t0<T> U(d1 d1Var, v0 v0Var, g0 g0Var, m1<?, ?> m1Var, q<?> qVar, l0 l0Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i16;
        int i17;
        int i18;
        java.lang.reflect.Field fieldO0;
        char cCharAt9;
        int i19;
        int i20;
        Object obj;
        java.lang.reflect.Field fieldO1;
        int i21;
        Object obj2;
        java.lang.reflect.Field fieldO2;
        int i22;
        char cCharAt10;
        int i23;
        char cCharAt11;
        int i24;
        char cCharAt12;
        int i25;
        char cCharAt13;
        boolean z = d1Var.c() == a1.PROTO3;
        String strE = d1Var.e();
        int length = strE.length();
        char c = 55296;
        if (strE.charAt(0) >= 55296) {
            int i26 = 1;
            while (true) {
                i = i26 + 1;
                if (strE.charAt(i26) < 55296) {
                    break;
                }
                i26 = i;
            }
        } else {
            i = 1;
        }
        int i27 = i + 1;
        int iCharAt5 = strE.charAt(i);
        if (iCharAt5 >= 55296) {
            int i28 = iCharAt5 & 8191;
            int i29 = 13;
            while (true) {
                i25 = i27 + 1;
                cCharAt13 = strE.charAt(i27);
                if (cCharAt13 < 55296) {
                    break;
                }
                i28 |= (cCharAt13 & 8191) << i29;
                i29 += 13;
                i27 = i25;
            }
            iCharAt5 = i28 | (cCharAt13 << i29);
            i27 = i25;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i3 = 0;
            iCharAt4 = 0;
            i2 = 0;
            iArr = r;
            i4 = 0;
        } else {
            int i30 = i27 + 1;
            int iCharAt6 = strE.charAt(i27);
            if (iCharAt6 >= 55296) {
                int i31 = iCharAt6 & 8191;
                int i32 = 13;
                while (true) {
                    i12 = i30 + 1;
                    cCharAt8 = strE.charAt(i30);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i31 |= (cCharAt8 & 8191) << i32;
                    i32 += 13;
                    i30 = i12;
                }
                iCharAt6 = i31 | (cCharAt8 << i32);
                i30 = i12;
            }
            int i33 = i30 + 1;
            int iCharAt7 = strE.charAt(i30);
            if (iCharAt7 >= 55296) {
                int i34 = iCharAt7 & 8191;
                int i35 = 13;
                while (true) {
                    i11 = i33 + 1;
                    cCharAt7 = strE.charAt(i33);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt7 & 8191) << i35;
                    i35 += 13;
                    i33 = i11;
                }
                iCharAt7 = i34 | (cCharAt7 << i35);
                i33 = i11;
            }
            int i36 = i33 + 1;
            iCharAt = strE.charAt(i33);
            if (iCharAt >= 55296) {
                int i37 = iCharAt & 8191;
                int i38 = 13;
                while (true) {
                    i10 = i36 + 1;
                    cCharAt6 = strE.charAt(i36);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt6 & 8191) << i38;
                    i38 += 13;
                    i36 = i10;
                }
                iCharAt = i37 | (cCharAt6 << i38);
                i36 = i10;
            }
            int i39 = i36 + 1;
            iCharAt2 = strE.charAt(i36);
            if (iCharAt2 >= 55296) {
                int i40 = iCharAt2 & 8191;
                int i41 = 13;
                while (true) {
                    i9 = i39 + 1;
                    cCharAt5 = strE.charAt(i39);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt5 & 8191) << i41;
                    i41 += 13;
                    i39 = i9;
                }
                iCharAt2 = i40 | (cCharAt5 << i41);
                i39 = i9;
            }
            int i42 = i39 + 1;
            iCharAt3 = strE.charAt(i39);
            if (iCharAt3 >= 55296) {
                int i43 = iCharAt3 & 8191;
                int i44 = 13;
                while (true) {
                    i8 = i42 + 1;
                    cCharAt4 = strE.charAt(i42);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt4 & 8191) << i44;
                    i44 += 13;
                    i42 = i8;
                }
                iCharAt3 = i43 | (cCharAt4 << i44);
                i42 = i8;
            }
            int i45 = i42 + 1;
            int iCharAt8 = strE.charAt(i42);
            if (iCharAt8 >= 55296) {
                int i46 = iCharAt8 & 8191;
                int i47 = 13;
                while (true) {
                    i7 = i45 + 1;
                    cCharAt3 = strE.charAt(i45);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt3 & 8191) << i47;
                    i47 += 13;
                    i45 = i7;
                }
                iCharAt8 = i46 | (cCharAt3 << i47);
                i45 = i7;
            }
            int i48 = i45 + 1;
            int iCharAt9 = strE.charAt(i45);
            if (iCharAt9 >= 55296) {
                int i49 = iCharAt9 & 8191;
                int i50 = 13;
                while (true) {
                    i6 = i48 + 1;
                    cCharAt2 = strE.charAt(i48);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt2 & 8191) << i50;
                    i50 += 13;
                    i48 = i6;
                }
                iCharAt9 = i49 | (cCharAt2 << i50);
                i48 = i6;
            }
            int i51 = i48 + 1;
            iCharAt4 = strE.charAt(i48);
            if (iCharAt4 >= 55296) {
                int i52 = iCharAt4 & 8191;
                int i53 = 13;
                while (true) {
                    i5 = i51 + 1;
                    cCharAt = strE.charAt(i51);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i52 |= (cCharAt & 8191) << i53;
                    i53 += 13;
                    i51 = i5;
                }
                iCharAt4 = i52 | (cCharAt << i53);
                i51 = i5;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = (iCharAt6 * 2) + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i4 = iCharAt6;
            i27 = i51;
        }
        Unsafe unsafe = s;
        Object[] objArrD = d1Var.d();
        Class<?> cls = d1Var.b().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i54 = i3 + iCharAt4;
        int i55 = i54;
        int i56 = iCharAt4;
        int i57 = 0;
        int i58 = 0;
        while (i27 < length) {
            int i59 = i27 + 1;
            int iCharAt10 = strE.charAt(i27);
            if (iCharAt10 >= c) {
                int i60 = iCharAt10 & 8191;
                int i61 = i59;
                int i62 = 13;
                while (true) {
                    i24 = i61 + 1;
                    cCharAt12 = strE.charAt(i61);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i60 |= (cCharAt12 & 8191) << i62;
                    i62 += 13;
                    i61 = i24;
                }
                iCharAt10 = i60 | (cCharAt12 << i62);
                i13 = i24;
            } else {
                i13 = i59;
            }
            int i63 = i13 + 1;
            int iCharAt11 = strE.charAt(i13);
            if (iCharAt11 >= c) {
                int i64 = iCharAt11 & 8191;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i23 = i65 + 1;
                    cCharAt11 = strE.charAt(i65);
                    i14 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt11 & 8191) << i66;
                    i66 += 13;
                    i65 = i23;
                    length = i14;
                }
                iCharAt11 = i64 | (cCharAt11 << i66);
                i15 = i23;
            } else {
                i14 = length;
                i15 = i63;
            }
            int i67 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i57] = i58;
                i57++;
            }
            int i68 = iCharAt10;
            if (i67 >= 51) {
                int i69 = i15 + 1;
                int iCharAt12 = strE.charAt(i15);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i70 = iCharAt12 & 8191;
                    int i71 = 13;
                    while (true) {
                        i22 = i69 + 1;
                        cCharAt10 = strE.charAt(i69);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i70 |= (cCharAt10 & 8191) << i71;
                        i71 += 13;
                        i69 = i22;
                        c2 = 55296;
                    }
                    iCharAt12 = i70 | (cCharAt10 << i71);
                    i69 = i22;
                }
                int i72 = i67 - 51;
                int i73 = iCharAt12;
                if (i72 == 9 || i72 == 17) {
                    i19 = i2 + 1;
                    objArr[((i58 / 3) * 2) + 1] = objArrD[i2];
                } else {
                    if (i72 == 12 && !z) {
                        i19 = i2 + 1;
                        objArr[((i58 / 3) * 2) + 1] = objArrD[i2];
                    }
                    i20 = i73 * 2;
                    obj = objArrD[i20];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldO1 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldO1 = o0(cls, (String) obj);
                        objArrD[i20] = fieldO1;
                    }
                    int i74 = i69;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO1);
                    i21 = i20 + 1;
                    obj2 = objArrD[i21];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldO2 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldO2 = o0(cls, (String) obj2);
                        objArrD[i21] = fieldO2;
                    }
                    strE = strE;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO2);
                    i27 = i74;
                    i18 = iObjectFieldOffset3;
                    i17 = 0;
                }
                i2 = i19;
                i20 = i73 * 2;
                obj = objArrD[i20];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldO1 = (java.lang.reflect.Field) obj;
                } else {
                    fieldO1 = o0(cls, (String) obj);
                    objArrD[i20] = fieldO1;
                }
                int i75 = i69;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO1);
                i21 = i20 + 1;
                obj2 = objArrD[i21];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldO2 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldO2 = o0(cls, (String) obj2);
                    objArrD[i21] = fieldO2;
                }
                strE = strE;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO2);
                i27 = i75;
                i18 = iObjectFieldOffset4;
                i17 = 0;
            } else {
                int i76 = i2 + 1;
                java.lang.reflect.Field fieldO3 = o0(cls, (String) objArrD[i2]);
                if (i67 == 9 || i67 == 17) {
                    objArr[((i58 / 3) * 2) + 1] = fieldO3.getType();
                } else {
                    if (i67 == 27 || i67 == 49) {
                        i2 += 2;
                        objArr[((i58 / 3) * 2) + 1] = objArrD[i76];
                    } else if (i67 == 12 || i67 == 30 || i67 == 44) {
                        if (!z) {
                            i2 += 2;
                            objArr[((i58 / 3) * 2) + 1] = objArrD[i76];
                        }
                    } else if (i67 == 50) {
                        int i77 = i56 + 1;
                        iArr[i56] = i58;
                        int i78 = (i58 / 3) * 2;
                        int i79 = i2 + 2;
                        objArr[i78] = objArrD[i76];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr[i78 + 1] = objArrD[i79];
                            i2 += 3;
                        } else {
                            i2 = i79;
                        }
                        i56 = i77;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
                    if ((iCharAt11 & 4096) == 4096 || i67 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i16 = i15;
                        i17 = 0;
                    } else {
                        int i80 = i15 + 1;
                        int iCharAt13 = strE.charAt(i15);
                        if (iCharAt13 >= 55296) {
                            int i81 = iCharAt13 & 8191;
                            int i82 = 13;
                            while (true) {
                                i16 = i80 + 1;
                                cCharAt9 = strE.charAt(i80);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i81 |= (cCharAt9 & 8191) << i82;
                                i82 += 13;
                                i80 = i16;
                            }
                            iCharAt13 = i81 | (cCharAt9 << i82);
                        } else {
                            i16 = i80;
                        }
                        int i83 = (i4 * 2) + (iCharAt13 / 32);
                        Object obj3 = objArrD[i83];
                        if (obj3 instanceof java.lang.reflect.Field) {
                            fieldO0 = (java.lang.reflect.Field) obj3;
                        } else {
                            fieldO0 = o0(cls, (String) obj3);
                            objArrD[i83] = fieldO0;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO0);
                        i17 = iCharAt13 % 32;
                    }
                    if (i67 >= 18 && i67 <= 49) {
                        iArr[i55] = iObjectFieldOffset;
                        i55++;
                    }
                    i18 = iObjectFieldOffset;
                    i27 = i16;
                }
                i2 = i76;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i16 = i15;
                    i17 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i16 = i15;
                    i17 = 0;
                }
                if (i67 >= 18) {
                    iArr[i55] = iObjectFieldOffset;
                    i55++;
                }
                i18 = iObjectFieldOffset;
                i27 = i16;
            }
            int i84 = i58 + 1;
            iArr4[i58] = i68;
            int i85 = i58 + 2;
            int i86 = iObjectFieldOffset2;
            iArr4[i84] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i67 << 20) | i18;
            i58 += 3;
            iArr4[i85] = (i17 << 20) | i86;
            iArr3 = iArr4;
            length = i14;
            strE = strE;
            c = 55296;
        }
        return new t0<>(iArr3, objArr, iCharAt, iCharAt2, d1Var.b(), z, false, iArr, iCharAt4, i54, v0Var, g0Var, m1Var, qVar, l0Var);
    }

    private int V(int i) {
        return this.a[i];
    }

    private static long W(int i) {
        return i & 1048575;
    }

    private static <T> boolean X(T t, long j) {
        return ((Boolean) q1.C(t, j)).booleanValue();
    }

    private static <T> double Y(T t, long j) {
        return ((Double) q1.C(t, j)).doubleValue();
    }

    private static <T> float Z(T t, long j) {
        return ((Float) q1.C(t, j)).floatValue();
    }

    private static <T> int a0(T t, long j) {
        return ((Integer) q1.C(t, j)).intValue();
    }

    private static <T> long b0(T t, long j) {
        return ((Long) q1.C(t, j)).longValue();
    }

    private <K, V> int c0(T t, byte[] bArr, int i, int i2, int i3, long j, e.b bVar) throws IOException {
        Unsafe unsafe = s;
        Object objS = s(i3);
        Object object = unsafe.getObject(t, j);
        if (this.q.h(object)) {
            Object objF = this.q.f(objS);
            this.q.a(objF, object);
            unsafe.putObject(t, j, objF);
            object = objF;
        }
        return k(bArr, i, i2, this.q.b(objS), this.q.e(object), bVar);
    }

    private int d0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, e.b bVar) throws IOException {
        Unsafe unsafe = s;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(e.d(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(e.l(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iL = e.L(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(bVar.b));
                unsafe.putInt(t, j2, i4);
                return iL;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int I = e.I(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(bVar.a));
                unsafe.putInt(t, j2, i4);
                return I;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(e.j(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(e.h(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iL2 = e.L(bArr, i, bVar);
                unsafe.putObject(t, j, Boolean.valueOf(bVar.b != 0));
                unsafe.putInt(t, j2, i4);
                return iL2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int I2 = e.I(bArr, i, bVar);
                int i13 = bVar.a;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !r1.n(bArr, I2, I2 + i13)) {
                        throw a0.d();
                    }
                    unsafe.putObject(t, j, new String(bArr, I2, i13, z.b));
                    I2 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return I2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objR = R(t, i4, i8);
                int iO = e.O(objR, t(i8), bArr, i, i2, bVar);
                t0(t, i4, i8, objR);
                return iO;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iB = e.b(bArr, i, bVar);
                unsafe.putObject(t, j, bVar.c);
                unsafe.putInt(t, j2, i4);
                return iB;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int I3 = e.I(bArr, i, bVar);
                int i14 = bVar.a;
                z.e eVarR = r(i8);
                if (eVarR != null && !eVarR.a(i14)) {
                    u(t).n(i3, Long.valueOf(i14));
                    return I3;
                }
                unsafe.putObject(t, j, Integer.valueOf(i14));
                unsafe.putInt(t, j2, i4);
                return I3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int I4 = e.I(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(i.b(bVar.a)));
                unsafe.putInt(t, j2, i4);
                return I4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iL3 = e.L(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(i.c(bVar.b)));
                unsafe.putInt(t, j2, i4);
                return iL3;
            case 68:
                if (i5 == 3) {
                    Object objR2 = R(t, i4, i8);
                    int iN = e.N(objR2, t(i8), bArr, i, i2, (i3 & (-8)) | 4, bVar);
                    t0(t, i4, i8, objR2);
                    return iN;
                }
                break;
        }
        return i;
    }

    private int f0(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        byte[] bArr2;
        e.b bVar2;
        int i8;
        int i9;
        int I;
        T t2;
        Unsafe unsafe2;
        int i10;
        e.b bVar3;
        byte[] bArr3;
        int iL;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        t0<T> t0Var = this;
        T t3 = t;
        byte[] bArr4 = bArr;
        int i17 = i2;
        e.b bVar4 = bVar;
        j(t3);
        Unsafe unsafe3 = s;
        int i18 = -1;
        int i19 = i;
        int i20 = -1;
        int i21 = 0;
        int i22 = 0;
        int i23 = 1048575;
        while (i19 < i17) {
            int iH = i19 + 1;
            int i24 = bArr4[i19];
            if (i24 < 0) {
                iH = e.H(i24, bArr4, iH, bVar4);
                i24 = bVar4.a;
            }
            i20 = i24 >>> 3;
            int i25 = i24 & 7;
            int iI0 = i20 > i20 ? t0Var.i0(i20, i21 / 3) : t0Var.h0(i20);
            if (iI0 == i18) {
                t = t3;
                unsafe = unsafe3;
                i3 = i24;
                i4 = iH;
                i5 = i18;
                i6 = i20;
                i7 = 0;
            } else {
                int i26 = t0Var.a[iI0 + 1];
                int iU0 = u0(i26);
                i3 = i24;
                int i27 = iI0;
                long jW = W(i26);
                if (iU0 <= 17) {
                    int i28 = t0Var.a[i27 + 2];
                    int i29 = 1 << (i28 >>> 20);
                    int i30 = i28 & 1048575;
                    if (i30 != i23) {
                        if (i23 != 1048575) {
                            unsafe3.putInt(t3, i23, i22);
                            i12 = i30;
                            i11 = 1048575;
                        } else {
                            i11 = 1048575;
                            i12 = i30;
                        }
                        if (i12 != i11) {
                            i22 = unsafe3.getInt(t3, i12);
                        }
                        i23 = i12;
                    }
                    switch (iU0) {
                        case UNKNOWN_PREFIX_VALUE:
                            byte[] bArr5 = bArr4;
                            i8 = iH;
                            i9 = i27;
                            if (i25 != 1) {
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                q1.N(t3, jW, e.d(bArr5, i8));
                                i19 = i8 + 8;
                                i22 |= i29;
                                i17 = i2;
                                i21 = i9;
                                i20 = i20;
                                bArr4 = bArr5;
                                i18 = -1;
                                bVar4 = bVar;
                            }
                            break;
                        case 1:
                            e.b bVar5 = bVar4;
                            bArr2 = bArr4;
                            bVar2 = bVar5;
                            i8 = iH;
                            i9 = i27;
                            if (i25 != 5) {
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                q1.O(t3, jW, e.l(bArr2, i8));
                                i19 = i8 + 4;
                                i22 |= i29;
                                byte[] bArr6 = bArr2;
                                bVar4 = bVar2;
                                bArr4 = bArr6;
                                i17 = i2;
                                i21 = i9;
                                i18 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            e.b bVar6 = bVar4;
                            byte[] bArr7 = bArr4;
                            i8 = iH;
                            i9 = i27;
                            if (i25 != 0) {
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                int iL2 = e.L(bArr7, i8, bVar6);
                                Unsafe unsafe4 = unsafe3;
                                T t4 = t3;
                                unsafe4.putLong(t4, jW, bVar6.b);
                                unsafe3 = unsafe4;
                                t3 = t4;
                                i22 |= i29;
                                bVar4 = bVar6;
                                bArr4 = bArr7;
                                i19 = iL2;
                                i21 = i9;
                                i20 = i20;
                                i18 = -1;
                                i17 = i2;
                            }
                            break;
                        case 4:
                        case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                            e.b bVar7 = bVar4;
                            byte[] bArr8 = bArr4;
                            i8 = iH;
                            i9 = i27;
                            if (i25 != 0) {
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                I = e.I(bArr8, i8, bVar7);
                                unsafe3.putInt(t3, jW, bVar7.a);
                                i22 |= i29;
                                bVar4 = bVar7;
                                bArr4 = bArr8;
                                i17 = i2;
                                i19 = I;
                                i21 = i9;
                                i18 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            byte[] bArr9 = bArr4;
                            T t5 = t3;
                            e.b bVar8 = bVar4;
                            bArr2 = bArr9;
                            Unsafe unsafe5 = unsafe3;
                            int i31 = iH;
                            i9 = i27;
                            if (i25 != 1) {
                                t3 = t5;
                                i8 = i31;
                                unsafe3 = unsafe5;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                bVar2 = bVar8;
                                unsafe5.putLong(t5, jW, e.j(bArr2, i31));
                                unsafe3 = unsafe5;
                                t3 = t5;
                                i19 = i31 + 8;
                                i22 |= i29;
                                byte[] bArr10 = bArr2;
                                bVar4 = bVar2;
                                bArr4 = bArr10;
                                i17 = i2;
                                i21 = i9;
                                i18 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            byte[] bArr11 = bArr4;
                            t2 = t3;
                            e.b bVar9 = bVar4;
                            unsafe2 = unsafe3;
                            i10 = iH;
                            i9 = i27;
                            if (i25 != 5) {
                                Unsafe unsafe6 = unsafe2;
                                i8 = i10;
                                unsafe3 = unsafe6;
                                t3 = t2;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                unsafe2.putInt(t2, jW, e.h(bArr11, i10));
                                i19 = i10 + 4;
                                i22 |= i29;
                                bVar4 = bVar9;
                                t3 = t2;
                                bArr4 = bArr11;
                                unsafe3 = unsafe2;
                                i21 = i9;
                                i20 = i20;
                                i18 = -1;
                                i17 = i2;
                            }
                            break;
                        case 7:
                            byte[] bArr12 = bArr4;
                            t2 = t3;
                            bVar3 = bVar4;
                            bArr3 = bArr12;
                            unsafe2 = unsafe3;
                            i10 = iH;
                            i9 = i27;
                            if (i25 != 0) {
                                Unsafe unsafe7 = unsafe2;
                                i8 = i10;
                                unsafe3 = unsafe7;
                                t3 = t2;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                iL = e.L(bArr3, i10, bVar3);
                                q1.H(t2, jW, bVar3.b != 0);
                                i22 |= i29;
                                byte[] bArr13 = bArr3;
                                bVar4 = bVar3;
                                t3 = t2;
                                bArr4 = bArr13;
                                i19 = iL;
                                unsafe3 = unsafe2;
                                i21 = i9;
                                i20 = i20;
                                i18 = -1;
                                i17 = i2;
                            }
                            break;
                        case Field.PACKED_FIELD_NUMBER /* 8 */:
                            byte[] bArr14 = bArr4;
                            t2 = t3;
                            bVar3 = bVar4;
                            bArr3 = bArr14;
                            unsafe2 = unsafe3;
                            i10 = iH;
                            i9 = i27;
                            if (i25 != 2) {
                                Unsafe unsafe8 = unsafe2;
                                i8 = i10;
                                unsafe3 = unsafe8;
                                t3 = t2;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                iL = (i26 & 536870912) == 0 ? e.C(bArr3, i10, bVar3) : e.F(bArr3, i10, bVar3);
                                unsafe2.putObject(t2, jW, bVar3.c);
                                i22 |= i29;
                                byte[] bArr15 = bArr3;
                                bVar4 = bVar3;
                                t3 = t2;
                                bArr4 = bArr15;
                                i19 = iL;
                                unsafe3 = unsafe2;
                                i21 = i9;
                                i20 = i20;
                                i18 = -1;
                                i17 = i2;
                            }
                            break;
                        case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                            i9 = i27;
                            if (i25 != 2) {
                                t3 = t3;
                                i8 = iH;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                T t6 = t3;
                                Object objQ = t0Var.Q(t6, i9);
                                byte[] bArr16 = bArr4;
                                t2 = t6;
                                int i32 = i17;
                                unsafe2 = unsafe3;
                                int i33 = iH;
                                e.b bVar10 = bVar4;
                                iL = e.O(objQ, t0Var.t(i9), bArr16, i33, i32, bVar10);
                                bArr3 = bArr16;
                                bVar3 = bVar10;
                                t0Var.s0(t2, i9, objQ);
                                i22 |= i29;
                                byte[] bArr17 = bArr3;
                                bVar4 = bVar3;
                                t3 = t2;
                                bArr4 = bArr17;
                                i19 = iL;
                                unsafe3 = unsafe2;
                                i21 = i9;
                                i20 = i20;
                                i18 = -1;
                                i17 = i2;
                            }
                            break;
                        case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                            i9 = i27;
                            if (i25 != 2) {
                                i8 = iH;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                I = e.b(bArr4, iH, bVar4);
                                unsafe3.putObject(t3, jW, bVar4.c);
                                i22 |= i29;
                                i19 = I;
                                i21 = i9;
                                i18 = -1;
                            }
                            break;
                        case 12:
                            i9 = i27;
                            if (i25 != 0) {
                                i8 = iH;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                I = e.I(bArr4, iH, bVar4);
                                unsafe3.putInt(t3, jW, bVar4.a);
                                i22 |= i29;
                                i19 = I;
                                i21 = i9;
                                i18 = -1;
                            }
                            break;
                        case 15:
                            i9 = i27;
                            if (i25 != 0) {
                                i8 = iH;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                I = e.I(bArr4, iH, bVar4);
                                unsafe3.putInt(t3, jW, i.b(bVar4.a));
                                i22 |= i29;
                                i19 = I;
                                i21 = i9;
                                i18 = -1;
                            }
                            break;
                        case 16:
                            if (i25 != 0) {
                                i8 = iH;
                                i9 = i27;
                                unsafe = unsafe3;
                                i4 = i8;
                                i7 = i9;
                                i6 = i20;
                                i5 = -1;
                                t = t3;
                            } else {
                                int iL3 = e.L(bArr4, iH, bVar4);
                                Unsafe unsafe9 = unsafe3;
                                T t7 = t3;
                                unsafe9.putLong(t7, jW, i.c(bVar4.b));
                                unsafe3 = unsafe9;
                                t3 = t7;
                                i22 |= i29;
                                i19 = iL3;
                                i21 = i27;
                                i18 = -1;
                            }
                            break;
                        default:
                            i8 = iH;
                            i9 = i27;
                            unsafe = unsafe3;
                            i4 = i8;
                            i7 = i9;
                            i6 = i20;
                            i5 = -1;
                            t = t3;
                            break;
                    }
                } else {
                    int i34 = iH;
                    byte[] bArr18 = bArr4;
                    if (iU0 != 27) {
                        Unsafe unsafe10 = unsafe3;
                        if (iU0 <= 49) {
                            i14 = i22;
                            unsafe = unsafe10;
                            i5 = -1;
                            i16 = i23;
                            int iG0 = t0Var.g0(t, bArr, i34, i2, i3 == true ? 1 : 0, i20, i25, i27, i26, iU0, jW, bVar);
                            i15 = i20;
                            i7 = i27;
                            if (iG0 != i34) {
                                t0Var = this;
                                t3 = t;
                                i17 = i2;
                                bVar4 = bVar;
                                i19 = iG0;
                                i20 = i15;
                                i23 = i16;
                                i18 = -1;
                                i21 = i7;
                                i22 = i14;
                                unsafe3 = unsafe;
                                bArr4 = bArr;
                            } else {
                                i4 = iG0;
                                i6 = i15;
                                i23 = i16;
                                i22 = i14;
                            }
                        } else {
                            unsafe = unsafe10;
                            i14 = i22;
                            i7 = i27;
                            i5 = -1;
                            i16 = i23;
                            i15 = i20;
                            i13 = i34;
                            if (iU0 != 50) {
                                i6 = i15;
                                int iD0 = d0(t, bArr, i13, i2, i3 == true ? 1 : 0, i6, i25, i26, iU0, jW, i7, bVar);
                                t = t;
                                if (iD0 != i13) {
                                    t0Var = this;
                                    bVar4 = bVar;
                                    i20 = i6;
                                    i19 = iD0;
                                    t3 = t;
                                    i23 = i16;
                                    i18 = -1;
                                    i21 = i7;
                                    i22 = i14;
                                    unsafe3 = unsafe;
                                    bArr4 = bArr;
                                    i17 = i2;
                                } else {
                                    i4 = iD0;
                                    i23 = i16;
                                    i22 = i14;
                                }
                            } else if (i25 == 2) {
                                int iC0 = c0(t, bArr, i13, i2, i7, jW, bVar);
                                if (iC0 != i13) {
                                    t0Var = this;
                                    t3 = t;
                                    bArr4 = bArr;
                                    i17 = i2;
                                    bVar4 = bVar;
                                    i19 = iC0;
                                    i20 = i15;
                                    i23 = i16;
                                    i18 = -1;
                                    i21 = i7;
                                    i22 = i14;
                                    unsafe3 = unsafe;
                                } else {
                                    i4 = iC0;
                                    i6 = i15;
                                    i23 = i16;
                                    i22 = i14;
                                }
                            } else {
                                i4 = i13;
                                i6 = i15;
                                i23 = i16;
                                i22 = i14;
                            }
                        }
                    } else if (i25 == 2) {
                        z.i iVarB2 = (z.i) unsafe3.getObject(t3, jW);
                        if (!iVarB2.l()) {
                            int size = iVarB2.size();
                            iVarB2 = iVarB2.b2(size == 0 ? 10 : size * 2);
                            unsafe3.putObject(t3, jW, iVarB2);
                        }
                        int iQ = e.q(t0Var.t(i27), i3 == true ? 1 : 0, bArr18, i34, i2, iVarB2, bVar);
                        bArr4 = bArr;
                        bVar4 = bVar;
                        i19 = iQ;
                        unsafe3 = unsafe3;
                        i20 = i20;
                        i21 = i27;
                        i18 = -1;
                        t3 = t;
                        i17 = i2;
                    } else {
                        i13 = i34;
                        unsafe = unsafe3;
                        i14 = i22;
                        i15 = i20;
                        i7 = i27;
                        i5 = -1;
                        i16 = i23;
                        i4 = i13;
                        i6 = i15;
                        i23 = i16;
                        i22 = i14;
                    }
                }
            }
            int iG = e.G(i3 == true ? 1 : 0, bArr, i4, i2, u(t), bVar);
            bArr4 = bArr;
            bVar4 = bVar;
            i20 = i6;
            t3 = t;
            i18 = i5;
            i21 = i7;
            unsafe3 = unsafe;
            i17 = i2;
            i19 = iG;
            t0Var = this;
        }
        Unsafe unsafe11 = unsafe3;
        int i35 = i17;
        int i36 = i23;
        int i37 = i22;
        T t8 = t3;
        if (i36 != 1048575) {
            unsafe11.putInt(t8, i36, i37);
        }
        if (i19 == i35) {
            return i19;
        }
        throw a0.h();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int g0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, e.b bVar) throws IOException {
        int iJ;
        Unsafe unsafe = s;
        z.i iVarB2 = (z.i) unsafe.getObject(t, j2);
        if (!iVarB2.l()) {
            int size = iVarB2.size();
            iVarB2 = iVarB2.b2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, iVarB2);
        }
        z.i iVar = iVarB2;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return e.s(bArr, i, iVar, bVar);
                }
                if (i5 == 1) {
                    return e.e(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return e.v(bArr, i, iVar, bVar);
                }
                if (i5 == 5) {
                    return e.m(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return e.z(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.M(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return e.y(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.J(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return e.u(bArr, i, iVar, bVar);
                }
                if (i5 == 1) {
                    return e.k(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return e.t(bArr, i, iVar, bVar);
                }
                if (i5 == 5) {
                    return e.i(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return e.r(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.a(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? e.D(i3, bArr, i, i2, iVar, bVar) : e.E(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return e.q(t(i6), i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return e.c(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iJ = e.J(i3, bArr, i, i2, iVar, bVar);
                    }
                    return i;
                }
                iJ = e.y(bArr, i, iVar, bVar);
                h1.A(t, i4, iVar, r(i6), null, this.o);
                return iJ;
            case 33:
            case 47:
                if (i5 == 2) {
                    return e.w(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.A(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return e.x(bArr, i, iVar, bVar);
                }
                if (i5 == 0) {
                    return e.B(i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return e.o(t(i6), i3, bArr, i, i2, iVar, bVar);
                }
                return i;
            default:
                return i;
        }
    }

    private boolean h(T t, T t2, int i) {
        return A(t, i) == A(t2, i);
    }

    private int h0(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return r0(i, 0);
    }

    private static <T> boolean i(T t, long j) {
        return q1.r(t, j);
    }

    private int i0(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return r0(i, i2);
    }

    private static void j(Object obj) {
        if (F(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private int j0(int i) {
        return this.a[i + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int k(byte[] bArr, int i, int i2, j0.a<K, V> aVar, Map<K, V> map, e.b bVar) throws IOException {
        int I = e.I(bArr, i, bVar);
        int i3 = bVar.a;
        if (i3 < 0 || i3 > i2 - I) {
            throw a0.m();
        }
        int i4 = I + i3;
        Object obj = aVar.b;
        Object obj2 = aVar.d;
        while (I < i4) {
            int iH = I + 1;
            int i5 = bArr[I];
            if (i5 < 0) {
                iH = e.H(i5, bArr, iH, bVar);
                i5 = bVar.a;
            }
            int i6 = iH;
            int i7 = i5 >>> 3;
            int i8 = i5 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == aVar.c.getWireType()) {
                    I = l(bArr, i6, i2, aVar.c, aVar.d.getClass(), bVar);
                    obj2 = bVar.c;
                } else {
                    I = e.P(i5, bArr, i6, i2, bVar);
                }
            } else if (i8 == aVar.a.getWireType()) {
                I = l(bArr, i6, i2, aVar.a, null, bVar);
                obj = bVar.c;
            } else {
                I = e.P(i5, bArr, i6, i2, bVar);
            }
        }
        if (I != i4) {
            throw a0.h();
        }
        map.put(obj, obj2);
        return i4;
    }

    private <E> void k0(Object obj, long j, e1 e1Var, f1<E> f1Var, p pVar) throws IOException {
        e1Var.L(this.n.e(obj, j), f1Var, pVar);
    }

    private int l(byte[] bArr, int i, int i2, s1.b bVar, Class<?> cls, e.b bVar2) throws IOException {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                int iL = e.L(bArr, i, bVar2);
                bVar2.c = Boolean.valueOf(bVar2.b != 0);
                return iL;
            case 2:
                return e.b(bArr, i, bVar2);
            case 3:
                bVar2.c = Double.valueOf(e.d(bArr, i));
                return i + 8;
            case 4:
            case 5:
                bVar2.c = Integer.valueOf(e.h(bArr, i));
                return i + 4;
            case 6:
            case 7:
                bVar2.c = Long.valueOf(e.j(bArr, i));
                return i + 8;
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                bVar2.c = Float.valueOf(e.l(bArr, i));
                return i + 4;
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                int I = e.I(bArr, i, bVar2);
                bVar2.c = Integer.valueOf(bVar2.a);
                return I;
            case 12:
            case 13:
                int iL2 = e.L(bArr, i, bVar2);
                bVar2.c = Long.valueOf(bVar2.b);
                return iL2;
            case 14:
                return e.p(b1.a().c(cls), bArr, i, i2, bVar2);
            case 15:
                int I2 = e.I(bArr, i, bVar2);
                bVar2.c = Integer.valueOf(i.b(bVar2.a));
                return I2;
            case 16:
                int iL3 = e.L(bArr, i, bVar2);
                bVar2.c = Long.valueOf(i.c(bVar2.b));
                return iL3;
            case 17:
                return e.F(bArr, i, bVar2);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private <E> void l0(Object obj, int i, e1 e1Var, f1<E> f1Var, p pVar) throws IOException {
        e1Var.M(this.n.e(obj, W(i)), f1Var, pVar);
    }

    private static <T> double m(T t, long j) {
        return q1.x(t, j);
    }

    private void m0(Object obj, int i, e1 e1Var) throws IOException {
        if (z(i)) {
            q1.R(obj, W(i), e1Var.H());
        } else if (this.g) {
            q1.R(obj, W(i), e1Var.F());
        } else {
            q1.R(obj, W(i), e1Var.g());
        }
    }

    private boolean n(T t, T t2, int i) {
        int iV0 = v0(i);
        long jW = W(iV0);
        switch (u0(iV0)) {
            case UNKNOWN_PREFIX_VALUE:
                return h(t, t2, i) && Double.doubleToLongBits(q1.x(t, jW)) == Double.doubleToLongBits(q1.x(t2, jW));
            case 1:
                return h(t, t2, i) && Float.floatToIntBits(q1.y(t, jW)) == Float.floatToIntBits(q1.y(t2, jW));
            case 2:
                return h(t, t2, i) && q1.A(t, jW) == q1.A(t2, jW);
            case 3:
                return h(t, t2, i) && q1.A(t, jW) == q1.A(t2, jW);
            case 4:
                return h(t, t2, i) && q1.z(t, jW) == q1.z(t2, jW);
            case 5:
                return h(t, t2, i) && q1.A(t, jW) == q1.A(t2, jW);
            case 6:
                return h(t, t2, i) && q1.z(t, jW) == q1.z(t2, jW);
            case 7:
                return h(t, t2, i) && q1.r(t, jW) == q1.r(t2, jW);
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return h(t, t2, i) && h1.K(q1.C(t, jW), q1.C(t2, jW));
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return h(t, t2, i) && h1.K(q1.C(t, jW), q1.C(t2, jW));
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return h(t, t2, i) && h1.K(q1.C(t, jW), q1.C(t2, jW));
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return h(t, t2, i) && q1.z(t, jW) == q1.z(t2, jW);
            case 12:
                return h(t, t2, i) && q1.z(t, jW) == q1.z(t2, jW);
            case 13:
                return h(t, t2, i) && q1.z(t, jW) == q1.z(t2, jW);
            case 14:
                return h(t, t2, i) && q1.A(t, jW) == q1.A(t2, jW);
            case 15:
                return h(t, t2, i) && q1.z(t, jW) == q1.z(t2, jW);
            case 16:
                return h(t, t2, i) && q1.A(t, jW) == q1.A(t2, jW);
            case 17:
                return h(t, t2, i) && h1.K(q1.C(t, jW), q1.C(t2, jW));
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
                return h1.K(q1.C(t, jW), q1.C(t2, jW));
            case 50:
                return h1.K(q1.C(t, jW), q1.C(t2, jW));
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
                return G(t, t2, i) && h1.K(q1.C(t, jW), q1.C(t2, jW));
            default:
                return true;
        }
    }

    private void n0(Object obj, int i, e1 e1Var) throws IOException {
        if (z(i)) {
            e1Var.z(this.n.e(obj, W(i)));
        } else {
            e1Var.n(this.n.e(obj, W(i)));
        }
    }

    private <UT, UB> UB o(Object obj, int i, UB ub, m1<UT, UB> m1Var, Object obj2) {
        z.e eVarR;
        int iV = V(i);
        Object objC = q1.C(obj, W(v0(i)));
        return (objC == null || (eVarR = r(i)) == null) ? ub : (UB) p(i, iV, this.q.e(objC), eVarR, ub, m1Var, obj2);
    }

    private static java.lang.reflect.Field o0(Class<?> cls, String str) {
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

    private <K, V, UT, UB> UB p(int i, int i2, Map<K, V> map, z.e eVar, UB ub, m1<UT, UB> m1Var, Object obj) {
        j0.a<?, ?> aVarB = this.q.b(s(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = m1Var.f(obj);
                }
                h.C0038h c0038hP = h.p(j0.b(aVarB, next.getKey(), next.getValue()));
                try {
                    j0.e(c0038hP.b(), aVarB, next.getKey(), next.getValue());
                    m1Var.d(ub, i2, c0038hP.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private void p0(T t, int i) {
        int iJ0 = j0(i);
        long j = 1048575 & iJ0;
        if (j == 1048575) {
            return;
        }
        q1.P(t, j, (1 << (iJ0 >>> 20)) | q1.z(t, j));
    }

    private static <T> float q(T t, long j) {
        return q1.y(t, j);
    }

    private void q0(T t, int i, int i2) {
        q1.P(t, j0(i2) & 1048575, i);
    }

    private z.e r(int i) {
        return (z.e) this.b[((i / 3) * 2) + 1];
    }

    private int r0(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iV = V(i4);
            if (i == iV) {
                return i4;
            }
            if (i < iV) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private Object s(int i) {
        return this.b[(i / 3) * 2];
    }

    private void s0(T t, int i, Object obj) {
        s.putObject(t, W(v0(i)), obj);
        p0(t, i);
    }

    private f1 t(int i) {
        int i2 = (i / 3) * 2;
        f1 f1Var = (f1) this.b[i2];
        if (f1Var != null) {
            return f1Var;
        }
        f1<T> f1VarC = b1.a().c((Class) this.b[i2 + 1]);
        this.b[i2] = f1VarC;
        return f1VarC;
    }

    private void t0(T t, int i, int i2, Object obj) {
        s.putObject(t, W(v0(i2)), obj);
        q0(t, i, i2);
    }

    static n1 u(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        n1 n1Var = generatedMessageLite.unknownFields;
        if (n1Var != n1.c()) {
            return n1Var;
        }
        n1 n1VarK = n1.k();
        generatedMessageLite.unknownFields = n1VarK;
        return n1VarK;
    }

    private static int u0(int i) {
        return (i & 267386880) >>> 20;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[PHI: r6
  0x0077: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v8 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v9 int)
  (r6v1 int)
 binds: [B:20:0x005e, B:223:0x04c9, B:220:0x04be, B:214:0x04a2, B:211:0x0490, B:208:0x0480, B:205:0x0472, B:202:0x0464, B:199:0x0459, B:196:0x044f, B:193:0x0441, B:190:0x0433, B:187:0x041f, B:163:0x032e, B:157:0x0310, B:151:0x02f2, B:145:0x02d4, B:139:0x02b6, B:133:0x0298, B:127:0x027a, B:121:0x025c, B:115:0x023e, B:109:0x0221, B:103:0x0204, B:97:0x01e7, B:91:0x01ca, B:89:0x01bb, B:84:0x01a9, B:79:0x0175, B:76:0x0169, B:73:0x0159, B:70:0x0149, B:67:0x0139, B:64:0x012d, B:61:0x0120, B:58:0x0113, B:52:0x00f5, B:49:0x00e2, B:46:0x00d1, B:43:0x00c2, B:40:0x00b3, B:37:0x00a7, B:34:0x009c, B:31:0x008d, B:28:0x007e, B:25:0x0076, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    private int v(T t) {
        int i;
        int i2;
        int i3;
        int iD;
        boolean z;
        int iF;
        int i4;
        int iT;
        int iV;
        Unsafe unsafe = s;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < this.a.length) {
            int iV0 = v0(i7);
            int iV2 = V(i7);
            int iU0 = u0(iV0);
            if (iU0 <= 17) {
                i = this.a[i7 + 2];
                int i10 = i & i5;
                i2 = 1 << (i >>> 20);
                if (i10 != i6) {
                    i9 = unsafe.getInt(t, i10);
                    i6 = i10;
                }
            } else {
                i = (!this.i || iU0 < v.DOUBLE_LIST_PACKED.id() || iU0 > v.SINT64_LIST_PACKED.id()) ? 0 : this.a[i7 + 2] & i5;
                i2 = 0;
            }
            long jW = W(iV0);
            switch (iU0) {
                case UNKNOWN_PREFIX_VALUE:
                    if ((i9 & i2) != 0) {
                        i3 = k.i(iV2, 0.0d);
                        i8 += i3;
                    }
                    break;
                case 1:
                    if ((i9 & i2) != 0) {
                        i3 = k.q(iV2, 0.0f);
                        i8 += i3;
                    }
                    break;
                case 2:
                    if ((i9 & i2) != 0) {
                        i3 = k.x(iV2, unsafe.getLong(t, jW));
                        i8 += i3;
                    }
                    break;
                case 3:
                    if ((i9 & i2) != 0) {
                        i3 = k.W(iV2, unsafe.getLong(t, jW));
                        i8 += i3;
                    }
                    break;
                case 4:
                    if ((i9 & i2) != 0) {
                        i3 = k.v(iV2, unsafe.getInt(t, jW));
                        i8 += i3;
                    }
                    break;
                case 5:
                    if ((i9 & i2) != 0) {
                        i3 = k.o(iV2, 0L);
                        i8 += i3;
                    }
                    break;
                case 6:
                    if ((i9 & i2) != 0) {
                        i3 = k.m(iV2, 0);
                        i8 += i3;
                    }
                    break;
                case 7:
                    if ((i9 & i2) != 0) {
                        iD = k.d(iV2, true);
                        i8 += iD;
                    }
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if ((i9 & i2) != 0) {
                        Object object = unsafe.getObject(t, jW);
                        iD = object instanceof h ? k.g(iV2, (h) object) : k.R(iV2, (String) object);
                        i8 += iD;
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if ((i9 & i2) != 0) {
                        iD = h1.o(iV2, unsafe.getObject(t, jW), t(i7));
                        i8 += iD;
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if ((i9 & i2) != 0) {
                        iD = k.g(iV2, (h) unsafe.getObject(t, jW));
                        i8 += iD;
                    }
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if ((i9 & i2) != 0) {
                        iD = k.U(iV2, unsafe.getInt(t, jW));
                        i8 += iD;
                    }
                    break;
                case 12:
                    if ((i9 & i2) != 0) {
                        iD = k.k(iV2, unsafe.getInt(t, jW));
                        i8 += iD;
                    }
                    break;
                case 13:
                    if ((i9 & i2) != 0) {
                        iD = k.J(iV2, 0);
                        i8 += iD;
                    }
                    break;
                case 14:
                    if ((i9 & i2) != 0) {
                        iD = k.L(iV2, 0L);
                        i8 += iD;
                    }
                    break;
                case 15:
                    if ((i9 & i2) != 0) {
                        iD = k.N(iV2, unsafe.getInt(t, jW));
                        i8 += iD;
                    }
                    break;
                case 16:
                    if ((i9 & i2) != 0) {
                        iD = k.P(iV2, unsafe.getLong(t, jW));
                        i8 += iD;
                    }
                    break;
                case 17:
                    if ((i9 & i2) != 0) {
                        iD = k.s(iV2, (q0) unsafe.getObject(t, jW), t(i7));
                        i8 += iD;
                    }
                    break;
                case 18:
                    iD = h1.h(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iD;
                    break;
                case 19:
                    z = false;
                    iF = h1.f(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 20:
                    z = false;
                    iF = h1.m(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 21:
                    z = false;
                    iF = h1.x(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 22:
                    z = false;
                    iF = h1.k(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 23:
                    z = false;
                    iF = h1.h(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 24:
                    z = false;
                    iF = h1.f(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 25:
                    z = false;
                    iF = h1.a(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 26:
                    iD = h1.u(iV2, (List) unsafe.getObject(t, jW));
                    i8 += iD;
                    break;
                case 27:
                    iD = h1.p(iV2, (List) unsafe.getObject(t, jW), t(i7));
                    i8 += iD;
                    break;
                case 28:
                    iD = h1.c(iV2, (List) unsafe.getObject(t, jW));
                    i8 += iD;
                    break;
                case 29:
                    iD = h1.v(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iD;
                    break;
                case 30:
                    z = false;
                    iF = h1.d(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 31:
                    z = false;
                    iF = h1.f(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 32:
                    z = false;
                    iF = h1.h(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 33:
                    z = false;
                    iF = h1.q(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 34:
                    z = false;
                    iF = h1.s(iV2, (List) unsafe.getObject(t, jW), false);
                    i8 += iF;
                    break;
                case 35:
                    i4 = h1.i((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 36:
                    i4 = h1.g((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 37:
                    i4 = h1.n((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 38:
                    i4 = h1.y((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 39:
                    i4 = h1.l((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 40:
                    i4 = h1.i((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 41:
                    i4 = h1.g((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 42:
                    i4 = h1.b((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 43:
                    i4 = h1.w((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 44:
                    i4 = h1.e((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 45:
                    i4 = h1.g((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 46:
                    i4 = h1.i((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 47:
                    i4 = h1.r((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 48:
                    i4 = h1.t((List) unsafe.getObject(t, jW));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i4);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i4);
                        i8 += iT + iV + i4;
                    }
                    break;
                case 49:
                    iD = h1.j(iV2, (List) unsafe.getObject(t, jW), t(i7));
                    i8 += iD;
                    break;
                case 50:
                    iD = this.q.d(iV2, unsafe.getObject(t, jW), s(i7));
                    i8 += iD;
                    break;
                case 51:
                    if (H(t, iV2, i7)) {
                        iD = k.i(iV2, 0.0d);
                        i8 += iD;
                    }
                    break;
                case 52:
                    if (H(t, iV2, i7)) {
                        iD = k.q(iV2, 0.0f);
                        i8 += iD;
                    }
                    break;
                case 53:
                    if (H(t, iV2, i7)) {
                        iD = k.x(iV2, b0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 54:
                    if (H(t, iV2, i7)) {
                        iD = k.W(iV2, b0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 55:
                    if (H(t, iV2, i7)) {
                        iD = k.v(iV2, a0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 56:
                    if (H(t, iV2, i7)) {
                        iD = k.o(iV2, 0L);
                        i8 += iD;
                    }
                    break;
                case 57:
                    if (H(t, iV2, i7)) {
                        iD = k.m(iV2, 0);
                        i8 += iD;
                    }
                    break;
                case 58:
                    if (H(t, iV2, i7)) {
                        iD = k.d(iV2, true);
                        i8 += iD;
                    }
                    break;
                case 59:
                    if (H(t, iV2, i7)) {
                        Object object2 = unsafe.getObject(t, jW);
                        iD = object2 instanceof h ? k.g(iV2, (h) object2) : k.R(iV2, (String) object2);
                        i8 += iD;
                    }
                    break;
                case 60:
                    if (H(t, iV2, i7)) {
                        iD = h1.o(iV2, unsafe.getObject(t, jW), t(i7));
                        i8 += iD;
                    }
                    break;
                case 61:
                    if (H(t, iV2, i7)) {
                        iD = k.g(iV2, (h) unsafe.getObject(t, jW));
                        i8 += iD;
                    }
                    break;
                case 62:
                    if (H(t, iV2, i7)) {
                        iD = k.U(iV2, a0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 63:
                    if (H(t, iV2, i7)) {
                        iD = k.k(iV2, a0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 64:
                    if (H(t, iV2, i7)) {
                        iD = k.J(iV2, 0);
                        i8 += iD;
                    }
                    break;
                case 65:
                    if (H(t, iV2, i7)) {
                        iD = k.L(iV2, 0L);
                        i8 += iD;
                    }
                    break;
                case 66:
                    if (H(t, iV2, i7)) {
                        iD = k.N(iV2, a0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 67:
                    if (H(t, iV2, i7)) {
                        iD = k.P(iV2, b0(t, jW));
                        i8 += iD;
                    }
                    break;
                case 68:
                    if (H(t, iV2, i7)) {
                        iD = k.s(iV2, (q0) unsafe.getObject(t, jW), t(i7));
                        i8 += iD;
                    }
                    break;
                default:
                    break;
            }
            i7 += 3;
            i5 = 1048575;
        }
        int iX = i8 + x(this.o, t);
        return this.f ? iX + this.p.c(t).l() : iX;
    }

    private int v0(int i) {
        return this.a[i + 1];
    }

    private int w(T t) {
        int i;
        int i2;
        int iT;
        int iV;
        Unsafe unsafe = s;
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4 += 3) {
            int iV0 = v0(i4);
            int iU0 = u0(iV0);
            int iV2 = V(i4);
            long jW = W(iV0);
            int i5 = (iU0 < v.DOUBLE_LIST_PACKED.id() || iU0 > v.SINT64_LIST_PACKED.id()) ? 0 : this.a[i4 + 2] & 1048575;
            switch (iU0) {
                case UNKNOWN_PREFIX_VALUE:
                    if (A(t, i4)) {
                        i = k.i(iV2, 0.0d);
                        i3 += i;
                    }
                    break;
                case 1:
                    if (A(t, i4)) {
                        i = k.q(iV2, 0.0f);
                        i3 += i;
                    }
                    break;
                case 2:
                    if (A(t, i4)) {
                        i = k.x(iV2, q1.A(t, jW));
                        i3 += i;
                    }
                    break;
                case 3:
                    if (A(t, i4)) {
                        i = k.W(iV2, q1.A(t, jW));
                        i3 += i;
                    }
                    break;
                case 4:
                    if (A(t, i4)) {
                        i = k.v(iV2, q1.z(t, jW));
                        i3 += i;
                    }
                    break;
                case 5:
                    if (A(t, i4)) {
                        i = k.o(iV2, 0L);
                        i3 += i;
                    }
                    break;
                case 6:
                    if (A(t, i4)) {
                        i = k.m(iV2, 0);
                        i3 += i;
                    }
                    break;
                case 7:
                    if (A(t, i4)) {
                        i = k.d(iV2, true);
                        i3 += i;
                    }
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if (A(t, i4)) {
                        Object objC = q1.C(t, jW);
                        i = objC instanceof h ? k.g(iV2, (h) objC) : k.R(iV2, (String) objC);
                        i3 += i;
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if (A(t, i4)) {
                        i = h1.o(iV2, q1.C(t, jW), t(i4));
                        i3 += i;
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if (A(t, i4)) {
                        i = k.g(iV2, (h) q1.C(t, jW));
                        i3 += i;
                    }
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if (A(t, i4)) {
                        i = k.U(iV2, q1.z(t, jW));
                        i3 += i;
                    }
                    break;
                case 12:
                    if (A(t, i4)) {
                        i = k.k(iV2, q1.z(t, jW));
                        i3 += i;
                    }
                    break;
                case 13:
                    if (A(t, i4)) {
                        i = k.J(iV2, 0);
                        i3 += i;
                    }
                    break;
                case 14:
                    if (A(t, i4)) {
                        i = k.L(iV2, 0L);
                        i3 += i;
                    }
                    break;
                case 15:
                    if (A(t, i4)) {
                        i = k.N(iV2, q1.z(t, jW));
                        i3 += i;
                    }
                    break;
                case 16:
                    if (A(t, i4)) {
                        i = k.P(iV2, q1.A(t, jW));
                        i3 += i;
                    }
                    break;
                case 17:
                    if (A(t, i4)) {
                        i = k.s(iV2, (q0) q1.C(t, jW), t(i4));
                        i3 += i;
                    }
                    break;
                case 18:
                    i = h1.h(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 19:
                    i = h1.f(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 20:
                    i = h1.m(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 21:
                    i = h1.x(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 22:
                    i = h1.k(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 23:
                    i = h1.h(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 24:
                    i = h1.f(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 25:
                    i = h1.a(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 26:
                    i = h1.u(iV2, J(t, jW));
                    i3 += i;
                    break;
                case 27:
                    i = h1.p(iV2, J(t, jW), t(i4));
                    i3 += i;
                    break;
                case 28:
                    i = h1.c(iV2, J(t, jW));
                    i3 += i;
                    break;
                case 29:
                    i = h1.v(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 30:
                    i = h1.d(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 31:
                    i = h1.f(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 32:
                    i = h1.h(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 33:
                    i = h1.q(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 34:
                    i = h1.s(iV2, J(t, jW), false);
                    i3 += i;
                    break;
                case 35:
                    i2 = h1.i((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 36:
                    i2 = h1.g((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 37:
                    i2 = h1.n((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 38:
                    i2 = h1.y((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 39:
                    i2 = h1.l((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 40:
                    i2 = h1.i((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 41:
                    i2 = h1.g((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 42:
                    i2 = h1.b((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 43:
                    i2 = h1.w((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 44:
                    i2 = h1.e((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 45:
                    i2 = h1.g((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 46:
                    i2 = h1.i((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 47:
                    i2 = h1.r((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 48:
                    i2 = h1.t((List) unsafe.getObject(t, jW));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, i2);
                        }
                        iT = k.T(iV2);
                        iV = k.V(i2);
                        i = iT + iV + i2;
                        i3 += i;
                    }
                    break;
                case 49:
                    i = h1.j(iV2, J(t, jW), t(i4));
                    i3 += i;
                    break;
                case 50:
                    i = this.q.d(iV2, q1.C(t, jW), s(i4));
                    i3 += i;
                    break;
                case 51:
                    if (H(t, iV2, i4)) {
                        i = k.i(iV2, 0.0d);
                        i3 += i;
                    }
                    break;
                case 52:
                    if (H(t, iV2, i4)) {
                        i = k.q(iV2, 0.0f);
                        i3 += i;
                    }
                    break;
                case 53:
                    if (H(t, iV2, i4)) {
                        i = k.x(iV2, b0(t, jW));
                        i3 += i;
                    }
                    break;
                case 54:
                    if (H(t, iV2, i4)) {
                        i = k.W(iV2, b0(t, jW));
                        i3 += i;
                    }
                    break;
                case 55:
                    if (H(t, iV2, i4)) {
                        i = k.v(iV2, a0(t, jW));
                        i3 += i;
                    }
                    break;
                case 56:
                    if (H(t, iV2, i4)) {
                        i = k.o(iV2, 0L);
                        i3 += i;
                    }
                    break;
                case 57:
                    if (H(t, iV2, i4)) {
                        i = k.m(iV2, 0);
                        i3 += i;
                    }
                    break;
                case 58:
                    if (H(t, iV2, i4)) {
                        i = k.d(iV2, true);
                        i3 += i;
                    }
                    break;
                case 59:
                    if (H(t, iV2, i4)) {
                        Object objC2 = q1.C(t, jW);
                        i = objC2 instanceof h ? k.g(iV2, (h) objC2) : k.R(iV2, (String) objC2);
                        i3 += i;
                    }
                    break;
                case 60:
                    if (H(t, iV2, i4)) {
                        i = h1.o(iV2, q1.C(t, jW), t(i4));
                        i3 += i;
                    }
                    break;
                case 61:
                    if (H(t, iV2, i4)) {
                        i = k.g(iV2, (h) q1.C(t, jW));
                        i3 += i;
                    }
                    break;
                case 62:
                    if (H(t, iV2, i4)) {
                        i = k.U(iV2, a0(t, jW));
                        i3 += i;
                    }
                    break;
                case 63:
                    if (H(t, iV2, i4)) {
                        i = k.k(iV2, a0(t, jW));
                        i3 += i;
                    }
                    break;
                case 64:
                    if (H(t, iV2, i4)) {
                        i = k.J(iV2, 0);
                        i3 += i;
                    }
                    break;
                case 65:
                    if (H(t, iV2, i4)) {
                        i = k.L(iV2, 0L);
                        i3 += i;
                    }
                    break;
                case 66:
                    if (H(t, iV2, i4)) {
                        i = k.N(iV2, a0(t, jW));
                        i3 += i;
                    }
                    break;
                case 67:
                    if (H(t, iV2, i4)) {
                        i = k.P(iV2, b0(t, jW));
                        i3 += i;
                    }
                    break;
                case 68:
                    if (H(t, iV2, i4)) {
                        i = k.s(iV2, (q0) q1.C(t, jW), t(i4));
                        i3 += i;
                    }
                    break;
            }
        }
        return i3 + x(this.o, t);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void w0(T t, t1 t1Var) throws IOException {
        Iterator itT;
        Map.Entry<?, ?> entry;
        int i;
        if (this.f) {
            u<T> uVarC = this.p.c(t);
            if (uVarC.n()) {
                itT = null;
                entry = null;
            } else {
                itT = uVarC.t();
                entry = (Map.Entry) itT.next();
            }
        } else {
            itT = null;
            entry = null;
        }
        int length = this.a.length;
        Unsafe unsafe = s;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iV0 = v0(i4);
            int iV = V(i4);
            int iU0 = u0(iV0);
            if (iU0 <= 17) {
                int i5 = this.a[i4 + 2];
                int i6 = i5 & 1048575;
                if (i6 != i2) {
                    i3 = unsafe.getInt(t, i6);
                    i2 = i6;
                }
                i = 1 << (i5 >>> 20);
            } else {
                i = 0;
            }
            while (entry != null && this.p.a(entry) <= iV) {
                this.p.j(t1Var, entry);
                entry = itT.hasNext() ? (Map.Entry) itT.next() : null;
            }
            long jW = W(iV0);
            switch (iU0) {
                case UNKNOWN_PREFIX_VALUE:
                    if ((i & i3) != 0) {
                        t1Var.z(iV, m(t, jW));
                        continue;
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        t1Var.F(iV, q(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        t1Var.C(iV, unsafe.getLong(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        t1Var.e(iV, unsafe.getLong(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        t1Var.g(iV, unsafe.getInt(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        t1Var.m(iV, unsafe.getLong(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        t1Var.c(iV, unsafe.getInt(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        t1Var.n(iV, i(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if ((i & i3) != 0) {
                        A0(iV, unsafe.getObject(t, jW), t1Var);
                    } else {
                        continue;
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if ((i & i3) != 0) {
                        t1Var.O(iV, unsafe.getObject(t, jW), t(i4));
                    } else {
                        continue;
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if ((i & i3) != 0) {
                        t1Var.J(iV, (h) unsafe.getObject(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if ((i & i3) != 0) {
                        t1Var.k(iV, unsafe.getInt(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        t1Var.G(iV, unsafe.getInt(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i & i3) != 0) {
                        t1Var.o(iV, unsafe.getInt(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i & i3) != 0) {
                        t1Var.w(iV, unsafe.getLong(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i & i3) != 0) {
                        t1Var.I(iV, unsafe.getInt(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        t1Var.j(iV, unsafe.getLong(t, jW));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i & i3) != 0) {
                        t1Var.M(iV, unsafe.getObject(t, jW), t(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    h1.P(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 19:
                    h1.T(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 20:
                    h1.W(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 21:
                    h1.e0(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 22:
                    h1.V(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 23:
                    h1.S(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 24:
                    h1.R(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 25:
                    h1.N(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 26:
                    h1.c0(V(i4), (List) unsafe.getObject(t, jW), t1Var);
                    break;
                case 27:
                    h1.X(V(i4), (List) unsafe.getObject(t, jW), t1Var, t(i4));
                    break;
                case 28:
                    h1.O(V(i4), (List) unsafe.getObject(t, jW), t1Var);
                    break;
                case 29:
                    h1.d0(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 30:
                    h1.Q(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 31:
                    h1.Y(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 32:
                    h1.Z(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 33:
                    h1.a0(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 34:
                    h1.b0(V(i4), (List) unsafe.getObject(t, jW), t1Var, false);
                    continue;
                    break;
                case 35:
                    h1.P(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 36:
                    h1.T(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 37:
                    h1.W(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 38:
                    h1.e0(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 39:
                    h1.V(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 40:
                    h1.S(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 41:
                    h1.R(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 42:
                    h1.N(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 43:
                    h1.d0(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 44:
                    h1.Q(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 45:
                    h1.Y(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 46:
                    h1.Z(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 47:
                    h1.a0(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 48:
                    h1.b0(V(i4), (List) unsafe.getObject(t, jW), t1Var, true);
                    break;
                case 49:
                    h1.U(V(i4), (List) unsafe.getObject(t, jW), t1Var, t(i4));
                    break;
                case 50:
                    z0(t1Var, iV, unsafe.getObject(t, jW), i4);
                    break;
                case 51:
                    if (H(t, iV, i4)) {
                        t1Var.z(iV, Y(t, jW));
                    }
                    break;
                case 52:
                    if (H(t, iV, i4)) {
                        t1Var.F(iV, Z(t, jW));
                    }
                    break;
                case 53:
                    if (H(t, iV, i4)) {
                        t1Var.C(iV, b0(t, jW));
                    }
                    break;
                case 54:
                    if (H(t, iV, i4)) {
                        t1Var.e(iV, b0(t, jW));
                    }
                    break;
                case 55:
                    if (H(t, iV, i4)) {
                        t1Var.g(iV, a0(t, jW));
                    }
                    break;
                case 56:
                    if (H(t, iV, i4)) {
                        t1Var.m(iV, b0(t, jW));
                    }
                    break;
                case 57:
                    if (H(t, iV, i4)) {
                        t1Var.c(iV, a0(t, jW));
                    }
                    break;
                case 58:
                    if (H(t, iV, i4)) {
                        t1Var.n(iV, X(t, jW));
                    }
                    break;
                case 59:
                    if (H(t, iV, i4)) {
                        A0(iV, unsafe.getObject(t, jW), t1Var);
                    }
                    break;
                case 60:
                    if (H(t, iV, i4)) {
                        t1Var.O(iV, unsafe.getObject(t, jW), t(i4));
                    }
                    break;
                case 61:
                    if (H(t, iV, i4)) {
                        t1Var.J(iV, (h) unsafe.getObject(t, jW));
                    }
                    break;
                case 62:
                    if (H(t, iV, i4)) {
                        t1Var.k(iV, a0(t, jW));
                    }
                    break;
                case 63:
                    if (H(t, iV, i4)) {
                        t1Var.G(iV, a0(t, jW));
                    }
                    break;
                case 64:
                    if (H(t, iV, i4)) {
                        t1Var.o(iV, a0(t, jW));
                    }
                    break;
                case 65:
                    if (H(t, iV, i4)) {
                        t1Var.w(iV, b0(t, jW));
                    }
                    break;
                case 66:
                    if (H(t, iV, i4)) {
                        t1Var.I(iV, a0(t, jW));
                    }
                    break;
                case 67:
                    if (H(t, iV, i4)) {
                        t1Var.j(iV, b0(t, jW));
                    }
                    break;
                case 68:
                    if (H(t, iV, i4)) {
                        t1Var.M(iV, unsafe.getObject(t, jW), t(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(t1Var, entry);
            entry = itT.hasNext() ? (Map.Entry) itT.next() : null;
        }
        B0(this.o, t, t1Var);
    }

    private <UT, UB> int x(m1<UT, UB> m1Var, T t) {
        return m1Var.h(m1Var.g(t));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void x0(T t, t1 t1Var) throws IOException {
        Iterator itT;
        Map.Entry<?, ?> entry;
        if (this.f) {
            u<T> uVarC = this.p.c(t);
            if (uVarC.n()) {
                itT = null;
                entry = null;
            } else {
                itT = uVarC.t();
                entry = (Map.Entry) itT.next();
            }
        } else {
            itT = null;
            entry = null;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iV0 = v0(i);
            int iV = V(i);
            while (entry != null && this.p.a(entry) <= iV) {
                this.p.j(t1Var, entry);
                entry = itT.hasNext() ? (Map.Entry) itT.next() : null;
            }
            switch (u0(iV0)) {
                case UNKNOWN_PREFIX_VALUE:
                    if (A(t, i)) {
                        t1Var.z(iV, m(t, W(iV0)));
                    }
                    break;
                case 1:
                    if (A(t, i)) {
                        t1Var.F(iV, q(t, W(iV0)));
                    }
                    break;
                case 2:
                    if (A(t, i)) {
                        t1Var.C(iV, K(t, W(iV0)));
                    }
                    break;
                case 3:
                    if (A(t, i)) {
                        t1Var.e(iV, K(t, W(iV0)));
                    }
                    break;
                case 4:
                    if (A(t, i)) {
                        t1Var.g(iV, y(t, W(iV0)));
                    }
                    break;
                case 5:
                    if (A(t, i)) {
                        t1Var.m(iV, K(t, W(iV0)));
                    }
                    break;
                case 6:
                    if (A(t, i)) {
                        t1Var.c(iV, y(t, W(iV0)));
                    }
                    break;
                case 7:
                    if (A(t, i)) {
                        t1Var.n(iV, i(t, W(iV0)));
                    }
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if (A(t, i)) {
                        A0(iV, q1.C(t, W(iV0)), t1Var);
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if (A(t, i)) {
                        t1Var.O(iV, q1.C(t, W(iV0)), t(i));
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if (A(t, i)) {
                        t1Var.J(iV, (h) q1.C(t, W(iV0)));
                    }
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if (A(t, i)) {
                        t1Var.k(iV, y(t, W(iV0)));
                    }
                    break;
                case 12:
                    if (A(t, i)) {
                        t1Var.G(iV, y(t, W(iV0)));
                    }
                    break;
                case 13:
                    if (A(t, i)) {
                        t1Var.o(iV, y(t, W(iV0)));
                    }
                    break;
                case 14:
                    if (A(t, i)) {
                        t1Var.w(iV, K(t, W(iV0)));
                    }
                    break;
                case 15:
                    if (A(t, i)) {
                        t1Var.I(iV, y(t, W(iV0)));
                    }
                    break;
                case 16:
                    if (A(t, i)) {
                        t1Var.j(iV, K(t, W(iV0)));
                    }
                    break;
                case 17:
                    if (A(t, i)) {
                        t1Var.M(iV, q1.C(t, W(iV0)), t(i));
                    }
                    break;
                case 18:
                    h1.P(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 19:
                    h1.T(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 20:
                    h1.W(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 21:
                    h1.e0(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 22:
                    h1.V(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 23:
                    h1.S(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 24:
                    h1.R(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 25:
                    h1.N(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 26:
                    h1.c0(V(i), (List) q1.C(t, W(iV0)), t1Var);
                    break;
                case 27:
                    h1.X(V(i), (List) q1.C(t, W(iV0)), t1Var, t(i));
                    break;
                case 28:
                    h1.O(V(i), (List) q1.C(t, W(iV0)), t1Var);
                    break;
                case 29:
                    h1.d0(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 30:
                    h1.Q(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 31:
                    h1.Y(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 32:
                    h1.Z(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 33:
                    h1.a0(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 34:
                    h1.b0(V(i), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 35:
                    h1.P(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 36:
                    h1.T(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 37:
                    h1.W(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 38:
                    h1.e0(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 39:
                    h1.V(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 40:
                    h1.S(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 41:
                    h1.R(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 42:
                    h1.N(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 43:
                    h1.d0(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 44:
                    h1.Q(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 45:
                    h1.Y(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 46:
                    h1.Z(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 47:
                    h1.a0(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 48:
                    h1.b0(V(i), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 49:
                    h1.U(V(i), (List) q1.C(t, W(iV0)), t1Var, t(i));
                    break;
                case 50:
                    z0(t1Var, iV, q1.C(t, W(iV0)), i);
                    break;
                case 51:
                    if (H(t, iV, i)) {
                        t1Var.z(iV, Y(t, W(iV0)));
                    }
                    break;
                case 52:
                    if (H(t, iV, i)) {
                        t1Var.F(iV, Z(t, W(iV0)));
                    }
                    break;
                case 53:
                    if (H(t, iV, i)) {
                        t1Var.C(iV, b0(t, W(iV0)));
                    }
                    break;
                case 54:
                    if (H(t, iV, i)) {
                        t1Var.e(iV, b0(t, W(iV0)));
                    }
                    break;
                case 55:
                    if (H(t, iV, i)) {
                        t1Var.g(iV, a0(t, W(iV0)));
                    }
                    break;
                case 56:
                    if (H(t, iV, i)) {
                        t1Var.m(iV, b0(t, W(iV0)));
                    }
                    break;
                case 57:
                    if (H(t, iV, i)) {
                        t1Var.c(iV, a0(t, W(iV0)));
                    }
                    break;
                case 58:
                    if (H(t, iV, i)) {
                        t1Var.n(iV, X(t, W(iV0)));
                    }
                    break;
                case 59:
                    if (H(t, iV, i)) {
                        A0(iV, q1.C(t, W(iV0)), t1Var);
                    }
                    break;
                case 60:
                    if (H(t, iV, i)) {
                        t1Var.O(iV, q1.C(t, W(iV0)), t(i));
                    }
                    break;
                case 61:
                    if (H(t, iV, i)) {
                        t1Var.J(iV, (h) q1.C(t, W(iV0)));
                    }
                    break;
                case 62:
                    if (H(t, iV, i)) {
                        t1Var.k(iV, a0(t, W(iV0)));
                    }
                    break;
                case 63:
                    if (H(t, iV, i)) {
                        t1Var.G(iV, a0(t, W(iV0)));
                    }
                    break;
                case 64:
                    if (H(t, iV, i)) {
                        t1Var.o(iV, a0(t, W(iV0)));
                    }
                    break;
                case 65:
                    if (H(t, iV, i)) {
                        t1Var.w(iV, b0(t, W(iV0)));
                    }
                    break;
                case 66:
                    if (H(t, iV, i)) {
                        t1Var.I(iV, a0(t, W(iV0)));
                    }
                    break;
                case 67:
                    if (H(t, iV, i)) {
                        t1Var.j(iV, b0(t, W(iV0)));
                    }
                    break;
                case 68:
                    if (H(t, iV, i)) {
                        t1Var.M(iV, q1.C(t, W(iV0)), t(i));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(t1Var, entry);
            entry = itT.hasNext() ? (Map.Entry) itT.next() : null;
        }
        B0(this.o, t, t1Var);
    }

    private static <T> int y(T t, long j) {
        return q1.z(t, j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void y0(T t, t1 t1Var) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        B0(this.o, t, t1Var);
        if (this.f) {
            u<T> uVarC = this.p.c(t);
            if (uVarC.n()) {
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
            int iV0 = v0(length);
            int iV = V(length);
            while (entry != null && this.p.a(entry) > iV) {
                this.p.j(t1Var, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (u0(iV0)) {
                case UNKNOWN_PREFIX_VALUE:
                    if (A(t, length)) {
                        t1Var.z(iV, m(t, W(iV0)));
                    }
                    break;
                case 1:
                    if (A(t, length)) {
                        t1Var.F(iV, q(t, W(iV0)));
                    }
                    break;
                case 2:
                    if (A(t, length)) {
                        t1Var.C(iV, K(t, W(iV0)));
                    }
                    break;
                case 3:
                    if (A(t, length)) {
                        t1Var.e(iV, K(t, W(iV0)));
                    }
                    break;
                case 4:
                    if (A(t, length)) {
                        t1Var.g(iV, y(t, W(iV0)));
                    }
                    break;
                case 5:
                    if (A(t, length)) {
                        t1Var.m(iV, K(t, W(iV0)));
                    }
                    break;
                case 6:
                    if (A(t, length)) {
                        t1Var.c(iV, y(t, W(iV0)));
                    }
                    break;
                case 7:
                    if (A(t, length)) {
                        t1Var.n(iV, i(t, W(iV0)));
                    }
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    if (A(t, length)) {
                        A0(iV, q1.C(t, W(iV0)), t1Var);
                    }
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    if (A(t, length)) {
                        t1Var.O(iV, q1.C(t, W(iV0)), t(length));
                    }
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    if (A(t, length)) {
                        t1Var.J(iV, (h) q1.C(t, W(iV0)));
                    }
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    if (A(t, length)) {
                        t1Var.k(iV, y(t, W(iV0)));
                    }
                    break;
                case 12:
                    if (A(t, length)) {
                        t1Var.G(iV, y(t, W(iV0)));
                    }
                    break;
                case 13:
                    if (A(t, length)) {
                        t1Var.o(iV, y(t, W(iV0)));
                    }
                    break;
                case 14:
                    if (A(t, length)) {
                        t1Var.w(iV, K(t, W(iV0)));
                    }
                    break;
                case 15:
                    if (A(t, length)) {
                        t1Var.I(iV, y(t, W(iV0)));
                    }
                    break;
                case 16:
                    if (A(t, length)) {
                        t1Var.j(iV, K(t, W(iV0)));
                    }
                    break;
                case 17:
                    if (A(t, length)) {
                        t1Var.M(iV, q1.C(t, W(iV0)), t(length));
                    }
                    break;
                case 18:
                    h1.P(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 19:
                    h1.T(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 20:
                    h1.W(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 21:
                    h1.e0(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 22:
                    h1.V(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 23:
                    h1.S(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 24:
                    h1.R(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 25:
                    h1.N(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 26:
                    h1.c0(V(length), (List) q1.C(t, W(iV0)), t1Var);
                    break;
                case 27:
                    h1.X(V(length), (List) q1.C(t, W(iV0)), t1Var, t(length));
                    break;
                case 28:
                    h1.O(V(length), (List) q1.C(t, W(iV0)), t1Var);
                    break;
                case 29:
                    h1.d0(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 30:
                    h1.Q(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 31:
                    h1.Y(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 32:
                    h1.Z(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 33:
                    h1.a0(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 34:
                    h1.b0(V(length), (List) q1.C(t, W(iV0)), t1Var, false);
                    break;
                case 35:
                    h1.P(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 36:
                    h1.T(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 37:
                    h1.W(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 38:
                    h1.e0(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 39:
                    h1.V(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 40:
                    h1.S(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 41:
                    h1.R(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 42:
                    h1.N(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 43:
                    h1.d0(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 44:
                    h1.Q(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 45:
                    h1.Y(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 46:
                    h1.Z(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 47:
                    h1.a0(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 48:
                    h1.b0(V(length), (List) q1.C(t, W(iV0)), t1Var, true);
                    break;
                case 49:
                    h1.U(V(length), (List) q1.C(t, W(iV0)), t1Var, t(length));
                    break;
                case 50:
                    z0(t1Var, iV, q1.C(t, W(iV0)), length);
                    break;
                case 51:
                    if (H(t, iV, length)) {
                        t1Var.z(iV, Y(t, W(iV0)));
                    }
                    break;
                case 52:
                    if (H(t, iV, length)) {
                        t1Var.F(iV, Z(t, W(iV0)));
                    }
                    break;
                case 53:
                    if (H(t, iV, length)) {
                        t1Var.C(iV, b0(t, W(iV0)));
                    }
                    break;
                case 54:
                    if (H(t, iV, length)) {
                        t1Var.e(iV, b0(t, W(iV0)));
                    }
                    break;
                case 55:
                    if (H(t, iV, length)) {
                        t1Var.g(iV, a0(t, W(iV0)));
                    }
                    break;
                case 56:
                    if (H(t, iV, length)) {
                        t1Var.m(iV, b0(t, W(iV0)));
                    }
                    break;
                case 57:
                    if (H(t, iV, length)) {
                        t1Var.c(iV, a0(t, W(iV0)));
                    }
                    break;
                case 58:
                    if (H(t, iV, length)) {
                        t1Var.n(iV, X(t, W(iV0)));
                    }
                    break;
                case 59:
                    if (H(t, iV, length)) {
                        A0(iV, q1.C(t, W(iV0)), t1Var);
                    }
                    break;
                case 60:
                    if (H(t, iV, length)) {
                        t1Var.O(iV, q1.C(t, W(iV0)), t(length));
                    }
                    break;
                case 61:
                    if (H(t, iV, length)) {
                        t1Var.J(iV, (h) q1.C(t, W(iV0)));
                    }
                    break;
                case 62:
                    if (H(t, iV, length)) {
                        t1Var.k(iV, a0(t, W(iV0)));
                    }
                    break;
                case 63:
                    if (H(t, iV, length)) {
                        t1Var.G(iV, a0(t, W(iV0)));
                    }
                    break;
                case 64:
                    if (H(t, iV, length)) {
                        t1Var.o(iV, a0(t, W(iV0)));
                    }
                    break;
                case 65:
                    if (H(t, iV, length)) {
                        t1Var.w(iV, b0(t, W(iV0)));
                    }
                    break;
                case 66:
                    if (H(t, iV, length)) {
                        t1Var.I(iV, a0(t, W(iV0)));
                    }
                    break;
                case 67:
                    if (H(t, iV, length)) {
                        t1Var.j(iV, b0(t, W(iV0)));
                    }
                    break;
                case 68:
                    if (H(t, iV, length)) {
                        t1Var.M(iV, q1.C(t, W(iV0)), t(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(t1Var, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private static boolean z(int i) {
        return (i & 536870912) != 0;
    }

    private <K, V> void z0(t1 t1Var, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            t1Var.K(i, this.q.b(s(i2)), this.q.g(obj));
        }
    }

    @Override // com.google.protobuf.f1
    public void a(T t, T t2) {
        j(t);
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            P(t, t2, i);
        }
        h1.G(this.o, t, t2);
        if (this.f) {
            h1.E(this.p, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.protobuf.f1
    public final boolean b(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.k) {
            int i6 = this.j[i4];
            int iV = this.V(i6);
            int iV0 = this.v0(i6);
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
            t0<T> t0Var = this;
            T t2 = t;
            if (I(iV0) && !t0Var.B(t2, i6, i, i2, i9)) {
                return false;
            }
            int iU0 = u0(iV0);
            if (iU0 == 9 || iU0 == 17) {
                if (t0Var.B(t2, i6, i, i2, i9) && !C(t2, iV0, t0Var.t(i6))) {
                    return false;
                }
            } else if (iU0 == 27) {
                if (!t0Var.D(t2, iV0, i6)) {
                    return false;
                }
            } else if (iU0 == 60 || iU0 == 68) {
                if (t0Var.H(t2, iV, i6) && !C(t2, iV0, t0Var.t(i6))) {
                    return false;
                }
            } else if (iU0 != 49) {
                if (iU0 == 50 && !t0Var.E(t2, iV0, i6)) {
                    return false;
                }
            } else if (!t0Var.D(t2, iV0, i6)) {
                return false;
            }
            i4++;
            this = t0Var;
            t = t2;
            i3 = i;
            i5 = i2;
        }
        t0<T> t0Var2 = this;
        return !t0Var2.f || t0Var2.p.c(t).p();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.f1
    public void c(T t) {
        if (F(t)) {
            if (t instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iV0 = v0(i);
                long jW = W(iV0);
                int iU0 = u0(iV0);
                if (iU0 != 9) {
                    if (iU0 != 60 && iU0 != 68) {
                        switch (iU0) {
                            case 17:
                                if (A(t, i)) {
                                    t(i).c(s.getObject(t, jW));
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
                                this.n.c(t, jW);
                                break;
                            case 50:
                                Unsafe unsafe = s;
                                Object object = unsafe.getObject(t, jW);
                                if (object != null) {
                                    unsafe.putObject(t, jW, this.q.c(object));
                                }
                                break;
                        }
                    } else if (H(t, V(i), i)) {
                        t(i).c(s.getObject(t, jW));
                    }
                } else if (A(t, i)) {
                    t(i).c(s.getObject(t, jW));
                }
            }
            this.o.j(t);
            if (this.f) {
                this.p.f(t);
            }
        }
    }

    @Override // com.google.protobuf.f1
    public int d(T t) {
        return this.h ? w(t) : v(t);
    }

    @Override // com.google.protobuf.f1
    public void e(T t, t1 t1Var) throws IOException {
        if (t1Var.B() == t1.a.DESCENDING) {
            y0(t, t1Var);
        } else if (this.h) {
            x0(t, t1Var);
        } else {
            w0(t, t1Var);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12021. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    int e0(T r26, byte[] r27, int r28, int r29, int r30, com.google.protobuf.e.b r31) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.t0.e0(java.lang.Object, byte[], int, int, int, com.google.protobuf.e$b):int");
    }

    @Override // com.google.protobuf.f1
    public boolean equals(T t, T t2) {
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            if (!n(t, t2, i)) {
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

    @Override // com.google.protobuf.f1
    public void f(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        if (this.h) {
            f0(t, bArr, i, i2, bVar);
        } else {
            e0(t, bArr, i, i2, 0, bVar);
        }
    }

    @Override // com.google.protobuf.f1
    public void g(T t, e1 e1Var, p pVar) throws IOException {
        pVar.getClass();
        j(t);
        L(this.o, this.p, t, e1Var, pVar);
    }

    @Override // com.google.protobuf.f1
    public int hashCode(T t) {
        int i;
        int iF;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iV0 = v0(i3);
            int iV = V(i3);
            long jW = W(iV0);
            int iHashCode = 37;
            switch (u0(iV0)) {
                case UNKNOWN_PREFIX_VALUE:
                    i = i2 * 53;
                    iF = z.f(Double.doubleToLongBits(q1.x(t, jW)));
                    i2 = i + iF;
                    break;
                case 1:
                    i = i2 * 53;
                    iF = Float.floatToIntBits(q1.y(t, jW));
                    i2 = i + iF;
                    break;
                case 2:
                    i = i2 * 53;
                    iF = z.f(q1.A(t, jW));
                    i2 = i + iF;
                    break;
                case 3:
                    i = i2 * 53;
                    iF = z.f(q1.A(t, jW));
                    i2 = i + iF;
                    break;
                case 4:
                    i = i2 * 53;
                    iF = q1.z(t, jW);
                    i2 = i + iF;
                    break;
                case 5:
                    i = i2 * 53;
                    iF = z.f(q1.A(t, jW));
                    i2 = i + iF;
                    break;
                case 6:
                    i = i2 * 53;
                    iF = q1.z(t, jW);
                    i2 = i + iF;
                    break;
                case 7:
                    i = i2 * 53;
                    iF = z.c(q1.r(t, jW));
                    i2 = i + iF;
                    break;
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    i = i2 * 53;
                    iF = ((String) q1.C(t, jW)).hashCode();
                    i2 = i + iF;
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                    Object objC = q1.C(t, jW);
                    if (objC != null) {
                        iHashCode = objC.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    i = i2 * 53;
                    iF = q1.C(t, jW).hashCode();
                    i2 = i + iF;
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    i = i2 * 53;
                    iF = q1.z(t, jW);
                    i2 = i + iF;
                    break;
                case 12:
                    i = i2 * 53;
                    iF = q1.z(t, jW);
                    i2 = i + iF;
                    break;
                case 13:
                    i = i2 * 53;
                    iF = q1.z(t, jW);
                    i2 = i + iF;
                    break;
                case 14:
                    i = i2 * 53;
                    iF = z.f(q1.A(t, jW));
                    i2 = i + iF;
                    break;
                case 15:
                    i = i2 * 53;
                    iF = q1.z(t, jW);
                    i2 = i + iF;
                    break;
                case 16:
                    i = i2 * 53;
                    iF = z.f(q1.A(t, jW));
                    i2 = i + iF;
                    break;
                case 17:
                    Object objC2 = q1.C(t, jW);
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
                    iF = q1.C(t, jW).hashCode();
                    i2 = i + iF;
                    break;
                case 50:
                    i = i2 * 53;
                    iF = q1.C(t, jW).hashCode();
                    i2 = i + iF;
                    break;
                case 51:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.f(Double.doubleToLongBits(Y(t, jW)));
                        i2 = i + iF;
                    }
                    break;
                case 52:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = Float.floatToIntBits(Z(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 53:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.f(b0(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 54:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.f(b0(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 55:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = a0(t, jW);
                        i2 = i + iF;
                    }
                    break;
                case 56:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.f(b0(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 57:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = a0(t, jW);
                        i2 = i + iF;
                    }
                    break;
                case 58:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.c(X(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 59:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = ((String) q1.C(t, jW)).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 60:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = q1.C(t, jW).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 61:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = q1.C(t, jW).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 62:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = a0(t, jW);
                        i2 = i + iF;
                    }
                    break;
                case 63:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = a0(t, jW);
                        i2 = i + iF;
                    }
                    break;
                case 64:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = a0(t, jW);
                        i2 = i + iF;
                    }
                    break;
                case 65:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.f(b0(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 66:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = a0(t, jW);
                        i2 = i + iF;
                    }
                    break;
                case 67:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = z.f(b0(t, jW));
                        i2 = i + iF;
                    }
                    break;
                case 68:
                    if (H(t, iV, i3)) {
                        i = i2 * 53;
                        iF = q1.C(t, jW).hashCode();
                        i2 = i + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.o.g(t).hashCode();
        return this.f ? (iHashCode2 * 53) + this.p.c(t).hashCode() : iHashCode2;
    }

    @Override // com.google.protobuf.f1
    public T newInstance() {
        return (T) this.m.newInstance(this.e);
    }
}
