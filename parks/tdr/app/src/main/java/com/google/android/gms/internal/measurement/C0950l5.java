package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0950l5 implements InterfaceC0942k5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;
    public static final F2 e;
    public static final F2 f;
    public static final F2 g;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).b().a();
        a = b2A.f("measurement.adid_zero.app_instance_id_fix", true);
        b = b2A.f("measurement.adid_zero.service", true);
        c = b2A.f("measurement.adid_zero.adid_uid", true);
        d = b2A.f("measurement.adid_zero.only_request_adid_if_enabled", true);
        e = b2A.f("measurement.adid_zero.remove_lair_if_adidzero_false", true);
        f = b2A.f("measurement.adid_zero.remove_lair_if_userid_cleared", true);
        g = b2A.f("measurement.adid_zero.remove_lair_on_id_value_change_only", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0942k5
    public final boolean zza() {
        return ((Boolean) d.b()).booleanValue();
    }
}
