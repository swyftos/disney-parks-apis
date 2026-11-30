package com.google.protobuf;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class p1<T> implements i2<T> {
    private static final int[] r = new int[0];
    private static final Unsafe s = c3.I();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final k1 e;
    private final boolean f;
    private final boolean g;
    private final a2 h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final s1 m;
    private final v0 n;
    private final w2<?, ?> o;
    private final a0<?> p;
    private final d1 q;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e3.b.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e3.b.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e3.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e3.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e3.b.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e3.b.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e3.b.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e3.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e3.b.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[e3.b.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[e3.b.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[e3.b.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[e3.b.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[e3.b.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private p1(int[] iArr, Object[] objArr, int i, int i2, k1 k1Var, a2 a2Var, boolean z, int[] iArr2, int i3, int i4, s1 s1Var, v0 v0Var, w2<?, ?> w2Var, a0<?> a0Var, d1 d1Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = k1Var instanceof GeneratedMessageLite;
        this.h = a2Var;
        this.f = a0Var != null && a0Var.e(k1Var);
        this.i = z;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = s1Var;
        this.n = v0Var;
        this.o = w2Var;
        this.p = a0Var;
        this.e = k1Var;
        this.q = d1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean A(Object obj, int i, i2 i2Var) {
        return i2Var.b(c3.G(obj, U(i)));
    }

    private static boolean B(int i) {
        return (i & Integer.MIN_VALUE) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean C(Object obj, int i, int i2) {
        List list = (List) c3.G(obj, U(i));
        if (list.isEmpty()) {
            return true;
        }
        i2 i2VarT = t(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!i2VarT.b(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.i2] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private boolean D(T t, int i, int i2) {
        Map<?, ?> mapG = this.q.g(c3.G(t, U(i)));
        if (mapG.isEmpty()) {
            return true;
        }
        if (this.q.b(s(i2)).c.getJavaType() != e3.c.MESSAGE) {
            return true;
        }
        ?? D = 0;
        for (Object obj : mapG.values()) {
            if (D == 0) {
                D = D;
                D = b2.a().d(obj.getClass());
            }
            D = D;
            if (!D.b(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean E(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    private boolean F(T t, T t2, int i) {
        long jG0 = g0(i) & 1048575;
        return c3.C(t, jG0) == c3.C(t2, jG0);
    }

    private boolean G(T t, int i, int i2) {
        return c3.C(t, (long) (g0(i2) & 1048575)) == i;
    }

    private static boolean H(int i) {
        return (i & 268435456) != 0;
    }

    private static <T> long I(T t, long j) {
        return c3.E(t, j);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends com.google.protobuf.f0.c<ET>> void J(com.google.protobuf.w2<UT, UB> r18, com.google.protobuf.a0<ET> r19, T r20, com.google.protobuf.f2 r21, com.google.protobuf.z r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.p1.J(com.google.protobuf.w2, com.google.protobuf.a0, java.lang.Object, com.google.protobuf.f2, com.google.protobuf.z):void");
    }

    private final <K, V> void K(Object obj, int i, Object obj2, z zVar, f2 f2Var) throws IOException {
        long jU = U(t0(i));
        Object objG = c3.G(obj, jU);
        if (objG == null) {
            objG = this.q.f(obj2);
            c3.X(obj, jU, objG);
        } else if (this.q.h(objG)) {
            Object objF = this.q.f(obj2);
            this.q.a(objF, objG);
            c3.X(obj, jU, objF);
            objG = objF;
        }
        f2Var.I(this.q.e(objG), this.q.b(obj2), zVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L(T t, T t2, int i) {
        if (y(t2, i)) {
            long jU = U(t0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(t2, jU);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + T(i) + " is present but null: " + t2);
            }
            i2 i2VarT = t(i);
            if (!y(t, i)) {
                if (E(object)) {
                    Object objNewInstance = i2VarT.newInstance();
                    i2VarT.a(objNewInstance, object);
                    unsafe.putObject(t, jU, objNewInstance);
                } else {
                    unsafe.putObject(t, jU, object);
                }
                m0(t, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jU);
            if (!E(object2)) {
                Object objNewInstance2 = i2VarT.newInstance();
                i2VarT.a(objNewInstance2, object2);
                unsafe.putObject(t, jU, objNewInstance2);
                object2 = objNewInstance2;
            }
            i2VarT.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M(T t, T t2, int i) {
        int iT = T(i);
        if (G(t2, iT, i)) {
            long jU = U(t0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(t2, jU);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + T(i) + " is present but null: " + t2);
            }
            i2 i2VarT = t(i);
            if (!G(t, iT, i)) {
                if (E(object)) {
                    Object objNewInstance = i2VarT.newInstance();
                    i2VarT.a(objNewInstance, object);
                    unsafe.putObject(t, jU, objNewInstance);
                } else {
                    unsafe.putObject(t, jU, object);
                }
                n0(t, iT, i);
                return;
            }
            Object object2 = unsafe.getObject(t, jU);
            if (!E(object2)) {
                Object objNewInstance2 = i2VarT.newInstance();
                i2VarT.a(objNewInstance2, object2);
                unsafe.putObject(t, jU, objNewInstance2);
                object2 = objNewInstance2;
            }
            i2VarT.a(object2, object);
        }
    }

    private void N(T t, T t2, int i) {
        int iT0 = t0(i);
        long jU = U(iT0);
        int iT = T(i);
        switch (s0(iT0)) {
            case 0:
                if (y(t2, i)) {
                    c3.T(t, jU, c3.A(t2, jU));
                    m0(t, i);
                }
                break;
            case 1:
                if (y(t2, i)) {
                    c3.U(t, jU, c3.B(t2, jU));
                    m0(t, i);
                }
                break;
            case 2:
                if (y(t2, i)) {
                    c3.W(t, jU, c3.E(t2, jU));
                    m0(t, i);
                }
                break;
            case 3:
                if (y(t2, i)) {
                    c3.W(t, jU, c3.E(t2, jU));
                    m0(t, i);
                }
                break;
            case 4:
                if (y(t2, i)) {
                    c3.V(t, jU, c3.C(t2, jU));
                    m0(t, i);
                }
                break;
            case 5:
                if (y(t2, i)) {
                    c3.W(t, jU, c3.E(t2, jU));
                    m0(t, i);
                }
                break;
            case 6:
                if (y(t2, i)) {
                    c3.V(t, jU, c3.C(t2, jU));
                    m0(t, i);
                }
                break;
            case 7:
                if (y(t2, i)) {
                    c3.N(t, jU, c3.t(t2, jU));
                    m0(t, i);
                }
                break;
            case 8:
                if (y(t2, i)) {
                    c3.X(t, jU, c3.G(t2, jU));
                    m0(t, i);
                }
                break;
            case 9:
                L(t, t2, i);
                break;
            case 10:
                if (y(t2, i)) {
                    c3.X(t, jU, c3.G(t2, jU));
                    m0(t, i);
                }
                break;
            case TYPE_MESSAGE_VALUE:
                if (y(t2, i)) {
                    c3.V(t, jU, c3.C(t2, jU));
                    m0(t, i);
                }
                break;
            case TYPE_BYTES_VALUE:
                if (y(t2, i)) {
                    c3.V(t, jU, c3.C(t2, jU));
                    m0(t, i);
                }
                break;
            case TYPE_UINT32_VALUE:
                if (y(t2, i)) {
                    c3.V(t, jU, c3.C(t2, jU));
                    m0(t, i);
                }
                break;
            case 14:
                if (y(t2, i)) {
                    c3.W(t, jU, c3.E(t2, jU));
                    m0(t, i);
                }
                break;
            case TYPE_SFIXED32_VALUE:
                if (y(t2, i)) {
                    c3.V(t, jU, c3.C(t2, jU));
                    m0(t, i);
                }
                break;
            case 16:
                if (y(t2, i)) {
                    c3.W(t, jU, c3.E(t2, jU));
                    m0(t, i);
                }
                break;
            case TYPE_SINT32_VALUE:
                L(t, t2, i);
                break;
            case TYPE_SINT64_VALUE:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case Gestures.TYPE_SWIPE /* 32 */:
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
                this.n.d(t, t2, jU);
                break;
            case Defaults.STACK_TRACE_LIMIT /* 50 */:
                k2.G(this.q, t, t2, jU);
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
                if (G(t2, iT, i)) {
                    c3.X(t, jU, c3.G(t2, jU));
                    n0(t, iT, i);
                }
                break;
            case 60:
                M(t, t2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (G(t2, iT, i)) {
                    c3.X(t, jU, c3.G(t2, jU));
                    n0(t, iT, i);
                }
                break;
            case 68:
                M(t, t2, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object O(T t, int i) {
        i2 i2VarT = t(i);
        long jU = U(t0(i));
        if (!y(t, i)) {
            return i2VarT.newInstance();
        }
        Object object = s.getObject(t, jU);
        if (E(object)) {
            return object;
        }
        Object objNewInstance = i2VarT.newInstance();
        if (object != null) {
            i2VarT.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object P(T t, int i, int i2) {
        i2 i2VarT = t(i2);
        if (!G(t, i, i2)) {
            return i2VarT.newInstance();
        }
        Object object = s.getObject(t, U(t0(i2)));
        if (E(object)) {
            return object;
        }
        Object objNewInstance = i2VarT.newInstance();
        if (object != null) {
            i2VarT.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> p1<T> Q(Class<T> cls, i1 i1Var, s1 s1Var, v0 v0Var, w2<?, ?> w2Var, a0<?> a0Var, d1 d1Var) {
        return i1Var instanceof e2 ? S((e2) i1Var, s1Var, v0Var, w2Var, a0Var, d1Var) : R((n2) i1Var, s1Var, v0Var, w2Var, a0Var, d1Var);
    }

    static <T> p1<T> R(n2 n2Var, s1 s1Var, v0 v0Var, w2<?, ?> w2Var, a0<?> a0Var, d1 d1Var) {
        int iR;
        int iR2;
        e0[] e0VarArrE = n2Var.e();
        if (e0VarArrE.length == 0) {
            iR = 0;
            iR2 = 0;
        } else {
            iR = e0VarArrE[0].r();
            iR2 = e0VarArrE[e0VarArrE.length - 1].r();
        }
        int length = e0VarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i = 0;
        int i2 = 0;
        for (e0 e0Var : e0VarArrE) {
            if (e0Var.x() == g0.MAP) {
                i++;
            } else if (e0Var.x().id() >= 18 && e0Var.x().id() <= 49) {
                i2++;
            }
        }
        int[] iArr2 = i > 0 ? new int[i] : null;
        int[] iArr3 = i2 > 0 ? new int[i2] : null;
        int[] iArrD = n2Var.d();
        if (iArrD == null) {
            iArrD = r;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i3 < e0VarArrE.length) {
            e0 e0Var2 = e0VarArrE[i3];
            int iR3 = e0Var2.r();
            p0(e0Var2, iArr, i4, objArr);
            if (i5 < iArrD.length && iArrD[i5] == iR3) {
                iArrD[i5] = i4;
                i5++;
            }
            if (e0Var2.x() == g0.MAP) {
                iArr2[i6] = i4;
                i6++;
            } else {
                if (e0Var2.x().id() >= 18 && e0Var2.x().id() <= 49) {
                    iArr3[i7] = (int) c3.M(e0Var2.q());
                    i7++;
                }
                i3++;
                i4 += 3;
            }
            i3++;
            i4 += 3;
        }
        if (iArr2 == null) {
            iArr2 = r;
        }
        if (iArr3 == null) {
            iArr3 = r;
        }
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new p1<>(iArr, objArr, iR, iR2, n2Var.b(), n2Var.c(), true, iArr4, iArrD.length, iArrD.length + iArr2.length, s1Var, v0Var, w2Var, a0Var, d1Var);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static <T> p1<T> S(e2 e2Var, s1 s1Var, v0 v0Var, w2<?, ?> w2Var, a0<?> a0Var, d1 d1Var) {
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
        Field fieldL0;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldL1;
        int i26;
        Object obj2;
        Field fieldL2;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        String strE = e2Var.e();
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
        Object[] objArrD = e2Var.d();
        Class<?> cls = e2Var.b().getClass();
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
            if ((iCharAt11 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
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
                    if (i78 == 12 && (e2Var.c().equals(a2.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i24 = i2 + 1;
                        objArr[((i64 / 3) * 2) + 1] = objArrD[i2];
                    }
                    i25 = iCharAt12 * 2;
                    obj = objArrD[i25];
                    if (obj instanceof Field) {
                        fieldL1 = (Field) obj;
                    } else {
                        fieldL1 = l0(cls, (String) obj);
                        objArrD[i25] = fieldL1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldL1);
                    i26 = i25 + 1;
                    obj2 = objArrD[i26];
                    if (obj2 instanceof Field) {
                        fieldL2 = (Field) obj2;
                    } else {
                        fieldL2 = l0(cls, (String) obj2);
                        objArrD[i26] = fieldL2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldL2);
                    i22 = iObjectFieldOffset4;
                    i21 = 0;
                    i18 = iCharAt10;
                    i32 = i79;
                }
                i2 = i24;
                i25 = iCharAt12 * 2;
                obj = objArrD[i25];
                if (obj instanceof Field) {
                    fieldL1 = (Field) obj;
                } else {
                    fieldL1 = l0(cls, (String) obj);
                    objArrD[i25] = fieldL1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldL1);
                i26 = i25 + 1;
                obj2 = objArrD[i26];
                if (obj2 instanceof Field) {
                    fieldL2 = (Field) obj2;
                } else {
                    fieldL2 = l0(cls, (String) obj2);
                    objArrD[i26] = fieldL2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldL2);
                i22 = iObjectFieldOffset5;
                i21 = 0;
                i18 = iCharAt10;
                i32 = i79;
            } else {
                int i80 = i2 + 1;
                Field fieldL3 = l0(cls, (String) objArrD[i2]);
                if (i73 == 9 || i73 == 17) {
                    i18 = iCharAt10;
                    objArr[((i64 / 3) * 2) + 1] = fieldL3.getType();
                } else {
                    if (i73 == 27 || i73 == 49) {
                        i18 = iCharAt10;
                        i23 = i2 + 2;
                        objArr[((i64 / 3) * 2) + 1] = objArrD[i80];
                    } else if (i73 == 12 || i73 == 30 || i73 == 44) {
                        i18 = iCharAt10;
                        if (e2Var.c() == a2.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i23 = i2 + 2;
                            objArr[((i64 / 3) * 2) + 1] = objArrD[i80];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL3);
                        if ((iCharAt11 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 || i73 > 17) {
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
                            if (obj3 instanceof Field) {
                                fieldL0 = (Field) obj3;
                            } else {
                                fieldL0 = l0(cls, (String) obj3);
                                objArrD[i84] = fieldL0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL0);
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL3);
                        if ((iCharAt11 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL3);
                    if ((iCharAt11 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL3);
                if ((iCharAt11 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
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
        return new p1<>(iArr3, objArr, i3, i7, e2Var.b(), e2Var.c(), false, iArr, i6, i60, s1Var, v0Var, w2Var, a0Var, d1Var);
    }

    private int T(int i) {
        return this.a[i];
    }

    private static long U(int i) {
        return i & 1048575;
    }

    private static <T> boolean V(T t, long j) {
        return ((Boolean) c3.G(t, j)).booleanValue();
    }

    private static <T> double W(T t, long j) {
        return ((Double) c3.G(t, j)).doubleValue();
    }

    private static <T> float X(T t, long j) {
        return ((Float) c3.G(t, j)).floatValue();
    }

    private static <T> int Y(T t, long j) {
        return ((Integer) c3.G(t, j)).intValue();
    }

    private static <T> long Z(T t, long j) {
        return ((Long) c3.G(t, j)).longValue();
    }

    private <K, V> int a0(T t, byte[] bArr, int i, int i2, int i3, long j, f.b bVar) throws IOException {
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

    private int c0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, f.b bVar) throws IOException {
        Unsafe unsafe = s;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(f.e(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(f.m(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM = f.M(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(bVar.b));
                unsafe.putInt(t, j2, i4);
                return iM;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iJ = f.J(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(bVar.a));
                unsafe.putInt(t, j2, i4);
                return iJ;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(f.k(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(f.i(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = f.M(bArr, i, bVar);
                unsafe.putObject(t, j, Boolean.valueOf(bVar.b != 0));
                unsafe.putInt(t, j2, i4);
                return iM2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = f.J(bArr, i, bVar);
                int i13 = bVar.a;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !d3.t(bArr, iJ2, iJ2 + i13)) {
                        throw n0.d();
                    }
                    unsafe.putObject(t, j, new String(bArr, iJ2, i13, m0.b));
                    iJ2 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return iJ2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                Object objP = P(t, i4, i8);
                int iP = f.P(objP, t(i8), bArr, i, i2, bVar);
                r0(t, i4, i8, objP);
                return iP;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iC = f.c(bArr, i, bVar);
                unsafe.putObject(t, j, bVar.c);
                unsafe.putInt(t, j2, i4);
                return iC;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = f.J(bArr, i, bVar);
                int i14 = bVar.a;
                m0.e eVarR = r(i8);
                if (eVarR != null && !eVarR.a(i14)) {
                    u(t).n(i3, Long.valueOf(i14));
                    return iJ3;
                }
                unsafe.putObject(t, j, Integer.valueOf(i14));
                unsafe.putInt(t, j2, i4);
                return iJ3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = f.J(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(k.c(bVar.a)));
                unsafe.putInt(t, j2, i4);
                return iJ4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = f.M(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(k.d(bVar.b)));
                unsafe.putInt(t, j2, i4);
                return iM3;
            case 68:
                if (i5 == 3) {
                    Object objP2 = P(t, i4, i8);
                    int iO = f.O(objP2, t(i8), bArr, i, i2, (i3 & (-8)) | 4, bVar);
                    r0(t, i4, i8, objP2);
                    return iO;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int d0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, f.b bVar) throws IOException {
        int iK;
        Unsafe unsafe = s;
        m0.j jVarB2 = (m0.j) unsafe.getObject(t, j2);
        if (!jVarB2.isModifiable()) {
            int size = jVarB2.size();
            jVarB2 = jVarB2.b2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, jVarB2);
        }
        m0.j jVar = jVarB2;
        switch (i7) {
            case TYPE_SINT64_VALUE:
            case 35:
                if (i5 == 2) {
                    return f.t(bArr, i, jVar, bVar);
                }
                if (i5 == 1) {
                    return f.f(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    return f.w(bArr, i, jVar, bVar);
                }
                if (i5 == 5) {
                    return f.n(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return f.A(bArr, i, jVar, bVar);
                }
                if (i5 == 0) {
                    return f.N(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return f.z(bArr, i, jVar, bVar);
                }
                if (i5 == 0) {
                    return f.K(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 23:
            case Gestures.TYPE_SWIPE /* 32 */:
            case 40:
            case 46:
                if (i5 == 2) {
                    return f.v(bArr, i, jVar, bVar);
                }
                if (i5 == 1) {
                    return f.l(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return f.u(bArr, i, jVar, bVar);
                }
                if (i5 == 5) {
                    return f.j(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    return f.s(bArr, i, jVar, bVar);
                }
                if (i5 == 0) {
                    return f.b(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 26:
                if (i5 == 2) {
                    return (j & 536870912) == 0 ? f.E(i3, bArr, i, i2, jVar, bVar) : f.F(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return f.r(t(i6), i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    return f.d(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iK = f.K(i3, bArr, i, i2, jVar, bVar);
                    }
                    return i;
                }
                iK = f.z(bArr, i, jVar, bVar);
                k2.A(t, i4, jVar, r(i6), null, this.o);
                return iK;
            case 33:
            case 47:
                if (i5 == 2) {
                    return f.x(bArr, i, jVar, bVar);
                }
                if (i5 == 0) {
                    return f.B(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    return f.y(bArr, i, jVar, bVar);
                }
                if (i5 == 0) {
                    return f.C(i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            case 49:
                if (i5 == 3) {
                    return f.p(t(i6), i3, bArr, i, i2, jVar, bVar);
                }
                return i;
            default:
                return i;
        }
    }

    private int e0(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return o0(i, 0);
    }

    private int f0(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return o0(i, i2);
    }

    private int g0(int i) {
        return this.a[i + 2];
    }

    private boolean h(T t, T t2, int i) {
        return y(t, i) == y(t2, i);
    }

    private <E> void h0(Object obj, long j, f2 f2Var, i2<E> i2Var, z zVar) throws IOException {
        f2Var.M(this.n.e(obj, j), i2Var, zVar);
    }

    private static <T> boolean i(T t, long j) {
        return c3.t(t, j);
    }

    private <E> void i0(Object obj, int i, f2 f2Var, i2<E> i2Var, z zVar) throws IOException {
        f2Var.N(this.n.e(obj, U(i)), i2Var, zVar);
    }

    private static void j(Object obj) {
        if (E(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private void j0(Object obj, int i, f2 f2Var) throws IOException {
        if (x(i)) {
            c3.X(obj, U(i), f2Var.H());
        } else if (this.g) {
            c3.X(obj, U(i), f2Var.F());
        } else {
            c3.X(obj, U(i), f2Var.g());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int k(byte[] bArr, int i, int i2, z0.b<K, V> bVar, Map<K, V> map, f.b bVar2) throws IOException {
        int iJ = f.J(bArr, i, bVar2);
        int i3 = bVar2.a;
        if (i3 < 0 || i3 > i2 - iJ) {
            throw n0.m();
        }
        int i4 = iJ + i3;
        Object obj = bVar.b;
        Object obj2 = bVar.d;
        while (iJ < i4) {
            int I = iJ + 1;
            int i5 = bArr[iJ];
            if (i5 < 0) {
                I = f.I(i5, bArr, I, bVar2);
                i5 = bVar2.a;
            }
            int i6 = I;
            int i7 = i5 >>> 3;
            int i8 = i5 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == bVar.c.getWireType()) {
                    iJ = l(bArr, i6, i2, bVar.c, bVar.d.getClass(), bVar2);
                    obj2 = bVar2.c;
                } else {
                    iJ = f.Q(i5, bArr, i6, i2, bVar2);
                }
            } else if (i8 == bVar.a.getWireType()) {
                iJ = l(bArr, i6, i2, bVar.a, null, bVar2);
                obj = bVar2.c;
            } else {
                iJ = f.Q(i5, bArr, i6, i2, bVar2);
            }
        }
        if (iJ != i4) {
            throw n0.h();
        }
        map.put(obj, obj2);
        return i4;
    }

    private void k0(Object obj, int i, f2 f2Var) throws IOException {
        if (x(i)) {
            f2Var.z(this.n.e(obj, U(i)));
        } else {
            f2Var.n(this.n.e(obj, U(i)));
        }
    }

    private int l(byte[] bArr, int i, int i2, e3.b bVar, Class<?> cls, f.b bVar2) throws IOException {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                int iM = f.M(bArr, i, bVar2);
                bVar2.c = Boolean.valueOf(bVar2.b != 0);
                return iM;
            case 2:
                return f.c(bArr, i, bVar2);
            case 3:
                bVar2.c = Double.valueOf(f.e(bArr, i));
                return i + 8;
            case 4:
            case 5:
                bVar2.c = Integer.valueOf(f.i(bArr, i));
                return i + 4;
            case 6:
            case 7:
                bVar2.c = Long.valueOf(f.k(bArr, i));
                return i + 8;
            case 8:
                bVar2.c = Float.valueOf(f.m(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case TYPE_MESSAGE_VALUE:
                int iJ = f.J(bArr, i, bVar2);
                bVar2.c = Integer.valueOf(bVar2.a);
                return iJ;
            case TYPE_BYTES_VALUE:
            case TYPE_UINT32_VALUE:
                int iM2 = f.M(bArr, i, bVar2);
                bVar2.c = Long.valueOf(bVar2.b);
                return iM2;
            case 14:
                return f.q(b2.a().d(cls), bArr, i, i2, bVar2);
            case TYPE_SFIXED32_VALUE:
                int iJ2 = f.J(bArr, i, bVar2);
                bVar2.c = Integer.valueOf(k.c(bVar2.a));
                return iJ2;
            case 16:
                int iM3 = f.M(bArr, i, bVar2);
                bVar2.c = Long.valueOf(k.d(bVar2.b));
                return iM3;
            case TYPE_SINT32_VALUE:
                return f.G(bArr, i, bVar2);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static Field l0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static <T> double m(T t, long j) {
        return c3.A(t, j);
    }

    private void m0(T t, int i) {
        int iG0 = g0(i);
        long j = 1048575 & iG0;
        if (j == 1048575) {
            return;
        }
        c3.V(t, j, (1 << (iG0 >>> 20)) | c3.C(t, j));
    }

    private boolean n(T t, T t2, int i) {
        int iT0 = t0(i);
        long jU = U(iT0);
        switch (s0(iT0)) {
            case 0:
                return h(t, t2, i) && Double.doubleToLongBits(c3.A(t, jU)) == Double.doubleToLongBits(c3.A(t2, jU));
            case 1:
                return h(t, t2, i) && Float.floatToIntBits(c3.B(t, jU)) == Float.floatToIntBits(c3.B(t2, jU));
            case 2:
                return h(t, t2, i) && c3.E(t, jU) == c3.E(t2, jU);
            case 3:
                return h(t, t2, i) && c3.E(t, jU) == c3.E(t2, jU);
            case 4:
                return h(t, t2, i) && c3.C(t, jU) == c3.C(t2, jU);
            case 5:
                return h(t, t2, i) && c3.E(t, jU) == c3.E(t2, jU);
            case 6:
                return h(t, t2, i) && c3.C(t, jU) == c3.C(t2, jU);
            case 7:
                return h(t, t2, i) && c3.t(t, jU) == c3.t(t2, jU);
            case 8:
                return h(t, t2, i) && k2.J(c3.G(t, jU), c3.G(t2, jU));
            case 9:
                return h(t, t2, i) && k2.J(c3.G(t, jU), c3.G(t2, jU));
            case 10:
                return h(t, t2, i) && k2.J(c3.G(t, jU), c3.G(t2, jU));
            case TYPE_MESSAGE_VALUE:
                return h(t, t2, i) && c3.C(t, jU) == c3.C(t2, jU);
            case TYPE_BYTES_VALUE:
                return h(t, t2, i) && c3.C(t, jU) == c3.C(t2, jU);
            case TYPE_UINT32_VALUE:
                return h(t, t2, i) && c3.C(t, jU) == c3.C(t2, jU);
            case 14:
                return h(t, t2, i) && c3.E(t, jU) == c3.E(t2, jU);
            case TYPE_SFIXED32_VALUE:
                return h(t, t2, i) && c3.C(t, jU) == c3.C(t2, jU);
            case 16:
                return h(t, t2, i) && c3.E(t, jU) == c3.E(t2, jU);
            case TYPE_SINT32_VALUE:
                return h(t, t2, i) && k2.J(c3.G(t, jU), c3.G(t2, jU));
            case TYPE_SINT64_VALUE:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case Gestures.TYPE_SWIPE /* 32 */:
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
                return k2.J(c3.G(t, jU), c3.G(t2, jU));
            case Defaults.STACK_TRACE_LIMIT /* 50 */:
                return k2.J(c3.G(t, jU), c3.G(t2, jU));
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
                return F(t, t2, i) && k2.J(c3.G(t, jU), c3.G(t2, jU));
            default:
                return true;
        }
    }

    private void n0(T t, int i, int i2) {
        c3.V(t, g0(i2) & 1048575, i);
    }

    private <UT, UB> UB o(Object obj, int i, UB ub, w2<UT, UB> w2Var, Object obj2) {
        m0.e eVarR;
        int iT = T(i);
        Object objG = c3.G(obj, U(t0(i)));
        return (objG == null || (eVarR = r(i)) == null) ? ub : (UB) p(i, iT, this.q.e(objG), eVarR, ub, w2Var, obj2);
    }

    private int o0(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iT = T(i4);
            if (i == iT) {
                return i4;
            }
            if (i < iT) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private <K, V, UT, UB> UB p(int i, int i2, Map<K, V> map, m0.e eVar, UB ub, w2<UT, UB> w2Var, Object obj) {
        z0.b<?, ?> bVarB = this.q.b(s(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = w2Var.f(obj);
                }
                j.h hVarA = j.A(z0.b(bVarB, next.getKey(), next.getValue()));
                try {
                    z0.g(hVarA.b(), bVarB, next.getKey(), next.getValue());
                    w2Var.d(ub, i2, hVarA.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    private static void p0(e0 e0Var, int[] iArr, int i, Object[] objArr) {
        int iM;
        int iId;
        long jM;
        int iM2;
        int iNumberOfTrailingZeros;
        int i2;
        Class<?> clsT;
        int i3;
        x1 x1VarU = e0Var.u();
        if (x1VarU == null) {
            g0 g0VarX = e0Var.x();
            iM = (int) c3.M(e0Var.q());
            iId = g0VarX.id();
            if (!g0VarX.isList() && !g0VarX.isMap()) {
                Field fieldV = e0Var.v();
                iM2 = fieldV == null ? 1048575 : (int) c3.M(fieldV);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(e0Var.w());
            } else if (e0Var.o() == null) {
                iM2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jM = c3.M(e0Var.o());
            }
            iArr[i] = e0Var.r();
            int i4 = i + 1;
            if (e0Var.y()) {
                i2 = 536870912;
            } else {
                i2 = 0;
            }
            iArr[i4] = (e0Var.A() ? 268435456 : 0) | i2 | (iId << 20) | iM;
            iArr[i + 2] = iM2 | (iNumberOfTrailingZeros << 20);
            clsT = e0Var.t();
            if (e0Var.s() != null) {
                if (clsT != null) {
                    objArr[((i / 3) * 2) + 1] = clsT;
                    return;
                } else {
                    if (e0Var.p() != null) {
                        objArr[((i / 3) * 2) + 1] = e0Var.p();
                        return;
                    }
                    return;
                }
            }
            i3 = (i / 3) * 2;
            objArr[i3] = e0Var.s();
            if (clsT != null) {
                objArr[i3 + 1] = clsT;
            } else if (e0Var.p() != null) {
                objArr[i3 + 1] = e0Var.p();
            }
        }
        iId = e0Var.x().id() + 51;
        iM = (int) c3.M(x1VarU.b());
        jM = c3.M(x1VarU.a());
        iM2 = (int) jM;
        iNumberOfTrailingZeros = 0;
        iArr[i] = e0Var.r();
        int i5 = i + 1;
        if (e0Var.y()) {
            i2 = 536870912;
        } else {
            i2 = 0;
        }
        iArr[i5] = (e0Var.A() ? 268435456 : 0) | i2 | (iId << 20) | iM;
        iArr[i + 2] = iM2 | (iNumberOfTrailingZeros << 20);
        clsT = e0Var.t();
        if (e0Var.s() != null) {
            if (clsT != null) {
                objArr[((i / 3) * 2) + 1] = clsT;
                return;
            } else {
                if (e0Var.p() != null) {
                    objArr[((i / 3) * 2) + 1] = e0Var.p();
                    return;
                }
                return;
            }
        }
        i3 = (i / 3) * 2;
        objArr[i3] = e0Var.s();
        if (clsT != null) {
            objArr[i3 + 1] = clsT;
        } else if (e0Var.p() != null) {
            objArr[i3 + 1] = e0Var.p();
        }
    }

    private static <T> float q(T t, long j) {
        return c3.B(t, j);
    }

    private void q0(T t, int i, Object obj) {
        s.putObject(t, U(t0(i)), obj);
        m0(t, i);
    }

    private m0.e r(int i) {
        return (m0.e) this.b[((i / 3) * 2) + 1];
    }

    private void r0(T t, int i, int i2, Object obj) {
        s.putObject(t, U(t0(i2)), obj);
        n0(t, i, i2);
    }

    private Object s(int i) {
        return this.b[(i / 3) * 2];
    }

    private static int s0(int i) {
        return (i & 267386880) >>> 20;
    }

    private i2 t(int i) {
        int i2 = (i / 3) * 2;
        i2 i2Var = (i2) this.b[i2];
        if (i2Var != null) {
            return i2Var;
        }
        i2<T> i2VarD = b2.a().d((Class) this.b[i2 + 1]);
        this.b[i2] = i2VarD;
        return i2VarD;
    }

    private int t0(int i) {
        return this.a[i + 1];
    }

    static y2 u(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        y2 y2Var = generatedMessageLite.unknownFields;
        if (y2Var != y2.c()) {
            return y2Var;
        }
        y2 y2VarK = y2.k();
        generatedMessageLite.unknownFields = y2VarK;
        return y2VarK;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void u0(T t, f3 f3Var) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        p1<T> p1Var = this;
        if (p1Var.f) {
            f0<T> f0VarC = p1Var.p.c(t);
            if (f0VarC.z()) {
                entry = null;
                it = null;
            } else {
                Iterator itF = f0VarC.F();
                entry = (Map.Entry) itF.next();
                it = itF;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = p1Var.a.length;
        Unsafe unsafe = s;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iT0 = p1Var.t0(i5);
            int iT = p1Var.T(i5);
            int iS0 = s0(iT0);
            if (iS0 <= 17) {
                int i7 = p1Var.a[i5 + 2];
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
            while (entry != null && p1Var.p.a(entry) <= iT) {
                p1Var.p.j(f3Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jU = U(iT0);
            switch (iS0) {
                case 0:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.z(iT, m(t, jU));
                    }
                    break;
                case 1:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.F(iT, q(t, jU));
                    }
                    p1Var = this;
                    break;
                case 2:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.C(iT, unsafe.getLong(t, jU));
                    }
                    p1Var = this;
                    break;
                case 3:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.e(iT, unsafe.getLong(t, jU));
                    }
                    p1Var = this;
                    break;
                case 4:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.g(iT, unsafe.getInt(t, jU));
                    }
                    p1Var = this;
                    break;
                case 5:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.m(iT, unsafe.getLong(t, jU));
                    }
                    p1Var = this;
                    break;
                case 6:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.c(iT, unsafe.getInt(t, jU));
                    }
                    p1Var = this;
                    break;
                case 7:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.n(iT, i(t, jU));
                    }
                    p1Var = this;
                    break;
                case 8:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        p1Var.x0(iT, unsafe.getObject(t, jU), f3Var);
                    }
                    break;
                case 9:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.Q(iT, unsafe.getObject(t, jU), p1Var.t(i5));
                    }
                    break;
                case 10:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.K(iT, (j) unsafe.getObject(t, jU));
                    }
                    p1Var = this;
                    break;
                case TYPE_MESSAGE_VALUE:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.k(iT, unsafe.getInt(t, jU));
                    }
                    p1Var = this;
                    break;
                case TYPE_BYTES_VALUE:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.G(iT, unsafe.getInt(t, jU));
                    }
                    p1Var = this;
                    break;
                case TYPE_UINT32_VALUE:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.o(iT, unsafe.getInt(t, jU));
                    }
                    p1Var = this;
                    break;
                case 14:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.w(iT, unsafe.getLong(t, jU));
                    }
                    p1Var = this;
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.I(iT, unsafe.getInt(t, jU));
                    }
                    p1Var = this;
                    break;
                case 16:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.j(iT, unsafe.getLong(t, jU));
                    }
                    p1Var = this;
                    break;
                case TYPE_SINT32_VALUE:
                    if (p1Var.z(t, i5, i, i2, i3)) {
                        f3Var.O(iT, unsafe.getObject(t, jU), p1Var.t(i5));
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    k2.Q(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 19:
                    k2.U(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 20:
                    k2.Y(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 21:
                    k2.h0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 22:
                    k2.X(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 23:
                    k2.T(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                    k2.S(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 25:
                    k2.O(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 26:
                    k2.f0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var);
                    break;
                case 27:
                    k2.a0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, p1Var.t(i5));
                    break;
                case 28:
                    k2.P(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var);
                    break;
                case 29:
                    z2 = false;
                    k2.g0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 30:
                    z2 = false;
                    k2.R(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 31:
                    z2 = false;
                    k2.b0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case Gestures.TYPE_SWIPE /* 32 */:
                    z2 = false;
                    k2.c0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 33:
                    z2 = false;
                    k2.d0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 34:
                    z2 = false;
                    k2.e0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, false);
                    break;
                case 35:
                    k2.Q(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 36:
                    k2.U(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 37:
                    k2.Y(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 38:
                    k2.h0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 39:
                    k2.X(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 40:
                    k2.T(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 41:
                    k2.S(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 42:
                    k2.O(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 43:
                    k2.g0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 44:
                    k2.R(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 45:
                    k2.b0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 46:
                    k2.c0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 47:
                    k2.d0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 48:
                    k2.e0(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, z);
                    break;
                case 49:
                    k2.W(p1Var.T(i5), (List) unsafe.getObject(t, jU), f3Var, p1Var.t(i5));
                    break;
                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                    p1Var.w0(f3Var, iT, unsafe.getObject(t, jU), i5);
                    break;
                case 51:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.z(iT, W(t, jU));
                    }
                    break;
                case 52:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.F(iT, X(t, jU));
                    }
                    break;
                case 53:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.C(iT, Z(t, jU));
                    }
                    break;
                case 54:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.e(iT, Z(t, jU));
                    }
                    break;
                case 55:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.g(iT, Y(t, jU));
                    }
                    break;
                case 56:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.m(iT, Z(t, jU));
                    }
                    break;
                case 57:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.c(iT, Y(t, jU));
                    }
                    break;
                case 58:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.n(iT, V(t, jU));
                    }
                    break;
                case 59:
                    if (p1Var.G(t, iT, i5)) {
                        p1Var.x0(iT, unsafe.getObject(t, jU), f3Var);
                    }
                    break;
                case 60:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.Q(iT, unsafe.getObject(t, jU), p1Var.t(i5));
                    }
                    break;
                case 61:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.K(iT, (j) unsafe.getObject(t, jU));
                    }
                    break;
                case 62:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.k(iT, Y(t, jU));
                    }
                    break;
                case 63:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.G(iT, Y(t, jU));
                    }
                    break;
                case 64:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.o(iT, Y(t, jU));
                    }
                    break;
                case 65:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.w(iT, Z(t, jU));
                    }
                    break;
                case 66:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.I(iT, Y(t, jU));
                    }
                    break;
                case 67:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.j(iT, Z(t, jU));
                    }
                    break;
                case 68:
                    if (p1Var.G(t, iT, i5)) {
                        f3Var.O(iT, unsafe.getObject(t, jU), p1Var.t(i5));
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
            p1Var.p.j(f3Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        p1Var.y0(p1Var.o, t, f3Var);
    }

    private <UT, UB> int v(w2<UT, UB> w2Var, T t) {
        return w2Var.h(w2Var.g(t));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void v0(T t, f3 f3Var) throws IOException {
        Iterator itO;
        Map.Entry<?, ?> entry;
        y0(this.o, t, f3Var);
        if (this.f) {
            f0<T> f0VarC = this.p.c(t);
            if (f0VarC.z()) {
                itO = null;
                entry = null;
            } else {
                itO = f0VarC.o();
                entry = (Map.Entry) itO.next();
            }
        } else {
            itO = null;
            entry = null;
        }
        for (int length = this.a.length - 3; length >= 0; length -= 3) {
            int iT0 = t0(length);
            int iT = T(length);
            while (entry != null && this.p.a(entry) > iT) {
                this.p.j(f3Var, entry);
                entry = itO.hasNext() ? (Map.Entry) itO.next() : null;
            }
            switch (s0(iT0)) {
                case 0:
                    if (y(t, length)) {
                        f3Var.z(iT, m(t, U(iT0)));
                    }
                    break;
                case 1:
                    if (y(t, length)) {
                        f3Var.F(iT, q(t, U(iT0)));
                    }
                    break;
                case 2:
                    if (y(t, length)) {
                        f3Var.C(iT, I(t, U(iT0)));
                    }
                    break;
                case 3:
                    if (y(t, length)) {
                        f3Var.e(iT, I(t, U(iT0)));
                    }
                    break;
                case 4:
                    if (y(t, length)) {
                        f3Var.g(iT, w(t, U(iT0)));
                    }
                    break;
                case 5:
                    if (y(t, length)) {
                        f3Var.m(iT, I(t, U(iT0)));
                    }
                    break;
                case 6:
                    if (y(t, length)) {
                        f3Var.c(iT, w(t, U(iT0)));
                    }
                    break;
                case 7:
                    if (y(t, length)) {
                        f3Var.n(iT, i(t, U(iT0)));
                    }
                    break;
                case 8:
                    if (y(t, length)) {
                        x0(iT, c3.G(t, U(iT0)), f3Var);
                    }
                    break;
                case 9:
                    if (y(t, length)) {
                        f3Var.Q(iT, c3.G(t, U(iT0)), t(length));
                    }
                    break;
                case 10:
                    if (y(t, length)) {
                        f3Var.K(iT, (j) c3.G(t, U(iT0)));
                    }
                    break;
                case TYPE_MESSAGE_VALUE:
                    if (y(t, length)) {
                        f3Var.k(iT, w(t, U(iT0)));
                    }
                    break;
                case TYPE_BYTES_VALUE:
                    if (y(t, length)) {
                        f3Var.G(iT, w(t, U(iT0)));
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (y(t, length)) {
                        f3Var.o(iT, w(t, U(iT0)));
                    }
                    break;
                case 14:
                    if (y(t, length)) {
                        f3Var.w(iT, I(t, U(iT0)));
                    }
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (y(t, length)) {
                        f3Var.I(iT, w(t, U(iT0)));
                    }
                    break;
                case 16:
                    if (y(t, length)) {
                        f3Var.j(iT, I(t, U(iT0)));
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if (y(t, length)) {
                        f3Var.O(iT, c3.G(t, U(iT0)), t(length));
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    k2.Q(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 19:
                    k2.U(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 20:
                    k2.Y(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 21:
                    k2.h0(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 22:
                    k2.X(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 23:
                    k2.T(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                    k2.S(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 25:
                    k2.O(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 26:
                    k2.f0(T(length), (List) c3.G(t, U(iT0)), f3Var);
                    break;
                case 27:
                    k2.a0(T(length), (List) c3.G(t, U(iT0)), f3Var, t(length));
                    break;
                case 28:
                    k2.P(T(length), (List) c3.G(t, U(iT0)), f3Var);
                    break;
                case 29:
                    k2.g0(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 30:
                    k2.R(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 31:
                    k2.b0(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case Gestures.TYPE_SWIPE /* 32 */:
                    k2.c0(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 33:
                    k2.d0(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 34:
                    k2.e0(T(length), (List) c3.G(t, U(iT0)), f3Var, false);
                    break;
                case 35:
                    k2.Q(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 36:
                    k2.U(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 37:
                    k2.Y(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 38:
                    k2.h0(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 39:
                    k2.X(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 40:
                    k2.T(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 41:
                    k2.S(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 42:
                    k2.O(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 43:
                    k2.g0(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 44:
                    k2.R(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 45:
                    k2.b0(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 46:
                    k2.c0(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 47:
                    k2.d0(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 48:
                    k2.e0(T(length), (List) c3.G(t, U(iT0)), f3Var, true);
                    break;
                case 49:
                    k2.W(T(length), (List) c3.G(t, U(iT0)), f3Var, t(length));
                    break;
                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                    w0(f3Var, iT, c3.G(t, U(iT0)), length);
                    break;
                case 51:
                    if (G(t, iT, length)) {
                        f3Var.z(iT, W(t, U(iT0)));
                    }
                    break;
                case 52:
                    if (G(t, iT, length)) {
                        f3Var.F(iT, X(t, U(iT0)));
                    }
                    break;
                case 53:
                    if (G(t, iT, length)) {
                        f3Var.C(iT, Z(t, U(iT0)));
                    }
                    break;
                case 54:
                    if (G(t, iT, length)) {
                        f3Var.e(iT, Z(t, U(iT0)));
                    }
                    break;
                case 55:
                    if (G(t, iT, length)) {
                        f3Var.g(iT, Y(t, U(iT0)));
                    }
                    break;
                case 56:
                    if (G(t, iT, length)) {
                        f3Var.m(iT, Z(t, U(iT0)));
                    }
                    break;
                case 57:
                    if (G(t, iT, length)) {
                        f3Var.c(iT, Y(t, U(iT0)));
                    }
                    break;
                case 58:
                    if (G(t, iT, length)) {
                        f3Var.n(iT, V(t, U(iT0)));
                    }
                    break;
                case 59:
                    if (G(t, iT, length)) {
                        x0(iT, c3.G(t, U(iT0)), f3Var);
                    }
                    break;
                case 60:
                    if (G(t, iT, length)) {
                        f3Var.Q(iT, c3.G(t, U(iT0)), t(length));
                    }
                    break;
                case 61:
                    if (G(t, iT, length)) {
                        f3Var.K(iT, (j) c3.G(t, U(iT0)));
                    }
                    break;
                case 62:
                    if (G(t, iT, length)) {
                        f3Var.k(iT, Y(t, U(iT0)));
                    }
                    break;
                case 63:
                    if (G(t, iT, length)) {
                        f3Var.G(iT, Y(t, U(iT0)));
                    }
                    break;
                case 64:
                    if (G(t, iT, length)) {
                        f3Var.o(iT, Y(t, U(iT0)));
                    }
                    break;
                case 65:
                    if (G(t, iT, length)) {
                        f3Var.w(iT, Z(t, U(iT0)));
                    }
                    break;
                case 66:
                    if (G(t, iT, length)) {
                        f3Var.I(iT, Y(t, U(iT0)));
                    }
                    break;
                case 67:
                    if (G(t, iT, length)) {
                        f3Var.j(iT, Z(t, U(iT0)));
                    }
                    break;
                case 68:
                    if (G(t, iT, length)) {
                        f3Var.O(iT, c3.G(t, U(iT0)), t(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(f3Var, entry);
            entry = itO.hasNext() ? (Map.Entry) itO.next() : null;
        }
    }

    private static <T> int w(T t, long j) {
        return c3.C(t, j);
    }

    private <K, V> void w0(f3 f3Var, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            f3Var.M(i, this.q.b(s(i2)), this.q.g(obj));
        }
    }

    private static boolean x(int i) {
        return (i & 536870912) != 0;
    }

    private void x0(int i, Object obj, f3 f3Var) throws IOException {
        if (obj instanceof String) {
            f3Var.d(i, (String) obj);
        } else {
            f3Var.K(i, (j) obj);
        }
    }

    private boolean y(T t, int i) {
        boolean zEquals;
        int iG0 = g0(i);
        long j = 1048575 & iG0;
        if (j != 1048575) {
            return ((1 << (iG0 >>> 20)) & c3.C(t, j)) != 0;
        }
        int iT0 = t0(i);
        long jU = U(iT0);
        switch (s0(iT0)) {
            case 0:
                return Double.doubleToRawLongBits(c3.A(t, jU)) != 0;
            case 1:
                return Float.floatToRawIntBits(c3.B(t, jU)) != 0;
            case 2:
                return c3.E(t, jU) != 0;
            case 3:
                return c3.E(t, jU) != 0;
            case 4:
                return c3.C(t, jU) != 0;
            case 5:
                return c3.E(t, jU) != 0;
            case 6:
                return c3.C(t, jU) != 0;
            case 7:
                return c3.t(t, jU);
            case 8:
                Object objG = c3.G(t, jU);
                if (objG instanceof String) {
                    zEquals = ((String) objG).isEmpty();
                } else {
                    if (!(objG instanceof j)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = j.b.equals(objG);
                }
                break;
            case 9:
                return c3.G(t, jU) != null;
            case 10:
                zEquals = j.b.equals(c3.G(t, jU));
                break;
            case TYPE_MESSAGE_VALUE:
                return c3.C(t, jU) != 0;
            case TYPE_BYTES_VALUE:
                return c3.C(t, jU) != 0;
            case TYPE_UINT32_VALUE:
                return c3.C(t, jU) != 0;
            case 14:
                return c3.E(t, jU) != 0;
            case TYPE_SFIXED32_VALUE:
                return c3.C(t, jU) != 0;
            case 16:
                return c3.E(t, jU) != 0;
            case TYPE_SINT32_VALUE:
                return c3.G(t, jU) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private <UT, UB> void y0(w2<UT, UB> w2Var, T t, f3 f3Var) throws IOException {
        w2Var.t(w2Var.g(t), f3Var);
    }

    private boolean z(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return y(t, i);
        }
        return (i3 & i4) != 0;
    }

    @Override // com.google.protobuf.i2
    public void a(T t, T t2) {
        j(t);
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            N(t, t2, i);
        }
        k2.H(this.o, t, t2);
        if (this.f) {
            k2.F(this.p, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // com.google.protobuf.i2
    public final boolean b(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.k) {
            int i6 = this.j[i4];
            int iT = this.T(i6);
            int iT0 = this.t0(i6);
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
            p1<T> p1Var = this;
            T t2 = t;
            if (H(iT0) && !p1Var.z(t2, i6, i, i2, i9)) {
                return false;
            }
            int iS0 = s0(iT0);
            if (iS0 == 9 || iS0 == 17) {
                if (p1Var.z(t2, i6, i, i2, i9) && !A(t2, iT0, p1Var.t(i6))) {
                    return false;
                }
            } else if (iS0 == 27) {
                if (!p1Var.C(t2, iT0, i6)) {
                    return false;
                }
            } else if (iS0 == 60 || iS0 == 68) {
                if (p1Var.G(t2, iT, i6) && !A(t2, iT0, p1Var.t(i6))) {
                    return false;
                }
            } else if (iS0 != 49) {
                if (iS0 == 50 && !p1Var.D(t2, iT0, i6)) {
                    return false;
                }
            } else if (!p1Var.C(t2, iT0, i6)) {
                return false;
            }
            i4++;
            this = p1Var;
            t = t2;
            i3 = i;
            i5 = i2;
        }
        p1<T> p1Var2 = this;
        return !p1Var2.f || p1Var2.p.c(t).B();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    int b0(T r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.f.b r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.p1.b0(java.lang.Object, byte[], int, int, int, com.google.protobuf.f$b):int");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.i2
    public void c(T t) {
        if (E(t)) {
            if (t instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iT0 = t0(i);
                long jU = U(iT0);
                int iS0 = s0(iT0);
                if (iS0 != 9) {
                    if (iS0 != 60 && iS0 != 68) {
                        switch (iS0) {
                            case TYPE_SINT32_VALUE:
                                if (y(t, i)) {
                                    t(i).c(s.getObject(t, jU));
                                }
                                break;
                            case TYPE_SINT64_VALUE:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case Gestures.TYPE_SWIPE /* 32 */:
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
                                this.n.c(t, jU);
                                break;
                            case Defaults.STACK_TRACE_LIMIT /* 50 */:
                                Unsafe unsafe = s;
                                Object object = unsafe.getObject(t, jU);
                                if (object != null) {
                                    unsafe.putObject(t, jU, this.q.c(object));
                                }
                                break;
                        }
                    } else if (G(t, T(i), i)) {
                        t(i).c(s.getObject(t, jU));
                    }
                } else if (y(t, i)) {
                    t(i).c(s.getObject(t, jU));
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
  0x0552: PHI (r0v5 com.google.protobuf.p1<T>) = 
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v27 com.google.protobuf.p1<T>)
  (r0v33 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
  (r0v1 com.google.protobuf.p1<T>)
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
    @Override // com.google.protobuf.i2
    public int d(T t) {
        int i;
        int iJ;
        int iR;
        int iZ;
        int i2;
        int iW;
        int iY;
        p1<T> p1Var = this;
        T t2 = t;
        Unsafe unsafe = s;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i4 < p1Var.a.length) {
            int iT0 = p1Var.t0(i4);
            int iS0 = s0(iT0);
            int iT = p1Var.T(i4);
            int i8 = p1Var.a[i4 + 2];
            int i9 = i8 & i3;
            if (iS0 <= 17) {
                if (i9 != i7) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(t2, i9);
                    i7 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            int i10 = i6;
            long jU = U(iT0);
            if (iS0 < g0.DOUBLE_LIST_PACKED.id() || iS0 > g0.SINT64_LIST_PACKED.id()) {
                i9 = 0;
            }
            switch (iS0) {
                case 0:
                    if (!p1Var.z(t2, i4, i7, i5, i)) {
                        i6 = i10;
                    } else {
                        iJ = m.j(iT, 0.0d);
                        i6 = i10 + iJ;
                    }
                    break;
                case 1:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iR = m.r(iT, 0.0f);
                        i6 = i10 + iR;
                        p1Var = this;
                        t2 = t;
                    }
                    p1Var = this;
                    t2 = t;
                    i6 = i10;
                    break;
                case 2:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.z(iT, unsafe.getLong(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case 3:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.Z(iT, unsafe.getLong(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case 4:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.x(iT, unsafe.getInt(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case 5:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iR = m.p(iT, 0L);
                        i6 = i10 + iR;
                        p1Var = this;
                        t2 = t;
                    }
                    p1Var = this;
                    t2 = t;
                    i6 = i10;
                    break;
                case 6:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iR = m.n(iT, 0);
                        i6 = i10 + iR;
                        p1Var = this;
                        t2 = t;
                    }
                    p1Var = this;
                    t2 = t;
                    i6 = i10;
                    break;
                case 7:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iR = m.e(iT, true);
                        i6 = i10 + iR;
                        p1Var = this;
                        t2 = t;
                    }
                    p1Var = this;
                    t2 = t;
                    i6 = i10;
                    break;
                case 8:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        Object object = unsafe.getObject(t2, jU);
                        iZ = object instanceof j ? m.h(iT, (j) object) : m.U(iT, (String) object);
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case 9:
                    if (!p1Var.z(t2, i4, i7, i5, i)) {
                        i6 = i10;
                    } else {
                        iJ = k2.o(iT, unsafe.getObject(t2, jU), p1Var.t(i4));
                        i6 = i10 + iJ;
                    }
                    break;
                case 10:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.h(iT, (j) unsafe.getObject(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case TYPE_MESSAGE_VALUE:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.X(iT, unsafe.getInt(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case TYPE_BYTES_VALUE:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.l(iT, unsafe.getInt(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case TYPE_UINT32_VALUE:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iR = m.M(iT, 0);
                        i6 = i10 + iR;
                        p1Var = this;
                        t2 = t;
                    }
                    p1Var = this;
                    t2 = t;
                    i6 = i10;
                    break;
                case 14:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iR = m.O(iT, 0L);
                        i6 = i10 + iR;
                        p1Var = this;
                        t2 = t;
                    }
                    p1Var = this;
                    t2 = t;
                    i6 = i10;
                    break;
                case TYPE_SFIXED32_VALUE:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.Q(iT, unsafe.getInt(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case 16:
                    if (p1Var.z(t2, i4, i7, i5, i)) {
                        iZ = m.S(iT, unsafe.getLong(t2, jU));
                        i6 = i10 + iZ;
                        p1Var = this;
                    }
                    p1Var = this;
                    i6 = i10;
                    break;
                case TYPE_SINT32_VALUE:
                    if (!p1Var.z(t2, i4, i7, i5, i)) {
                        i6 = i10;
                    } else {
                        iJ = m.u(iT, (k1) unsafe.getObject(t2, jU), p1Var.t(i4));
                        i6 = i10 + iJ;
                    }
                    break;
                case TYPE_SINT64_VALUE:
                    iJ = k2.h(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 19:
                    iJ = k2.f(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 20:
                    iJ = k2.m(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 21:
                    iJ = k2.x(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 22:
                    iJ = k2.k(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 23:
                    iJ = k2.h(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                    iJ = k2.f(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 25:
                    iJ = k2.a(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 26:
                    iJ = k2.u(iT, (List) unsafe.getObject(t2, jU));
                    i6 = i10 + iJ;
                    break;
                case 27:
                    iJ = k2.p(iT, (List) unsafe.getObject(t2, jU), p1Var.t(i4));
                    i6 = i10 + iJ;
                    break;
                case 28:
                    iJ = k2.c(iT, (List) unsafe.getObject(t2, jU));
                    i6 = i10 + iJ;
                    break;
                case 29:
                    iJ = k2.v(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 30:
                    iJ = k2.d(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 31:
                    iJ = k2.f(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case Gestures.TYPE_SWIPE /* 32 */:
                    iJ = k2.h(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 33:
                    iJ = k2.q(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 34:
                    iJ = k2.s(iT, (List) unsafe.getObject(t2, jU), false);
                    i6 = i10 + iJ;
                    break;
                case 35:
                    i2 = k2.i((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 36:
                    i2 = k2.g((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 37:
                    i2 = k2.n((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 38:
                    i2 = k2.y((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 39:
                    i2 = k2.l((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 40:
                    i2 = k2.i((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 41:
                    i2 = k2.g((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 42:
                    i2 = k2.b((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 43:
                    i2 = k2.w((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 44:
                    i2 = k2.e((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 45:
                    i2 = k2.g((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 46:
                    i2 = k2.i((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 47:
                    i2 = k2.r((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 48:
                    i2 = k2.t((List) unsafe.getObject(t2, jU));
                    if (i2 <= 0) {
                        i6 = i10;
                    } else {
                        if (p1Var.i) {
                            unsafe.putInt(t2, i9, i2);
                        }
                        iW = m.W(iT);
                        iY = m.Y(i2);
                        i6 = i10 + iW + iY + i2;
                    }
                    break;
                case 49:
                    iJ = k2.j(iT, (List) unsafe.getObject(t2, jU), p1Var.t(i4));
                    i6 = i10 + iJ;
                    break;
                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                    iJ = p1Var.q.d(iT, unsafe.getObject(t2, jU), p1Var.s(i4));
                    i6 = i10 + iJ;
                    break;
                case 51:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.j(iT, 0.0d);
                        i6 = i10 + iJ;
                    }
                    break;
                case 52:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.r(iT, 0.0f);
                        i6 = i10 + iJ;
                    }
                    break;
                case 53:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.z(iT, Z(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 54:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.Z(iT, Z(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 55:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.x(iT, Y(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 56:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.p(iT, 0L);
                        i6 = i10 + iJ;
                    }
                    break;
                case 57:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.n(iT, 0);
                        i6 = i10 + iJ;
                    }
                    break;
                case 58:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.e(iT, true);
                        i6 = i10 + iJ;
                    }
                    break;
                case 59:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        Object object2 = unsafe.getObject(t2, jU);
                        iJ = object2 instanceof j ? m.h(iT, (j) object2) : m.U(iT, (String) object2);
                        i6 = i10 + iJ;
                    }
                    break;
                case 60:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = k2.o(iT, unsafe.getObject(t2, jU), p1Var.t(i4));
                        i6 = i10 + iJ;
                    }
                    break;
                case 61:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.h(iT, (j) unsafe.getObject(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 62:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.X(iT, Y(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 63:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.l(iT, Y(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 64:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.M(iT, 0);
                        i6 = i10 + iJ;
                    }
                    break;
                case 65:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.O(iT, 0L);
                        i6 = i10 + iJ;
                    }
                    break;
                case 66:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.Q(iT, Y(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 67:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.S(iT, Z(t2, jU));
                        i6 = i10 + iJ;
                    }
                    break;
                case 68:
                    if (!p1Var.G(t2, iT, i4)) {
                        i6 = i10;
                    } else {
                        iJ = m.u(iT, (k1) unsafe.getObject(t2, jU), p1Var.t(i4));
                        i6 = i10 + iJ;
                    }
                    break;
                default:
                    i6 = i10;
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        int iV = i6 + p1Var.v(p1Var.o, t2);
        return p1Var.f ? iV + p1Var.p.c(t2).w() : iV;
    }

    @Override // com.google.protobuf.i2
    public void e(T t, f3 f3Var) throws IOException {
        if (f3Var.B() == f3.a.DESCENDING) {
            v0(t, f3Var);
        } else {
            u0(t, f3Var);
        }
    }

    @Override // com.google.protobuf.i2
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

    @Override // com.google.protobuf.i2
    public void f(T t, byte[] bArr, int i, int i2, f.b bVar) throws IOException {
        b0(t, bArr, i, i2, 0, bVar);
    }

    @Override // com.google.protobuf.i2
    public void g(T t, f2 f2Var, z zVar) throws IOException {
        zVar.getClass();
        j(t);
        J(this.o, this.p, t, f2Var, zVar);
    }

    @Override // com.google.protobuf.i2
    public int hashCode(T t) {
        int i;
        int iH;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iT0 = t0(i3);
            int iT = T(i3);
            long jU = U(iT0);
            int iHashCode = 37;
            switch (s0(iT0)) {
                case 0:
                    i = i2 * 53;
                    iH = m0.h(Double.doubleToLongBits(c3.A(t, jU)));
                    i2 = i + iH;
                    break;
                case 1:
                    i = i2 * 53;
                    iH = Float.floatToIntBits(c3.B(t, jU));
                    i2 = i + iH;
                    break;
                case 2:
                    i = i2 * 53;
                    iH = m0.h(c3.E(t, jU));
                    i2 = i + iH;
                    break;
                case 3:
                    i = i2 * 53;
                    iH = m0.h(c3.E(t, jU));
                    i2 = i + iH;
                    break;
                case 4:
                    i = i2 * 53;
                    iH = c3.C(t, jU);
                    i2 = i + iH;
                    break;
                case 5:
                    i = i2 * 53;
                    iH = m0.h(c3.E(t, jU));
                    i2 = i + iH;
                    break;
                case 6:
                    i = i2 * 53;
                    iH = c3.C(t, jU);
                    i2 = i + iH;
                    break;
                case 7:
                    i = i2 * 53;
                    iH = m0.c(c3.t(t, jU));
                    i2 = i + iH;
                    break;
                case 8:
                    i = i2 * 53;
                    iH = ((String) c3.G(t, jU)).hashCode();
                    i2 = i + iH;
                    break;
                case 9:
                    Object objG = c3.G(t, jU);
                    if (objG != null) {
                        iHashCode = objG.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iH = c3.G(t, jU).hashCode();
                    i2 = i + iH;
                    break;
                case TYPE_MESSAGE_VALUE:
                    i = i2 * 53;
                    iH = c3.C(t, jU);
                    i2 = i + iH;
                    break;
                case TYPE_BYTES_VALUE:
                    i = i2 * 53;
                    iH = c3.C(t, jU);
                    i2 = i + iH;
                    break;
                case TYPE_UINT32_VALUE:
                    i = i2 * 53;
                    iH = c3.C(t, jU);
                    i2 = i + iH;
                    break;
                case 14:
                    i = i2 * 53;
                    iH = m0.h(c3.E(t, jU));
                    i2 = i + iH;
                    break;
                case TYPE_SFIXED32_VALUE:
                    i = i2 * 53;
                    iH = c3.C(t, jU);
                    i2 = i + iH;
                    break;
                case 16:
                    i = i2 * 53;
                    iH = m0.h(c3.E(t, jU));
                    i2 = i + iH;
                    break;
                case TYPE_SINT32_VALUE:
                    Object objG2 = c3.G(t, jU);
                    if (objG2 != null) {
                        iHashCode = objG2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case TYPE_SINT64_VALUE:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case Gestures.TYPE_SWIPE /* 32 */:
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
                    iH = c3.G(t, jU).hashCode();
                    i2 = i + iH;
                    break;
                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                    i = i2 * 53;
                    iH = c3.G(t, jU).hashCode();
                    i2 = i + iH;
                    break;
                case 51:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.h(Double.doubleToLongBits(W(t, jU)));
                        i2 = i + iH;
                    }
                    break;
                case 52:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Float.floatToIntBits(X(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 53:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.h(Z(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 54:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.h(Z(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 55:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Y(t, jU);
                        i2 = i + iH;
                    }
                    break;
                case 56:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.h(Z(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 57:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Y(t, jU);
                        i2 = i + iH;
                    }
                    break;
                case 58:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.c(V(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 59:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = ((String) c3.G(t, jU)).hashCode();
                        i2 = i + iH;
                    }
                    break;
                case 60:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = c3.G(t, jU).hashCode();
                        i2 = i + iH;
                    }
                    break;
                case 61:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = c3.G(t, jU).hashCode();
                        i2 = i + iH;
                    }
                    break;
                case 62:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Y(t, jU);
                        i2 = i + iH;
                    }
                    break;
                case 63:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Y(t, jU);
                        i2 = i + iH;
                    }
                    break;
                case 64:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Y(t, jU);
                        i2 = i + iH;
                    }
                    break;
                case 65:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.h(Z(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 66:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = Y(t, jU);
                        i2 = i + iH;
                    }
                    break;
                case 67:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = m0.h(Z(t, jU));
                        i2 = i + iH;
                    }
                    break;
                case 68:
                    if (G(t, iT, i3)) {
                        i = i2 * 53;
                        iH = c3.G(t, jU).hashCode();
                        i2 = i + iH;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.o.g(t).hashCode();
        return this.f ? (iHashCode2 * 53) + this.p.c(t).hashCode() : iHashCode2;
    }

    @Override // com.google.protobuf.i2
    public T newInstance() {
        return (T) this.m.newInstance(this.e);
    }
}
