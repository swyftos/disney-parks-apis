package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3063t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C3063t1 f29194d = new C3063t1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C3089y2 f29195a = new C3059s2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29197c;

    private C3063t1() {
    }

    static int a(M2 m10, int i10, Object obj) {
        int iC = AbstractC3014j1.c(i10 << 3);
        if (m10 == M2.f28834l) {
            J1.d((InterfaceC2995f2) obj);
            iC += iC;
        }
        return iC + b(m10, obj);
    }

    static int b(M2 m10, Object obj) {
        int iG;
        int iC;
        M2 m11 = M2.f28825c;
        N2 n10 = N2.INT;
        switch (m10.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i10 = AbstractC3014j1.f29147d;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i11 = AbstractC3014j1.f29147d;
                return 4;
            case 2:
                return AbstractC3014j1.d(((Long) obj).longValue());
            case 3:
                return AbstractC3014j1.d(((Long) obj).longValue());
            case 4:
                return AbstractC3014j1.d(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i12 = AbstractC3014j1.f29147d;
                return 8;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                int i13 = AbstractC3014j1.f29147d;
                return 4;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                int i14 = AbstractC3014j1.f29147d;
                return 1;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof AbstractC2984d1)) {
                    return AbstractC3014j1.b((String) obj);
                }
                int i15 = AbstractC3014j1.f29147d;
                iG = ((AbstractC2984d1) obj).g();
                iC = AbstractC3014j1.c(iG);
                break;
                break;
            case 9:
                return ((InterfaceC2995f2) obj).i();
            case 10:
                if (!(obj instanceof O1)) {
                    return AbstractC3014j1.C((InterfaceC2995f2) obj);
                }
                int i16 = AbstractC3014j1.f29147d;
                iG = ((O1) obj).a();
                iC = AbstractC3014j1.c(iG);
                break;
                break;
            case 11:
                if (!(obj instanceof AbstractC2984d1)) {
                    int i17 = AbstractC3014j1.f29147d;
                    iG = ((byte[]) obj).length;
                    iC = AbstractC3014j1.c(iG);
                } else {
                    int i18 = AbstractC3014j1.f29147d;
                    iG = ((AbstractC2984d1) obj).g();
                    iC = AbstractC3014j1.c(iG);
                }
                break;
            case 12:
                return AbstractC3014j1.c(((Integer) obj).intValue());
            case 13:
                return obj instanceof F1 ? AbstractC3014j1.d(((F1) obj).zza()) : AbstractC3014j1.d(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i19 = AbstractC3014j1.f29147d;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i20 = AbstractC3014j1.f29147d;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC3014j1.c((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC3014j1.d((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iC + iG;
    }

    public static int c(InterfaceC3058s1 interfaceC3058s1, Object obj) {
        M2 m2Zzb = interfaceC3058s1.zzb();
        int iZza = interfaceC3058s1.zza();
        if (!interfaceC3058s1.e()) {
            return a(m2Zzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!interfaceC3058s1.d()) {
            int iA = 0;
            while (i10 < size) {
                iA += a(m2Zzb, iZza, list.get(i10));
                i10++;
            }
            return iA;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iB = 0;
        while (i10 < size) {
            iB += b(m2Zzb, list.get(i10));
            i10++;
        }
        return AbstractC3014j1.c(iZza << 3) + iB + AbstractC3014j1.c(iB);
    }

    public static C3063t1 e() {
        return f29194d;
    }

    private static boolean j(Map.Entry entry) {
        InterfaceC3058s1 interfaceC3058s1 = (InterfaceC3058s1) entry.getKey();
        if (interfaceC3058s1.c() != N2.MESSAGE) {
            return true;
        }
        if (!interfaceC3058s1.e()) {
            return k(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!k(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private static boolean k(Object obj) {
        if (obj instanceof InterfaceC3000g2) {
            return ((InterfaceC3000g2) obj).k();
        }
        if (obj instanceof O1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int l(Map.Entry entry) {
        int i10;
        int iC;
        int iC2;
        InterfaceC3058s1 interfaceC3058s1 = (InterfaceC3058s1) entry.getKey();
        Object value = entry.getValue();
        if (interfaceC3058s1.c() != N2.MESSAGE || interfaceC3058s1.e() || interfaceC3058s1.d()) {
            return c(interfaceC3058s1, value);
        }
        if (value instanceof O1) {
            int iZza = ((InterfaceC3058s1) entry.getKey()).zza();
            int iC3 = AbstractC3014j1.c(8);
            i10 = iC3 + iC3;
            iC = AbstractC3014j1.c(16) + AbstractC3014j1.c(iZza);
            int iC4 = AbstractC3014j1.c(24);
            int iA = ((O1) value).a();
            iC2 = iC4 + AbstractC3014j1.c(iA) + iA;
        } else {
            int iZza2 = ((InterfaceC3058s1) entry.getKey()).zza();
            int iC5 = AbstractC3014j1.c(8);
            i10 = iC5 + iC5;
            iC = AbstractC3014j1.c(16) + AbstractC3014j1.c(iZza2);
            iC2 = AbstractC3014j1.c(24) + AbstractC3014j1.C((InterfaceC2995f2) value);
        }
        return i10 + iC + iC2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    private static final void m(InterfaceC3058s1 interfaceC3058s1, Object obj) {
        boolean z10;
        M2 m2Zzb = interfaceC3058s1.zzb();
        byte[] bArr = J1.f28800b;
        obj.getClass();
        M2 m10 = M2.f28825c;
        N2 n10 = N2.INT;
        switch (m2Zzb.a().ordinal()) {
            case 0:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case 1:
                z10 = obj instanceof Long;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case 2:
                z10 = obj instanceof Float;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case 3:
                z10 = obj instanceof Double;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case 4:
                z10 = obj instanceof Boolean;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case 5:
                z10 = obj instanceof String;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if ((obj instanceof AbstractC2984d1) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if ((obj instanceof Integer) || (obj instanceof F1)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                if ((obj instanceof InterfaceC2995f2) || (obj instanceof O1)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC3058s1.zza()), interfaceC3058s1.zzb().a(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        C3063t1 c3063t1 = new C3063t1();
        C3089y2 c3089y2 = this.f29195a;
        int iC = c3089y2.c();
        for (int i10 = 0; i10 < iC; i10++) {
            Map.Entry entryG = c3089y2.g(i10);
            c3063t1.h((InterfaceC3058s1) ((C3064t2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry : c3089y2.d()) {
            c3063t1.h((InterfaceC3058s1) entry.getKey(), entry.getValue());
        }
        c3063t1.f29197c = this.f29197c;
        return c3063t1;
    }

    public final int d() {
        C3089y2 c3089y2 = this.f29195a;
        int iC = c3089y2.c();
        int iL = 0;
        for (int i10 = 0; i10 < iC; i10++) {
            iL += l(c3089y2.g(i10));
        }
        Iterator it = c3089y2.d().iterator();
        while (it.hasNext()) {
            iL += l((Map.Entry) it.next());
        }
        return iL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3063t1) {
            return this.f29195a.equals(((C3063t1) obj).f29195a);
        }
        return false;
    }

    public final Iterator f() {
        C3089y2 c3089y2 = this.f29195a;
        if (c3089y2.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f29197c ? new M1(c3089y2.entrySet().iterator()) : c3089y2.entrySet().iterator();
    }

    public final void g() {
        if (this.f29196b) {
            return;
        }
        C3089y2 c3089y2 = this.f29195a;
        int iC = c3089y2.c();
        for (int i10 = 0; i10 < iC; i10++) {
            Object value = c3089y2.g(i10).getValue();
            if (value instanceof D1) {
                ((D1) value).y();
            }
        }
        Iterator it = c3089y2.d().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof D1) {
                ((D1) value2).y();
            }
        }
        c3089y2.a();
        this.f29196b = true;
    }

    public final void h(InterfaceC3058s1 interfaceC3058s1, Object obj) {
        if (!interfaceC3058s1.e()) {
            m(interfaceC3058s1, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                m(interfaceC3058s1, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof O1) {
            this.f29197c = true;
        }
        this.f29195a.put(interfaceC3058s1, obj);
    }

    public final int hashCode() {
        return this.f29195a.hashCode();
    }

    public final boolean i() {
        C3089y2 c3089y2 = this.f29195a;
        int iC = c3089y2.c();
        for (int i10 = 0; i10 < iC; i10++) {
            if (!j(c3089y2.g(i10))) {
                return false;
            }
        }
        Iterator it = c3089y2.d().iterator();
        while (it.hasNext()) {
            if (!j((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private C3063t1(boolean z10) {
        g();
        g();
    }
}
