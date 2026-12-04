package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class U0 {
    private static final U0 d = new U0(true);
    final C1107l2 a = new C1072e2();
    private boolean b;
    private boolean c;

    private U0() {
    }

    public static int a(T0 t0, Object obj) {
        int iH;
        int iA;
        C2 c2D = t0.d();
        int iZza = t0.zza();
        t0.h();
        int iA2 = K0.a(iZza << 3);
        if (c2D == C2.k) {
            byte[] bArr = C1111m1.b;
            if (((I1) obj) instanceof AbstractC1120o0) {
                throw null;
            }
            iA2 += iA2;
        }
        D2 d2 = D2.INT;
        int iB = 4;
        switch (c2D.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 1:
                ((Float) obj).getClass();
                return iA2 + iB;
            case 2:
                iB = K0.b(((Long) obj).longValue());
                return iA2 + iB;
            case 3:
                iB = K0.b(((Long) obj).longValue());
                return iA2 + iB;
            case 4:
                iB = K0.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 5:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 6:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 7:
                ((Boolean) obj).getClass();
                iB = 1;
                return iA2 + iB;
            case 8:
                if (obj instanceof D0) {
                    iH = ((D0) obj).h();
                    iA = K0.a(iH);
                    iB = iA + iH;
                } else {
                    iB = K0.C((String) obj);
                }
                return iA2 + iB;
            case 9:
                iB = ((I1) obj).p();
                return iA2 + iB;
            case 10:
                if (obj instanceof C1135r1) {
                    iH = ((C1135r1) obj).a();
                    iA = K0.a(iH);
                    iB = iA + iH;
                } else {
                    iB = K0.A((I1) obj);
                }
                return iA2 + iB;
            case 11:
                if (obj instanceof D0) {
                    iH = ((D0) obj).h();
                    iA = K0.a(iH);
                } else {
                    iH = ((byte[]) obj).length;
                    iA = K0.a(iH);
                }
                iB = iA + iH;
                return iA2 + iB;
            case 12:
                iB = K0.a(((Integer) obj).intValue());
                return iA2 + iB;
            case 13:
                iB = obj instanceof InterfaceC1081g1 ? K0.b(((InterfaceC1081g1) obj).zza()) : K0.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 14:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 15:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iB = K0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iA2 + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iB = K0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iA2 + iB;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static U0 d() {
        return d;
    }

    private static Object l(Object obj) {
        if (obj instanceof N1) {
            return ((N1) obj).c();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void m(Map.Entry entry) {
        T0 t0 = (T0) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof C1135r1;
        t0.h();
        if (t0.e() != D2.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.a.put(t0, l(value));
            return;
        }
        Object objE = e(t0);
        if (objE != null) {
            if (z) {
                throw null;
            }
            this.a.put(t0, objE instanceof N1 ? t0.S((N1) objE, (N1) value) : t0.M(((I1) objE).g(), (I1) value).i());
        } else {
            this.a.put(t0, l(value));
            if (z) {
                this.c = true;
            }
        }
    }

    private static boolean n(Map.Entry entry) {
        T0 t0 = (T0) entry.getKey();
        if (t0.e() != D2.MESSAGE) {
            return true;
        }
        t0.h();
        Object value = entry.getValue();
        if (value instanceof J1) {
            return ((J1) value).f();
        }
        if (value instanceof C1135r1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int o(Map.Entry entry) {
        int i;
        int iA;
        int iA2;
        T0 t0 = (T0) entry.getKey();
        Object value = entry.getValue();
        if (t0.e() != D2.MESSAGE) {
            return a(t0, value);
        }
        t0.h();
        t0.f();
        if (value instanceof C1135r1) {
            int iZza = ((T0) entry.getKey()).zza();
            int iA3 = K0.a(8);
            i = iA3 + iA3;
            iA = K0.a(16) + K0.a(iZza);
            int iA4 = K0.a(24);
            int iA5 = ((C1135r1) value).a();
            iA2 = iA4 + K0.a(iA5) + iA5;
        } else {
            int iZza2 = ((T0) entry.getKey()).zza();
            int iA6 = K0.a(8);
            i = iA6 + iA6;
            iA = K0.a(16) + K0.a(iZza2);
            iA2 = K0.a(24) + K0.A((I1) value);
        }
        return i + iA + iA2;
    }

    public final int b() {
        int iC = this.a.c();
        int iO = 0;
        for (int i = 0; i < iC; i++) {
            iO += o(this.a.g(i));
        }
        Iterator it = this.a.d().iterator();
        while (it.hasNext()) {
            iO += o((Map.Entry) it.next());
        }
        return iO;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final U0 clone() {
        U0 u0 = new U0();
        int iC = this.a.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = this.a.g(i);
            u0.i((T0) ((C1077f2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry : this.a.d()) {
            u0.i((T0) entry.getKey(), entry.getValue());
        }
        u0.c = this.c;
        return u0;
    }

    public final Object e(T0 t0) {
        Object obj = this.a.get(t0);
        if (obj instanceof C1135r1) {
            throw null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof U0) {
            return this.a.equals(((U0) obj).a);
        }
        return false;
    }

    public final Iterator f() {
        if (this.a.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.c ? new C1131q1(this.a.entrySet().iterator()) : this.a.entrySet().iterator();
    }

    public final void g() {
        if (this.b) {
            return;
        }
        int iC = this.a.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = this.a.g(i);
            if (entryG.getValue() instanceof AbstractC1071e1) {
                ((AbstractC1071e1) entryG.getValue()).A();
            }
        }
        this.a.a();
        this.b = true;
    }

    public final void h(U0 u0) {
        int iC = u0.a.c();
        for (int i = 0; i < iC; i++) {
            m(u0.a.g(i));
        }
        Iterator it = u0.a.d().iterator();
        while (it.hasNext()) {
            m((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC1081g1) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.C1135r1) == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(T0 t0, Object obj) {
        boolean z;
        t0.h();
        t0.d();
        byte[] bArr = C1111m1.b;
        obj.getClass();
        C2 c2 = C2.b;
        D2 d2 = D2.INT;
        switch (r0.a()) {
            case INT:
                z = obj instanceof Integer;
                break;
            case LONG:
                z = obj instanceof Long;
                break;
            case FLOAT:
                z = obj instanceof Float;
                break;
            case DOUBLE:
                z = obj instanceof Double;
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                break;
            case STRING:
                z = obj instanceof String;
                break;
            case BYTE_STRING:
                if (!(obj instanceof D0)) {
                    break;
                }
                if (obj instanceof C1135r1) {
                    this.c = true;
                }
                this.a.put(t0, obj);
                return;
            case ENUM:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof C1135r1) {
                    this.c = true;
                }
                this.a.put(t0, obj);
                return;
            case MESSAGE:
                if (!(obj instanceof I1)) {
                    break;
                }
                if (obj instanceof C1135r1) {
                    this.c = true;
                }
                this.a.put(t0, obj);
                return;
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t0.zza()), t0.d().a(), obj.getClass().getName()));
        }
    }

    public final boolean j() {
        return this.b;
    }

    public final boolean k() {
        int iC = this.a.c();
        for (int i = 0; i < iC; i++) {
            if (!n(this.a.g(i))) {
                return false;
            }
        }
        Iterator it = this.a.d().iterator();
        while (it.hasNext()) {
            if (!n((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private U0(boolean z) {
        g();
        g();
    }
}
