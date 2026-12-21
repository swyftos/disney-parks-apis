package L4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f5417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private S6 f5418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f5419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f5420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f5421e;

    public final E6 a(Boolean bool) {
        this.f5420d = bool;
        return this;
    }

    public final E6 b(Boolean bool) {
        this.f5421e = bool;
        return this;
    }

    public final E6 c(Long l10) {
        this.f5417a = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final E6 d(S6 s10) {
        this.f5418b = s10;
        return this;
    }

    public final E6 e(Boolean bool) {
        this.f5419c = bool;
        return this;
    }

    public final G6 f() {
        return new G6(this, null);
    }
}
