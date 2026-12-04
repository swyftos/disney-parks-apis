package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class A3 {
    private static final A3 d = new A3(true);
    final M4 a = new B4(16);
    private boolean b;
    private boolean c;

    private A3() {
    }

    public static A3 a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x003d A[RETURN] */
    private static final void d(InterfaceC1046z3 interfaceC1046z3, Object obj) {
        boolean z;
        interfaceC1046z3.zzb();
        Q3.e(obj);
        EnumC0910g5 enumC0910g5 = EnumC0910g5.b;
        EnumC0918h5 enumC0918h5 = EnumC0918h5.INT;
        switch (r0.a()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof AbstractC0932j3) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case ENUM:
                if (obj instanceof Integer) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            case MESSAGE:
                if (obj instanceof InterfaceC0964n4) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC1046z3.zza()), interfaceC1046z3.zzb().a(), obj.getClass().getName()));
        }
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.a.a();
        this.b = true;
    }

    public final void c(InterfaceC1046z3 interfaceC1046z3, Object obj) {
        if (!interfaceC1046z3.c()) {
            d(interfaceC1046z3, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d(interfaceC1046z3, arrayList.get(i));
            }
            obj = arrayList;
        }
        this.a.put(interfaceC1046z3, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        A3 a3 = new A3();
        for (int i = 0; i < this.a.b(); i++) {
            Map.Entry entryG = this.a.g(i);
            a3.c((InterfaceC1046z3) entryG.getKey(), entryG.getValue());
        }
        for (Map.Entry entry : this.a.c()) {
            a3.c((InterfaceC1046z3) entry.getKey(), entry.getValue());
        }
        a3.c = this.c;
        return a3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A3) {
            return this.a.equals(((A3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    private A3(boolean z) {
        b();
        b();
    }
}
