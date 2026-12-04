package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1274t1 {
    private static final C1274t1 d = new C1274t1(true);
    final C1300y2 a = new C1270s2();
    private boolean b;
    private boolean c;

    private C1274t1() {
    }

    static int a(M2 m2, int i, Object obj) {
        int iC = AbstractC1225j1.c(i << 3);
        if (m2 == M2.l) {
            J1.d((InterfaceC1206f2) obj);
            iC += iC;
        }
        return iC + b(m2, obj);
    }

    static int b(M2 m2, Object obj) {
        int iG;
        int iC;
        M2 m3 = M2.c;
        N2 n2 = N2.INT;
        switch (m2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i = AbstractC1225j1.d;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i2 = AbstractC1225j1.d;
                return 4;
            case 2:
                return AbstractC1225j1.d(((Long) obj).longValue());
            case 3:
                return AbstractC1225j1.d(((Long) obj).longValue());
            case 4:
                return AbstractC1225j1.d(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i3 = AbstractC1225j1.d;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i4 = AbstractC1225j1.d;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i9 = AbstractC1225j1.d;
                return 1;
            case 8:
                if (!(obj instanceof AbstractC1195d1)) {
                    return AbstractC1225j1.b((String) obj);
                }
                int i10 = AbstractC1225j1.d;
                iG = ((AbstractC1195d1) obj).g();
                iC = AbstractC1225j1.c(iG);
                break;
                break;
            case 9:
                return ((InterfaceC1206f2) obj).i();
            case 10:
                if (!(obj instanceof O1)) {
                    return AbstractC1225j1.C((InterfaceC1206f2) obj);
                }
                int i11 = AbstractC1225j1.d;
                iG = ((O1) obj).a();
                iC = AbstractC1225j1.c(iG);
                break;
                break;
            case 11:
                if (!(obj instanceof AbstractC1195d1)) {
                    int i12 = AbstractC1225j1.d;
                    iG = ((byte[]) obj).length;
                    iC = AbstractC1225j1.c(iG);
                } else {
                    int i13 = AbstractC1225j1.d;
                    iG = ((AbstractC1195d1) obj).g();
                    iC = AbstractC1225j1.c(iG);
                }
                break;
            case 12:
                return AbstractC1225j1.c(((Integer) obj).intValue());
            case 13:
                return obj instanceof F1 ? AbstractC1225j1.d(((F1) obj).zza()) : AbstractC1225j1.d(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                int i14 = AbstractC1225j1.d;
                return 4;
            case 15:
                ((Long) obj).getClass();
                int i15 = AbstractC1225j1.d;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC1225j1.c((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC1225j1.d((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iC + iG;
    }

    public static int c(InterfaceC1269s1 interfaceC1269s1, Object obj) {
        M2 m2Zzb = interfaceC1269s1.zzb();
        int iZza = interfaceC1269s1.zza();
        if (!interfaceC1269s1.e()) {
            return a(m2Zzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i = 0;
        if (!interfaceC1269s1.d()) {
            int iA = 0;
            while (i < size) {
                iA += a(m2Zzb, iZza, list.get(i));
                i++;
            }
            return iA;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iB = 0;
        while (i < size) {
            iB += b(m2Zzb, list.get(i));
            i++;
        }
        return AbstractC1225j1.c(iZza << 3) + iB + AbstractC1225j1.c(iB);
    }

    public static C1274t1 e() {
        return d;
    }

    private static boolean j(Map.Entry entry) {
        InterfaceC1269s1 interfaceC1269s1 = (InterfaceC1269s1) entry.getKey();
        if (interfaceC1269s1.c() != N2.MESSAGE) {
            return true;
        }
        if (!interfaceC1269s1.e()) {
            return k(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!k(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean k(Object obj) {
        if (obj instanceof InterfaceC1211g2) {
            return ((InterfaceC1211g2) obj).k();
        }
        if (obj instanceof O1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int l(Map.Entry entry) {
        int i;
        int iC;
        int iC2;
        InterfaceC1269s1 interfaceC1269s1 = (InterfaceC1269s1) entry.getKey();
        Object value = entry.getValue();
        if (interfaceC1269s1.c() != N2.MESSAGE || interfaceC1269s1.e() || interfaceC1269s1.d()) {
            return c(interfaceC1269s1, value);
        }
        if (value instanceof O1) {
            int iZza = ((InterfaceC1269s1) entry.getKey()).zza();
            int iC3 = AbstractC1225j1.c(8);
            i = iC3 + iC3;
            iC = AbstractC1225j1.c(16) + AbstractC1225j1.c(iZza);
            int iC4 = AbstractC1225j1.c(24);
            int iA = ((O1) value).a();
            iC2 = iC4 + AbstractC1225j1.c(iA) + iA;
        } else {
            int iZza2 = ((InterfaceC1269s1) entry.getKey()).zza();
            int iC5 = AbstractC1225j1.c(8);
            i = iC5 + iC5;
            iC = AbstractC1225j1.c(16) + AbstractC1225j1.c(iZza2);
            iC2 = AbstractC1225j1.c(24) + AbstractC1225j1.C((InterfaceC1206f2) value);
        }
        return i + iC + iC2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    private static final void m(InterfaceC1269s1 interfaceC1269s1, Object obj) {
        boolean z;
        interfaceC1269s1.zzb();
        byte[] bArr = J1.b;
        obj.getClass();
        M2 m2 = M2.c;
        N2 n2 = N2.INT;
        switch (r0.a()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof AbstractC1195d1) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof F1)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof InterfaceC1206f2) || (obj instanceof O1)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1269s1.zza()), interfaceC1269s1.zzb().a(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        C1274t1 c1274t1 = new C1274t1();
        C1300y2 c1300y2 = this.a;
        int iC = c1300y2.c();
        for (int i = 0; i < iC; i++) {
            Map.Entry entryG = c1300y2.g(i);
            c1274t1.h((InterfaceC1269s1) ((C1275t2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry : c1300y2.d()) {
            c1274t1.h((InterfaceC1269s1) entry.getKey(), entry.getValue());
        }
        c1274t1.c = this.c;
        return c1274t1;
    }

    public final int d() {
        C1300y2 c1300y2 = this.a;
        int iC = c1300y2.c();
        int iL = 0;
        for (int i = 0; i < iC; i++) {
            iL += l(c1300y2.g(i));
        }
        Iterator it = c1300y2.d().iterator();
        while (it.hasNext()) {
            iL += l((Map.Entry) it.next());
        }
        return iL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1274t1) {
            return this.a.equals(((C1274t1) obj).a);
        }
        return false;
    }

    public final Iterator f() {
        C1300y2 c1300y2 = this.a;
        if (c1300y2.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.c ? new M1(c1300y2.entrySet().iterator()) : c1300y2.entrySet().iterator();
    }

    public final void g() {
        if (this.b) {
            return;
        }
        C1300y2 c1300y2 = this.a;
        int iC = c1300y2.c();
        for (int i = 0; i < iC; i++) {
            Object value = c1300y2.g(i).getValue();
            if (value instanceof D1) {
                ((D1) value).y();
            }
        }
        Iterator it = c1300y2.d().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof D1) {
                ((D1) value2).y();
            }
        }
        c1300y2.a();
        this.b = true;
    }

    public final void h(InterfaceC1269s1 interfaceC1269s1, Object obj) {
        if (!interfaceC1269s1.e()) {
            m(interfaceC1269s1, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                m(interfaceC1269s1, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof O1) {
            this.c = true;
        }
        this.a.put(interfaceC1269s1, obj);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean i() {
        C1300y2 c1300y2 = this.a;
        int iC = c1300y2.c();
        for (int i = 0; i < iC; i++) {
            if (!j(c1300y2.g(i))) {
                return false;
            }
        }
        Iterator it = c1300y2.d().iterator();
        while (it.hasNext()) {
            if (!j((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private C1274t1(boolean z) {
        g();
        g();
    }
}
