package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class G4 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f27126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f27127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ M4 f27128c;

    G4(M4 m10, Comparable comparable, Object obj) {
        this.f27128c = m10;
        this.f27126a = comparable;
        this.f27127b = obj;
    }

    private static final boolean b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f27126a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f27126a.compareTo(((G4) obj).f27126a);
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
        return b(this.f27126a, entry.getKey()) && b(this.f27127b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f27126a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f27127b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f27126a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f27127b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f27128c.o();
        Object obj2 = this.f27127b;
        this.f27127b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f27126a) + "=" + String.valueOf(this.f27127b);
    }
}
