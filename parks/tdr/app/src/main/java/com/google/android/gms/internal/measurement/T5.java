package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T5 implements S5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        b = b2A.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        c = b2A.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d = b2A.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.S5
    public final boolean zza() {
        return ((Boolean) c.b()).booleanValue();
    }
}
