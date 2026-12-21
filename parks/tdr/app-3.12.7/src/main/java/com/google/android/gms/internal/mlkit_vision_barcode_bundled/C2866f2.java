package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2866f2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f28608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f28609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C2896l2 f28610c;

    C2866f2(C2896l2 c2896l2, Comparable comparable, Object obj) {
        this.f28610c = c2896l2;
        this.f28608a = comparable;
        this.f28609b = obj;
    }

    private static final boolean b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f28608a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f28608a.compareTo(((C2866f2) obj).f28608a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return b(this.f28608a, entry.getKey()) && b(this.f28609b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f28608a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f28609b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f28608a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f28609b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f28610c.p();
        Object obj2 = this.f28609b;
        this.f28609b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f28608a) + "=" + String.valueOf(this.f28609b);
    }
}
