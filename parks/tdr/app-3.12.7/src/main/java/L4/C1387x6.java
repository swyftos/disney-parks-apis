package L4;

/* JADX INFO: renamed from: L4.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1387x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumC1398y6 f6571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f6572b;

    public final C1387x6 a(EnumC1398y6 enumC1398y6) {
        this.f6571a = enumC1398y6;
        return this;
    }

    public final C1387x6 b(Integer num) {
        this.f6572b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final A6 d() {
        return new A6(this, null);
    }
}
