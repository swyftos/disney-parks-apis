package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class T<T> implements f0<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f18061r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f18062s = o0.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f18063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f18064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final P f18067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f18068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f18069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a0 f18070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f18071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f18072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f18073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f18074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final V f18075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final D f18076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l0<?, ?> f18077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AbstractC2291o<?> f18078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K f18079q;

    private T(int[] iArr, Object[] objArr, int i10, int i11, P p10, a0 a0Var, boolean z10, int[] iArr2, int i12, int i13, V v10, D d10, l0<?, ?> l0Var, AbstractC2291o<?> abstractC2291o, K k10) {
        this.f18063a = iArr;
        this.f18064b = objArr;
        this.f18065c = i10;
        this.f18066d = i11;
        this.f18069g = p10 instanceof AbstractC2298w;
        this.f18070h = a0Var;
        this.f18068f = abstractC2291o != null && abstractC2291o.e(p10);
        this.f18071i = z10;
        this.f18072j = iArr2;
        this.f18073k = i12;
        this.f18074l = i13;
        this.f18075m = v10;
        this.f18076n = d10;
        this.f18077o = l0Var;
        this.f18078p = abstractC2291o;
        this.f18067e = p10;
        this.f18079q = k10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean A(Object obj, int i10, int i11) {
        List list = (List) o0.z(obj, S(i10));
        if (list.isEmpty()) {
            return true;
        }
        f0 f0VarT = t(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!f0VarT.d(list.get(i12))) {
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
    private boolean B(T t10, int i10, int i11) {
        Map<?, ?> mapE = this.f18079q.e(o0.z(t10, S(i10)));
        if (mapE.isEmpty()) {
            return true;
        }
        if (this.f18079q.b(s(i11)).f18052c.a() != q0.c.MESSAGE) {
            return true;
        }
        ?? C10 = 0;
        for (Object obj : mapE.values()) {
            if (C10 == 0) {
                C10 = C10;
                C10 = b0.a().c(obj.getClass());
            }
            C10 = C10;
            if (!C10.d(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean C(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2298w) {
            return ((AbstractC2298w) obj).B();
        }
        return true;
    }

    private boolean D(T t10, T t11, int i10) {
        long jZ = Z(i10) & 1048575;
        return o0.w(t10, jZ) == o0.w(t11, jZ);
    }

    private boolean E(T t10, int i10, int i11) {
        return o0.w(t10, (long) (Z(i11) & 1048575)) == i10;
    }

    private static boolean F(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static <T> long G(T t10, long j10) {
        return o0.x(t10, j10);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends androidx.datastore.preferences.protobuf.C2294s.b<ET>> void H(androidx.datastore.preferences.protobuf.l0<UT, UB> r18, androidx.datastore.preferences.protobuf.AbstractC2291o<ET> r19, T r20, androidx.datastore.preferences.protobuf.e0 r21, androidx.datastore.preferences.protobuf.C2290n r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.T.H(androidx.datastore.preferences.protobuf.l0, androidx.datastore.preferences.protobuf.o, java.lang.Object, androidx.datastore.preferences.protobuf.e0, androidx.datastore.preferences.protobuf.n):void");
    }

    private final <K, V> void I(Object obj, int i10, Object obj2, C2290n c2290n, e0 e0Var) throws IOException {
        long jS = S(l0(i10));
        Object objZ = o0.z(obj, jS);
        if (objZ == null) {
            objZ = this.f18079q.d(obj2);
            o0.O(obj, jS, objZ);
        } else if (this.f18079q.h(objZ)) {
            Object objD = this.f18079q.d(obj2);
            this.f18079q.a(objD, objZ);
            o0.O(obj, jS, objD);
            objZ = objD;
        }
        e0Var.B(this.f18079q.c(objZ), this.f18079q.b(obj2), c2290n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void J(T t10, T t11, int i10) {
        if (x(t11, i10)) {
            long jS = S(l0(i10));
            Unsafe unsafe = f18062s;
            Object object = unsafe.getObject(t11, jS);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + R(i10) + " is present but null: " + t11);
            }
            f0 f0VarT = t(i10);
            if (!x(t10, i10)) {
                if (C(object)) {
                    Object objF = f0VarT.f();
                    f0VarT.a(objF, object);
                    unsafe.putObject(t10, jS, objF);
                } else {
                    unsafe.putObject(t10, jS, object);
                }
                f0(t10, i10);
                return;
            }
            Object object2 = unsafe.getObject(t10, jS);
            if (!C(object2)) {
                Object objF2 = f0VarT.f();
                f0VarT.a(objF2, object2);
                unsafe.putObject(t10, jS, objF2);
                object2 = objF2;
            }
            f0VarT.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K(T t10, T t11, int i10) {
        int iR = R(i10);
        if (E(t11, iR, i10)) {
            long jS = S(l0(i10));
            Unsafe unsafe = f18062s;
            Object object = unsafe.getObject(t11, jS);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + R(i10) + " is present but null: " + t11);
            }
            f0 f0VarT = t(i10);
            if (!E(t10, iR, i10)) {
                if (C(object)) {
                    Object objF = f0VarT.f();
                    f0VarT.a(objF, object);
                    unsafe.putObject(t10, jS, objF);
                } else {
                    unsafe.putObject(t10, jS, object);
                }
                g0(t10, iR, i10);
                return;
            }
            Object object2 = unsafe.getObject(t10, jS);
            if (!C(object2)) {
                Object objF2 = f0VarT.f();
                f0VarT.a(objF2, object2);
                unsafe.putObject(t10, jS, objF2);
                object2 = objF2;
            }
            f0VarT.a(object2, object);
        }
    }

    private void L(T t10, T t11, int i10) {
        int iL0 = l0(i10);
        long jS = S(iL0);
        int iR = R(i10);
        switch (k0(iL0)) {
            case 0:
                if (x(t11, i10)) {
                    o0.K(t10, jS, o0.u(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 1:
                if (x(t11, i10)) {
                    o0.L(t10, jS, o0.v(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 2:
                if (x(t11, i10)) {
                    o0.N(t10, jS, o0.x(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 3:
                if (x(t11, i10)) {
                    o0.N(t10, jS, o0.x(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 4:
                if (x(t11, i10)) {
                    o0.M(t10, jS, o0.w(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 5:
                if (x(t11, i10)) {
                    o0.N(t10, jS, o0.x(t11, jS));
                    f0(t10, i10);
                }
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (x(t11, i10)) {
                    o0.M(t10, jS, o0.w(t11, jS));
                    f0(t10, i10);
                }
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (x(t11, i10)) {
                    o0.E(t10, jS, o0.p(t11, jS));
                    f0(t10, i10);
                }
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                if (x(t11, i10)) {
                    o0.O(t10, jS, o0.z(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 9:
                J(t10, t11, i10);
                break;
            case 10:
                if (x(t11, i10)) {
                    o0.O(t10, jS, o0.z(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 11:
                if (x(t11, i10)) {
                    o0.M(t10, jS, o0.w(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 12:
                if (x(t11, i10)) {
                    o0.M(t10, jS, o0.w(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 13:
                if (x(t11, i10)) {
                    o0.M(t10, jS, o0.w(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 14:
                if (x(t11, i10)) {
                    o0.N(t10, jS, o0.x(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 15:
                if (x(t11, i10)) {
                    o0.M(t10, jS, o0.w(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 16:
                if (x(t11, i10)) {
                    o0.N(t10, jS, o0.x(t11, jS));
                    f0(t10, i10);
                }
                break;
            case 17:
                J(t10, t11, i10);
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
                this.f18076n.b(t10, t11, jS);
                break;
            case 50:
                h0.F(this.f18079q, t10, t11, jS);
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
                if (E(t11, iR, i10)) {
                    o0.O(t10, jS, o0.z(t11, jS));
                    g0(t10, iR, i10);
                }
                break;
            case 60:
                K(t10, t11, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (E(t11, iR, i10)) {
                    o0.O(t10, jS, o0.z(t11, jS));
                    g0(t10, iR, i10);
                }
                break;
            case 68:
                K(t10, t11, i10);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object M(T t10, int i10) {
        f0 f0VarT = t(i10);
        long jS = S(l0(i10));
        if (!x(t10, i10)) {
            return f0VarT.f();
        }
        Object object = f18062s.getObject(t10, jS);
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
    private Object N(T t10, int i10, int i11) {
        f0 f0VarT = t(i11);
        if (!E(t10, i10, i11)) {
            return f0VarT.f();
        }
        Object object = f18062s.getObject(t10, S(l0(i11)));
        if (C(object)) {
            return object;
        }
        Object objF = f0VarT.f();
        if (object != null) {
            f0VarT.a(objF, object);
        }
        return objF;
    }

    static <T> T<T> O(Class<T> cls, N n10, V v10, D d10, l0<?, ?> l0Var, AbstractC2291o<?> abstractC2291o, K k10) {
        return n10 instanceof d0 ? Q((d0) n10, v10, d10, l0Var, abstractC2291o, k10) : P((j0) n10, v10, d10, l0Var, abstractC2291o, k10);
    }

    static <T> T<T> P(j0 j0Var, V v10, D d10, l0<?, ?> l0Var, AbstractC2291o<?> abstractC2291o, K k10) {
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
            iArrD = f18061r;
        }
        if (rVarArrE.length > 0) {
            r rVar3 = rVarArrE[0];
            throw null;
        }
        int[] iArr2 = f18061r;
        int[] iArr3 = f18061r;
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new T<>(iArr, objArr, 0, 0, j0Var.b(), j0Var.c(), true, iArr4, iArrD.length, iArrD.length + iArr2.length, v10, d10, l0Var, abstractC2291o, k10);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static <T> T<T> Q(d0 d0Var, V v10, D d10, l0<?, ?> l0Var, AbstractC2291o<?> abstractC2291o, K k10) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        int iObjectFieldOffset3;
        int i31;
        Field fieldE0;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldE1;
        int i35;
        Object obj2;
        Field fieldE2;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String strE = d0Var.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i10 = i40 + 1;
                if (strE.charAt(i40) < 55296) {
                    break;
                }
                i40 = i10;
            }
        } else {
            i10 = 1;
        }
        int i41 = i10 + 1;
        int iCharAt2 = strE.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = strE.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
            iArr = f18061r;
            i14 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = strE.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i24 = i44 + 1;
                    cCharAt8 = strE.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i24;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i24;
            }
            int i47 = i44 + 1;
            int iCharAt4 = strE.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt7 = strE.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt5 = strE.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt6 = strE.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt6 = strE.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt5 = strE.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            iCharAt = strE.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt4 = strE.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            int iCharAt7 = strE.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt3 = strE.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt8 = strE.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt2 = strE.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt9 = strE.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt = strE.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i12 = iCharAt5;
            i13 = i68;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i41 = i65;
            i16 = iCharAt6;
        }
        Unsafe unsafe = f18062s;
        Object[] objArrD = d0Var.d();
        Class<?> cls = d0Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i69 = i15 + i13;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt10 = strE.charAt(i41);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i38 = i76 + 1;
                    cCharAt12 = strE.charAt(i76);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i38;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i25 = i38;
            } else {
                i25 = i74;
            }
            int i78 = i25 + 1;
            int iCharAt11 = strE.charAt(i25);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = strE.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i37;
            } else {
                i26 = i78;
            }
            int i82 = iCharAt11 & 255;
            int i83 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = strE.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i36 = i84 + 1;
                        cCharAt10 = strE.charAt(i84);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i36;
                }
                int i87 = i82 - 51;
                int i88 = i84;
                if (i87 == 9 || i87 == 17) {
                    i33 = i11 + 1;
                    objArr[((i73 / 3) * 2) + 1] = objArrD[i11];
                } else {
                    if (i87 == 12 && (d0Var.c().equals(a0.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i33 = i11 + 1;
                        objArr[((i73 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArrD[i34];
                    if (obj instanceof Field) {
                        fieldE1 = (Field) obj;
                    } else {
                        fieldE1 = e0(cls, (String) obj);
                        objArrD[i34] = fieldE1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE1);
                    i35 = i34 + 1;
                    obj2 = objArrD[i35];
                    if (obj2 instanceof Field) {
                        fieldE2 = (Field) obj2;
                    } else {
                        fieldE2 = e0(cls, (String) obj2);
                        objArrD[i35] = fieldE2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                    i31 = iObjectFieldOffset4;
                    i30 = 0;
                    i27 = iCharAt10;
                    i41 = i88;
                }
                i11 = i33;
                i34 = iCharAt12 * 2;
                obj = objArrD[i34];
                if (obj instanceof Field) {
                    fieldE1 = (Field) obj;
                } else {
                    fieldE1 = e0(cls, (String) obj);
                    objArrD[i34] = fieldE1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldE1);
                i35 = i34 + 1;
                obj2 = objArrD[i35];
                if (obj2 instanceof Field) {
                    fieldE2 = (Field) obj2;
                } else {
                    fieldE2 = e0(cls, (String) obj2);
                    objArrD[i35] = fieldE2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                i31 = iObjectFieldOffset5;
                i30 = 0;
                i27 = iCharAt10;
                i41 = i88;
            } else {
                int i89 = i11 + 1;
                Field fieldE3 = e0(cls, (String) objArrD[i11]);
                if (i82 == 9 || i82 == 17) {
                    i27 = iCharAt10;
                    objArr[((i73 / 3) * 2) + 1] = fieldE3.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = iCharAt10;
                        i32 = i11 + 2;
                        objArr[((i73 / 3) * 2) + 1] = objArrD[i89];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = iCharAt10;
                        if (d0Var.c() == a0.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i32 = i11 + 2;
                            objArr[((i73 / 3) * 2) + 1] = objArrD[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i90 = i26 + 1;
                            int iCharAt13 = strE.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i91 = iCharAt13 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i29 = i90 + 1;
                                    cCharAt9 = strE.charAt(i90);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt9 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i29;
                                }
                                iCharAt13 = i91 | (cCharAt9 << i92);
                            } else {
                                i29 = i90;
                            }
                            int i93 = (i14 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i93];
                            if (obj3 instanceof Field) {
                                fieldE0 = (Field) obj3;
                            } else {
                                fieldE0 = e0(cls, (String) obj3);
                                objArrD[i93] = fieldE0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE0);
                            i30 = iCharAt13 % 32;
                        }
                        int i94 = iObjectFieldOffset2;
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i94;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    } else {
                        if (i82 == 50) {
                            int i95 = i71 + 1;
                            iArr[i71] = i73;
                            int i96 = (i73 / 3) * 2;
                            int i97 = i11 + 2;
                            objArr[i96] = objArrD[i89];
                            if ((iCharAt11 & 2048) != 0) {
                                i28 = i11 + 3;
                                objArr[i96 + 1] = objArrD[i97];
                                i27 = iCharAt10;
                                i71 = i95;
                            } else {
                                i28 = i97;
                                i71 = i95;
                                i27 = iCharAt10;
                            }
                        } else {
                            i27 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        int i98 = iObjectFieldOffset2;
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        iObjectFieldOffset3 = i98;
                        i31 = iObjectFieldOffset;
                        i11 = i28;
                        i41 = i29;
                    }
                    i28 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    int i99 = iObjectFieldOffset2;
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                    iObjectFieldOffset3 = i99;
                    i31 = iObjectFieldOffset;
                    i11 = i28;
                    i41 = i29;
                }
                i28 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE3);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                int i910 = iObjectFieldOffset2;
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
                iObjectFieldOffset3 = i910;
                i31 = iObjectFieldOffset;
                i11 = i28;
                i41 = i29;
            }
            int i100 = i73 + 1;
            iArr4[i73] = i27;
            int i101 = i73 + 2;
            int i102 = iObjectFieldOffset3;
            iArr4[i100] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | i31;
            i73 += 3;
            iArr4[i101] = (i30 << 20) | i102;
            length = i83;
            iArr3 = iArr4;
            strE = strE;
            c10 = 55296;
        }
        return new T<>(iArr3, objArr, i12, i16, d0Var.b(), d0Var.c(), false, iArr, i15, i69, v10, d10, l0Var, abstractC2291o, k10);
    }

    private int R(int i10) {
        return this.f18063a[i10];
    }

    private static long S(int i10) {
        return i10 & 1048575;
    }

    private static <T> boolean T(T t10, long j10) {
        return ((Boolean) o0.z(t10, j10)).booleanValue();
    }

    private static <T> double U(T t10, long j10) {
        return ((Double) o0.z(t10, j10)).doubleValue();
    }

    private static <T> float V(T t10, long j10) {
        return ((Float) o0.z(t10, j10)).floatValue();
    }

    private static <T> int W(T t10, long j10) {
        return ((Integer) o0.z(t10, j10)).intValue();
    }

    private static <T> long X(T t10, long j10) {
        return ((Long) o0.z(t10, j10)).longValue();
    }

    private int Y(int i10) {
        if (i10 < this.f18065c || i10 > this.f18066d) {
            return -1;
        }
        return h0(i10, 0);
    }

    private int Z(int i10) {
        return this.f18063a[i10 + 2];
    }

    private <E> void a0(Object obj, long j10, e0 e0Var, f0<E> f0Var, C2290n c2290n) throws IOException {
        e0Var.J(this.f18076n.c(obj, j10), f0Var, c2290n);
    }

    private <E> void b0(Object obj, int i10, e0 e0Var, f0<E> f0Var, C2290n c2290n) throws IOException {
        e0Var.q(this.f18076n.c(obj, S(i10)), f0Var, c2290n);
    }

    private void c0(Object obj, int i10, e0 e0Var) throws IOException {
        if (w(i10)) {
            o0.O(obj, S(i10), e0Var.P());
        } else if (this.f18069g) {
            o0.O(obj, S(i10), e0Var.F());
        } else {
            o0.O(obj, S(i10), e0Var.o());
        }
    }

    private void d0(Object obj, int i10, e0 e0Var) throws IOException {
        if (w(i10)) {
            e0Var.n(this.f18076n.c(obj, S(i10)));
        } else {
            e0Var.H(this.f18076n.c(obj, S(i10)));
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

    private void f0(T t10, int i10) {
        int iZ = Z(i10);
        long j10 = 1048575 & iZ;
        if (j10 == 1048575) {
            return;
        }
        o0.M(t10, j10, (1 << (iZ >>> 20)) | o0.w(t10, j10));
    }

    private void g0(T t10, int i10, int i11) {
        o0.M(t10, Z(i11) & 1048575, i10);
    }

    private int h0(int i10, int i11) {
        int length = (this.f18063a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iR = R(i13);
            if (i10 == iR) {
                return i13;
            }
            if (i10 < iR) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private void i0(T t10, int i10, Object obj) {
        f18062s.putObject(t10, S(l0(i10)), obj);
        f0(t10, i10);
    }

    private boolean j(T t10, T t11, int i10) {
        return x(t10, i10) == x(t11, i10);
    }

    private void j0(T t10, int i10, int i11, Object obj) {
        f18062s.putObject(t10, S(l0(i11)), obj);
        g0(t10, i10, i11);
    }

    private static <T> boolean k(T t10, long j10) {
        return o0.p(t10, j10);
    }

    private static int k0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private static void l(Object obj) {
        if (C(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private int l0(int i10) {
        return this.f18063a[i10 + 1];
    }

    private static <T> double m(T t10, long j10) {
        return o0.u(t10, j10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void m0(T t10, r0 r0Var) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        T<T> t11 = this;
        if (t11.f18068f) {
            C2294s<T> c2294sC = t11.f18078p.c(t10);
            if (c2294sC.n()) {
                entry = null;
                it = null;
            } else {
                Iterator itT = c2294sC.t();
                entry = (Map.Entry) itT.next();
                it = itT;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = t11.f18063a.length;
        Unsafe unsafe = f18062s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iL0 = t11.l0(i14);
            int iR = t11.R(i14);
            int iK0 = k0(iL0);
            if (iK0 <= 17) {
                int i16 = t11.f18063a[i14 + 2];
                z10 = true;
                int i17 = i16 & 1048575;
                if (i17 != i13) {
                    i15 = i17 == 1048575 ? 0 : unsafe.getInt(t10, i17);
                    i13 = i17;
                }
                i10 = i13;
                i11 = i15;
                i12 = 1 << (i16 >>> 20);
            } else {
                z10 = true;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && t11.f18078p.a(entry) <= iR) {
                t11.f18078p.j(r0Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jS = S(iL0);
            switch (iK0) {
                case 0:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.u(iR, m(t10, jS));
                    }
                    break;
                case 1:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.H(iR, q(t10, jS));
                    }
                    t11 = this;
                    break;
                case 2:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.A(iR, unsafe.getLong(t10, jS));
                    }
                    t11 = this;
                    break;
                case 3:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.g(iR, unsafe.getLong(t10, jS));
                    }
                    t11 = this;
                    break;
                case 4:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.i(iR, unsafe.getInt(t10, jS));
                    }
                    t11 = this;
                    break;
                case 5:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.x(iR, unsafe.getLong(t10, jS));
                    }
                    t11 = this;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.c(iR, unsafe.getInt(t10, jS));
                    }
                    t11 = this;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.B(iR, k(t10, jS));
                    }
                    t11 = this;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        t11.p0(iR, unsafe.getObject(t10, jS), r0Var);
                    }
                    break;
                case 9:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.m(iR, unsafe.getObject(t10, jS), t11.t(i14));
                    }
                    break;
                case 10:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.j(iR, (AbstractC2283g) unsafe.getObject(t10, jS));
                    }
                    t11 = this;
                    break;
                case 11:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.t(iR, unsafe.getInt(t10, jS));
                    }
                    t11 = this;
                    break;
                case 12:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.K(iR, unsafe.getInt(t10, jS));
                    }
                    t11 = this;
                    break;
                case 13:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.C(iR, unsafe.getInt(t10, jS));
                    }
                    t11 = this;
                    break;
                case 14:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.k(iR, unsafe.getLong(t10, jS));
                    }
                    t11 = this;
                    break;
                case 15:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.N(iR, unsafe.getInt(t10, jS));
                    }
                    t11 = this;
                    break;
                case 16:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.p(iR, unsafe.getLong(t10, jS));
                    }
                    t11 = this;
                    break;
                case 17:
                    if (t11.y(t10, i14, i10, i11, i12)) {
                        r0Var.s(iR, unsafe.getObject(t10, jS), t11.t(i14));
                    }
                    break;
                case 18:
                    h0.O(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 19:
                    h0.S(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 20:
                    h0.V(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 21:
                    h0.d0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 22:
                    h0.U(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 23:
                    h0.R(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 24:
                    h0.Q(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 25:
                    h0.M(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 26:
                    h0.b0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var);
                    break;
                case 27:
                    h0.W(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, t11.t(i14));
                    break;
                case 28:
                    h0.N(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var);
                    break;
                case 29:
                    z11 = false;
                    h0.c0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 30:
                    z11 = false;
                    h0.P(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 31:
                    z11 = false;
                    h0.X(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 32:
                    z11 = false;
                    h0.Y(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 33:
                    z11 = false;
                    h0.Z(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 34:
                    z11 = false;
                    h0.a0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, false);
                    break;
                case 35:
                    h0.O(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 36:
                    h0.S(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 37:
                    h0.V(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 38:
                    h0.d0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 39:
                    h0.U(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 40:
                    h0.R(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 41:
                    h0.Q(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 42:
                    h0.M(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 43:
                    h0.c0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 44:
                    h0.P(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 45:
                    h0.X(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 46:
                    h0.Y(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 47:
                    h0.Z(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 48:
                    h0.a0(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, z10);
                    break;
                case 49:
                    h0.T(t11.R(i14), (List) unsafe.getObject(t10, jS), r0Var, t11.t(i14));
                    break;
                case 50:
                    t11.o0(r0Var, iR, unsafe.getObject(t10, jS), i14);
                    break;
                case 51:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.u(iR, U(t10, jS));
                    }
                    break;
                case 52:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.H(iR, V(t10, jS));
                    }
                    break;
                case 53:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.A(iR, X(t10, jS));
                    }
                    break;
                case 54:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.g(iR, X(t10, jS));
                    }
                    break;
                case 55:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.i(iR, W(t10, jS));
                    }
                    break;
                case 56:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.x(iR, X(t10, jS));
                    }
                    break;
                case 57:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.c(iR, W(t10, jS));
                    }
                    break;
                case 58:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.B(iR, T(t10, jS));
                    }
                    break;
                case 59:
                    if (t11.E(t10, iR, i14)) {
                        t11.p0(iR, unsafe.getObject(t10, jS), r0Var);
                    }
                    break;
                case 60:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.m(iR, unsafe.getObject(t10, jS), t11.t(i14));
                    }
                    break;
                case 61:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.j(iR, (AbstractC2283g) unsafe.getObject(t10, jS));
                    }
                    break;
                case 62:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.t(iR, W(t10, jS));
                    }
                    break;
                case 63:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.K(iR, W(t10, jS));
                    }
                    break;
                case 64:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.C(iR, W(t10, jS));
                    }
                    break;
                case 65:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.k(iR, X(t10, jS));
                    }
                    break;
                case 66:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.N(iR, W(t10, jS));
                    }
                    break;
                case 67:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.p(iR, X(t10, jS));
                    }
                    break;
                case 68:
                    if (t11.E(t10, iR, i14)) {
                        r0Var.s(iR, unsafe.getObject(t10, jS), t11.t(i14));
                    }
                    break;
                default:
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry;
        }
        while (entry != null) {
            t11.f18078p.j(r0Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        t11.q0(t11.f18077o, t10, r0Var);
    }

    private boolean n(T t10, T t11, int i10) {
        int iL0 = l0(i10);
        long jS = S(iL0);
        switch (k0(iL0)) {
            case 0:
                return j(t10, t11, i10) && Double.doubleToLongBits(o0.u(t10, jS)) == Double.doubleToLongBits(o0.u(t11, jS));
            case 1:
                return j(t10, t11, i10) && Float.floatToIntBits(o0.v(t10, jS)) == Float.floatToIntBits(o0.v(t11, jS));
            case 2:
                return j(t10, t11, i10) && o0.x(t10, jS) == o0.x(t11, jS);
            case 3:
                return j(t10, t11, i10) && o0.x(t10, jS) == o0.x(t11, jS);
            case 4:
                return j(t10, t11, i10) && o0.w(t10, jS) == o0.w(t11, jS);
            case 5:
                return j(t10, t11, i10) && o0.x(t10, jS) == o0.x(t11, jS);
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return j(t10, t11, i10) && o0.w(t10, jS) == o0.w(t11, jS);
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return j(t10, t11, i10) && o0.p(t10, jS) == o0.p(t11, jS);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return j(t10, t11, i10) && h0.I(o0.z(t10, jS), o0.z(t11, jS));
            case 9:
                return j(t10, t11, i10) && h0.I(o0.z(t10, jS), o0.z(t11, jS));
            case 10:
                return j(t10, t11, i10) && h0.I(o0.z(t10, jS), o0.z(t11, jS));
            case 11:
                return j(t10, t11, i10) && o0.w(t10, jS) == o0.w(t11, jS);
            case 12:
                return j(t10, t11, i10) && o0.w(t10, jS) == o0.w(t11, jS);
            case 13:
                return j(t10, t11, i10) && o0.w(t10, jS) == o0.w(t11, jS);
            case 14:
                return j(t10, t11, i10) && o0.x(t10, jS) == o0.x(t11, jS);
            case 15:
                return j(t10, t11, i10) && o0.w(t10, jS) == o0.w(t11, jS);
            case 16:
                return j(t10, t11, i10) && o0.x(t10, jS) == o0.x(t11, jS);
            case 17:
                return j(t10, t11, i10) && h0.I(o0.z(t10, jS), o0.z(t11, jS));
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
                return h0.I(o0.z(t10, jS), o0.z(t11, jS));
            case 50:
                return h0.I(o0.z(t10, jS), o0.z(t11, jS));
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
                return D(t10, t11, i10) && h0.I(o0.z(t10, jS), o0.z(t11, jS));
            default:
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void n0(T t10, r0 r0Var) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        q0(this.f18077o, t10, r0Var);
        if (this.f18068f) {
            C2294s<T> c2294sC = this.f18078p.c(t10);
            if (c2294sC.n()) {
                itG = null;
                entry = null;
            } else {
                itG = c2294sC.g();
                entry = (Map.Entry) itG.next();
            }
        } else {
            itG = null;
            entry = null;
        }
        for (int length = this.f18063a.length - 3; length >= 0; length -= 3) {
            int iL0 = l0(length);
            int iR = R(length);
            while (entry != null && this.f18078p.a(entry) > iR) {
                this.f18078p.j(r0Var, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (k0(iL0)) {
                case 0:
                    if (x(t10, length)) {
                        r0Var.u(iR, m(t10, S(iL0)));
                    }
                    break;
                case 1:
                    if (x(t10, length)) {
                        r0Var.H(iR, q(t10, S(iL0)));
                    }
                    break;
                case 2:
                    if (x(t10, length)) {
                        r0Var.A(iR, G(t10, S(iL0)));
                    }
                    break;
                case 3:
                    if (x(t10, length)) {
                        r0Var.g(iR, G(t10, S(iL0)));
                    }
                    break;
                case 4:
                    if (x(t10, length)) {
                        r0Var.i(iR, v(t10, S(iL0)));
                    }
                    break;
                case 5:
                    if (x(t10, length)) {
                        r0Var.x(iR, G(t10, S(iL0)));
                    }
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (x(t10, length)) {
                        r0Var.c(iR, v(t10, S(iL0)));
                    }
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (x(t10, length)) {
                        r0Var.B(iR, k(t10, S(iL0)));
                    }
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (x(t10, length)) {
                        p0(iR, o0.z(t10, S(iL0)), r0Var);
                    }
                    break;
                case 9:
                    if (x(t10, length)) {
                        r0Var.m(iR, o0.z(t10, S(iL0)), t(length));
                    }
                    break;
                case 10:
                    if (x(t10, length)) {
                        r0Var.j(iR, (AbstractC2283g) o0.z(t10, S(iL0)));
                    }
                    break;
                case 11:
                    if (x(t10, length)) {
                        r0Var.t(iR, v(t10, S(iL0)));
                    }
                    break;
                case 12:
                    if (x(t10, length)) {
                        r0Var.K(iR, v(t10, S(iL0)));
                    }
                    break;
                case 13:
                    if (x(t10, length)) {
                        r0Var.C(iR, v(t10, S(iL0)));
                    }
                    break;
                case 14:
                    if (x(t10, length)) {
                        r0Var.k(iR, G(t10, S(iL0)));
                    }
                    break;
                case 15:
                    if (x(t10, length)) {
                        r0Var.N(iR, v(t10, S(iL0)));
                    }
                    break;
                case 16:
                    if (x(t10, length)) {
                        r0Var.p(iR, G(t10, S(iL0)));
                    }
                    break;
                case 17:
                    if (x(t10, length)) {
                        r0Var.s(iR, o0.z(t10, S(iL0)), t(length));
                    }
                    break;
                case 18:
                    h0.O(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 19:
                    h0.S(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 20:
                    h0.V(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 21:
                    h0.d0(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 22:
                    h0.U(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 23:
                    h0.R(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 24:
                    h0.Q(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 25:
                    h0.M(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 26:
                    h0.b0(R(length), (List) o0.z(t10, S(iL0)), r0Var);
                    break;
                case 27:
                    h0.W(R(length), (List) o0.z(t10, S(iL0)), r0Var, t(length));
                    break;
                case 28:
                    h0.N(R(length), (List) o0.z(t10, S(iL0)), r0Var);
                    break;
                case 29:
                    h0.c0(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 30:
                    h0.P(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 31:
                    h0.X(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 32:
                    h0.Y(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 33:
                    h0.Z(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 34:
                    h0.a0(R(length), (List) o0.z(t10, S(iL0)), r0Var, false);
                    break;
                case 35:
                    h0.O(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 36:
                    h0.S(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 37:
                    h0.V(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 38:
                    h0.d0(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 39:
                    h0.U(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 40:
                    h0.R(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 41:
                    h0.Q(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 42:
                    h0.M(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 43:
                    h0.c0(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 44:
                    h0.P(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 45:
                    h0.X(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 46:
                    h0.Y(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 47:
                    h0.Z(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 48:
                    h0.a0(R(length), (List) o0.z(t10, S(iL0)), r0Var, true);
                    break;
                case 49:
                    h0.T(R(length), (List) o0.z(t10, S(iL0)), r0Var, t(length));
                    break;
                case 50:
                    o0(r0Var, iR, o0.z(t10, S(iL0)), length);
                    break;
                case 51:
                    if (E(t10, iR, length)) {
                        r0Var.u(iR, U(t10, S(iL0)));
                    }
                    break;
                case 52:
                    if (E(t10, iR, length)) {
                        r0Var.H(iR, V(t10, S(iL0)));
                    }
                    break;
                case 53:
                    if (E(t10, iR, length)) {
                        r0Var.A(iR, X(t10, S(iL0)));
                    }
                    break;
                case 54:
                    if (E(t10, iR, length)) {
                        r0Var.g(iR, X(t10, S(iL0)));
                    }
                    break;
                case 55:
                    if (E(t10, iR, length)) {
                        r0Var.i(iR, W(t10, S(iL0)));
                    }
                    break;
                case 56:
                    if (E(t10, iR, length)) {
                        r0Var.x(iR, X(t10, S(iL0)));
                    }
                    break;
                case 57:
                    if (E(t10, iR, length)) {
                        r0Var.c(iR, W(t10, S(iL0)));
                    }
                    break;
                case 58:
                    if (E(t10, iR, length)) {
                        r0Var.B(iR, T(t10, S(iL0)));
                    }
                    break;
                case 59:
                    if (E(t10, iR, length)) {
                        p0(iR, o0.z(t10, S(iL0)), r0Var);
                    }
                    break;
                case 60:
                    if (E(t10, iR, length)) {
                        r0Var.m(iR, o0.z(t10, S(iL0)), t(length));
                    }
                    break;
                case 61:
                    if (E(t10, iR, length)) {
                        r0Var.j(iR, (AbstractC2283g) o0.z(t10, S(iL0)));
                    }
                    break;
                case 62:
                    if (E(t10, iR, length)) {
                        r0Var.t(iR, W(t10, S(iL0)));
                    }
                    break;
                case 63:
                    if (E(t10, iR, length)) {
                        r0Var.K(iR, W(t10, S(iL0)));
                    }
                    break;
                case 64:
                    if (E(t10, iR, length)) {
                        r0Var.C(iR, W(t10, S(iL0)));
                    }
                    break;
                case 65:
                    if (E(t10, iR, length)) {
                        r0Var.k(iR, X(t10, S(iL0)));
                    }
                    break;
                case 66:
                    if (E(t10, iR, length)) {
                        r0Var.N(iR, W(t10, S(iL0)));
                    }
                    break;
                case 67:
                    if (E(t10, iR, length)) {
                        r0Var.p(iR, X(t10, S(iL0)));
                    }
                    break;
                case 68:
                    if (E(t10, iR, length)) {
                        r0Var.s(iR, o0.z(t10, S(iL0)), t(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f18078p.j(r0Var, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private <UT, UB> UB o(Object obj, int i10, UB ub2, l0<UT, UB> l0Var, Object obj2) {
        C2300y.e eVarR;
        int iR = R(i10);
        Object objZ = o0.z(obj, S(l0(i10)));
        return (objZ == null || (eVarR = r(i10)) == null) ? ub2 : (UB) p(i10, iR, this.f18079q.c(objZ), eVarR, ub2, l0Var, obj2);
    }

    private <K, V> void o0(r0 r0Var, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            r0Var.r(i10, this.f18079q.b(s(i11)), this.f18079q.e(obj));
        }
    }

    private <K, V, UT, UB> UB p(int i10, int i11, Map<K, V> map, C2300y.e eVar, UB ub2, l0<UT, UB> l0Var, Object obj) {
        I.a<?, ?> aVarB = this.f18079q.b(s(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = l0Var.f(obj);
                }
                AbstractC2283g.h hVarT = AbstractC2283g.t(I.b(aVarB, next.getKey(), next.getValue()));
                try {
                    I.e(hVarT.b(), aVarB, next.getKey(), next.getValue());
                    l0Var.d(ub2, i11, hVarT.a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private void p0(int i10, Object obj, r0 r0Var) throws IOException {
        if (obj instanceof String) {
            r0Var.f(i10, (String) obj);
        } else {
            r0Var.j(i10, (AbstractC2283g) obj);
        }
    }

    private static <T> float q(T t10, long j10) {
        return o0.v(t10, j10);
    }

    private <UT, UB> void q0(l0<UT, UB> l0Var, T t10, r0 r0Var) throws IOException {
        l0Var.t(l0Var.g(t10), r0Var);
    }

    private C2300y.e r(int i10) {
        return (C2300y.e) this.f18064b[((i10 / 3) * 2) + 1];
    }

    private Object s(int i10) {
        return this.f18064b[(i10 / 3) * 2];
    }

    private f0 t(int i10) {
        int i11 = (i10 / 3) * 2;
        f0 f0Var = (f0) this.f18064b[i11];
        if (f0Var != null) {
            return f0Var;
        }
        f0<T> f0VarC = b0.a().c((Class) this.f18064b[i11 + 1]);
        this.f18064b[i11] = f0VarC;
        return f0VarC;
    }

    private <UT, UB> int u(l0<UT, UB> l0Var, T t10) {
        return l0Var.h(l0Var.g(t10));
    }

    private static <T> int v(T t10, long j10) {
        return o0.w(t10, j10);
    }

    private static boolean w(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean x(T t10, int i10) {
        int iZ = Z(i10);
        long j10 = 1048575 & iZ;
        if (j10 != 1048575) {
            return ((1 << (iZ >>> 20)) & o0.w(t10, j10)) != 0;
        }
        int iL0 = l0(i10);
        long jS = S(iL0);
        switch (k0(iL0)) {
            case 0:
                return Double.doubleToRawLongBits(o0.u(t10, jS)) != 0;
            case 1:
                return Float.floatToRawIntBits(o0.v(t10, jS)) != 0;
            case 2:
                return o0.x(t10, jS) != 0;
            case 3:
                return o0.x(t10, jS) != 0;
            case 4:
                return o0.w(t10, jS) != 0;
            case 5:
                return o0.x(t10, jS) != 0;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return o0.w(t10, jS) != 0;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return o0.p(t10, jS);
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                Object objZ = o0.z(t10, jS);
                if (objZ instanceof String) {
                    return !((String) objZ).isEmpty();
                }
                if (objZ instanceof AbstractC2283g) {
                    return !AbstractC2283g.f18110b.equals(objZ);
                }
                throw new IllegalArgumentException();
            case 9:
                return o0.z(t10, jS) != null;
            case 10:
                return !AbstractC2283g.f18110b.equals(o0.z(t10, jS));
            case 11:
                return o0.w(t10, jS) != 0;
            case 12:
                return o0.w(t10, jS) != 0;
            case 13:
                return o0.w(t10, jS) != 0;
            case 14:
                return o0.x(t10, jS) != 0;
            case 15:
                return o0.w(t10, jS) != 0;
            case 16:
                return o0.x(t10, jS) != 0;
            case 17:
                return o0.z(t10, jS) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean y(T t10, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return x(t10, i10);
        }
        return (i12 & i13) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean z(Object obj, int i10, f0 f0Var) {
        return f0Var.d(o0.z(obj, S(i10)));
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void a(T t10, T t11) {
        l(t10);
        t11.getClass();
        for (int i10 = 0; i10 < this.f18063a.length; i10 += 3) {
            L(t10, t11, i10);
        }
        h0.G(this.f18077o, t10, t11);
        if (this.f18068f) {
            h0.E(this.f18078p, t10, t11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void b(T t10, e0 e0Var, C2290n c2290n) throws IOException {
        c2290n.getClass();
        l(t10);
        H(this.f18077o, this.f18078p, t10, e0Var, c2290n);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.f0
    public void c(T t10) {
        if (C(t10)) {
            if (t10 instanceof AbstractC2298w) {
                AbstractC2298w abstractC2298w = (AbstractC2298w) t10;
                abstractC2298w.n();
                abstractC2298w.m();
                abstractC2298w.D();
            }
            int length = this.f18063a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iL0 = l0(i10);
                long jS = S(iL0);
                int iK0 = k0(iL0);
                if (iK0 != 9) {
                    if (iK0 != 60 && iK0 != 68) {
                        switch (iK0) {
                            case 17:
                                if (x(t10, i10)) {
                                    t(i10).c(f18062s.getObject(t10, jS));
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
                                this.f18076n.a(t10, jS);
                                break;
                            case 50:
                                Unsafe unsafe = f18062s;
                                Object object = unsafe.getObject(t10, jS);
                                if (object != null) {
                                    unsafe.putObject(t10, jS, this.f18079q.f(object));
                                }
                                break;
                        }
                    } else if (E(t10, R(i10), i10)) {
                        t(i10).c(f18062s.getObject(t10, jS));
                    }
                } else if (x(t10, i10)) {
                    t(i10).c(f18062s.getObject(t10, jS));
                }
            }
            this.f18077o.j(t10);
            if (this.f18068f) {
                this.f18078p.f(t10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.f0
    public final boolean d(T t10) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f18073k) {
            int i15 = this.f18072j[i13];
            int iR = this.R(i15);
            int iL0 = this.l0(i15);
            int i16 = this.f18063a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f18062s.getInt(t10, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            T<T> t11 = this;
            T t12 = t10;
            if (F(iL0) && !t11.y(t12, i15, i10, i11, i18)) {
                return false;
            }
            int iK0 = k0(iL0);
            if (iK0 == 9 || iK0 == 17) {
                if (t11.y(t12, i15, i10, i11, i18) && !z(t12, iL0, t11.t(i15))) {
                    return false;
                }
            } else if (iK0 == 27) {
                if (!t11.A(t12, iL0, i15)) {
                    return false;
                }
            } else if (iK0 == 60 || iK0 == 68) {
                if (t11.E(t12, iR, i15) && !z(t12, iL0, t11.t(i15))) {
                    return false;
                }
            } else if (iK0 != 49) {
                if (iK0 == 50 && !t11.B(t12, iL0, i15)) {
                    return false;
                }
            } else if (!t11.A(t12, iL0, i15)) {
                return false;
            }
            i13++;
            this = t11;
            t10 = t12;
            i12 = i10;
            i14 = i11;
        }
        T<T> t13 = this;
        return !t13.f18068f || t13.f18078p.c(t10).p();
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
    public int e(T t10) {
        int i10;
        int i11;
        int iQ;
        int iX;
        int i12;
        int iU;
        int iW;
        T<T> t11 = this;
        T t12 = t10;
        Unsafe unsafe = f18062s;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1048575;
        while (i14 < t11.f18063a.length) {
            int iL0 = t11.l0(i14);
            int iK0 = k0(iL0);
            int iR = t11.R(i14);
            int i18 = t11.f18063a[i14 + 2];
            int i19 = i18 & i13;
            if (iK0 <= 17) {
                if (i19 != i17) {
                    i15 = i19 == i13 ? 0 : unsafe.getInt(t12, i19);
                    i17 = i19;
                }
                i10 = 1 << (i18 >>> 20);
            } else {
                i10 = 0;
            }
            int i20 = i16;
            long jS = S(iL0);
            if (iK0 < EnumC2295t.f18282Z.a() || iK0 > EnumC2295t.f18311u0.a()) {
                i19 = 0;
            }
            switch (iK0) {
                case 0:
                    if (!t11.y(t12, i14, i17, i15, i10)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.i(iR, 0.0d);
                        i16 = i20 + i11;
                    }
                    break;
                case 1:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iQ = CodedOutputStream.q(iR, 0.0f);
                        i16 = i20 + iQ;
                        t11 = this;
                        t12 = t10;
                    }
                    t11 = this;
                    t12 = t10;
                    i16 = i20;
                    break;
                case 2:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.x(iR, unsafe.getLong(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 3:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.X(iR, unsafe.getLong(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 4:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.v(iR, unsafe.getInt(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 5:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iQ = CodedOutputStream.o(iR, 0L);
                        i16 = i20 + iQ;
                        t11 = this;
                        t12 = t10;
                    }
                    t11 = this;
                    t12 = t10;
                    i16 = i20;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iQ = CodedOutputStream.m(iR, 0);
                        i16 = i20 + iQ;
                        t11 = this;
                        t12 = t10;
                    }
                    t11 = this;
                    t12 = t10;
                    i16 = i20;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iQ = CodedOutputStream.d(iR, true);
                        i16 = i20 + iQ;
                        t11 = this;
                        t12 = t10;
                    }
                    t11 = this;
                    t12 = t10;
                    i16 = i20;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        Object object = unsafe.getObject(t12, jS);
                        iX = object instanceof AbstractC2283g ? CodedOutputStream.g(iR, (AbstractC2283g) object) : CodedOutputStream.S(iR, (String) object);
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 9:
                    if (!t11.y(t12, i14, i17, i15, i10)) {
                        i16 = i20;
                    } else {
                        i11 = h0.o(iR, unsafe.getObject(t12, jS), t11.t(i14));
                        i16 = i20 + i11;
                    }
                    break;
                case 10:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.g(iR, (AbstractC2283g) unsafe.getObject(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 11:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.V(iR, unsafe.getInt(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 12:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.k(iR, unsafe.getInt(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 13:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iQ = CodedOutputStream.K(iR, 0);
                        i16 = i20 + iQ;
                        t11 = this;
                        t12 = t10;
                    }
                    t11 = this;
                    t12 = t10;
                    i16 = i20;
                    break;
                case 14:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iQ = CodedOutputStream.M(iR, 0L);
                        i16 = i20 + iQ;
                        t11 = this;
                        t12 = t10;
                    }
                    t11 = this;
                    t12 = t10;
                    i16 = i20;
                    break;
                case 15:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.O(iR, unsafe.getInt(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 16:
                    if (t11.y(t12, i14, i17, i15, i10)) {
                        iX = CodedOutputStream.Q(iR, unsafe.getLong(t12, jS));
                        i16 = i20 + iX;
                        t11 = this;
                    }
                    t11 = this;
                    i16 = i20;
                    break;
                case 17:
                    if (!t11.y(t12, i14, i17, i15, i10)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.s(iR, (P) unsafe.getObject(t12, jS), t11.t(i14));
                        i16 = i20 + i11;
                    }
                    break;
                case 18:
                    i11 = h0.h(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 19:
                    i11 = h0.f(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 20:
                    i11 = h0.m(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 21:
                    i11 = h0.x(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 22:
                    i11 = h0.k(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 23:
                    i11 = h0.h(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 24:
                    i11 = h0.f(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 25:
                    i11 = h0.a(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 26:
                    i11 = h0.u(iR, (List) unsafe.getObject(t12, jS));
                    i16 = i20 + i11;
                    break;
                case 27:
                    i11 = h0.p(iR, (List) unsafe.getObject(t12, jS), t11.t(i14));
                    i16 = i20 + i11;
                    break;
                case 28:
                    i11 = h0.c(iR, (List) unsafe.getObject(t12, jS));
                    i16 = i20 + i11;
                    break;
                case 29:
                    i11 = h0.v(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 30:
                    i11 = h0.d(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 31:
                    i11 = h0.f(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 32:
                    i11 = h0.h(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 33:
                    i11 = h0.q(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 34:
                    i11 = h0.s(iR, (List) unsafe.getObject(t12, jS), false);
                    i16 = i20 + i11;
                    break;
                case 35:
                    i12 = h0.i((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 36:
                    i12 = h0.g((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 37:
                    i12 = h0.n((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 38:
                    i12 = h0.y((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 39:
                    i12 = h0.l((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 40:
                    i12 = h0.i((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 41:
                    i12 = h0.g((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 42:
                    i12 = h0.b((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 43:
                    i12 = h0.w((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 44:
                    i12 = h0.e((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 45:
                    i12 = h0.g((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 46:
                    i12 = h0.i((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 47:
                    i12 = h0.r((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 48:
                    i12 = h0.t((List) unsafe.getObject(t12, jS));
                    if (i12 <= 0) {
                        i16 = i20;
                    } else {
                        if (t11.f18071i) {
                            unsafe.putInt(t12, i19, i12);
                        }
                        iU = CodedOutputStream.U(iR);
                        iW = CodedOutputStream.W(i12);
                        i16 = i20 + iU + iW + i12;
                    }
                    break;
                case 49:
                    i11 = h0.j(iR, (List) unsafe.getObject(t12, jS), t11.t(i14));
                    i16 = i20 + i11;
                    break;
                case 50:
                    i11 = t11.f18079q.g(iR, unsafe.getObject(t12, jS), t11.s(i14));
                    i16 = i20 + i11;
                    break;
                case 51:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.i(iR, 0.0d);
                        i16 = i20 + i11;
                    }
                    break;
                case 52:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.q(iR, 0.0f);
                        i16 = i20 + i11;
                    }
                    break;
                case 53:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.x(iR, X(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 54:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.X(iR, X(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 55:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.v(iR, W(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 56:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.o(iR, 0L);
                        i16 = i20 + i11;
                    }
                    break;
                case 57:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.m(iR, 0);
                        i16 = i20 + i11;
                    }
                    break;
                case 58:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.d(iR, true);
                        i16 = i20 + i11;
                    }
                    break;
                case 59:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        Object object2 = unsafe.getObject(t12, jS);
                        i11 = object2 instanceof AbstractC2283g ? CodedOutputStream.g(iR, (AbstractC2283g) object2) : CodedOutputStream.S(iR, (String) object2);
                        i16 = i20 + i11;
                    }
                    break;
                case 60:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = h0.o(iR, unsafe.getObject(t12, jS), t11.t(i14));
                        i16 = i20 + i11;
                    }
                    break;
                case 61:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.g(iR, (AbstractC2283g) unsafe.getObject(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 62:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.V(iR, W(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 63:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.k(iR, W(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 64:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.K(iR, 0);
                        i16 = i20 + i11;
                    }
                    break;
                case 65:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.M(iR, 0L);
                        i16 = i20 + i11;
                    }
                    break;
                case 66:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.O(iR, W(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 67:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.Q(iR, X(t12, jS));
                        i16 = i20 + i11;
                    }
                    break;
                case 68:
                    if (!t11.E(t12, iR, i14)) {
                        i16 = i20;
                    } else {
                        i11 = CodedOutputStream.s(iR, (P) unsafe.getObject(t12, jS), t11.t(i14));
                        i16 = i20 + i11;
                    }
                    break;
                default:
                    i16 = i20;
                    break;
            }
            i14 += 3;
            i13 = 1048575;
        }
        int iU2 = i16 + t11.u(t11.f18077o, t12);
        return t11.f18068f ? iU2 + t11.f18078p.c(t12).l() : iU2;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public T f() {
        return (T) this.f18075m.a(this.f18067e);
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public int g(T t10) {
        int i10;
        int iF;
        int length = this.f18063a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iL0 = l0(i12);
            int iR = R(i12);
            long jS = S(iL0);
            int iHashCode = 37;
            switch (k0(iL0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = C2300y.f(Double.doubleToLongBits(o0.u(t10, jS)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(o0.v(t10, jS));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = C2300y.f(o0.x(t10, jS));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = C2300y.f(o0.x(t10, jS));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = o0.w(t10, jS);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = C2300y.f(o0.x(t10, jS));
                    i11 = i10 + iF;
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    i10 = i11 * 53;
                    iF = o0.w(t10, jS);
                    i11 = i10 + iF;
                    break;
                case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    i10 = i11 * 53;
                    iF = C2300y.c(o0.p(t10, jS));
                    i11 = i10 + iF;
                    break;
                case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    i10 = i11 * 53;
                    iF = ((String) o0.z(t10, jS)).hashCode();
                    i11 = i10 + iF;
                    break;
                case 9:
                    Object objZ = o0.z(t10, jS);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iF = o0.z(t10, jS).hashCode();
                    i11 = i10 + iF;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iF = o0.w(t10, jS);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = o0.w(t10, jS);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = o0.w(t10, jS);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = C2300y.f(o0.x(t10, jS));
                    i11 = i10 + iF;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iF = o0.w(t10, jS);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = C2300y.f(o0.x(t10, jS));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objZ2 = o0.z(t10, jS);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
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
                    i10 = i11 * 53;
                    iF = o0.z(t10, jS).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = o0.z(t10, jS).hashCode();
                    i11 = i10 + iF;
                    break;
                case 51:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.f(Double.doubleToLongBits(U(t10, jS)));
                        i11 = i10 + iF;
                    }
                    break;
                case 52:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = Float.floatToIntBits(V(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 53:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.f(X(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 54:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.f(X(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 55:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = W(t10, jS);
                        i11 = i10 + iF;
                    }
                    break;
                case 56:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.f(X(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 57:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = W(t10, jS);
                        i11 = i10 + iF;
                    }
                    break;
                case 58:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.c(T(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 59:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = ((String) o0.z(t10, jS)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = o0.z(t10, jS).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = o0.z(t10, jS).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 62:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = W(t10, jS);
                        i11 = i10 + iF;
                    }
                    break;
                case 63:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = W(t10, jS);
                        i11 = i10 + iF;
                    }
                    break;
                case 64:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = W(t10, jS);
                        i11 = i10 + iF;
                    }
                    break;
                case 65:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.f(X(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 66:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = W(t10, jS);
                        i11 = i10 + iF;
                    }
                    break;
                case 67:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = C2300y.f(X(t10, jS));
                        i11 = i10 + iF;
                    }
                    break;
                case 68:
                    if (E(t10, iR, i12)) {
                        i10 = i11 * 53;
                        iF = o0.z(t10, jS).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f18077o.g(t10).hashCode();
        return this.f18068f ? (iHashCode2 * 53) + this.f18078p.c(t10).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public void h(T t10, r0 r0Var) throws IOException {
        if (r0Var.y() == r0.a.DESCENDING) {
            n0(t10, r0Var);
        } else {
            m0(t10, r0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f0
    public boolean i(T t10, T t11) {
        int length = this.f18063a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!n(t10, t11, i10)) {
                return false;
            }
        }
        if (!this.f18077o.g(t10).equals(this.f18077o.g(t11))) {
            return false;
        }
        if (this.f18068f) {
            return this.f18078p.c(t10).equals(this.f18078p.c(t11));
        }
        return true;
    }
}
