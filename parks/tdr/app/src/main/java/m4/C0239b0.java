package M4;

/* JADX INFO: renamed from: M4.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0239b0 extends AbstractC0406q {
    private final AbstractC0263d0 c;

    C0239b0(AbstractC0263d0 abstractC0263d0, int i) {
        super(abstractC0263d0.size(), i);
        this.c = abstractC0263d0;
    }

    @Override // M4.AbstractC0406q
    protected final Object a(int i) {
        return this.c.get(i);
    }
}
