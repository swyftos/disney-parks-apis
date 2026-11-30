package androidx.datastore.preferences.protobuf;

import androidx.camera.core.impl.ImageFormatConstants;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class u0<T> implements g1<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f7867r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f7868s = q1.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f7869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f7870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r0 f7873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f7875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b1 f7876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f7877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f7878j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f7879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final w0 f7881m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f0 f7882n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final n1<?, ?> f7883o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p<?> f7884p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m0 f7885q;

    private u0(int[] iArr, Object[] objArr, int i6, int i7, r0 r0Var, b1 b1Var, boolean z6, int[] iArr2, int i8, int i9, w0 w0Var, f0 f0Var, n1<?, ?> n1Var, p<?> pVar, m0 m0Var) {
        this.f7869a = iArr;
        this.f7870b = objArr;
        this.f7871c = i6;
        this.f7872d = i7;
        this.f7875g = r0Var instanceof x;
        this.f7876h = b1Var;
        this.f7874f = pVar != null && pVar.e(r0Var);
        this.f7877i = z6;
        this.f7878j = iArr2;
        this.f7879k = i8;
        this.f7880l = i9;
        this.f7881m = w0Var;
        this.f7882n = f0Var;
        this.f7883o = n1Var;
        this.f7884p = pVar;
        this.f7873e = r0Var;
        this.f7885q = m0Var;
    }

    private boolean A(T t6, T t7, int i6) {
        long jW = W(i6) & 1048575;
        return q1.w(t6, jW) == q1.w(t7, jW);
    }

    private boolean B(T t6, int i6, int i7) {
        return q1.w(t6, (long) (W(i7) & 1048575)) == i6;
    }

    private static boolean C(int i6) {
        return (i6 & 268435456) != 0;
    }

    private static <T> long D(T t6, long j6) {
        return q1.x(t6, j6);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private <UT, UB, ET extends androidx.datastore.preferences.protobuf.t.b<ET>> void E(androidx.datastore.preferences.protobuf.n1<UT, UB> r18, androidx.datastore.preferences.protobuf.p<ET> r19, T r20, androidx.datastore.preferences.protobuf.f1 r21, androidx.datastore.preferences.protobuf.o r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.u0.E(androidx.datastore.preferences.protobuf.n1, androidx.datastore.preferences.protobuf.p, java.lang.Object, androidx.datastore.preferences.protobuf.f1, androidx.datastore.preferences.protobuf.o):void");
    }

    private final <K, V> void F(Object obj, int i6, Object obj2, o oVar, f1 f1Var) throws IOException {
        long jP = P(i0(i6));
        Object objZ = q1.z(obj, jP);
        if (objZ == null) {
            objZ = this.f7885q.f(obj2);
            q1.O(obj, jP, objZ);
        } else if (this.f7885q.h(objZ)) {
            Object objF = this.f7885q.f(obj2);
            this.f7885q.a(objF, objZ);
            q1.O(obj, jP, objF);
            objZ = objF;
        }
        f1Var.M(this.f7885q.e(objZ), this.f7885q.b(obj2), oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void G(T t6, T t7, int i6) {
        if (u(t7, i6)) {
            long jP = P(i0(i6));
            Unsafe unsafe = f7868s;
            Object object = unsafe.getObject(t7, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + O(i6) + " is present but null: " + t7);
            }
            g1 g1VarQ = q(i6);
            if (!u(t6, i6)) {
                if (z(object)) {
                    Object objNewInstance = g1VarQ.newInstance();
                    g1VarQ.a(objNewInstance, object);
                    unsafe.putObject(t6, jP, objNewInstance);
                } else {
                    unsafe.putObject(t6, jP, object);
                }
                c0(t6, i6);
                return;
            }
            Object object2 = unsafe.getObject(t6, jP);
            if (!z(object2)) {
                Object objNewInstance2 = g1VarQ.newInstance();
                g1VarQ.a(objNewInstance2, object2);
                unsafe.putObject(t6, jP, objNewInstance2);
                object2 = objNewInstance2;
            }
            g1VarQ.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H(T t6, T t7, int i6) {
        int iO = O(i6);
        if (B(t7, iO, i6)) {
            long jP = P(i0(i6));
            Unsafe unsafe = f7868s;
            Object object = unsafe.getObject(t7, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + O(i6) + " is present but null: " + t7);
            }
            g1 g1VarQ = q(i6);
            if (!B(t6, iO, i6)) {
                if (z(object)) {
                    Object objNewInstance = g1VarQ.newInstance();
                    g1VarQ.a(objNewInstance, object);
                    unsafe.putObject(t6, jP, objNewInstance);
                } else {
                    unsafe.putObject(t6, jP, object);
                }
                d0(t6, iO, i6);
                return;
            }
            Object object2 = unsafe.getObject(t6, jP);
            if (!z(object2)) {
                Object objNewInstance2 = g1VarQ.newInstance();
                g1VarQ.a(objNewInstance2, object2);
                unsafe.putObject(t6, jP, objNewInstance2);
                object2 = objNewInstance2;
            }
            g1VarQ.a(object2, object);
        }
    }

    private void I(T t6, T t7, int i6) {
        int iI0 = i0(i6);
        long jP = P(iI0);
        int iO = O(i6);
        switch (h0(iI0)) {
            case 0:
                if (u(t7, i6)) {
                    q1.K(t6, jP, q1.u(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 1:
                if (u(t7, i6)) {
                    q1.L(t6, jP, q1.v(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 2:
                if (u(t7, i6)) {
                    q1.N(t6, jP, q1.x(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 3:
                if (u(t7, i6)) {
                    q1.N(t6, jP, q1.x(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 4:
                if (u(t7, i6)) {
                    q1.M(t6, jP, q1.w(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 5:
                if (u(t7, i6)) {
                    q1.N(t6, jP, q1.x(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 6:
                if (u(t7, i6)) {
                    q1.M(t6, jP, q1.w(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 7:
                if (u(t7, i6)) {
                    q1.E(t6, jP, q1.p(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 8:
                if (u(t7, i6)) {
                    q1.O(t6, jP, q1.z(t7, jP));
                    c0(t6, i6);
                }
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                G(t6, t7, i6);
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                if (u(t7, i6)) {
                    q1.O(t6, jP, q1.z(t7, jP));
                    c0(t6, i6);
                }
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                if (u(t7, i6)) {
                    q1.M(t6, jP, q1.w(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 12:
                if (u(t7, i6)) {
                    q1.M(t6, jP, q1.w(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 13:
                if (u(t7, i6)) {
                    q1.M(t6, jP, q1.w(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 14:
                if (u(t7, i6)) {
                    q1.N(t6, jP, q1.x(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 15:
                if (u(t7, i6)) {
                    q1.M(t6, jP, q1.w(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 16:
                if (u(t7, i6)) {
                    q1.N(t6, jP, q1.x(t7, jP));
                    c0(t6, i6);
                }
                break;
            case 17:
                G(t6, t7, i6);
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
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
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
                this.f7882n.a(t6, t7, jP);
                break;
            case 50:
                i1.F(this.f7885q, t6, t7, jP);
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
                if (B(t7, iO, i6)) {
                    q1.O(t6, jP, q1.z(t7, jP));
                    d0(t6, iO, i6);
                }
                break;
            case 60:
                H(t6, t7, i6);
                break;
            case 61:
            case BDLocation.TypeCriteriaException /* 62 */:
            case BDLocation.TypeNetWorkException /* 63 */:
            case 64:
            case BDLocation.TypeCacheLocation /* 65 */:
            case BDLocation.TypeOffLineLocation /* 66 */:
            case BDLocation.TypeOffLineLocationFail /* 67 */:
                if (B(t7, iO, i6)) {
                    q1.O(t6, jP, q1.z(t7, jP));
                    d0(t6, iO, i6);
                }
                break;
            case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                H(t6, t7, i6);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object J(T t6, int i6) {
        g1 g1VarQ = q(i6);
        long jP = P(i0(i6));
        if (!u(t6, i6)) {
            return g1VarQ.newInstance();
        }
        Object object = f7868s.getObject(t6, jP);
        if (z(object)) {
            return object;
        }
        Object objNewInstance = g1VarQ.newInstance();
        if (object != null) {
            g1VarQ.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object K(T t6, int i6, int i7) {
        g1 g1VarQ = q(i7);
        if (!B(t6, i6, i7)) {
            return g1VarQ.newInstance();
        }
        Object object = f7868s.getObject(t6, P(i0(i7)));
        if (z(object)) {
            return object;
        }
        Object objNewInstance = g1VarQ.newInstance();
        if (object != null) {
            g1VarQ.a(objNewInstance, object);
        }
        return objNewInstance;
    }

    static <T> u0<T> L(Class<T> cls, p0 p0Var, w0 w0Var, f0 f0Var, n1<?, ?> n1Var, p<?> pVar, m0 m0Var) {
        return p0Var instanceof e1 ? N((e1) p0Var, w0Var, f0Var, n1Var, pVar, m0Var) : M((k1) p0Var, w0Var, f0Var, n1Var, pVar, m0Var);
    }

    static <T> u0<T> M(k1 k1Var, w0 w0Var, f0 f0Var, n1<?, ?> n1Var, p<?> pVar, m0 m0Var) {
        s[] sVarArrE = k1Var.e();
        if (sVarArrE.length != 0) {
            s sVar = sVarArrE[0];
            throw null;
        }
        int length = sVarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (sVarArrE.length > 0) {
            s sVar2 = sVarArrE[0];
            throw null;
        }
        int[] iArrD = k1Var.d();
        if (iArrD == null) {
            iArrD = f7867r;
        }
        if (sVarArrE.length > 0) {
            s sVar3 = sVarArrE[0];
            throw null;
        }
        int[] iArr2 = f7867r;
        int[] iArr3 = f7867r;
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new u0<>(iArr, objArr, 0, 0, k1Var.b(), k1Var.c(), true, iArr4, iArrD.length, iArrD.length + iArr2.length, w0Var, f0Var, n1Var, pVar, m0Var);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    static <T> u0<T> N(e1 e1Var, w0 w0Var, f0 f0Var, n1<?, ?> n1Var, p<?> pVar, m0 m0Var) {
        int i6;
        int iCharAt;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        char cCharAt5;
        int i18;
        char cCharAt6;
        int i19;
        char cCharAt7;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int iObjectFieldOffset3;
        int i27;
        Field fieldB0;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldB1;
        int i31;
        Object obj2;
        Field fieldB2;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        int i35;
        char cCharAt13;
        String strE = e1Var.e();
        int length = strE.length();
        char c7 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i6 = i36 + 1;
                if (strE.charAt(i36) < 55296) {
                    break;
                }
                i36 = i6;
            }
        } else {
            i6 = 1;
        }
        int i37 = i6 + 1;
        int iCharAt2 = strE.charAt(i6);
        if (iCharAt2 >= 55296) {
            int i38 = iCharAt2 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt13 = strE.charAt(i37);
                if (cCharAt13 < 55296) {
                    break;
                }
                i38 |= (cCharAt13 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt2 = i38 | (cCharAt13 << i39);
            i37 = i35;
        }
        if (iCharAt2 == 0) {
            i9 = 0;
            iCharAt = 0;
            i8 = 0;
            i12 = 0;
            i7 = 0;
            i11 = 0;
            iArr = f7867r;
            i10 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt3 = strE.charAt(i37);
            if (iCharAt3 >= 55296) {
                int i41 = iCharAt3 & 8191;
                int i42 = 13;
                while (true) {
                    i20 = i40 + 1;
                    cCharAt8 = strE.charAt(i40);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt8 & 8191) << i42;
                    i42 += 13;
                    i40 = i20;
                }
                iCharAt3 = i41 | (cCharAt8 << i42);
                i40 = i20;
            }
            int i43 = i40 + 1;
            int iCharAt4 = strE.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i19 = i43 + 1;
                    cCharAt7 = strE.charAt(i43);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt7 & 8191) << i45;
                    i45 += 13;
                    i43 = i19;
                }
                iCharAt4 = i44 | (cCharAt7 << i45);
                i43 = i19;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strE.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i18 = i46 + 1;
                    cCharAt6 = strE.charAt(i46);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt6 & 8191) << i48;
                    i48 += 13;
                    i46 = i18;
                }
                iCharAt5 = i47 | (cCharAt6 << i48);
                i46 = i18;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strE.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i17 = i49 + 1;
                    cCharAt5 = strE.charAt(i49);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt5 & 8191) << i51;
                    i51 += 13;
                    i49 = i17;
                }
                iCharAt6 = i50 | (cCharAt5 << i51);
                i49 = i17;
            }
            int i52 = i49 + 1;
            iCharAt = strE.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i16 = i52 + 1;
                    cCharAt4 = strE.charAt(i52);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt4 & 8191) << i54;
                    i54 += 13;
                    i52 = i16;
                }
                iCharAt = i53 | (cCharAt4 << i54);
                i52 = i16;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strE.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i15 = i55 + 1;
                    cCharAt3 = strE.charAt(i55);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt3 & 8191) << i57;
                    i57 += 13;
                    i55 = i15;
                }
                iCharAt7 = i56 | (cCharAt3 << i57);
                i55 = i15;
            }
            int i58 = i55 + 1;
            int iCharAt8 = strE.charAt(i55);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i14 = i58 + 1;
                    cCharAt2 = strE.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt2 & 8191) << i60;
                    i60 += 13;
                    i58 = i14;
                }
                iCharAt8 = i59 | (cCharAt2 << i60);
                i58 = i14;
            }
            int i61 = i58 + 1;
            int iCharAt9 = strE.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i62 = iCharAt9 & 8191;
                int i63 = 13;
                while (true) {
                    i13 = i61 + 1;
                    cCharAt = strE.charAt(i61);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i62 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i61 = i13;
                }
                iCharAt9 = i62 | (cCharAt << i63);
                i61 = i13;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i7 = (iCharAt3 * 2) + iCharAt4;
            int i64 = iCharAt7;
            i8 = iCharAt5;
            i9 = i64;
            i10 = iCharAt3;
            iArr = iArr2;
            i11 = iCharAt9;
            i37 = i61;
            i12 = iCharAt6;
        }
        Unsafe unsafe = f7868s;
        Object[] objArrD = e1Var.d();
        Class<?> cls = e1Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i65 = i11 + i9;
        int i66 = i65;
        int i67 = i11;
        int i68 = 0;
        int i69 = 0;
        while (i37 < length) {
            int i70 = i37 + 1;
            int iCharAt10 = strE.charAt(i37);
            if (iCharAt10 >= c7) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i34 = i72 + 1;
                    cCharAt12 = strE.charAt(i72);
                    if (cCharAt12 < c7) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i34;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i21 = i34;
            } else {
                i21 = i70;
            }
            int i74 = i21 + 1;
            int iCharAt11 = strE.charAt(i21);
            if (iCharAt11 >= c7) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i33 = i76 + 1;
                    cCharAt11 = strE.charAt(i76);
                    if (cCharAt11 < c7) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i33;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i22 = i33;
            } else {
                i22 = i74;
            }
            int i78 = iCharAt11 & 255;
            int i79 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int[] iArr4 = iArr3;
            if (i78 >= 51) {
                int i80 = i22 + 1;
                int iCharAt12 = strE.charAt(i22);
                char c8 = 55296;
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = 13;
                    while (true) {
                        i32 = i80 + 1;
                        cCharAt10 = strE.charAt(i80);
                        if (cCharAt10 < c8) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i80 = i32;
                        c8 = 55296;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i82);
                    i80 = i32;
                }
                int i83 = i78 - 51;
                int i84 = i80;
                if (i83 == 9 || i83 == 17) {
                    i29 = i7 + 1;
                    objArr[((i69 / 3) * 2) + 1] = objArrD[i7];
                } else {
                    if (i83 == 12 && (e1Var.c().equals(b1.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i29 = i7 + 1;
                        objArr[((i69 / 3) * 2) + 1] = objArrD[i7];
                    }
                    i30 = iCharAt12 * 2;
                    obj = objArrD[i30];
                    if (obj instanceof Field) {
                        fieldB1 = (Field) obj;
                    } else {
                        fieldB1 = b0(cls, (String) obj);
                        objArrD[i30] = fieldB1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldB1);
                    i31 = i30 + 1;
                    obj2 = objArrD[i31];
                    if (obj2 instanceof Field) {
                        fieldB2 = (Field) obj2;
                    } else {
                        fieldB2 = b0(cls, (String) obj2);
                        objArrD[i31] = fieldB2;
                    }
                    strE = strE;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldB2);
                    i27 = iObjectFieldOffset4;
                    i26 = 0;
                    i23 = iCharAt10;
                    i37 = i84;
                }
                i7 = i29;
                i30 = iCharAt12 * 2;
                obj = objArrD[i30];
                if (obj instanceof Field) {
                    fieldB1 = (Field) obj;
                } else {
                    fieldB1 = b0(cls, (String) obj);
                    objArrD[i30] = fieldB1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldB1);
                i31 = i30 + 1;
                obj2 = objArrD[i31];
                if (obj2 instanceof Field) {
                    fieldB2 = (Field) obj2;
                } else {
                    fieldB2 = b0(cls, (String) obj2);
                    objArrD[i31] = fieldB2;
                }
                strE = strE;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldB2);
                i27 = iObjectFieldOffset5;
                i26 = 0;
                i23 = iCharAt10;
                i37 = i84;
            } else {
                int i85 = i7 + 1;
                Field fieldB3 = b0(cls, (String) objArrD[i7]);
                if (i78 == 9 || i78 == 17) {
                    i23 = iCharAt10;
                    objArr[((i69 / 3) * 2) + 1] = fieldB3.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i23 = iCharAt10;
                        i28 = i7 + 2;
                        objArr[((i69 / 3) * 2) + 1] = objArrD[i85];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i23 = iCharAt10;
                        if (e1Var.c() == b1.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i28 = i7 + 2;
                            objArr[((i69 / 3) * 2) + 1] = objArrD[i85];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldB3);
                        if ((iCharAt11 & 4096) != 0 || i78 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i25 = i22;
                            i26 = 0;
                        } else {
                            int i86 = i22 + 1;
                            int iCharAt13 = strE.charAt(i22);
                            if (iCharAt13 >= 55296) {
                                int i87 = iCharAt13 & 8191;
                                int i88 = 13;
                                while (true) {
                                    i25 = i86 + 1;
                                    cCharAt9 = strE.charAt(i86);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i87 |= (cCharAt9 & 8191) << i88;
                                    i88 += 13;
                                    i86 = i25;
                                }
                                iCharAt13 = i87 | (cCharAt9 << i88);
                            } else {
                                i25 = i86;
                            }
                            int i89 = (i10 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i89];
                            if (obj3 instanceof Field) {
                                fieldB0 = (Field) obj3;
                            } else {
                                fieldB0 = b0(cls, (String) obj3);
                                objArrD[i89] = fieldB0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldB0);
                            i26 = iCharAt13 % 32;
                        }
                        int i90 = iObjectFieldOffset2;
                        if (i78 >= 18 && i78 <= 49) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                        iObjectFieldOffset3 = i90;
                        i27 = iObjectFieldOffset;
                        i7 = i24;
                        i37 = i25;
                    } else {
                        if (i78 == 50) {
                            int i91 = i67 + 1;
                            iArr[i67] = i69;
                            int i92 = (i69 / 3) * 2;
                            int i93 = i7 + 2;
                            objArr[i92] = objArrD[i85];
                            if ((iCharAt11 & 2048) != 0) {
                                i24 = i7 + 3;
                                objArr[i92 + 1] = objArrD[i93];
                                i23 = iCharAt10;
                                i67 = i91;
                            } else {
                                i24 = i93;
                                i67 = i91;
                                i23 = iCharAt10;
                            }
                        } else {
                            i23 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldB3);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i25 = i22;
                            i26 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i25 = i22;
                            i26 = 0;
                        }
                        int i94 = iObjectFieldOffset2;
                        if (i78 >= 18) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                        iObjectFieldOffset3 = i94;
                        i27 = iObjectFieldOffset;
                        i7 = i24;
                        i37 = i25;
                    }
                    i24 = i28;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldB3);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i22;
                        i26 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i22;
                        i26 = 0;
                    }
                    int i95 = iObjectFieldOffset2;
                    if (i78 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                    iObjectFieldOffset3 = i95;
                    i27 = iObjectFieldOffset;
                    i7 = i24;
                    i37 = i25;
                }
                i24 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldB3);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i22;
                    i26 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i22;
                    i26 = 0;
                }
                int i96 = iObjectFieldOffset2;
                if (i78 >= 18) {
                    iArr[i66] = iObjectFieldOffset;
                    i66++;
                }
                iObjectFieldOffset3 = i96;
                i27 = iObjectFieldOffset;
                i7 = i24;
                i37 = i25;
            }
            int i97 = i69 + 1;
            iArr4[i69] = i23;
            int i98 = i69 + 2;
            int i99 = iObjectFieldOffset3;
            iArr4[i97] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i78 << 20) | i27;
            i69 += 3;
            iArr4[i98] = (i26 << 20) | i99;
            length = i79;
            iArr3 = iArr4;
            strE = strE;
            c7 = 55296;
        }
        return new u0<>(iArr3, objArr, i8, i12, e1Var.b(), e1Var.c(), false, iArr, i11, i65, w0Var, f0Var, n1Var, pVar, m0Var);
    }

    private int O(int i6) {
        return this.f7869a[i6];
    }

    private static long P(int i6) {
        return i6 & 1048575;
    }

    private static <T> boolean Q(T t6, long j6) {
        return ((Boolean) q1.z(t6, j6)).booleanValue();
    }

    private static <T> double R(T t6, long j6) {
        return ((Double) q1.z(t6, j6)).doubleValue();
    }

    private static <T> float S(T t6, long j6) {
        return ((Float) q1.z(t6, j6)).floatValue();
    }

    private static <T> int T(T t6, long j6) {
        return ((Integer) q1.z(t6, j6)).intValue();
    }

    private static <T> long U(T t6, long j6) {
        return ((Long) q1.z(t6, j6)).longValue();
    }

    private int V(int i6) {
        if (i6 < this.f7871c || i6 > this.f7872d) {
            return -1;
        }
        return e0(i6, 0);
    }

    private int W(int i6) {
        return this.f7869a[i6 + 2];
    }

    private <E> void X(Object obj, long j6, f1 f1Var, g1<E> g1Var, o oVar) throws IOException {
        f1Var.O(this.f7882n.c(obj, j6), g1Var, oVar);
    }

    private <E> void Y(Object obj, int i6, f1 f1Var, g1<E> g1Var, o oVar) throws IOException {
        f1Var.K(this.f7882n.c(obj, P(i6)), g1Var, oVar);
    }

    private void Z(Object obj, int i6, f1 f1Var) throws IOException {
        if (t(i6)) {
            q1.O(obj, P(i6), f1Var.H());
        } else if (this.f7875g) {
            q1.O(obj, P(i6), f1Var.F());
        } else {
            q1.O(obj, P(i6), f1Var.g());
        }
    }

    private void a0(Object obj, int i6, f1 f1Var) throws IOException {
        if (t(i6)) {
            f1Var.z(this.f7882n.c(obj, P(i6)));
        } else {
            f1Var.n(this.f7882n.c(obj, P(i6)));
        }
    }

    private static Field b0(Class<?> cls, String str) {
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

    private void c0(T t6, int i6) {
        int iW = W(i6);
        long j6 = 1048575 & iW;
        if (j6 == 1048575) {
            return;
        }
        q1.M(t6, j6, (1 << (iW >>> 20)) | q1.w(t6, j6));
    }

    private void d0(T t6, int i6, int i7) {
        q1.M(t6, W(i7) & 1048575, i6);
    }

    private int e0(int i6, int i7) {
        int length = (this.f7869a.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int iO = O(i9);
            if (i6 == iO) {
                return i9;
            }
            if (i6 < iO) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    private void f0(T t6, int i6, Object obj) {
        f7868s.putObject(t6, P(i0(i6)), obj);
        c0(t6, i6);
    }

    private boolean g(T t6, T t7, int i6) {
        return u(t6, i6) == u(t7, i6);
    }

    private void g0(T t6, int i6, int i7, Object obj) {
        f7868s.putObject(t6, P(i0(i7)), obj);
        d0(t6, i6, i7);
    }

    private static <T> boolean h(T t6, long j6) {
        return q1.p(t6, j6);
    }

    private static int h0(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    private static void i(Object obj) {
        if (z(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private int i0(int i6) {
        return this.f7869a[i6 + 1];
    }

    private static <T> double j(T t6, long j6) {
        return q1.u(t6, j6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void j0(T t6, t1 t1Var) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z6;
        int i6;
        int i7;
        int i8;
        boolean z7;
        u0<T> u0Var = this;
        if (u0Var.f7874f) {
            t<T> tVarC = u0Var.f7884p.c(t6);
            if (tVarC.n()) {
                entry = null;
                it = null;
            } else {
                Iterator itT = tVarC.t();
                entry = (Map.Entry) itT.next();
                it = itT;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = u0Var.f7869a.length;
        Unsafe unsafe = f7868s;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int iI0 = u0Var.i0(i10);
            int iO = u0Var.O(i10);
            int iH0 = h0(iI0);
            if (iH0 <= 17) {
                int i12 = u0Var.f7869a[i10 + 2];
                z6 = true;
                int i13 = i12 & 1048575;
                if (i13 != i9) {
                    i11 = i13 == 1048575 ? 0 : unsafe.getInt(t6, i13);
                    i9 = i13;
                }
                i6 = i9;
                i7 = i11;
                i8 = 1 << (i12 >>> 20);
            } else {
                z6 = true;
                i6 = i9;
                i7 = i11;
                i8 = 0;
            }
            while (entry != null && u0Var.f7884p.a(entry) <= iO) {
                u0Var.f7884p.j(t1Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jP = P(iI0);
            switch (iH0) {
                case 0:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.z(iO, j(t6, jP));
                    }
                    break;
                case 1:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.F(iO, n(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 2:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.C(iO, unsafe.getLong(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 3:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.e(iO, unsafe.getLong(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 4:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.g(iO, unsafe.getInt(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 5:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.m(iO, unsafe.getLong(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 6:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.c(iO, unsafe.getInt(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 7:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.n(iO, h(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 8:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        u0Var.m0(iO, unsafe.getObject(t6, jP), t1Var);
                    }
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.K(iO, unsafe.getObject(t6, jP), u0Var.q(i10));
                    }
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.J(iO, (g) unsafe.getObject(t6, jP));
                    }
                    u0Var = this;
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.k(iO, unsafe.getInt(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 12:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.G(iO, unsafe.getInt(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 13:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.o(iO, unsafe.getInt(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 14:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.w(iO, unsafe.getLong(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 15:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.I(iO, unsafe.getInt(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 16:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.j(iO, unsafe.getLong(t6, jP));
                    }
                    u0Var = this;
                    break;
                case 17:
                    if (u0Var.v(t6, i10, i6, i7, i8)) {
                        t1Var.N(iO, unsafe.getObject(t6, jP), u0Var.q(i10));
                    }
                    break;
                case 18:
                    i1.O(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 19:
                    i1.S(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 20:
                    i1.V(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 21:
                    i1.d0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 22:
                    i1.U(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 23:
                    i1.R(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 24:
                    i1.Q(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 25:
                    i1.M(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 26:
                    i1.b0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var);
                    break;
                case 27:
                    i1.W(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, u0Var.q(i10));
                    break;
                case 28:
                    i1.N(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var);
                    break;
                case 29:
                    z7 = false;
                    i1.c0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 30:
                    z7 = false;
                    i1.P(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 31:
                    z7 = false;
                    i1.X(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 32:
                    z7 = false;
                    i1.Y(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                    z7 = false;
                    i1.Z(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    z7 = false;
                    i1.a0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, false);
                    break;
                case 35:
                    i1.O(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 36:
                    i1.S(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 37:
                    i1.V(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 38:
                    i1.d0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 39:
                    i1.U(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 40:
                    i1.R(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 41:
                    i1.Q(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 42:
                    i1.M(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 43:
                    i1.c0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 44:
                    i1.P(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 45:
                    i1.X(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 46:
                    i1.Y(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 47:
                    i1.Z(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 48:
                    i1.a0(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, z6);
                    break;
                case 49:
                    i1.T(u0Var.O(i10), (List) unsafe.getObject(t6, jP), t1Var, u0Var.q(i10));
                    break;
                case 50:
                    u0Var.l0(t1Var, iO, unsafe.getObject(t6, jP), i10);
                    break;
                case 51:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.z(iO, R(t6, jP));
                    }
                    break;
                case 52:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.F(iO, S(t6, jP));
                    }
                    break;
                case 53:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.C(iO, U(t6, jP));
                    }
                    break;
                case 54:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.e(iO, U(t6, jP));
                    }
                    break;
                case 55:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.g(iO, T(t6, jP));
                    }
                    break;
                case 56:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.m(iO, U(t6, jP));
                    }
                    break;
                case 57:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.c(iO, T(t6, jP));
                    }
                    break;
                case 58:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.n(iO, Q(t6, jP));
                    }
                    break;
                case 59:
                    if (u0Var.B(t6, iO, i10)) {
                        u0Var.m0(iO, unsafe.getObject(t6, jP), t1Var);
                    }
                    break;
                case 60:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.K(iO, unsafe.getObject(t6, jP), u0Var.q(i10));
                    }
                    break;
                case 61:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.J(iO, (g) unsafe.getObject(t6, jP));
                    }
                    break;
                case BDLocation.TypeCriteriaException /* 62 */:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.k(iO, T(t6, jP));
                    }
                    break;
                case BDLocation.TypeNetWorkException /* 63 */:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.G(iO, T(t6, jP));
                    }
                    break;
                case 64:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.o(iO, T(t6, jP));
                    }
                    break;
                case BDLocation.TypeCacheLocation /* 65 */:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.w(iO, U(t6, jP));
                    }
                    break;
                case BDLocation.TypeOffLineLocation /* 66 */:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.I(iO, T(t6, jP));
                    }
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.j(iO, U(t6, jP));
                    }
                    break;
                case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                    if (u0Var.B(t6, iO, i10)) {
                        t1Var.N(iO, unsafe.getObject(t6, jP), u0Var.q(i10));
                    }
                    break;
                default:
                    break;
            }
            i10 += 3;
            i11 = i7;
            i9 = i6;
            entry = entry;
        }
        while (entry != null) {
            u0Var.f7884p.j(t1Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        u0Var.n0(u0Var.f7883o, t6, t1Var);
    }

    private boolean k(T t6, T t7, int i6) {
        int iI0 = i0(i6);
        long jP = P(iI0);
        switch (h0(iI0)) {
            case 0:
                return g(t6, t7, i6) && Double.doubleToLongBits(q1.u(t6, jP)) == Double.doubleToLongBits(q1.u(t7, jP));
            case 1:
                return g(t6, t7, i6) && Float.floatToIntBits(q1.v(t6, jP)) == Float.floatToIntBits(q1.v(t7, jP));
            case 2:
                return g(t6, t7, i6) && q1.x(t6, jP) == q1.x(t7, jP);
            case 3:
                return g(t6, t7, i6) && q1.x(t6, jP) == q1.x(t7, jP);
            case 4:
                return g(t6, t7, i6) && q1.w(t6, jP) == q1.w(t7, jP);
            case 5:
                return g(t6, t7, i6) && q1.x(t6, jP) == q1.x(t7, jP);
            case 6:
                return g(t6, t7, i6) && q1.w(t6, jP) == q1.w(t7, jP);
            case 7:
                return g(t6, t7, i6) && q1.p(t6, jP) == q1.p(t7, jP);
            case 8:
                return g(t6, t7, i6) && i1.I(q1.z(t6, jP), q1.z(t7, jP));
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return g(t6, t7, i6) && i1.I(q1.z(t6, jP), q1.z(t7, jP));
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                return g(t6, t7, i6) && i1.I(q1.z(t6, jP), q1.z(t7, jP));
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                return g(t6, t7, i6) && q1.w(t6, jP) == q1.w(t7, jP);
            case 12:
                return g(t6, t7, i6) && q1.w(t6, jP) == q1.w(t7, jP);
            case 13:
                return g(t6, t7, i6) && q1.w(t6, jP) == q1.w(t7, jP);
            case 14:
                return g(t6, t7, i6) && q1.x(t6, jP) == q1.x(t7, jP);
            case 15:
                return g(t6, t7, i6) && q1.w(t6, jP) == q1.w(t7, jP);
            case 16:
                return g(t6, t7, i6) && q1.x(t6, jP) == q1.x(t7, jP);
            case 17:
                return g(t6, t7, i6) && i1.I(q1.z(t6, jP), q1.z(t7, jP));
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
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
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
                return i1.I(q1.z(t6, jP), q1.z(t7, jP));
            case 50:
                return i1.I(q1.z(t6, jP), q1.z(t7, jP));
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
            case BDLocation.TypeCriteriaException /* 62 */:
            case BDLocation.TypeNetWorkException /* 63 */:
            case 64:
            case BDLocation.TypeCacheLocation /* 65 */:
            case BDLocation.TypeOffLineLocation /* 66 */:
            case BDLocation.TypeOffLineLocationFail /* 67 */:
            case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                return A(t6, t7, i6) && i1.I(q1.z(t6, jP), q1.z(t7, jP));
            default:
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void k0(T t6, t1 t1Var) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        n0(this.f7883o, t6, t1Var);
        if (this.f7874f) {
            t<T> tVarC = this.f7884p.c(t6);
            if (tVarC.n()) {
                itG = null;
                entry = null;
            } else {
                itG = tVarC.g();
                entry = (Map.Entry) itG.next();
            }
        } else {
            itG = null;
            entry = null;
        }
        for (int length = this.f7869a.length - 3; length >= 0; length -= 3) {
            int iI0 = i0(length);
            int iO = O(length);
            while (entry != null && this.f7884p.a(entry) > iO) {
                this.f7884p.j(t1Var, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (h0(iI0)) {
                case 0:
                    if (u(t6, length)) {
                        t1Var.z(iO, j(t6, P(iI0)));
                    }
                    break;
                case 1:
                    if (u(t6, length)) {
                        t1Var.F(iO, n(t6, P(iI0)));
                    }
                    break;
                case 2:
                    if (u(t6, length)) {
                        t1Var.C(iO, D(t6, P(iI0)));
                    }
                    break;
                case 3:
                    if (u(t6, length)) {
                        t1Var.e(iO, D(t6, P(iI0)));
                    }
                    break;
                case 4:
                    if (u(t6, length)) {
                        t1Var.g(iO, s(t6, P(iI0)));
                    }
                    break;
                case 5:
                    if (u(t6, length)) {
                        t1Var.m(iO, D(t6, P(iI0)));
                    }
                    break;
                case 6:
                    if (u(t6, length)) {
                        t1Var.c(iO, s(t6, P(iI0)));
                    }
                    break;
                case 7:
                    if (u(t6, length)) {
                        t1Var.n(iO, h(t6, P(iI0)));
                    }
                    break;
                case 8:
                    if (u(t6, length)) {
                        m0(iO, q1.z(t6, P(iI0)), t1Var);
                    }
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    if (u(t6, length)) {
                        t1Var.K(iO, q1.z(t6, P(iI0)), q(length));
                    }
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    if (u(t6, length)) {
                        t1Var.J(iO, (g) q1.z(t6, P(iI0)));
                    }
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    if (u(t6, length)) {
                        t1Var.k(iO, s(t6, P(iI0)));
                    }
                    break;
                case 12:
                    if (u(t6, length)) {
                        t1Var.G(iO, s(t6, P(iI0)));
                    }
                    break;
                case 13:
                    if (u(t6, length)) {
                        t1Var.o(iO, s(t6, P(iI0)));
                    }
                    break;
                case 14:
                    if (u(t6, length)) {
                        t1Var.w(iO, D(t6, P(iI0)));
                    }
                    break;
                case 15:
                    if (u(t6, length)) {
                        t1Var.I(iO, s(t6, P(iI0)));
                    }
                    break;
                case 16:
                    if (u(t6, length)) {
                        t1Var.j(iO, D(t6, P(iI0)));
                    }
                    break;
                case 17:
                    if (u(t6, length)) {
                        t1Var.N(iO, q1.z(t6, P(iI0)), q(length));
                    }
                    break;
                case 18:
                    i1.O(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 19:
                    i1.S(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 20:
                    i1.V(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 21:
                    i1.d0(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 22:
                    i1.U(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 23:
                    i1.R(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 24:
                    i1.Q(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 25:
                    i1.M(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 26:
                    i1.b0(O(length), (List) q1.z(t6, P(iI0)), t1Var);
                    break;
                case 27:
                    i1.W(O(length), (List) q1.z(t6, P(iI0)), t1Var, q(length));
                    break;
                case 28:
                    i1.N(O(length), (List) q1.z(t6, P(iI0)), t1Var);
                    break;
                case 29:
                    i1.c0(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 30:
                    i1.P(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 31:
                    i1.X(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 32:
                    i1.Y(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                    i1.Z(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    i1.a0(O(length), (List) q1.z(t6, P(iI0)), t1Var, false);
                    break;
                case 35:
                    i1.O(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 36:
                    i1.S(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 37:
                    i1.V(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 38:
                    i1.d0(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 39:
                    i1.U(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 40:
                    i1.R(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 41:
                    i1.Q(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 42:
                    i1.M(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 43:
                    i1.c0(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 44:
                    i1.P(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 45:
                    i1.X(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 46:
                    i1.Y(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 47:
                    i1.Z(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 48:
                    i1.a0(O(length), (List) q1.z(t6, P(iI0)), t1Var, true);
                    break;
                case 49:
                    i1.T(O(length), (List) q1.z(t6, P(iI0)), t1Var, q(length));
                    break;
                case 50:
                    l0(t1Var, iO, q1.z(t6, P(iI0)), length);
                    break;
                case 51:
                    if (B(t6, iO, length)) {
                        t1Var.z(iO, R(t6, P(iI0)));
                    }
                    break;
                case 52:
                    if (B(t6, iO, length)) {
                        t1Var.F(iO, S(t6, P(iI0)));
                    }
                    break;
                case 53:
                    if (B(t6, iO, length)) {
                        t1Var.C(iO, U(t6, P(iI0)));
                    }
                    break;
                case 54:
                    if (B(t6, iO, length)) {
                        t1Var.e(iO, U(t6, P(iI0)));
                    }
                    break;
                case 55:
                    if (B(t6, iO, length)) {
                        t1Var.g(iO, T(t6, P(iI0)));
                    }
                    break;
                case 56:
                    if (B(t6, iO, length)) {
                        t1Var.m(iO, U(t6, P(iI0)));
                    }
                    break;
                case 57:
                    if (B(t6, iO, length)) {
                        t1Var.c(iO, T(t6, P(iI0)));
                    }
                    break;
                case 58:
                    if (B(t6, iO, length)) {
                        t1Var.n(iO, Q(t6, P(iI0)));
                    }
                    break;
                case 59:
                    if (B(t6, iO, length)) {
                        m0(iO, q1.z(t6, P(iI0)), t1Var);
                    }
                    break;
                case 60:
                    if (B(t6, iO, length)) {
                        t1Var.K(iO, q1.z(t6, P(iI0)), q(length));
                    }
                    break;
                case 61:
                    if (B(t6, iO, length)) {
                        t1Var.J(iO, (g) q1.z(t6, P(iI0)));
                    }
                    break;
                case BDLocation.TypeCriteriaException /* 62 */:
                    if (B(t6, iO, length)) {
                        t1Var.k(iO, T(t6, P(iI0)));
                    }
                    break;
                case BDLocation.TypeNetWorkException /* 63 */:
                    if (B(t6, iO, length)) {
                        t1Var.G(iO, T(t6, P(iI0)));
                    }
                    break;
                case 64:
                    if (B(t6, iO, length)) {
                        t1Var.o(iO, T(t6, P(iI0)));
                    }
                    break;
                case BDLocation.TypeCacheLocation /* 65 */:
                    if (B(t6, iO, length)) {
                        t1Var.w(iO, U(t6, P(iI0)));
                    }
                    break;
                case BDLocation.TypeOffLineLocation /* 66 */:
                    if (B(t6, iO, length)) {
                        t1Var.I(iO, T(t6, P(iI0)));
                    }
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
                    if (B(t6, iO, length)) {
                        t1Var.j(iO, U(t6, P(iI0)));
                    }
                    break;
                case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                    if (B(t6, iO, length)) {
                        t1Var.N(iO, q1.z(t6, P(iI0)), q(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f7884p.j(t1Var, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private <UT, UB> UB l(Object obj, int i6, UB ub, n1<UT, UB> n1Var, Object obj2) {
        z.c cVarO;
        int iO = O(i6);
        Object objZ = q1.z(obj, P(i0(i6)));
        return (objZ == null || (cVarO = o(i6)) == null) ? ub : (UB) m(i6, iO, this.f7885q.e(objZ), cVarO, ub, n1Var, obj2);
    }

    private <K, V> void l0(t1 t1Var, int i6, Object obj, int i7) throws IOException {
        if (obj != null) {
            t1Var.L(i6, this.f7885q.b(p(i7)), this.f7885q.g(obj));
        }
    }

    private <K, V, UT, UB> UB m(int i6, int i7, Map<K, V> map, z.c cVar, UB ub, n1<UT, UB> n1Var, Object obj) {
        k0.a<?, ?> aVarB = this.f7885q.b(p(i6));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!cVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = n1Var.f(obj);
                }
                g.h hVarN = g.n(k0.b(aVarB, next.getKey(), next.getValue()));
                try {
                    k0.e(hVarN.b(), aVarB, next.getKey(), next.getValue());
                    n1Var.d(ub, i7, hVarN.a());
                    it.remove();
                } catch (IOException e7) {
                    throw new RuntimeException(e7);
                }
            }
        }
        return ub;
    }

    private void m0(int i6, Object obj, t1 t1Var) throws IOException {
        if (obj instanceof String) {
            t1Var.d(i6, (String) obj);
        } else {
            t1Var.J(i6, (g) obj);
        }
    }

    private static <T> float n(T t6, long j6) {
        return q1.v(t6, j6);
    }

    private <UT, UB> void n0(n1<UT, UB> n1Var, T t6, t1 t1Var) throws IOException {
        n1Var.t(n1Var.g(t6), t1Var);
    }

    private z.c o(int i6) {
        return (z.c) this.f7870b[((i6 / 3) * 2) + 1];
    }

    private Object p(int i6) {
        return this.f7870b[(i6 / 3) * 2];
    }

    private g1 q(int i6) {
        int i7 = (i6 / 3) * 2;
        g1 g1Var = (g1) this.f7870b[i7];
        if (g1Var != null) {
            return g1Var;
        }
        g1<T> g1VarC = c1.a().c((Class) this.f7870b[i7 + 1]);
        this.f7870b[i7] = g1VarC;
        return g1VarC;
    }

    private <UT, UB> int r(n1<UT, UB> n1Var, T t6) {
        return n1Var.h(n1Var.g(t6));
    }

    private static <T> int s(T t6, long j6) {
        return q1.w(t6, j6);
    }

    private static boolean t(int i6) {
        return (i6 & 536870912) != 0;
    }

    private boolean u(T t6, int i6) {
        boolean zEquals;
        int iW = W(i6);
        long j6 = 1048575 & iW;
        if (j6 != 1048575) {
            return ((1 << (iW >>> 20)) & q1.w(t6, j6)) != 0;
        }
        int iI0 = i0(i6);
        long jP = P(iI0);
        switch (h0(iI0)) {
            case 0:
                return Double.doubleToRawLongBits(q1.u(t6, jP)) != 0;
            case 1:
                return Float.floatToRawIntBits(q1.v(t6, jP)) != 0;
            case 2:
                return q1.x(t6, jP) != 0;
            case 3:
                return q1.x(t6, jP) != 0;
            case 4:
                return q1.w(t6, jP) != 0;
            case 5:
                return q1.x(t6, jP) != 0;
            case 6:
                return q1.w(t6, jP) != 0;
            case 7:
                return q1.p(t6, jP);
            case 8:
                Object objZ = q1.z(t6, jP);
                if (objZ instanceof String) {
                    zEquals = ((String) objZ).isEmpty();
                } else {
                    if (!(objZ instanceof g)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = g.f7710b.equals(objZ);
                }
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return q1.z(t6, jP) != null;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                zEquals = g.f7710b.equals(q1.z(t6, jP));
                break;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                return q1.w(t6, jP) != 0;
            case 12:
                return q1.w(t6, jP) != 0;
            case 13:
                return q1.w(t6, jP) != 0;
            case 14:
                return q1.x(t6, jP) != 0;
            case 15:
                return q1.w(t6, jP) != 0;
            case 16:
                return q1.x(t6, jP) != 0;
            case 17:
                return q1.z(t6, jP) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean v(T t6, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return u(t6, i6);
        }
        return (i8 & i9) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean w(Object obj, int i6, g1 g1Var) {
        return g1Var.b(q1.z(obj, P(i6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean x(Object obj, int i6, int i7) {
        List list = (List) q1.z(obj, P(i6));
        if (list.isEmpty()) {
            return true;
        }
        g1 g1VarQ = q(i7);
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (!g1VarQ.b(list.get(i8))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.datastore.preferences.protobuf.g1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private boolean y(T t6, int i6, int i7) {
        Map<?, ?> mapG = this.f7885q.g(q1.z(t6, P(i6)));
        if (mapG.isEmpty()) {
            return true;
        }
        if (this.f7885q.b(p(i7)).f7800c.getJavaType() != s1.c.MESSAGE) {
            return true;
        }
        ?? C = 0;
        for (Object obj : mapG.values()) {
            if (C == 0) {
                C = C;
                C = c1.a().c(obj.getClass());
            }
            C = C;
            if (!C.b(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean z(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof x) {
            return ((x) obj).B();
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void a(T t6, T t7) {
        i(t6);
        t7.getClass();
        for (int i6 = 0; i6 < this.f7869a.length; i6 += 3) {
            I(t6, t7, i6);
        }
        i1.G(this.f7883o, t6, t7);
        if (this.f7874f) {
            i1.E(this.f7884p, t6, t7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.g1
    public final boolean b(T t6) {
        int i6;
        int i7;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.f7879k) {
            int i11 = this.f7878j[i9];
            int iO = this.O(i11);
            int iI0 = this.i0(i11);
            int i12 = this.f7869a[i11 + 2];
            int i13 = i12 & 1048575;
            int i14 = 1 << (i12 >>> 20);
            if (i13 != i8) {
                if (i13 != 1048575) {
                    i10 = f7868s.getInt(t6, i13);
                }
                i7 = i10;
                i6 = i13;
            } else {
                i6 = i8;
                i7 = i10;
            }
            u0<T> u0Var = this;
            T t7 = t6;
            if (C(iI0) && !u0Var.v(t7, i11, i6, i7, i14)) {
                return false;
            }
            int iH0 = h0(iI0);
            if (iH0 == 9 || iH0 == 17) {
                if (u0Var.v(t7, i11, i6, i7, i14) && !w(t7, iI0, u0Var.q(i11))) {
                    return false;
                }
            } else if (iH0 == 27) {
                if (!u0Var.x(t7, iI0, i11)) {
                    return false;
                }
            } else if (iH0 == 60 || iH0 == 68) {
                if (u0Var.B(t7, iO, i11) && !w(t7, iI0, u0Var.q(i11))) {
                    return false;
                }
            } else if (iH0 != 49) {
                if (iH0 == 50 && !u0Var.y(t7, iI0, i11)) {
                    return false;
                }
            } else if (!u0Var.x(t7, iI0, i11)) {
                return false;
            }
            i9++;
            this = u0Var;
            t6 = t7;
            i8 = i6;
            i10 = i7;
        }
        u0<T> u0Var2 = this;
        return !u0Var2.f7874f || u0Var2.f7884p.c(t6).p();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.g1
    public void c(T t6) {
        if (z(t6)) {
            if (t6 instanceof x) {
                x xVar = (x) t6;
                xVar.m();
                xVar.l();
                xVar.D();
            }
            int length = this.f7869a.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int iI0 = i0(i6);
                long jP = P(iI0);
                int iH0 = h0(iI0);
                if (iH0 != 9) {
                    if (iH0 != 60 && iH0 != 68) {
                        switch (iH0) {
                            case 17:
                                if (u(t6, i6)) {
                                    q(i6).c(f7868s.getObject(t6, jP));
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
                            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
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
                                this.f7882n.b(t6, jP);
                                break;
                            case 50:
                                Unsafe unsafe = f7868s;
                                Object object = unsafe.getObject(t6, jP);
                                if (object != null) {
                                    unsafe.putObject(t6, jP, this.f7885q.c(object));
                                }
                                break;
                        }
                    } else if (B(t6, O(i6), i6)) {
                        q(i6).c(f7868s.getObject(t6, jP));
                    }
                } else if (u(t6, i6)) {
                    q(i6).c(f7868s.getObject(t6, jP));
                }
            }
            this.f7883o.j(t6);
            if (this.f7874f) {
                this.f7884p.f(t6);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
  0x0552: PHI (r0v5 androidx.datastore.preferences.protobuf.u0<T>) = 
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v27 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v33 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
  (r0v1 androidx.datastore.preferences.protobuf.u0<T>)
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
    @Override // androidx.datastore.preferences.protobuf.g1
    public int d(T t6) {
        int i6;
        int i7;
        int iQ;
        int iX;
        int i8;
        int iU;
        int iW;
        u0<T> u0Var = this;
        T t7 = t6;
        Unsafe unsafe = f7868s;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i10 < u0Var.f7869a.length) {
            int iI0 = u0Var.i0(i10);
            int iH0 = h0(iI0);
            int iO = u0Var.O(i10);
            int i14 = u0Var.f7869a[i10 + 2];
            int i15 = i14 & i9;
            if (iH0 <= 17) {
                if (i15 != i13) {
                    i11 = i15 == i9 ? 0 : unsafe.getInt(t7, i15);
                    i13 = i15;
                }
                i6 = 1 << (i14 >>> 20);
            } else {
                i6 = 0;
            }
            int i16 = i12;
            long jP = P(iI0);
            if (iH0 < u.DOUBLE_LIST_PACKED.id() || iH0 > u.SINT64_LIST_PACKED.id()) {
                i15 = 0;
            }
            switch (iH0) {
                case 0:
                    if (!u0Var.v(t7, i10, i13, i11, i6)) {
                        i12 = i16;
                    } else {
                        i7 = j.i(iO, 0.0d);
                        i12 = i16 + i7;
                    }
                    break;
                case 1:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iQ = j.q(iO, 0.0f);
                        i12 = i16 + iQ;
                        u0Var = this;
                        t7 = t6;
                    }
                    u0Var = this;
                    t7 = t6;
                    i12 = i16;
                    break;
                case 2:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.x(iO, unsafe.getLong(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 3:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.X(iO, unsafe.getLong(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 4:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.v(iO, unsafe.getInt(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 5:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iQ = j.o(iO, 0L);
                        i12 = i16 + iQ;
                        u0Var = this;
                        t7 = t6;
                    }
                    u0Var = this;
                    t7 = t6;
                    i12 = i16;
                    break;
                case 6:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iQ = j.m(iO, 0);
                        i12 = i16 + iQ;
                        u0Var = this;
                        t7 = t6;
                    }
                    u0Var = this;
                    t7 = t6;
                    i12 = i16;
                    break;
                case 7:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iQ = j.d(iO, true);
                        i12 = i16 + iQ;
                        u0Var = this;
                        t7 = t6;
                    }
                    u0Var = this;
                    t7 = t6;
                    i12 = i16;
                    break;
                case 8:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        Object object = unsafe.getObject(t7, jP);
                        iX = object instanceof g ? j.g(iO, (g) object) : j.S(iO, (String) object);
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    if (!u0Var.v(t7, i10, i13, i11, i6)) {
                        i12 = i16;
                    } else {
                        i7 = i1.o(iO, unsafe.getObject(t7, jP), u0Var.q(i10));
                        i12 = i16 + i7;
                    }
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.g(iO, (g) unsafe.getObject(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.V(iO, unsafe.getInt(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 12:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.k(iO, unsafe.getInt(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 13:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iQ = j.K(iO, 0);
                        i12 = i16 + iQ;
                        u0Var = this;
                        t7 = t6;
                    }
                    u0Var = this;
                    t7 = t6;
                    i12 = i16;
                    break;
                case 14:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iQ = j.M(iO, 0L);
                        i12 = i16 + iQ;
                        u0Var = this;
                        t7 = t6;
                    }
                    u0Var = this;
                    t7 = t6;
                    i12 = i16;
                    break;
                case 15:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.O(iO, unsafe.getInt(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 16:
                    if (u0Var.v(t7, i10, i13, i11, i6)) {
                        iX = j.Q(iO, unsafe.getLong(t7, jP));
                        i12 = i16 + iX;
                        u0Var = this;
                    }
                    u0Var = this;
                    i12 = i16;
                    break;
                case 17:
                    if (!u0Var.v(t7, i10, i13, i11, i6)) {
                        i12 = i16;
                    } else {
                        i7 = j.s(iO, (r0) unsafe.getObject(t7, jP), u0Var.q(i10));
                        i12 = i16 + i7;
                    }
                    break;
                case 18:
                    i7 = i1.h(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 19:
                    i7 = i1.f(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 20:
                    i7 = i1.m(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 21:
                    i7 = i1.x(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 22:
                    i7 = i1.k(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 23:
                    i7 = i1.h(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 24:
                    i7 = i1.f(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 25:
                    i7 = i1.a(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 26:
                    i7 = i1.u(iO, (List) unsafe.getObject(t7, jP));
                    i12 = i16 + i7;
                    break;
                case 27:
                    i7 = i1.p(iO, (List) unsafe.getObject(t7, jP), u0Var.q(i10));
                    i12 = i16 + i7;
                    break;
                case 28:
                    i7 = i1.c(iO, (List) unsafe.getObject(t7, jP));
                    i12 = i16 + i7;
                    break;
                case 29:
                    i7 = i1.v(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 30:
                    i7 = i1.d(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 31:
                    i7 = i1.f(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 32:
                    i7 = i1.h(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                    i7 = i1.q(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                    i7 = i1.s(iO, (List) unsafe.getObject(t7, jP), false);
                    i12 = i16 + i7;
                    break;
                case 35:
                    i8 = i1.i((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 36:
                    i8 = i1.g((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 37:
                    i8 = i1.n((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 38:
                    i8 = i1.y((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 39:
                    i8 = i1.l((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 40:
                    i8 = i1.i((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 41:
                    i8 = i1.g((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 42:
                    i8 = i1.b((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 43:
                    i8 = i1.w((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 44:
                    i8 = i1.e((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 45:
                    i8 = i1.g((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 46:
                    i8 = i1.i((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 47:
                    i8 = i1.r((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 48:
                    i8 = i1.t((List) unsafe.getObject(t7, jP));
                    if (i8 <= 0) {
                        i12 = i16;
                    } else {
                        if (u0Var.f7877i) {
                            unsafe.putInt(t7, i15, i8);
                        }
                        iU = j.U(iO);
                        iW = j.W(i8);
                        i12 = i16 + iU + iW + i8;
                    }
                    break;
                case 49:
                    i7 = i1.j(iO, (List) unsafe.getObject(t7, jP), u0Var.q(i10));
                    i12 = i16 + i7;
                    break;
                case 50:
                    i7 = u0Var.f7885q.d(iO, unsafe.getObject(t7, jP), u0Var.p(i10));
                    i12 = i16 + i7;
                    break;
                case 51:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.i(iO, 0.0d);
                        i12 = i16 + i7;
                    }
                    break;
                case 52:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.q(iO, 0.0f);
                        i12 = i16 + i7;
                    }
                    break;
                case 53:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.x(iO, U(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case 54:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.X(iO, U(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case 55:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.v(iO, T(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case 56:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.o(iO, 0L);
                        i12 = i16 + i7;
                    }
                    break;
                case 57:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.m(iO, 0);
                        i12 = i16 + i7;
                    }
                    break;
                case 58:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.d(iO, true);
                        i12 = i16 + i7;
                    }
                    break;
                case 59:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        Object object2 = unsafe.getObject(t7, jP);
                        i7 = object2 instanceof g ? j.g(iO, (g) object2) : j.S(iO, (String) object2);
                        i12 = i16 + i7;
                    }
                    break;
                case 60:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = i1.o(iO, unsafe.getObject(t7, jP), u0Var.q(i10));
                        i12 = i16 + i7;
                    }
                    break;
                case 61:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.g(iO, (g) unsafe.getObject(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case BDLocation.TypeCriteriaException /* 62 */:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.V(iO, T(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case BDLocation.TypeNetWorkException /* 63 */:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.k(iO, T(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case 64:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.K(iO, 0);
                        i12 = i16 + i7;
                    }
                    break;
                case BDLocation.TypeCacheLocation /* 65 */:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.M(iO, 0L);
                        i12 = i16 + i7;
                    }
                    break;
                case BDLocation.TypeOffLineLocation /* 66 */:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.O(iO, T(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.Q(iO, U(t7, jP));
                        i12 = i16 + i7;
                    }
                    break;
                case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                    if (!u0Var.B(t7, iO, i10)) {
                        i12 = i16;
                    } else {
                        i7 = j.s(iO, (r0) unsafe.getObject(t7, jP), u0Var.q(i10));
                        i12 = i16 + i7;
                    }
                    break;
                default:
                    i12 = i16;
                    break;
            }
            i10 += 3;
            i9 = 1048575;
        }
        int iR = i12 + u0Var.r(u0Var.f7883o, t7);
        return u0Var.f7874f ? iR + u0Var.f7884p.c(t7).l() : iR;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void e(T t6, t1 t1Var) throws IOException {
        if (t1Var.B() == t1.a.DESCENDING) {
            k0(t6, t1Var);
        } else {
            j0(t6, t1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public boolean equals(T t6, T t7) {
        int length = this.f7869a.length;
        for (int i6 = 0; i6 < length; i6 += 3) {
            if (!k(t6, t7, i6)) {
                return false;
            }
        }
        if (!this.f7883o.g(t6).equals(this.f7883o.g(t7))) {
            return false;
        }
        if (this.f7874f) {
            return this.f7884p.c(t6).equals(this.f7884p.c(t7));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public void f(T t6, f1 f1Var, o oVar) throws IOException {
        oVar.getClass();
        i(t6);
        E(this.f7883o, this.f7884p, t6, f1Var, oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public int hashCode(T t6) {
        int i6;
        int iF;
        int length = this.f7869a.length;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8 += 3) {
            int iI0 = i0(i8);
            int iO = O(i8);
            long jP = P(iI0);
            int iHashCode = 37;
            switch (h0(iI0)) {
                case 0:
                    i6 = i7 * 53;
                    iF = z.f(Double.doubleToLongBits(q1.u(t6, jP)));
                    i7 = i6 + iF;
                    break;
                case 1:
                    i6 = i7 * 53;
                    iF = Float.floatToIntBits(q1.v(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 2:
                    i6 = i7 * 53;
                    iF = z.f(q1.x(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 3:
                    i6 = i7 * 53;
                    iF = z.f(q1.x(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 4:
                    i6 = i7 * 53;
                    iF = q1.w(t6, jP);
                    i7 = i6 + iF;
                    break;
                case 5:
                    i6 = i7 * 53;
                    iF = z.f(q1.x(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 6:
                    i6 = i7 * 53;
                    iF = q1.w(t6, jP);
                    i7 = i6 + iF;
                    break;
                case 7:
                    i6 = i7 * 53;
                    iF = z.c(q1.p(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 8:
                    i6 = i7 * 53;
                    iF = ((String) q1.z(t6, jP)).hashCode();
                    i7 = i6 + iF;
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                    Object objZ = q1.z(t6, jP);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i7 = (i7 * 53) + iHashCode;
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                    i6 = i7 * 53;
                    iF = q1.z(t6, jP).hashCode();
                    i7 = i6 + iF;
                    break;
                case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                    i6 = i7 * 53;
                    iF = q1.w(t6, jP);
                    i7 = i6 + iF;
                    break;
                case 12:
                    i6 = i7 * 53;
                    iF = q1.w(t6, jP);
                    i7 = i6 + iF;
                    break;
                case 13:
                    i6 = i7 * 53;
                    iF = q1.w(t6, jP);
                    i7 = i6 + iF;
                    break;
                case 14:
                    i6 = i7 * 53;
                    iF = z.f(q1.x(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 15:
                    i6 = i7 * 53;
                    iF = q1.w(t6, jP);
                    i7 = i6 + iF;
                    break;
                case 16:
                    i6 = i7 * 53;
                    iF = z.f(q1.x(t6, jP));
                    i7 = i6 + iF;
                    break;
                case 17:
                    Object objZ2 = q1.z(t6, jP);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
                    }
                    i7 = (i7 * 53) + iHashCode;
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
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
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
                    i6 = i7 * 53;
                    iF = q1.z(t6, jP).hashCode();
                    i7 = i6 + iF;
                    break;
                case 50:
                    i6 = i7 * 53;
                    iF = q1.z(t6, jP).hashCode();
                    i7 = i6 + iF;
                    break;
                case 51:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.f(Double.doubleToLongBits(R(t6, jP)));
                        i7 = i6 + iF;
                    }
                    break;
                case 52:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = Float.floatToIntBits(S(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case 53:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.f(U(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case 54:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.f(U(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case 55:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = T(t6, jP);
                        i7 = i6 + iF;
                    }
                    break;
                case 56:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.f(U(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case 57:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = T(t6, jP);
                        i7 = i6 + iF;
                    }
                    break;
                case 58:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.c(Q(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case 59:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = ((String) q1.z(t6, jP)).hashCode();
                        i7 = i6 + iF;
                    }
                    break;
                case 60:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = q1.z(t6, jP).hashCode();
                        i7 = i6 + iF;
                    }
                    break;
                case 61:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = q1.z(t6, jP).hashCode();
                        i7 = i6 + iF;
                    }
                    break;
                case BDLocation.TypeCriteriaException /* 62 */:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = T(t6, jP);
                        i7 = i6 + iF;
                    }
                    break;
                case BDLocation.TypeNetWorkException /* 63 */:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = T(t6, jP);
                        i7 = i6 + iF;
                    }
                    break;
                case 64:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = T(t6, jP);
                        i7 = i6 + iF;
                    }
                    break;
                case BDLocation.TypeCacheLocation /* 65 */:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.f(U(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case BDLocation.TypeOffLineLocation /* 66 */:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = T(t6, jP);
                        i7 = i6 + iF;
                    }
                    break;
                case BDLocation.TypeOffLineLocationFail /* 67 */:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = z.f(U(t6, jP));
                        i7 = i6 + iF;
                    }
                    break;
                case BDLocation.TypeOffLineLocationNetworkFail /* 68 */:
                    if (B(t6, iO, i8)) {
                        i6 = i7 * 53;
                        iF = q1.z(t6, jP).hashCode();
                        i7 = i6 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i7 * 53) + this.f7883o.g(t6).hashCode();
        return this.f7874f ? (iHashCode2 * 53) + this.f7884p.c(t6).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public T newInstance() {
        return (T) this.f7881m.newInstance(this.f7873e);
    }
}
