package N4;

/* JADX INFO: renamed from: N4.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0598l5 extends AbstractC0639r5 {
    private String a;
    private boolean b;
    private int c;
    private byte d;

    C0598l5() {
    }

    @Override // N4.AbstractC0639r5
    public final AbstractC0639r5 a(boolean z) {
        this.b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // N4.AbstractC0639r5
    public final AbstractC0639r5 b(int i) {
        this.c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // N4.AbstractC0639r5
    public final AbstractC0646s5 c() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new C0619o5(str, this.b, this.c, null);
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

    public final AbstractC0639r5 d(String str) {
        this.a = "vision-common";
        return this;
    }
}
