package com.google.android.gms.internal.play_billing;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3064t2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f29198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f29199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C3089y2 f29200c;

    C3064t2(C3089y2 c3089y2, Comparable comparable, Object obj) {
        Objects.requireNonNull(c3089y2);
        this.f29200c = c3089y2;
        this.f29198a = comparable;
        this.f29199b = obj;
    }

    private static final boolean b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f29198a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f29198a.compareTo(((C3064t2) obj).f29198a);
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
        return b(this.f29198a, entry.getKey()) && b(this.f29199b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f29198a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f29199b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f29198a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f29199b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f29200c.p();
        Object obj2 = this.f29199b;
        this.f29199b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f29198a) + "=" + String.valueOf(this.f29199b);
    }
}
