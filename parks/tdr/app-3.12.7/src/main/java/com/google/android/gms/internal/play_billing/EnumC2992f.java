package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
enum EnumC2992f {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final C f29109q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29111a;

    static {
        B b10 = new B();
        for (EnumC2992f enumC2992f : values()) {
            b10.a(Integer.valueOf(enumC2992f.f29111a), enumC2992f);
        }
        f29109q = b10.b();
    }

    EnumC2992f(int i10) {
        this.f29111a = i10;
    }

    static EnumC2992f a(int i10) {
        C c10 = f29109q;
        Integer numValueOf = Integer.valueOf(i10);
        return !c10.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC2992f) c10.get(numValueOf);
    }
}
