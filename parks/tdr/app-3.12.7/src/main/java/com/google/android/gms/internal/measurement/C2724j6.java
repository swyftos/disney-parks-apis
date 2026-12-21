package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2724j6 implements InterfaceC2716i6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F2 f27495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F2 f27496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F2 f27497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F2 f27498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F2 f27499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final F2 f27500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final F2 f27501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final F2 f27502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final F2 f27503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final F2 f27504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final F2 f27505o;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).b().a();
        f27491a = b2A.f("measurement.redaction.app_instance_id", true);
        f27492b = b2A.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        f27493c = b2A.f("measurement.redaction.config_redacted_fields", true);
        f27494d = b2A.f("measurement.redaction.device_info", true);
        f27495e = b2A.f("measurement.redaction.e_tag", true);
        f27496f = b2A.f("measurement.redaction.enhanced_uid", true);
        f27497g = b2A.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        f27498h = b2A.f("measurement.redaction.google_signals", true);
        f27499i = b2A.f("measurement.redaction.no_aiid_in_config_request", true);
        f27500j = b2A.f("measurement.redaction.retain_major_os_version", true);
        f27501k = b2A.f("measurement.redaction.scion_payload_generator", false);
        f27502l = b2A.f("measurement.redaction.upload_redacted_fields", true);
        f27503m = b2A.f("measurement.redaction.upload_subdomain_override", true);
        f27504n = b2A.f("measurement.redaction.user_id", true);
        f27505o = b2A.d("measurement.id.redaction", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean a() {
        return ((Boolean) f27498h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean b() {
        return ((Boolean) f27497g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean c() {
        return ((Boolean) f27492b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean d() {
        return ((Boolean) f27493c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean e() {
        return ((Boolean) f27494d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean f() {
        return ((Boolean) f27495e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean g() {
        return ((Boolean) f27502l.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean h() {
        return ((Boolean) f27496f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean i() {
        return ((Boolean) f27499i.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean j() {
        return ((Boolean) f27504n.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean k() {
        return ((Boolean) f27500j.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean n() {
        return ((Boolean) f27501k.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean u() {
        return ((Boolean) f27503m.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2716i6
    public final boolean zzb() {
        return ((Boolean) f27491a.b()).booleanValue();
    }
}
