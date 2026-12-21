package L4;

/* JADX INFO: renamed from: L4.t9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1346t9 extends AbstractC1401y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f6526d;

    C1346t9() {
    }

    @Override // L4.AbstractC1401y9
    public final AbstractC1401y9 a(boolean z10) {
        this.f6524b = true;
        this.f6526d = (byte) (1 | this.f6526d);
        return this;
    }

    @Override // L4.AbstractC1401y9
    public final AbstractC1401y9 b(int i10) {
        this.f6525c = 1;
        this.f6526d = (byte) (this.f6526d | 2);
        return this;
    }

    @Override // L4.AbstractC1401y9
    public final AbstractC1412z9 c() {
        String str;
        if (this.f6526d == 3 && (str = this.f6523a) != null) {
            return new C1368v9(str, this.f6524b, this.f6525c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f6523a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f6526d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f6526d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final AbstractC1401y9 d(String str) {
        this.f6523a = str;
        return this;
    }
}
