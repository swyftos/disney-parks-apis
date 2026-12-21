package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class U0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final U0 f27846d = new U0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C2896l2 f27847a = new C2861e2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27849c;

    private U0() {
    }

    public static int a(T0 t10, Object obj) {
        int iH;
        int iA;
        C2 c2D = t10.d();
        int iZza = t10.zza();
        t10.h();
        int iA2 = K0.a(iZza << 3);
        if (c2D == C2.f27756k) {
            byte[] bArr = C2900m1.f28630b;
            if (((I1) obj) instanceof AbstractC2909o0) {
                throw null;
            }
            iA2 += iA2;
        }
        D2 d10 = D2.INT;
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                iB = 1;
                return iA2 + iB;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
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
                if (obj instanceof C2924r1) {
                    iH = ((C2924r1) obj).a();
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
                iB = obj instanceof InterfaceC2870g1 ? K0.b(((InterfaceC2870g1) obj).zza()) : K0.b(((Integer) obj).intValue());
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
        return f27846d;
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
        T0 t10 = (T0) entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof C2924r1;
        t10.h();
        if (t10.e() != D2.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f27847a.put(t10, l(value));
            return;
        }
        Object objE = e(t10);
        if (objE != null) {
            if (z10) {
                throw null;
            }
            this.f27847a.put(t10, objE instanceof N1 ? t10.U((N1) objE, (N1) value) : t10.N(((I1) objE).g(), (I1) value).i());
        } else {
            this.f27847a.put(t10, l(value));
            if (z10) {
                this.f27849c = true;
            }
        }
    }

    private static boolean n(Map.Entry entry) {
        T0 t10 = (T0) entry.getKey();
        if (t10.e() != D2.MESSAGE) {
            return true;
        }
        t10.h();
        Object value = entry.getValue();
        if (value instanceof J1) {
            return ((J1) value).f();
        }
        if (value instanceof C2924r1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int o(Map.Entry entry) {
        int i10;
        int iA;
        int iA2;
        T0 t10 = (T0) entry.getKey();
        Object value = entry.getValue();
        if (t10.e() != D2.MESSAGE) {
            return a(t10, value);
        }
        t10.h();
        t10.f();
        if (value instanceof C2924r1) {
            int iZza = ((T0) entry.getKey()).zza();
            int iA3 = K0.a(8);
            i10 = iA3 + iA3;
            iA = K0.a(16) + K0.a(iZza);
            int iA4 = K0.a(24);
            int iA5 = ((C2924r1) value).a();
            iA2 = iA4 + K0.a(iA5) + iA5;
        } else {
            int iZza2 = ((T0) entry.getKey()).zza();
            int iA6 = K0.a(8);
            i10 = iA6 + iA6;
            iA = K0.a(16) + K0.a(iZza2);
            iA2 = K0.a(24) + K0.A((I1) value);
        }
        return i10 + iA + iA2;
    }

    public final int b() {
        int iC = this.f27847a.c();
        int iO = 0;
        for (int i10 = 0; i10 < iC; i10++) {
            iO += o(this.f27847a.g(i10));
        }
        Iterator it = this.f27847a.d().iterator();
        while (it.hasNext()) {
            iO += o((Map.Entry) it.next());
        }
        return iO;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final U0 clone() {
        U0 u10 = new U0();
        int iC = this.f27847a.c();
        for (int i10 = 0; i10 < iC; i10++) {
            Map.Entry entryG = this.f27847a.g(i10);
            u10.i((T0) ((C2866f2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry : this.f27847a.d()) {
            u10.i((T0) entry.getKey(), entry.getValue());
        }
        u10.f27849c = this.f27849c;
        return u10;
    }

    public final Object e(T0 t10) {
        Object obj = this.f27847a.get(t10);
        if (obj instanceof C2924r1) {
            throw null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof U0) {
            return this.f27847a.equals(((U0) obj).f27847a);
        }
        return false;
    }

    public final Iterator f() {
        if (this.f27847a.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f27849c ? new C2920q1(this.f27847a.entrySet().iterator()) : this.f27847a.entrySet().iterator();
    }

    public final void g() {
        if (this.f27848b) {
            return;
        }
        int iC = this.f27847a.c();
        for (int i10 = 0; i10 < iC; i10++) {
            Map.Entry entryG = this.f27847a.g(i10);
            if (entryG.getValue() instanceof AbstractC2860e1) {
                ((AbstractC2860e1) entryG.getValue()).A();
            }
        }
        this.f27847a.a();
        this.f27848b = true;
    }

    public final void h(U0 u10) {
        int iC = u10.f27847a.c();
        for (int i10 = 0; i10 < iC; i10++) {
            m(u10.f27847a.g(i10));
        }
        Iterator it = u10.f27847a.d().iterator();
        while (it.hasNext()) {
            m((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.f27847a.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2870g1) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2924r1) == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(T0 t10, Object obj) {
        boolean z10;
        t10.h();
        C2 c2D = t10.d();
        byte[] bArr = C2900m1.f28630b;
        obj.getClass();
        C2 c10 = C2.f27747b;
        D2 d10 = D2.INT;
        switch (c2D.a().ordinal()) {
            case 0:
                z10 = obj instanceof Integer;
                break;
            case 1:
                z10 = obj instanceof Long;
                break;
            case 2:
                z10 = obj instanceof Float;
                break;
            case 3:
                z10 = obj instanceof Double;
                break;
            case 4:
                z10 = obj instanceof Boolean;
                break;
            case 5:
                z10 = obj instanceof String;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!(obj instanceof D0)) {
                    break;
                }
                if (obj instanceof C2924r1) {
                    this.f27849c = true;
                }
                this.f27847a.put(t10, obj);
                return;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof C2924r1) {
                    this.f27849c = true;
                }
                this.f27847a.put(t10, obj);
                return;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof I1)) {
                    break;
                }
                if (obj instanceof C2924r1) {
                    this.f27849c = true;
                }
                this.f27847a.put(t10, obj);
                return;
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t10.zza()), t10.d().a(), obj.getClass().getName()));
        }
    }

    public final boolean j() {
        return this.f27848b;
    }

    public final boolean k() {
        int iC = this.f27847a.c();
        for (int i10 = 0; i10 < iC; i10++) {
            if (!n(this.f27847a.g(i10))) {
                return false;
            }
        }
        Iterator it = this.f27847a.d().iterator();
        while (it.hasNext()) {
            if (!n((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private U0(boolean z10) {
        g();
        g();
    }
}
