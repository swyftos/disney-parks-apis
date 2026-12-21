package M4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L5 extends I2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N5 f8006c;

    L5(N5 n10, int i10) {
        super(n10.size(), i10);
        this.f8006c = n10;
    }

    @Override // M4.I2
    protected final Object a(int i10) {
        return this.f8006c.get(i10);
    }
}
