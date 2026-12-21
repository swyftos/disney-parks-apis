package M4;

/* JADX INFO: renamed from: M4.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1557l5 extends AbstractC1598r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f8374d;

    C1557l5() {
    }

    @Override // M4.AbstractC1598r5
    public final AbstractC1598r5 a(boolean z10) {
        this.f8372b = true;
        this.f8374d = (byte) (1 | this.f8374d);
        return this;
    }

    @Override // M4.AbstractC1598r5
    public final AbstractC1598r5 b(int i10) {
        this.f8373c = 1;
        this.f8374d = (byte) (this.f8374d | 2);
        return this;
    }

    @Override // M4.AbstractC1598r5
    public final AbstractC1605s5 c() {
        String str;
        if (this.f8374d == 3 && (str = this.f8371a) != null) {
            return new C1578o5(str, this.f8372b, this.f8373c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f8371a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f8374d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f8374d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final AbstractC1598r5 d(String str) {
        this.f8371a = "vision-common";
        return this;
    }
}
