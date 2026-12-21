package L4;

import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC1398y6 f5363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f5364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f5365c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f5366d = null;

    /* synthetic */ A6(C1387x6 c1387x6, C1409z6 c1409z6) {
        this.f5363a = c1387x6.f6571a;
        this.f5364b = c1387x6.f6572b;
    }

    @K0(zza = 1)
    public final EnumC1398y6 a() {
        return this.f5363a;
    }

    @K0(zza = 2)
    public final Integer b() {
        return this.f5364b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A6)) {
            return false;
        }
        A6 a10 = (A6) obj;
        return C2607l.a(this.f5363a, a10.f5363a) && C2607l.a(this.f5364b, a10.f5364b) && C2607l.a(null, null) && C2607l.a(null, null);
    }

    public final int hashCode() {
        return C2607l.b(this.f5363a, this.f5364b, null, null);
    }
}
