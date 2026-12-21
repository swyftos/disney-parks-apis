package L4;

import com.google.android.gms.common.internal.C2607l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S6 f6183a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f6185c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1314q9 f6187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1161d0 f6188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AbstractC1161d0 f6189g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f6184b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A6 f6186d = null;

    /* synthetic */ Z0(X0 x10, Y0 y10) {
        this.f6183a = x10.f6167a;
        this.f6185c = x10.f6168b;
        this.f6187e = x10.f6169c;
        this.f6188f = x10.f6170d;
        this.f6189g = x10.f6171e;
    }

    @K0(zza = p314y0.e.STRING_SET_FIELD_NUMBER)
    public final AbstractC1161d0 a() {
        return this.f6188f;
    }

    @K0(zza = p314y0.e.DOUBLE_FIELD_NUMBER)
    public final AbstractC1161d0 b() {
        return this.f6189g;
    }

    @K0(zza = 1)
    public final S6 c() {
        return this.f6183a;
    }

    @K0(zza = 5)
    public final C1314q9 d() {
        return this.f6187e;
    }

    @K0(zza = 3)
    public final Boolean e() {
        return this.f6185c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Z0)) {
            return false;
        }
        Z0 z10 = (Z0) obj;
        return C2607l.a(this.f6183a, z10.f6183a) && C2607l.a(null, null) && C2607l.a(this.f6185c, z10.f6185c) && C2607l.a(null, null) && C2607l.a(this.f6187e, z10.f6187e) && C2607l.a(this.f6188f, z10.f6188f) && C2607l.a(this.f6189g, z10.f6189g);
    }

    public final int hashCode() {
        return C2607l.b(this.f6183a, null, this.f6185c, null, this.f6187e, this.f6188f, this.f6189g);
    }
}
