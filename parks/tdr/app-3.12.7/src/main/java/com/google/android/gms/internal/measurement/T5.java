package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class T5 implements S5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27294d;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27291a = b2A.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        f27292b = b2A.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        f27293c = b2A.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f27294d = b2A.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.S5
    public final boolean zza() {
        return ((Boolean) f27293c.b()).booleanValue();
    }
}
