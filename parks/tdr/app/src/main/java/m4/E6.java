package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E6 {
    private Long a;
    private S6 b;
    private Boolean c;
    private Boolean d;
    private Boolean e;

    public final E6 a(Boolean bool) {
        this.d = bool;
        return this;
    }

    public final E6 b(Boolean bool) {
        this.e = bool;
        return this;
    }

    public final E6 c(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final E6 d(S6 s9) {
        this.b = s9;
        return this;
    }

    public final E6 e(Boolean bool) {
        this.c = bool;
        return this;
    }

    public final G6 f() {
        return new G6(this, null);
    }
}
