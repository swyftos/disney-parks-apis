package M4;

/* JADX INFO: renamed from: M4.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0489x6 {
    private EnumC0500y6 a;
    private Integer b;

    public final C0489x6 a(EnumC0500y6 enumC0500y6) {
        this.a = enumC0500y6;
        return this;
    }

    public final C0489x6 b(Integer num) {
        this.b = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final A6 d() {
        return new A6(this, null);
    }
}
