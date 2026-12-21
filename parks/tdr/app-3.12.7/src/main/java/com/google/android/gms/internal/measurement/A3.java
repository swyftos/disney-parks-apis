package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final A3 f26982d = new A3(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final M4 f26983a = new B4(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26985c;

    private A3() {
    }

    public static A3 a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x003d A[RETURN] */
    private static final void d(InterfaceC2835z3 interfaceC2835z3, Object obj) {
        boolean z10;
        EnumC2699g5 enumC2699g5Zzb = interfaceC2835z3.zzb();
        Q3.e(obj);
        EnumC2699g5 enumC2699g5 = EnumC2699g5.f27426b;
        EnumC2707h5 enumC2707h5 = EnumC2707h5.INT;
        switch (enumC2699g5Zzb.a().ordinal()) {
            case 0:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case 1:
                z10 = obj instanceof Long;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case 2:
                z10 = obj instanceof Float;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case 3:
                z10 = obj instanceof Double;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case 4:
                z10 = obj instanceof Boolean;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case 5:
                z10 = obj instanceof String;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                if ((obj instanceof AbstractC2721j3) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (obj instanceof Integer) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                if (obj instanceof InterfaceC2753n4) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2835z3.zza()), interfaceC2835z3.zzb().a(), obj.getClass().getName()));
        }
    }

    public final void b() {
        if (this.f26984b) {
            return;
        }
        this.f26983a.a();
        this.f26984b = true;
    }

    public final void c(InterfaceC2835z3 interfaceC2835z3, Object obj) {
        if (!interfaceC2835z3.c()) {
            d(interfaceC2835z3, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                d(interfaceC2835z3, arrayList.get(i10));
            }
            obj = arrayList;
        }
        this.f26983a.put(interfaceC2835z3, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        A3 a10 = new A3();
        for (int i10 = 0; i10 < this.f26983a.b(); i10++) {
            Map.Entry entryG = this.f26983a.g(i10);
            a10.c((InterfaceC2835z3) entryG.getKey(), entryG.getValue());
        }
        for (Map.Entry entry : this.f26983a.c()) {
            a10.c((InterfaceC2835z3) entry.getKey(), entry.getValue());
        }
        a10.f26985c = this.f26985c;
        return a10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A3) {
            return this.f26983a.equals(((A3) obj).f26983a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26983a.hashCode();
    }

    private A3(boolean z10) {
        b();
        b();
    }
}
