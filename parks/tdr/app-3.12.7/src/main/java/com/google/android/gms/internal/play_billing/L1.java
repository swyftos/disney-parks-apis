package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L1 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map.Entry f28818a;

    public final O1 a() {
        return (O1) this.f28818a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f28818a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((O1) this.f28818a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof InterfaceC2995f2) {
            return ((O1) this.f28818a.getValue()).c((InterfaceC2995f2) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
