package N4;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class L5 extends I2 {
    private final N5 c;

    L5(N5 n9, int i) {
        super(n9.size(), i);
        this.c = n9;
    }

    @Override // N4.I2
    protected final Object a(int i) {
        return this.c.get(i);
    }
}
