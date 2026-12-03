package M4;

/* JADX INFO: renamed from: M4.t9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0448t9 extends AbstractC0503y9 {
    private String a;
    private boolean b;
    private int c;
    private byte d;

    C0448t9() {
    }

    @Override // M4.AbstractC0503y9
    public final AbstractC0503y9 a(boolean z) {
        this.b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // M4.AbstractC0503y9
    public final AbstractC0503y9 b(int i) {
        this.c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // M4.AbstractC0503y9
    public final AbstractC0514z9 c() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new C0470v9(str, this.b, this.c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" libraryName");
        }
        if ((this.d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final AbstractC0503y9 d(String str) {
        this.a = str;
        return this;
    }
}
