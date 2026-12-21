package L4;

/* JADX INFO: renamed from: L4.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1137b0 extends AbstractC1304q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1161d0 f6208c;

    C1137b0(AbstractC1161d0 abstractC1161d0, int i10) {
        super(abstractC1161d0.size(), i10);
        this.f6208c = abstractC1161d0;
    }

    @Override // L4.AbstractC1304q
    protected final Object a(int i10) {
        return this.f6208c.get(i10);
    }
}
