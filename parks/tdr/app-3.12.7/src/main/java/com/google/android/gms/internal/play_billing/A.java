package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f28762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f28763c;

    A(Object obj, Object obj2, Object obj3) {
        this.f28761a = obj;
        this.f28762b = obj2;
        this.f28763c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f28763c;
        Object obj2 = this.f28762b;
        Object obj3 = this.f28761a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
