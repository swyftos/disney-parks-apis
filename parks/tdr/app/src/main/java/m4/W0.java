package M4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W0 {
    private Z0 a;
    private Integer b;
    private C0445t6 c;

    public final W0 a(Integer num) {
        this.b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final W0 b(C0445t6 c0445t6) {
        this.c = c0445t6;
        return this;
    }

    public final W0 c(Z0 z0) {
        this.a = z0;
        return this;
    }

    public final C0240b1 e() {
        return new C0240b1(this, null);
    }
}
