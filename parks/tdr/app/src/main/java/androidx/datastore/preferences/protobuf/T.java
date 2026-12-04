package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class T<T> implements f0<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f8709r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f8710s = o0.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f8711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f8712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final P f8715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f8717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a0 f8718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f8719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f8720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f8721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f8722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final V f8723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final D f8724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l0<?, ?> f8725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AbstractC0818o<?> f8726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K f8727q;

    private T(int[] iArr, Object[] objArr, int i5, int i6, P p5, a0 a0Var, boolean z4, int[] iArr2, int i7, int i8, V v4, D d5, l0<?, ?> l0Var, AbstractC0818o<?> abstractC0818o, K k5) {
        this.f8711a = iArr;
        this.f8712b = objArr;
        this.f8713c = i5;
        this.f8714d = i6;
        this.f8717g = p5 instanceof AbstractC0825w;
        this.f8718h = a0Var;
        this.f8716f = abstractC0818o != null && abstractC0818o.e(p5);
        this.f8719i = z4;
        this.f8720j = iArr2;
        this.f8721k = i7;
        this.f8722l = i8;
        this.f8723m = v4;
        this.f8724n = d5;
        this.f8725o = l0Var;
        this.f8726p = abstractC0818o;
        this.f8715e = p5;
        this.f8727q = k5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean A(Object obj, int i5, int i6) {
        List list = (List) o0.z(obj, S(i5));
        if (list.isEmpty()) {
            return true;
        }
        f0 f0VarT = t(i6);
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!f0VarT.d(list.get(i7))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.datastore.preferences.protobuf.f0] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private boolean B(T t5, int i5, int i6) {
        Map<?, ?> mapE = this.f8727q.e(o0.z(t5, S(i5)));
        if (mapE.isEmpty()) {
            return true;
        }
        if (this.f8727q.b(s(i6)).f8700c.a() != q0.c.MESSAGE) {
            return true;
        }
        ?? C4 = 0;
        for (Object obj : mapE.values()) {
            if (C4 == 0) {
                C4 = C4;
                C4 = b0.a().c(obj.getClass());
            }
            C4 = C4;
            if (!C4.d(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean C(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0825w) {
            return ((AbstractC0825w) obj).B();
        }
        return true;
    }

    private boolean D(T t5, T t6, int i5) {
        long jZ = Z(i5) & 1048575;
        return o0.w(t5, jZ) == o0.w(t6, jZ);
    }

    private boolean E(T t5, int i5, int i6) {
        return o0.w(t5, (long) (Z(i6) & 1048575)) == i5;
    }

    private static boolean F(int i5) {
        return (i5 & 268435456) != 0;
    }

    private static <T> long G(T t5, long j5) {
        return o0.x(t5, j5);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends androidx.datastore.preferences.protobuf.C0821s.b<ET>> void H(androidx.datastore.preferences.protobuf.l0<UT, UB> r18, androidx.datastore.preferences.protobuf.AbstractC0818o<ET> r19, T r20, androidx.datastore.preferences.protobuf.e0 r21, androidx.datastore.preferences.protobuf.C0817n r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.T.H(androidx.datastore.preferences.protobuf.l0, androidx.datastore.preferences.protobuf.o, java.lang.Object, androidx.datastore.preferences.protobuf.e0, androidx.datastore.preferences.protobuf.n):void");
    }

    private final <K, V> void I(Object obj, int i5, Object obj2, C0817n c0817n, e0 e0Var) throws IOException {
        long jS = S(l0(i5));
        Object objZ = o0.z(obj, jS);
        if (objZ == null) {
            objZ = this.f8727q.d(obj2);
            o0.O(obj, jS, objZ);
        } else if (this.f8727q.h(objZ)) {
            Object objD = this.f8727q.d(obj2);
            this.f8727q.a(objD, objZ);
            o0.O(obj, jS, objD);
            objZ = objD;
        }
        e0Var.B(this.f8727q.c(objZ), this.f8727q.b(obj2), c0817n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void J(T t5, T t6, int i5) {
        if (x(t6, i5)) {
            long jS = S(l0(i5));
            Unsafe unsafe = f8710s;
            Object object = unsafe.getObject(t6, jS);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + R(i5) + " is present but null: " + t6);
            }
            f0 f0VarT = t(i5);
            if (!x(t5, i5)) {
                if (C(object)) {
                    Object objF = f0VarT.f();
                    f0VarT.a(objF, object);
                    unsafe.putObject(t5, jS, objF);
                } else {
                    unsafe.putObject(t5, jS, object);
                }
                f0(t5, i5);
                return;
            }
            Object object2 = unsafe.getObject(t5, jS);
            if (!C(object2)) {
                Object objF2 = f0VarT.f();
                f0VarT.a(objF2, object2);
                unsafe.putObject(t5, jS, objF2);
                object2 = objF2;
            }
            f0VarT.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K(T t5, T t6, int i5) {
        int iR = R(i5);
        if (E(t6, iR, i5)) {
            long jS = S(l0(i5));
            Unsafe unsafe = f8710s;
            Object object = unsafe.getObject(t6, jS);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + R(i5) + " is present but null: " + t6);
            }
            f0 f0VarT = t(i5);
            if (!E(t5, iR, i5)) {
                if (C(object)) {
                    Object objF = f0VarT.f();
                    f0VarT.a(objF, object);
                    unsafe.putObject(t5, jS, objF);
                } else {
                    unsafe.putObject(t5, jS, object);
                }
                g0(t5, iR, i5);
                return;
            }
            Object object2 = unsafe.getObject(t5, jS);
            if (!C(object2)) {
                Object objF2 = f0VarT.f();
                f0VarT.a(objF2, object2);
                unsafe.putObject(t5, jS, objF2);
                object2 = objF2;
            }
            f0VarT.a(object2, object);
        }
    }

    private void L(T t5, T t6, int i5) {
        int iL0 = l0(i5);
        long jS = S(iL0);
        int iR = R(i5);
        switch (k0(iL0)) {
            case 0:
                if (x(t6, i5)) {
                    o0.K(t5, jS, o0.u(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 1:
                if (x(t6, i5)) {
                    o0.L(t5, jS, o0.v(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 2:
                if (x(t6, i5)) {
                    o0.N(t5, jS, o0.x(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 3:
                if (x(t6, i5)) {
                    o0.N(t5, jS, o0.x(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 4:
                if (x(t6, i5)) {
                    o0.M(t5, jS, o0.w(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 5:
                if (x(t6, i5)) {
                    o0.N(t5, jS, o0.x(t6, jS));
                    f0(t5, i5);
                }
                break;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (x(t6, i5)) {
                    o0.M(t5, jS, o0.w(t6, jS));
                    f0(t5, i5);
                }
                break;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (x(t6, i5)) {
                    o0.E(t5, jS, o0.p(t6, jS));
                    f0(t5, i5);
                }
                break;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                if (x(t6, i5)) {
                    o0.O(t5, jS, o0.z(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 9:
                J(t5, t6, i5);
                break;
            case 10:
                if (x(t6, i5)) {
                    o0.O(t5, jS, o0.z(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 11:
                if (x(t6, i5)) {
                    o0.M(t5, jS, o0.w(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 12:
                if (x(t6, i5)) {
                    o0.M(t5, jS, o0.w(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 13:
                if (x(t6, i5)) {
                    o0.M(t5, jS, o0.w(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 14:
                if (x(t6, i5)) {
                    o0.N(t5, jS, o0.x(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 15:
                if (x(t6, i5)) {
                    o0.M(t5, jS, o0.w(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 16:
                if (x(t6, i5)) {
                    o0.N(t5, jS, o0.x(t6, jS));
                    f0(t5, i5);
                }
                break;
            case 17:
                J(t5, t6, i5);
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
                this.f8724n.b(t5, t6, jS);
                break;
            case 50:
                h0.F(this.f8727q, t5, t6, jS);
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
                if (E(t6, iR, i5)) {
                    o0.O(t5, jS, o0.z(t6, jS));
                    g0(t5, iR, i5);
                }
                break;
            case 60:
                K(t5, t6, i5);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (E(t6, iR, i5)) {
                    o0.O(t5, jS, o0.z(t6, jS));
                    g0(t5, iR, i5);
                }
                break;
            case 68:
                K(t5, t6, i5);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object M(T t5, int i5) {
        f0 f0VarT = t(i5);
        long jS = S(l0(i5));
        if (!x(t5, i5)) {
            return f0VarT.f();
        }
        Object object = f8710s.getObject(t5, jS);
        if (C(object)) {
            return object;
        }
        Object objF = f0VarT.f();
        if (object != null) {
            f0VarT.a(objF, object);
        }
        return objF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object N(T t5, int i5, int i6) {
        f0 f0VarT = t(i6);
        if (!E(t5, i5, i6)) {
            return f0VarT.f();
        }
        Object object = f8710s.getObject(t5, S(l0(i6)));
        if (C(object)) {
            return object;
        }
        Object objF = f0VarT.f();
        if (object != null) {
            f0VarT.a(objF, object);
        }
        return objF;
    }

    static <T> T<T> O(Class<T> cls, N n5, V v4, D d5, l0<?, ?> l0Var, AbstractC0818o<?> abstractC0818o, K k5) {
        return n5 instanceof d0 ? Q((d0) n5, v4, d5, l0Var, abstractC0818o, k5) : P((j0) n5, v4, d5, l0Var, abstractC0818o, k5);
    }

    static <T> T<T> P(j0 j0Var, V v4, D d5, l0<?, ?> l0Var, AbstractC0818o<?> abstractC0818o, K k5) {
        r[] rVarArrE = j0Var.e();
        if (rVarArrE.length != 0) {
            r rVar = rVarArrE[0];
            throw null;
        }
        int length = rVarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (rVarArrE.length > 0) {
            r rVar2 = rVarArrE[0];
            throw null;
        }
        int[] iArrD = j0Var.d();
        if (iArrD == null) {
            iArrD = f8709r;
        }
        if (rVarArrE.length > 0) {
            r rVar3 = rVarArrE[0];
            throw null;
        }
        int[] iArr2 = f8709r;
        int[] iArr3 = f8709r;
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new T<>(iArr, objArr, 0, 0, j0Var.b(), j0Var.c(), true, iArr4, iArrD.length, iArrD.length + iArr2.length, v4, d5, l0Var, abstractC0818o, k5);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static <T> T<T> Q(d0 d0Var, V v4, D d5, l0<?, ?> l0Var, AbstractC0818o<?> abstractC0818o, K k5) {
        int i5;
        int iCharAt;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        int i11;
        int i12;
        char cCharAt;
        int i13;
        char cCharAt2;
        int i14;
        char cCharAt3;
        int i15;
        char cCharAt4;
        int i16;
        char cCharAt5;
        int i17;
        char cCharAt6;
        int i18;
        char cCharAt7;
        int i19;
        char cCharAt8;
        int i20;
        int i21;
        int i22;
        int i23;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i24;
        int i25;
        int iObjectFieldOffset3;
        int i26;
        Field fieldE0;
        char cCharAt9;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field fieldE1;
        int i30;
        Object obj2;
        Field fieldE2;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        String strE = d0Var.e();
        int length = strE.length();
        char c5 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i5 = i35 + 1;
                if (strE.charAt(i35) < 55296) {
                    break;
                }
                i35 = i5;
            }
        } else {
            i5 = 1;
        }
        int i36 = i5 + 1;
        int iCharAt2 = strE.charAt(i5);
        if (iCharAt2 >= 55296) {
            int i37 = iCharAt2 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                cCharAt13 = strE.charAt(i36);
                if (cCharAt13 < 55296) {
                    break;
                }
                i37 |= (cCharAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            iCharAt2 = i37 | (cCharAt13 << i38);
            i36 = i34;
        }
        if (iCharAt2 == 0) {
            i8 = 0;
            iCharAt = 0;
            i7 = 0;
            i11 = 0;
            i6 = 0;
            i10 = 0;
            iArr = f8709r;
            i9 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt3 = strE.charAt(i36);
            if (iCharAt3 >= 55296) {
                int i40 = iCharAt3 & 8191;
                int i41 = 13;
                while (true) {
                    i19 = i39 + 1;
                    cCharAt8 = strE.charAt(i39);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i19;
                }
                iCharAt3 = i40 | (cCharAt8 << i41);
                i39 = i19;
            }
            int i42 = i39 + 1;
            int iCharAt4 = strE.charAt(i39);
            if (iCharAt4 >= 55296) {
                int i43 = iCharAt4 & 8191;
                int i44 = 13;
                while (true) {
                    i18 = i42 + 1;
                    cCharAt7 = strE.charAt(i42);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i18;
                }
                iCharAt4 = i43 | (cCharAt7 << i44);
                i42 = i18;
            }
            int i45 = i42 + 1;
            int iCharAt5 = strE.charAt(i42);
            if (iCharAt5 >= 55296) {
                int i46 = iCharAt5 & 8191;
                int i47 = 13;
                while (true) {
                    i17 = i45 + 1;
                    cCharAt6 = strE.charAt(i45);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i17;
                }
                iCharAt5 = i46 | (cCharAt6 << i47);
                i45 = i17;
            }
            int i48 = i45 + 1;
            int iCharAt6 = strE.charAt(i45);
            if (iCharAt6 >= 55296) {
                int i49 = iCharAt6 & 8191;
                int i50 = 13;
                while (true) {
                    i16 = i48 + 1;
                    cCharAt5 = strE.charAt(i48);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i16;
                }
                iCharAt6 = i49 | (cCharAt5 << i50);
                i48 = i16;
            }
            int i51 = i48 + 1;
            iCharAt = strE.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i15 = i51 + 1;
                    cCharAt4 = strE.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i15;
                }
                iCharAt = i52 | (cCharAt4 << i53);
                i51 = i15;
            }
            int i54 = i51 + 1;
            int iCharAt7 = strE.charAt(i51);
            if (iCharAt7 >= 55296) {
                int i55 = iCharAt7 & 8191;
                int i56 = 13;
                while (true) {
                    i14 = i54 + 1;
                    cCharAt3 = strE.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i14;
                }
                iCharAt7 = i55 | (cCharAt3 << i56);
                i54 = i14;
            }
            int i57 = i54 + 1;
            int iCharAt8 = strE.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i13 = i57 + 1;
                    cCharAt2 = strE.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i13;
                }
                iCharAt8 = i58 | (cCharAt2 << i59);
                i57 = i13;
            }
            int i60 = i57 + 1;
            int iCharAt9 = strE.charAt(i57);
            if (iCharAt9 >= 55296) {
                int i61 = iCharAt9 & 8191;
                int i62 = 13;
                while (true) {
                    i12 = i60 + 1;
                    cCharAt = strE.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i12;
                }
                iCharAt9 = i61 | (cCharAt << i62);
                i60 = i12;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i6 = (iCharAt3 * 2) + iCharAt4;
            int i63 = iCharAt7;
            i7 = iCharAt5;
            i8 = i63;
            i9 = iCharAt3;
            iArr = iArr2;
            i10 = iCharAt9;
            i36 = i60;
            i11 = iCharAt6;
        }
        Unsafe unsafe = f8710s;
        Object[] objArrD = d0Var.d();
        Class<?> cls = d0Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i64 = i10 + i8;
        int i65 = i64;
        int i66 = i10;
        int i67 = 0;
        int i68 = 0;
        while (i36 < length) {
            int i69 = i36 + 1;
            int iCharAt10 = strE.charAt(i36);
            if (iCharAt10 >= c5) {
                int i70 = iCharAt10 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i33 = i71 + 1;
                    cCharAt12 = strE.charAt(i71);
                    if (cCharAt12 < c5) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i33;
                }
                iCharAt10 = i70 | (cCharAt12 << i72);
                i20 = i33;
            } else {
                i20 = i69;
            }
            int i73 = i20 + 1;
            int iCharAt11 = strE.charAt(i20);
            if (iCharAt11 >= c5) {
                int i74 = iCharAt11 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i32 = i75 + 1;
                    cCharAt11 = strE.charAt(i75);
                    if (cCharAt11 < c5) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i32;
                }
                iCharAt11 = i74 | (cCharAt11 << i76);
                i21 = i32;
            } else {
                i21 = i73;
            }
            int i77 = iCharAt11 & 255;
            int i78 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int[] iArr4 = iArr3;
            if (i77 >= 51) {
                int i79 = i21 + 1;
                int iCharAt12 = strE.charAt(i21);
                char c6 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = 13;
                    while (true) {
                        i31 = i79 + 1;
                        cCharAt10 = strE.charAt(i79);
                        if (cCharAt10 < c6) {
                            break;
                        }
                        i80 |= (cCharAt10 & 8191) << i81;
                        i81 += 13;
                        i79 = i31;
                        c6 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt10 << i81);
                    i79 = i31;
                }
                int i82 = i77 - 51;
                int i83 = i79;
                if (i82 == 9 || i82 == 17) {
                    i28 = i6 + 1;
                    objArr[((i68 / 3) * 2) + 1] = objArrD[i6];
                } else {
                    if (i82 == 12 && (d0Var.c().equals(a0.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i28 = i6 + 1;
                        objArr[((i68 / 3) * 2) + 1] = objArrD[i6];
                    }
                    i29 = iCharAt12 * 2;
                    obj = objArrD[i29];
                    if (obj instanceof Field) {
                        fieldE1 = (Field) obj;
                    } else {
                        fieldE1 = e0(cls, (String) obj);
                        objArrD[i29] = fieldE1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE1);
                    i30 = i29 + 1;
                    obj2 = objArrD[i30];
                    if (obj2 instanceof Field) {
                        fieldE2 = (Field) obj2;
                    } else {
                        fieldE2 = e0(cls, (String) obj2);
                        objArrD[i30] = fieldE2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                    i26 = iObjectFieldOffset4;
                    i25 = 0;
                    i22 = iCharAt10;
                    i36 = i83;
                }
                i6 = i28;
                i29 = iCharAt12 * 2;
                obj = objArrD[i29];
                if (obj instanceof Field) {
                    fieldE1 = (Field) obj;
                } else {
                    fieldE1 = e0(cls, (String) obj);
                    objArrD[i29] = fieldE1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldE1);
                i30 = i29 + 1;
                obj2 = objArrD[i30];
                if (obj2 instanceof Field) {
                    fieldE2 = (Field) obj2;
                } else {
                    fieldE2 = e0(cls, (String) obj2);
                    objArrD[i30] = fieldE2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                i26 = iObjectFieldOffset5;
                i25 = 0;
                i22 = iCharAt10;
                i36 = i83;
            } else {
                int i84 = i6 + 1;
                Field fieldE3 = e0(cls, (String) objArrD[i6]);
                if (i77 == 9 || i77 == 17) {
                    i22 = iCharAt10;
                    objArr[((i68 / 3) * 2) + 1] = fieldE3.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        i22 = iCharAt10;
                        i27 = i6 + 2;
                        objArr[((i68 / 3) * 2) + 1] = objArrD[i84];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        i22 = iCharAt10;
                        if (d0Var.c() == a0.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i27 = i6 + 2;
                            objArr[((i68 / 3) * 2) + 1] = objArrD[i84];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                        if ((iCharAt11 & 4096) != 0 || i77 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i24 = i21;
                            i25 = 0;
                        } else {
                            int i85 = i21 + 1;
                            int iCharAt13 = strE.charAt(i21);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & 8191;
                                int i87 = 13;
                                while (true) {
                                    i24 = i85 + 1;
                                    cCharAt9 = strE.charAt(i85);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & 8191) << i87;
                                    i87 += 13;
                                    i85 = i24;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i24 = i85;
                            }
                            int i88 = (i9 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i88];
                            if (obj3 instanceof Field) {
                                fieldE0 = (Field) obj3;
                            } else {
                                fieldE0 = e0(cls, (String) obj3);
                                objArrD[i88] = fieldE0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE0);
                            i25 = iCharAt13 % 32;
                        }
                        int i89 = iObjectFieldOffset2;
                        if (i77 >= 18 && i77 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        iObjectFieldOffset3 = i89;
                        i26 = iObjectFieldOffset;
                        i6 = i23;
                        i36 = i24;
                    } else {
                        if (i77 == 50) {
                            int i90 = i66 + 1;
                            iArr[i66] = i68;
                            int i91 = (i68 / 3) * 2;
                            int i92 = i6 + 2;
                            objArr[i91] = objArrD[i84];
                            if ((iCharAt11 & 2048) != 0) {
                                i23 = i6 + 3;
                                objArr[i91 + 1] = objArrD[i92];
                                i22 = iCharAt10;
                                i66 = i90;
                            } else {
                                i23 = i92;
                                i66 = i90;
                                i22 = iCharAt10;
                            }
                        } else {
                            i22 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i24 = i21;
                            i25 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i24 = i21;
                            i25 = 0;
                        }
                        int i810 = iObjectFieldOffset2;
                        if (i77 >= 18) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        iObjectFieldOffset3 = i810;
                        i26 = iObjectFieldOffset;
                        i6 = i23;
                        i36 = i24;
                    }
                    i23 = i27;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i24 = i21;
                        i25 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i24 = i21;
                        i25 = 0;
                    }
                    int i811 = iObjectFieldOffset2;
                    if (i77 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    iObjectFieldOffset3 = i811;
                    i26 = iObjectFieldOffset;
                    i6 = i23;
                    i36 = i24;
                }
                i23 = i84;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i24 = i21;
                    i25 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i24 = i21;
                    i25 = 0;
                }
                int i812 = iObjectFieldOffset2;
                if (i77 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                iObjectFieldOffset3 = i812;
                i26 = iObjectFieldOffset;
                i6 = i23;
                i36 = i24;
            }
            int i93 = i68 + 1;
            iArr4[i68] = i22;
            int i94 = i68 + 2;
            int i95 = iObjectFieldOffset3;
            iArr4[i93] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | i26;
            i68 += 3;
            iArr4[i94] = (i25 << 20) | i95;
            length = i78;
            iArr3 = iArr4;
            strE = strE;
            c5 = 55296;
        }
        return new T<>(iArr3, objArr, i7, i11, d0Var.b(), d0Var.c(), false, iArr, i10, i64, v4, d5, l0Var, abstractC0818o, k5);
    }

    private int R(int i5) {
        return this.f8711a[i5];
    }

    private static long S(int i5) {
        return i5 & 1048575;
    }

    private static <T> boolean T(T t5, long j5) {
        return ((Boolean) o0.z(t5, j5)).booleanValue();
    }

    private static <T> double U(T t5, long j5) {
        return ((Double) o0.z(t5, j5)).doubleValue();
    }

    private static <T> float V(T t5, long j5) {
        return ((Float) o0.z(t5, j5)).floatValue();
    }

    private static <T> int W(T t5, long j5) {
        return ((Integer) o0.z(t5, j5)).intValue();
    }

    private static <T> long X(T t5, long j5) {
        return ((Long) o0.z(t5, j5)).longValue();
    }

    private int Y(int i5) {
        if (i5 < this.f8713c || i5 > this.f8714d) {
            return -1;
        }
        return h0(i5, 0);
    }

    private int Z(int i5) {
        return this.f8711a[i5 + 2];
    }

    private <E> void a0(Object obj, long j5, e0 e0Var, f0<E> f0Var, C0817n c0817n) throws IOException {
        e0Var.J(this.f8724n.c(obj, j5), f0Var, c0817n);
    }

    private <E> void b0(Object obj, int i5, e0 e0Var, f0<E> f0Var, C0817n c0817n) throws IOException {
        e0Var.q(this.f8724n.c(obj, S(i5)), f0Var, c0817n);
    }

    private void c0(Object obj, int i5, e0 e0Var) throws IOException {
        if (w(i5)) {
            o0.O(obj, S(i5), e0Var.P());
        } else if (this.f8717g) {
            o0.O(obj, S(i5), e0Var.F());
        } else {
            o0.O(obj, S(i5), e0Var.o());
        }
    }

    private void d0(Object obj, int i5, e0 e0Var) throws IOException {
        if (w(i5)) {
            e0Var.n(this.f8724n.c(obj, S(i5)));
        } else {
            e0Var.H(this.f8724n.c(obj, S(i5)));
        }
    }

    private static Field e0(Class<?> cls, String str) {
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

    private void f0(T t5, int i5) {
        int iZ = Z(i5);
        long j5 = 1048575 & iZ;
        if (j5 == 1048575) {
            return;
        }
        o0.M(t5, j5, (1 << (iZ >>> 20)) | o0.w(t5, j5));
    }

    private void g0(T t5, int i5, int i6) {
        o0.M(t5, Z(i6) & 1048575, i5);
    }

    private int h0(int i5, int i6) {
        int length = (this.f8711a.length / 3) - 1;
        while (i6 <= length) {
            int i7 = (length + i6) >>> 1;
            int i8 = i7 * 3;
            int iR = R(i8);
            if (i5 == iR) {
                return i8;
            }
            if (i5 < iR) {
                length = i7 - 1;
            } else {
                i6 = i7 + 1;
            }
        }
        return -1;
    }

    private void i0(T t5, int i5, Object obj) {
        f8710s.putObject(t5, S(l0(i5)), obj);
        f0(t5, i5);
    }

    private boolean j(T t5, T t6, int i5) {
        return x(t5, i5) == x(t6, i5);
    }

    private void j0(T t5, int i5, int i6, Object obj) {
        f8710s.putObject(t5, S(l0(i6)), obj);
        g0(t5, i5, i6);
    }

    private static <T> boolean k(T t5, long j5) {
        return o0.p(t5, j5);
    }

    private static int k0(int i5) {
        return (i5 & 267386880) >>> 20;
    }

    private static void l(Object obj) {
        if (C(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private int l0(int i5) {
        return this.f8711a[i5 + 1];
    }

    private static <T> double m(T t5, long j5) {
        return o0.u(t5, j5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void m0(T t5, r0 r0Var) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z4;
        int i5;
        int i6;
        int i7;
        boolean z5;
        T<T> t6 = this;
        if (t6.f8716f) {
            C0821s<T> c0821sC = t6.f8726p.c(t5);
            if (c0821sC.n()) {
                entry = null;
                it = null;
            } else {
                Iterator itT = c0821sC.t();
                entry = (Map.Entry) itT.next();
                it = itT;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = t6.f8711a.length;
        Unsafe unsafe = f8710s;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int iL0 = t6.l0(i9);
            int iR = t6.R(i9);
            int iK0 = k0(iL0);
            if (iK0 <= 17) {
                int i11 = t6.f8711a[i9 + 2];
                z4 = true;
                int i12 = i11 & 1048575;
                if (i12 != i8) {
                    i10 = i12 == 1048575 ? 0 : unsafe.getInt(t5, i12);
                    i8 = i12;
                }
                i5 = i8;
                i6 = i10;
                i7 = 1 << (i11 >>> 20);
            } else {
                z4 = true;
                i5 = i8;
                i6 = i10;
                i7 = 0;
            }
            while (entry != null && t6.f8726p.a(entry) <= iR) {
                t6.f8726p.j(r0Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jS = S(iL0);
            switch (iK0) {
                case 0:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.u(iR, m(t5, jS));
                    }
                    break;
                case 1:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.H(iR, q(t5, jS));
                    }
                    t6 = this;
                    break;
                case 2:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.A(iR, unsafe.getLong(t5, jS));
                    }
                    t6 = this;
                    break;
                case 3:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.g(iR, unsafe.getLong(t5, jS));
                    }
                    t6 = this;
                    break;
                case 4:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.i(iR, unsafe.getInt(t5, jS));
                    }
                    t6 = this;
                    break;
                case 5:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.x(iR, unsafe.getLong(t5, jS));
                    }
                    t6 = this;
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.c(iR, unsafe.getInt(t5, jS));
                    }
                    t6 = this;
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.B(iR, k(t5, jS));
                    }
                    t6 = this;
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        t6.p0(iR, unsafe.getObject(t5, jS), r0Var);
                    }
                    break;
                case 9:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.m(iR, unsafe.getObject(t5, jS), t6.t(i9));
                    }
                    break;
                case 10:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.j(iR, (AbstractC0810g) unsafe.getObject(t5, jS));
                    }
                    t6 = this;
                    break;
                case 11:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.t(iR, unsafe.getInt(t5, jS));
                    }
                    t6 = this;
                    break;
                case 12:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.K(iR, unsafe.getInt(t5, jS));
                    }
                    t6 = this;
                    break;
                case 13:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.C(iR, unsafe.getInt(t5, jS));
                    }
                    t6 = this;
                    break;
                case 14:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.k(iR, unsafe.getLong(t5, jS));
                    }
                    t6 = this;
                    break;
                case 15:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.N(iR, unsafe.getInt(t5, jS));
                    }
                    t6 = this;
                    break;
                case 16:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.p(iR, unsafe.getLong(t5, jS));
                    }
                    t6 = this;
                    break;
                case 17:
                    if (t6.y(t5, i9, i5, i6, i7)) {
                        r0Var.s(iR, unsafe.getObject(t5, jS), t6.t(i9));
                    }
                    break;
                case 18:
                    h0.O(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 19:
                    h0.S(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 20:
                    h0.V(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 21:
                    h0.d0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 22:
                    h0.U(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 23:
                    h0.R(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 24:
                    h0.Q(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 25:
                    h0.M(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 26:
                    h0.b0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var);
                    break;
                case 27:
                    h0.W(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, t6.t(i9));
                    break;
                case 28:
                    h0.N(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var);
                    break;
                case 29:
                    z5 = false;
                    h0.c0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 30:
                    z5 = false;
                    h0.P(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 31:
                    z5 = false;
                    h0.X(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 32:
                    z5 = false;
                    h0.Y(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 33:
                    z5 = false;
                    h0.Z(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 34:
                    z5 = false;
                    h0.a0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, false);
                    break;
                case 35:
                    h0.O(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 36:
                    h0.S(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 37:
                    h0.V(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 38:
                    h0.d0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 39:
                    h0.U(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 40:
                    h0.R(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 41:
                    h0.Q(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 42:
                    h0.M(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 43:
                    h0.c0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 44:
                    h0.P(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 45:
                    h0.X(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 46:
                    h0.Y(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 47:
                    h0.Z(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 48:
                    h0.a0(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, z4);
                    break;
                case 49:
                    h0.T(t6.R(i9), (List) unsafe.getObject(t5, jS), r0Var, t6.t(i9));
                    break;
                case 50:
                    t6.o0(r0Var, iR, unsafe.getObject(t5, jS), i9);
                    break;
                case 51:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.u(iR, U(t5, jS));
                    }
                    break;
                case 52:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.H(iR, V(t5, jS));
                    }
                    break;
                case 53:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.A(iR, X(t5, jS));
                    }
                    break;
                case 54:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.g(iR, X(t5, jS));
                    }
                    break;
                case 55:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.i(iR, W(t5, jS));
                    }
                    break;
                case 56:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.x(iR, X(t5, jS));
                    }
                    break;
                case 57:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.c(iR, W(t5, jS));
                    }
                    break;
                case 58:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.B(iR, T(t5, jS));
                    }
                    break;
                case 59:
                    if (t6.E(t5, iR, i9)) {
                        t6.p0(iR, unsafe.getObject(t5, jS), r0Var);
                    }
                    break;
                case 60:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.m(iR, unsafe.getObject(t5, jS), t6.t(i9));
                    }
                    break;
                case 61:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.j(iR, (AbstractC0810g) unsafe.getObject(t5, jS));
                    }
                    break;
                case 62:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.t(iR, W(t5, jS));
                    }
                    break;
                case 63:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.K(iR, W(t5, jS));
                    }
                    break;
                case 64:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.C(iR, W(t5, jS));
                    }
                    break;
                case 65:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.k(iR, X(t5, jS));
                    }
                    break;
                case 66:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.N(iR, W(t5, jS));
                    }
                    break;
                case 67:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.p(iR, X(t5, jS));
                    }
                    break;
                case 68:
                    if (t6.E(t5, iR, i9)) {
                        r0Var.s(iR, unsafe.getObject(t5, jS), t6.t(i9));
                    }
                    break;
                default:
                    break;
            }
            i9 += 3;
            i10 = i6;
            i8 = i5;
            entry = entry;
        }
        while (entry != null) {
            t6.f8726p.j(r0Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        t6.q0(t6.f8725o, t5, r0Var);
    }

    private boolean n(T t5, T t6, int i5) {
        int iL0 = l0(i5);
        long jS = S(iL0);
        switch (k0(iL0)) {
            case 0:
                return j(t5, t6, i5) && Double.doubleToLongBits(o0.u(t5, jS)) == Double.doubleToLongBits(o0.u(t6, jS));
            case 1:
                return j(t5, t6, i5) && Float.floatToIntBits(o0.v(t5, jS)) == Float.floatToIntBits(o0.v(t6, jS));
            case 2:
                return j(t5, t6, i5) && o0.x(t5, jS) == o0.x(t6, jS);
            case 3:
                return j(t5, t6, i5) && o0.x(t5, jS) == o0.x(t6, jS);
            case 4:
                return j(t5, t6, i5) && o0.w(t5, jS) == o0.w(t6, jS);
            case 5:
                return j(t5, t6, i5) && o0.x(t5, jS) == o0.x(t6, jS);
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return j(t5, t6, i5) && o0.w(t5, jS) == o0.w(t6, jS);
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return j(t5, t6, i5) && o0.p(t5, jS) == o0.p(t6, jS);
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return j(t5, t6, i5) && h0.I(o0.z(t5, jS), o0.z(t6, jS));
            case 9:
                return j(t5, t6, i5) && h0.I(o0.z(t5, jS), o0.z(t6, jS));
            case 10:
                return j(t5, t6, i5) && h0.I(o0.z(t5, jS), o0.z(t6, jS));
            case 11:
                return j(t5, t6, i5) && o0.w(t5, jS) == o0.w(t6, jS);
            case 12:
                return j(t5, t6, i5) && o0.w(t5, jS) == o0.w(t6, jS);
            case 13:
                return j(t5, t6, i5) && o0.w(t5, jS) == o0.w(t6, jS);
            case 14:
                return j(t5, t6, i5) && o0.x(t5, jS) == o0.x(t6, jS);
            case 15:
                return j(t5, t6, i5) && o0.w(t5, jS) == o0.w(t6, jS);
            case 16:
                return j(t5, t6, i5) && o0.x(t5, jS) == o0.x(t6, jS);
            case 17:
                return j(t5, t6, i5) && h0.I(o0.z(t5, jS), o0.z(t6, jS));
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
                return h0.I(o0.z(t5, jS), o0.z(t6, jS));
            case 50:
                return h0.I(o0.z(t5, jS), o0.z(t6, jS));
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
                return D(t5, t6, i5) && h0.I(o0.z(t5, jS), o0.z(t6, jS));
            default:
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void n0(T t5, r0 r0Var) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        q0(this.f8725o, t5, r0Var);
        if (this.f8716f) {
            C0821s<T> c0821sC = this.f8726p.c(t5);
            if (c0821sC.n()) {
                itG = null;
                entry = null;
            } else {
                itG = c0821sC.g();
                entry = (Map.Entry) itG.next();
            }
        } else {
            itG = null;
            entry = null;
        }
        for (int length = this.f8711a.length - 3; length >= 0; length -= 3) {
            int iL0 = l0(length);
            int iR = R(length);
            while (entry != null && this.f8726p.a(entry) > iR) {
                this.f8726p.j(r0Var, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (k0(iL0)) {
                case 0:
                    if (x(t5, length)) {
                        r0Var.u(iR, m(t5, S(iL0)));
                    }
                    break;
                case 1:
                    if (x(t5, length)) {
                        r0Var.H(iR, q(t5, S(iL0)));
                    }
                    break;
                case 2:
                    if (x(t5, length)) {
                        r0Var.A(iR, G(t5, S(iL0)));
                    }
                    break;
                case 3:
                    if (x(t5, length)) {
                        r0Var.g(iR, G(t5, S(iL0)));
                    }
                    break;
                case 4:
                    if (x(t5, length)) {
                        r0Var.i(iR, v(t5, S(iL0)));
                    }
                    break;
                case 5:
                    if (x(t5, length)) {
                        r0Var.x(iR, G(t5, S(iL0)));
                    }
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (x(t5, length)) {
                        r0Var.c(iR, v(t5, S(iL0)));
                    }
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (x(t5, length)) {
                        r0Var.B(iR, k(t5, S(iL0)));
                    }
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (x(t5, length)) {
                        p0(iR, o0.z(t5, S(iL0)), r0Var);
                    }
                    break;
                case 9:
                    if (x(t5, length)) {
                        r0Var.m(iR, o0.z(t5, S(iL0)), t(length));
                    }
                    break;
                case 10:
                    if (x(t5, length)) {
                        r0Var.j(iR, (AbstractC0810g) o0.z(t5, S(iL0)));
                    }
                    break;
                case 11:
                    if (x(t5, length)) {
                        r0Var.t(iR, v(t5, S(iL0)));
                    }
                    break;
                case 12:
                    if (x(t5, length)) {
                        r0Var.K(iR, v(t5, S(iL0)));
                    }
                    break;
                case 13:
                    if (x(t5, length)) {
                        r0Var.C(iR, v(t5, S(iL0)));
                    }
                    break;
                case 14:
                    if (x(t5, length)) {
                        r0Var.k(iR, G(t5, S(iL0)));
                    }
                    break;
                case 15:
                    if (x(t5, length)) {
                        r0Var.N(iR, v(t5, S(iL0)));
                    }
                    break;
                case 16:
                    if (x(t5, length)) {
                        r0Var.p(iR, G(t5, S(iL0)));
                    }
                    break;
                case 17:
                    if (x(t5, length)) {
                        r0Var.s(iR, o0.z(t5, S(iL0)), t(length));
                    }
                    break;
                case 18:
                    h0.O(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 19:
                    h0.S(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 20:
                    h0.V(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 21:
                    h0.d0(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 22:
                    h0.U(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 23:
                    h0.R(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 24:
                    h0.Q(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 25:
                    h0.M(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 26:
                    h0.b0(R(length), (List) o0.z(t5, S(iL0)), r0Var);
                    break;
                case 27:
                    h0.W(R(length), (List) o0.z(t5, S(iL0)), r0Var, t(length));
                    break;
                case 28:
                    h0.N(R(length), (List) o0.z(t5, S(iL0)), r0Var);
                    break;
                case 29:
                    h0.c0(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 30:
                    h0.P(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 31:
                    h0.X(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 32:
                    h0.Y(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 33:
                    h0.Z(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 34:
                    h0.a0(R(length), (List) o0.z(t5, S(iL0)), r0Var, false);
                    break;
                case 35:
                    h0.O(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 36:
                    h0.S(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 37:
                    h0.V(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 38:
                    h0.d0(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 39:
                    h0.U(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 40:
                    h0.R(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 41:
                    h0.Q(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 42:
                    h0.M(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 43:
                    h0.c0(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 44:
                    h0.P(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 45:
                    h0.X(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 46:
                    h0.Y(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 47:
                    h0.Z(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 48:
                    h0.a0(R(length), (List) o0.z(t5, S(iL0)), r0Var, true);
                    break;
                case 49:
                    h0.T(R(length), (List) o0.z(t5, S(iL0)), r0Var, t(length));
                    break;
                case 50:
                    o0(r0Var, iR, o0.z(t5, S(iL0)), length);
                    break;
                case 51:
                    if (E(t5, iR, length)) {
                        r0Var.u(iR, U(t5, S(iL0)));
                    }
                    break;
                case 52:
                    if (E(t5, iR, length)) {
                        r0Var.H(iR, V(t5, S(iL0)));
                    }
                    break;
                case 53:
                    if (E(t5, iR, length)) {
                        r0Var.A(iR, X(t5, S(iL0)));
                    }
                    break;
                case 54:
                    if (E(t5, iR, length)) {
                        r0Var.g(iR, X(t5, S(iL0)));
                    }
                    break;
                case 55:
                    if (E(t5, iR, length)) {
                        r0Var.i(iR, W(t5, S(iL0)));
                    }
                    break;
                case 56:
                    if (E(t5, iR, length)) {
                        r0Var.x(iR, X(t5, S(iL0)));
                    }
                    break;
                case 57:
                    if (E(t5, iR, length)) {
                        r0Var.c(iR, W(t5, S(iL0)));
                    }
                    break;
                case 58:
                    if (E(t5, iR, length)) {
                        r0Var.B(iR, T(t5, S(iL0)));
                    }
                    break;
                case 59:
                    if (E(t5, iR, length)) {
                        p0(iR, o0.z(t5, S(iL0)), r0Var);
                    }
                    break;
                case 60:
                    if (E(t5, iR, length)) {
                        r0Var.m(iR, o0.z(t5, S(iL0)), t(length));
                    }
                    break;
                case 61:
                    if (E(t5, iR, length)) {
                        r0Var.j(iR, (AbstractC0810g) o0.z(t5, S(iL0)));
                    }
                    break;
                case 62:
                    if (E(t5, iR, length)) {
                        r0Var.t(iR, W(t5, S(iL0)));
                    }
                    break;
                case 63:
                    if (E(t5, iR, length)) {
                        r0Var.K(iR, W(t5, S(iL0)));
                    }
                    break;
                case 64:
                    if (E(t5, iR, length)) {
                        r0Var.C(iR, W(t5, S(iL0)));
                    }
                    break;
                case 65:
                    if (E(t5, iR, length)) {
                        r0Var.k(iR, X(t5, S(iL0)));
                    }
                    break;
                case 66:
                    if (E(t5, iR, length)) {
                        r0Var.N(iR, W(t5, S(iL0)));
                    }
                    break;
                case 67:
                    if (E(t5, iR, length)) {
                        r0Var.p(iR, X(t5, S(iL0)));
                    }
                    break;
                case 68:
                    if (E(t5, iR, length)) {
                        r0Var.s(iR, o0.z(t5, S(iL0)), t(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f8726p.j(r0Var, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private <UT, UB> UB o(Object obj, int i5, UB ub, l0<UT, UB> l0Var, Object obj2) {
        C0827y.e eVarR;
        int iR = R(i5);
        Object objZ = o0.z(obj, S(l0(i5)));
        return (objZ == null || (eVarR = r(i5)) == null) ? ub : (UB) p(i5, iR, this.f8727q.c(objZ), eVarR, ub, l0Var, obj2);
    }

    private <K, V> void o0(r0 r0Var, int i5, Object obj, int i6) throws IOException {
        if (obj != null) {
            r0Var.r(i5, this.f8727q.b(s(i6)), this.f8727q.e(obj));
        }
    }

    private <K, V, UT, UB> UB p(int i5, int i6, Map<K, V> map, C0827y.e eVar, UB ub, l0<UT, UB> l0Var, Object obj) {
        I.a<?, ?> aVarB = this.f8727q.b(s(i5));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = l0Var.f(obj);
                }
                AbstractC0810g.h hVarT = AbstractC0810g.t(I.b(aVarB, next.getKey(), next.getValue()));
                try {
                    I.e(hVarT.b(), aVarB, next.getKey(), next.getValue());
                    l0Var.d(ub, i6, hVarT.a());
                    it.remove();
                } catch (IOException e5) {
                    throw new RuntimeException(e5);
                }
            }
        }
        return ub;
    }

    private void p0(int i5, Object obj, r0 r0Var) throws IOException {
        if (obj instanceof String) {
            r0Var.f(i5, (String) obj);
        } else {
            r0Var.j(i5, (AbstractC0810g) obj);
        }
    }

    private static <T> float q(T t5, long j5) {
        return o0.v(t5, j5);
    }

    private <UT, UB> void q0(l0<UT, UB> l0Var, T t5, r0 r0Var) throws IOException {
        l0Var.t(l0Var.g(t5), r0Var);
    }

    private C0827y.e r(int i5) {
        return (C0827y.e) this.f8712b[((i5 / 3) * 2) + 1];
    }

    private Object s(int i5) {
        return this.f8712b[(i5 / 3) * 2];
    }

    private f0 t(int i5) {
        int i6 = (i5 / 3) * 2;
        f0 f0Var = (f0) this.f8712b[i6];
        if (f0Var != null) {
            return f0Var;
        }
        f0<T> f0VarC = b0.a().c((Class) this.f8712b[i6 + 1]);
        this.f8712b[i6] = f0VarC;
        return f0VarC;
    }

    private <UT, UB> int u(l0<UT, UB> l0Var, T t5) {
        return l0Var.h(l0Var.g(t5));
    }

    private static <T> int v(T t5, long j5) {
        return o0.w(t5, j5);
    }

    private static boolean w(int i5) {
        return (i5 & 536870912) != 0;
    }

    private boolean x(T t5, int i5) {
        int iZ = Z(i5);
        long j5 = 1048575 & iZ;
        if (j5 != 1048575) {
            return ((1 << (iZ >>> 20)) & o0.w(t5, j5)) != 0;
        }
        int iL0 = l0(i5);
        long jS = S(iL0);
        switch (k0(iL0)) {
            case 0:
                return Double.doubleToRawLongBits(o0.u(t5, jS)) != 0;
            case 1:
                return Float.floatToRawIntBits(o0.v(t5, jS)) != 0;
            case 2:
                return o0.x(t5, jS) != 0;
            case 3:
                return o0.x(t5, jS) != 0;
            case 4:
                return o0.w(t5, jS) != 0;
            case 5:
                return o0.x(t5, jS) != 0;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return o0.w(t5, jS) != 0;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return o0.p(t5, jS);
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                Object objZ = o0.z(t5, jS);
                if (objZ instanceof String) {
                    return !((String) objZ).isEmpty();
                }
                if (objZ instanceof AbstractC0810g) {
                    return !AbstractC0810g.f8758b.equals(objZ);
                }
                throw new IllegalArgumentException();
            case 9:
                return o0.z(t5, jS) != null;
            case 10:
                return !AbstractC0810g.f8758b.equals(o0.z(t5, jS));
            case 11:
                return o0.w(t5, jS) != 0;
            case 12:
                return o0.w(t5, jS) != 0;
            case 13:
                return o0.w(t5, jS) != 0;
            case 14:
                return o0.x(t5, jS) != 0;
            case 15:
                return o0.w(t5, jS) != 0;
            case 16:
                return o0.x(t5, jS) != 0;
            case 17:
                return o0.z(t5, jS) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean y(T t5, int i5, int i6, int i7, int i8) {
        if (i6 == 1048575) {
            return x(t5, i5);
        }
        return (i7 & i8) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean z(Object obj, int i5, f0 f0Var) {
        return f0Var.d(o0.z(obj, S(i5)));
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void a(T t5, T t6) {
        l(t5);
        t6.getClass();
        for (int i5 = 0; i5 < this.f8711a.length; i5 += 3) {
            L(t5, t6, i5);
        }
        h0.G(this.f8725o, t5, t6);
        if (this.f8716f) {
            h0.E(this.f8726p, t5, t6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void b(T t5, e0 e0Var, C0817n c0817n) throws IOException {
        c0817n.getClass();
        l(t5);
        H(this.f8725o, this.f8726p, t5, e0Var, c0817n);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f0
    public void c(T t5) {
        if (C(t5)) {
            if (t5 instanceof AbstractC0825w) {
                AbstractC0825w abstractC0825w = (AbstractC0825w) t5;
                abstractC0825w.n();
                abstractC0825w.m();
                abstractC0825w.D();
            }
            int length = this.f8711a.length;
            for (int i5 = 0; i5 < length; i5 += 3) {
                int iL0 = l0(i5);
                long jS = S(iL0);
                int iK0 = k0(iL0);
                if (iK0 != 9) {
                    if (iK0 != 60 && iK0 != 68) {
                        switch (iK0) {
                            case 17:
                                if (x(t5, i5)) {
                                    t(i5).c(f8710s.getObject(t5, jS));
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
                                this.f8724n.a(t5, jS);
                                break;
                            case 50:
                                Unsafe unsafe = f8710s;
                                Object object = unsafe.getObject(t5, jS);
                                if (object != null) {
                                    unsafe.putObject(t5, jS, this.f8727q.f(object));
                                }
                                break;
                        }
                    } else if (E(t5, R(i5), i5)) {
                        t(i5).c(f8710s.getObject(t5, jS));
                    }
                } else if (x(t5, i5)) {
                    t(i5).c(f8710s.getObject(t5, jS));
                }
            }
            this.f8725o.j(t5);
            if (this.f8716f) {
                this.f8726p.f(t5);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean d(T t5) {
        int i5;
        int i6;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i8 < this.f8721k) {
            int i10 = this.f8720j[i8];
            int iR = this.R(i10);
            int iL0 = this.l0(i10);
            int i11 = this.f8711a[i10 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i7) {
                if (i12 != 1048575) {
                    i9 = f8710s.getInt(t5, i12);
                }
                i6 = i9;
                i5 = i12;
            } else {
                i5 = i7;
                i6 = i9;
            }
            T<T> t6 = this;
            T t7 = t5;
            if (F(iL0) && !t6.y(t7, i10, i5, i6, i13)) {
                return false;
            }
            int iK0 = k0(iL0);
            if (iK0 == 9 || iK0 == 17) {
                if (t6.y(t7, i10, i5, i6, i13) && !z(t7, iL0, t6.t(i10))) {
                    return false;
                }
            } else if (iK0 == 27) {
                if (!t6.A(t7, iL0, i10)) {
                    return false;
                }
            } else if (iK0 == 60 || iK0 == 68) {
                if (t6.E(t7, iR, i10) && !z(t7, iL0, t6.t(i10))) {
                    return false;
                }
            } else if (iK0 != 49) {
                if (iK0 == 50 && !t6.B(t7, iL0, i10)) {
                    return false;
                }
            } else if (!t6.A(t7, iL0, i10)) {
                return false;
            }
            i8++;
            this = t6;
            t5 = t7;
            i7 = i5;
            i9 = i6;
        }
        T<T> t8 = this;
        return !t8.f8716f || t8.f8726p.c(t5).p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
  0x0552: PHI (r0v5 androidx.datastore.preferences.protobuf.T<T>) = 
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v27 androidx.datastore.preferences.protobuf.T<T>)
  (r0v33 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
  (r0v1 androidx.datastore.preferences.protobuf.T<T>)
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
    @Override // androidx.datastore.preferences.protobuf.f0
    public int e(T t5) {
        int i5;
        int i6;
        int iQ;
        int iX;
        int i7;
        int iU;
        int iW;
        T<T> t6 = this;
        T t7 = t5;
        Unsafe unsafe = f8710s;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (i9 < t6.f8711a.length) {
            int iL0 = t6.l0(i9);
            int iK0 = k0(iL0);
            int iR = t6.R(i9);
            int i13 = t6.f8711a[i9 + 2];
            int i14 = i13 & i8;
            if (iK0 <= 17) {
                if (i14 != i12) {
                    i10 = i14 == i8 ? 0 : unsafe.getInt(t7, i14);
                    i12 = i14;
                }
                i5 = 1 << (i13 >>> 20);
            } else {
                i5 = 0;
            }
            int i15 = i11;
            long jS = S(iL0);
            if (iK0 < EnumC0822t.f8930Z.a() || iK0 > EnumC0822t.f8959u0.a()) {
                i14 = 0;
            }
            switch (iK0) {
                case 0:
                    if (!t6.y(t7, i9, i12, i10, i5)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.i(iR, 0.0d);
                        i11 = i15 + i6;
                    }
                    break;
                case 1:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iQ = CodedOutputStream.q(iR, 0.0f);
                        i11 = i15 + iQ;
                        t6 = this;
                        t7 = t5;
                    }
                    t6 = this;
                    t7 = t5;
                    i11 = i15;
                    break;
                case 2:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.x(iR, unsafe.getLong(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 3:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.X(iR, unsafe.getLong(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 4:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.v(iR, unsafe.getInt(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 5:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iQ = CodedOutputStream.o(iR, 0L);
                        i11 = i15 + iQ;
                        t6 = this;
                        t7 = t5;
                    }
                    t6 = this;
                    t7 = t5;
                    i11 = i15;
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iQ = CodedOutputStream.m(iR, 0);
                        i11 = i15 + iQ;
                        t6 = this;
                        t7 = t5;
                    }
                    t6 = this;
                    t7 = t5;
                    i11 = i15;
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iQ = CodedOutputStream.d(iR, true);
                        i11 = i15 + iQ;
                        t6 = this;
                        t7 = t5;
                    }
                    t6 = this;
                    t7 = t5;
                    i11 = i15;
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        Object object = unsafe.getObject(t7, jS);
                        iX = object instanceof AbstractC0810g ? CodedOutputStream.g(iR, (AbstractC0810g) object) : CodedOutputStream.S(iR, (String) object);
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 9:
                    if (!t6.y(t7, i9, i12, i10, i5)) {
                        i11 = i15;
                    } else {
                        i6 = h0.o(iR, unsafe.getObject(t7, jS), t6.t(i9));
                        i11 = i15 + i6;
                    }
                    break;
                case 10:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.g(iR, (AbstractC0810g) unsafe.getObject(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 11:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.V(iR, unsafe.getInt(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 12:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.k(iR, unsafe.getInt(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 13:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iQ = CodedOutputStream.K(iR, 0);
                        i11 = i15 + iQ;
                        t6 = this;
                        t7 = t5;
                    }
                    t6 = this;
                    t7 = t5;
                    i11 = i15;
                    break;
                case 14:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iQ = CodedOutputStream.M(iR, 0L);
                        i11 = i15 + iQ;
                        t6 = this;
                        t7 = t5;
                    }
                    t6 = this;
                    t7 = t5;
                    i11 = i15;
                    break;
                case 15:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.O(iR, unsafe.getInt(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 16:
                    if (t6.y(t7, i9, i12, i10, i5)) {
                        iX = CodedOutputStream.Q(iR, unsafe.getLong(t7, jS));
                        i11 = i15 + iX;
                        t6 = this;
                    }
                    t6 = this;
                    i11 = i15;
                    break;
                case 17:
                    if (!t6.y(t7, i9, i12, i10, i5)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.s(iR, (P) unsafe.getObject(t7, jS), t6.t(i9));
                        i11 = i15 + i6;
                    }
                    break;
                case 18:
                    i6 = h0.h(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 19:
                    i6 = h0.f(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 20:
                    i6 = h0.m(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 21:
                    i6 = h0.x(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 22:
                    i6 = h0.k(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 23:
                    i6 = h0.h(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 24:
                    i6 = h0.f(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 25:
                    i6 = h0.a(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 26:
                    i6 = h0.u(iR, (List) unsafe.getObject(t7, jS));
                    i11 = i15 + i6;
                    break;
                case 27:
                    i6 = h0.p(iR, (List) unsafe.getObject(t7, jS), t6.t(i9));
                    i11 = i15 + i6;
                    break;
                case 28:
                    i6 = h0.c(iR, (List) unsafe.getObject(t7, jS));
                    i11 = i15 + i6;
                    break;
                case 29:
                    i6 = h0.v(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 30:
                    i6 = h0.d(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 31:
                    i6 = h0.f(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 32:
                    i6 = h0.h(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 33:
                    i6 = h0.q(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 34:
                    i6 = h0.s(iR, (List) unsafe.getObject(t7, jS), false);
                    i11 = i15 + i6;
                    break;
                case 35:
                    i7 = h0.i((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 36:
                    i7 = h0.g((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 37:
                    i7 = h0.n((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 38:
                    i7 = h0.y((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 39:
                    i7 = h0.l((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 40:
                    i7 = h0.i((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 41:
                    i7 = h0.g((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 42:
                    i7 = h0.b((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 43:
                    i7 = h0.w((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 44:
                    i7 = h0.e((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 45:
                    i7 = h0.g((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 46:
                    i7 = h0.i((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 47:
                    i7 = h0.r((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 48:
                    i7 = h0.t((List) unsafe.getObject(t7, jS));
                    if (i7 <= 0) {
                        i11 = i15;
                    } else {
                        if (t6.f8719i) {
                            unsafe.putInt(t7, i14, i7);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i7);
                        i11 = i15 + iU + iW + i7;
                    }
                    break;
                case 49:
                    i6 = h0.j(iR, (List) unsafe.getObject(t7, jS), t6.t(i9));
                    i11 = i15 + i6;
                    break;
                case 50:
                    i6 = t6.f8727q.g(iR, unsafe.getObject(t7, jS), t6.s(i9));
                    i11 = i15 + i6;
                    break;
                case 51:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.i(iR, 0.0d);
                        i11 = i15 + i6;
                    }
                    break;
                case 52:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.q(iR, 0.0f);
                        i11 = i15 + i6;
                    }
                    break;
                case 53:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.x(iR, X(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 54:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.X(iR, X(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 55:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.v(iR, W(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 56:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.o(iR, 0L);
                        i11 = i15 + i6;
                    }
                    break;
                case 57:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.m(iR, 0);
                        i11 = i15 + i6;
                    }
                    break;
                case 58:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.d(iR, true);
                        i11 = i15 + i6;
                    }
                    break;
                case 59:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        Object object2 = unsafe.getObject(t7, jS);
                        i6 = object2 instanceof AbstractC0810g ? CodedOutputStream.g(iR, (AbstractC0810g) object2) : CodedOutputStream.S(iR, (String) object2);
                        i11 = i15 + i6;
                    }
                    break;
                case 60:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = h0.o(iR, unsafe.getObject(t7, jS), t6.t(i9));
                        i11 = i15 + i6;
                    }
                    break;
                case 61:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.g(iR, (AbstractC0810g) unsafe.getObject(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 62:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.V(iR, W(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 63:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.k(iR, W(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 64:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.K(iR, 0);
                        i11 = i15 + i6;
                    }
                    break;
                case 65:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.M(iR, 0L);
                        i11 = i15 + i6;
                    }
                    break;
                case 66:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.O(iR, W(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 67:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.Q(iR, X(t7, jS));
                        i11 = i15 + i6;
                    }
                    break;
                case 68:
                    if (!t6.E(t7, iR, i9)) {
                        i11 = i15;
                    } else {
                        i6 = CodedOutputStream.s(iR, (P) unsafe.getObject(t7, jS), t6.t(i9));
                        i11 = i15 + i6;
                    }
                    break;
                default:
                    i11 = i15;
                    break;
            }
            i9 += 3;
            i8 = 1048575;
        }
        int iU2 = i11 + t6.u(t6.f8725o, t7);
        return t6.f8716f ? iU2 + t6.f8726p.c(t7).l() : iU2;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public T f() {
        return (T) this.f8723m.a(this.f8715e);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int g(T t5) {
        int i5;
        int iF;
        int length = this.f8711a.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int iL0 = l0(i7);
            int iR = R(i7);
            long jS = S(iL0);
            int iHashCode = 37;
            switch (k0(iL0)) {
                case 0:
                    i5 = i6 * 53;
                    iF = C0827y.f(Double.doubleToLongBits(o0.u(t5, jS)));
                    i6 = i5 + iF;
                    break;
                case 1:
                    i5 = i6 * 53;
                    iF = Float.floatToIntBits(o0.v(t5, jS));
                    i6 = i5 + iF;
                    break;
                case 2:
                    i5 = i6 * 53;
                    iF = C0827y.f(o0.x(t5, jS));
                    i6 = i5 + iF;
                    break;
                case 3:
                    i5 = i6 * 53;
                    iF = C0827y.f(o0.x(t5, jS));
                    i6 = i5 + iF;
                    break;
                case 4:
                    i5 = i6 * 53;
                    iF = o0.w(t5, jS);
                    i6 = i5 + iF;
                    break;
                case 5:
                    i5 = i6 * 53;
                    iF = C0827y.f(o0.x(t5, jS));
                    i6 = i5 + iF;
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i5 = i6 * 53;
                    iF = o0.w(t5, jS);
                    i6 = i5 + iF;
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i5 = i6 * 53;
                    iF = C0827y.c(o0.p(t5, jS));
                    i6 = i5 + iF;
                    break;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i5 = i6 * 53;
                    iF = ((String) o0.z(t5, jS)).hashCode();
                    i6 = i5 + iF;
                    break;
                case 9:
                    Object objZ = o0.z(t5, jS);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
                    break;
                case 10:
                    i5 = i6 * 53;
                    iF = o0.z(t5, jS).hashCode();
                    i6 = i5 + iF;
                    break;
                case 11:
                    i5 = i6 * 53;
                    iF = o0.w(t5, jS);
                    i6 = i5 + iF;
                    break;
                case 12:
                    i5 = i6 * 53;
                    iF = o0.w(t5, jS);
                    i6 = i5 + iF;
                    break;
                case 13:
                    i5 = i6 * 53;
                    iF = o0.w(t5, jS);
                    i6 = i5 + iF;
                    break;
                case 14:
                    i5 = i6 * 53;
                    iF = C0827y.f(o0.x(t5, jS));
                    i6 = i5 + iF;
                    break;
                case 15:
                    i5 = i6 * 53;
                    iF = o0.w(t5, jS);
                    i6 = i5 + iF;
                    break;
                case 16:
                    i5 = i6 * 53;
                    iF = C0827y.f(o0.x(t5, jS));
                    i6 = i5 + iF;
                    break;
                case 17:
                    Object objZ2 = o0.z(t5, jS);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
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
                    i5 = i6 * 53;
                    iF = o0.z(t5, jS).hashCode();
                    i6 = i5 + iF;
                    break;
                case 50:
                    i5 = i6 * 53;
                    iF = o0.z(t5, jS).hashCode();
                    i6 = i5 + iF;
                    break;
                case 51:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.f(Double.doubleToLongBits(U(t5, jS)));
                        i6 = i5 + iF;
                    }
                    break;
                case 52:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = Float.floatToIntBits(V(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 53:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.f(X(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 54:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.f(X(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 55:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = W(t5, jS);
                        i6 = i5 + iF;
                    }
                    break;
                case 56:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.f(X(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 57:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = W(t5, jS);
                        i6 = i5 + iF;
                    }
                    break;
                case 58:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.c(T(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 59:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = ((String) o0.z(t5, jS)).hashCode();
                        i6 = i5 + iF;
                    }
                    break;
                case 60:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = o0.z(t5, jS).hashCode();
                        i6 = i5 + iF;
                    }
                    break;
                case 61:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = o0.z(t5, jS).hashCode();
                        i6 = i5 + iF;
                    }
                    break;
                case 62:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = W(t5, jS);
                        i6 = i5 + iF;
                    }
                    break;
                case 63:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = W(t5, jS);
                        i6 = i5 + iF;
                    }
                    break;
                case 64:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = W(t5, jS);
                        i6 = i5 + iF;
                    }
                    break;
                case 65:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.f(X(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 66:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = W(t5, jS);
                        i6 = i5 + iF;
                    }
                    break;
                case 67:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = C0827y.f(X(t5, jS));
                        i6 = i5 + iF;
                    }
                    break;
                case 68:
                    if (E(t5, iR, i7)) {
                        i5 = i6 * 53;
                        iF = o0.z(t5, jS).hashCode();
                        i6 = i5 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i6 * 53) + this.f8725o.g(t5).hashCode();
        return this.f8716f ? (iHashCode2 * 53) + this.f8726p.c(t5).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void h(T t5, r0 r0Var) throws IOException {
        if (r0Var.y() == r0.a.DESCENDING) {
            n0(t5, r0Var);
        } else {
            m0(t5, r0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public boolean i(T t5, T t6) {
        int length = this.f8711a.length;
        for (int i5 = 0; i5 < length; i5 += 3) {
            if (!n(t5, t6, i5)) {
                return false;
            }
        }
        if (!this.f8725o.g(t5).equals(this.f8725o.g(t6))) {
            return false;
        }
        if (this.f8716f) {
            return this.f8726p.c(t5).equals(this.f8726p.c(t6));
        }
        return true;
    }
}
