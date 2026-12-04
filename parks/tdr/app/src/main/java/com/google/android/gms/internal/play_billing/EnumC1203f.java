package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
enum EnumC1203f {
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

    private static final C q;
    private final int a;

    static {
        B b = new B();
        for (EnumC1203f enumC1203f : values()) {
            b.a(Integer.valueOf(enumC1203f.a), enumC1203f);
        }
        q = b.b();
    }

    EnumC1203f(int i) {
        this.a = i;
    }

    static EnumC1203f a(int i) {
        C c = q;
        Integer numValueOf = Integer.valueOf(i);
        return !c.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC1203f) c.get(numValueOf);
    }
}
