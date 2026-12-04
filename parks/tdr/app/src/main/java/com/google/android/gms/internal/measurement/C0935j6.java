package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0935j6 implements InterfaceC0927i6 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;
    public static final F2 e;
    public static final F2 f;
    public static final F2 g;
    public static final F2 h;
    public static final F2 i;
    public static final F2 j;
    public static final F2 k;
    public static final F2 l;
    public static final F2 m;
    public static final F2 n;
    public static final F2 o;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).b().a();
        a = b2A.f("measurement.redaction.app_instance_id", true);
        b = b2A.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        c = b2A.f("measurement.redaction.config_redacted_fields", true);
        d = b2A.f("measurement.redaction.device_info", true);
        e = b2A.f("measurement.redaction.e_tag", true);
        f = b2A.f("measurement.redaction.enhanced_uid", true);
        g = b2A.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        h = b2A.f("measurement.redaction.google_signals", true);
        i = b2A.f("measurement.redaction.no_aiid_in_config_request", true);
        j = b2A.f("measurement.redaction.retain_major_os_version", true);
        k = b2A.f("measurement.redaction.scion_payload_generator", false);
        l = b2A.f("measurement.redaction.upload_redacted_fields", true);
        m = b2A.f("measurement.redaction.upload_subdomain_override", true);
        n = b2A.f("measurement.redaction.user_id", true);
        o = b2A.d("measurement.id.redaction", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean a() {
        return ((Boolean) h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean b() {
        return ((Boolean) g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean d() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean e() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean f() {
        return ((Boolean) e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean g() {
        return ((Boolean) l.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean h() {
        return ((Boolean) f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean i() {
        return ((Boolean) i.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean j() {
        return ((Boolean) n.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean k() {
        return ((Boolean) j.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean n() {
        return ((Boolean) k.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean u() {
        return ((Boolean) m.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0927i6
    public final boolean zzb() {
        return ((Boolean) a.b()).booleanValue();
    }
}
