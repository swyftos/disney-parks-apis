package L4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Z0 f6153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f6154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1343t6 f6155c;

    public final W0 a(Integer num) {
        this.f6154b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final W0 b(C1343t6 c1343t6) {
        this.f6155c = c1343t6;
        return this;
    }

    public final W0 c(Z0 z10) {
        this.f6153a = z10;
        return this;
    }

    public final C1138b1 e() {
        return new C1138b1(this, null);
    }
}
