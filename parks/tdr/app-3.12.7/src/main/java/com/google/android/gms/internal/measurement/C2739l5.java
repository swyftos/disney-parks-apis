package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2739l5 implements InterfaceC2731k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F2 f27522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F2 f27523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F2 f27524g;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).b().a();
        f27518a = b2A.f("measurement.adid_zero.app_instance_id_fix", true);
        f27519b = b2A.f("measurement.adid_zero.service", true);
        f27520c = b2A.f("measurement.adid_zero.adid_uid", true);
        f27521d = b2A.f("measurement.adid_zero.only_request_adid_if_enabled", true);
        f27522e = b2A.f("measurement.adid_zero.remove_lair_if_adidzero_false", true);
        f27523f = b2A.f("measurement.adid_zero.remove_lair_if_userid_cleared", true);
        f27524g = b2A.f("measurement.adid_zero.remove_lair_on_id_value_change_only", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2731k5
    public final boolean zza() {
        return ((Boolean) f27521d.b()).booleanValue();
    }
}
