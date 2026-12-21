package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z5 implements Y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F2 f27347e;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27343a = b2A.f("measurement.test.boolean_flag", false);
        f27344b = b2A.c("measurement.test.double_flag", -3.0d);
        f27345c = b2A.d("measurement.test.int_flag", -2L);
        f27346d = b2A.d("measurement.test.long_flag", -1L);
        f27347e = b2A.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final long c() {
        return ((Long) f27346d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final String d() {
        return (String) f27347e.b();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final boolean e() {
        return ((Boolean) f27343a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final double zza() {
        return ((Double) f27344b.b()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final long zzb() {
        return ((Long) f27345c.b()).longValue();
    }
}
