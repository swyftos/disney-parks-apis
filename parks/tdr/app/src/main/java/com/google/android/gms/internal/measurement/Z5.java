package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z5 implements Y5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;
    public static final F2 e;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.f("measurement.test.boolean_flag", false);
        b = b2A.c("measurement.test.double_flag", -3.0d);
        c = b2A.d("measurement.test.int_flag", -2L);
        d = b2A.d("measurement.test.long_flag", -1L);
        e = b2A.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final long c() {
        return ((Long) d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final String d() {
        return (String) e.b();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final boolean e() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final double zza() {
        return ((Double) b.b()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.Y5
    public final long zzb() {
        return ((Long) c.b()).longValue();
    }
}
