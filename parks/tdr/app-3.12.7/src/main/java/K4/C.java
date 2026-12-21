package K4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f4503d;

    C() {
    }

    @Override // K4.H
    public final H a(boolean z10) {
        this.f4501b = true;
        this.f4503d = (byte) (1 | this.f4503d);
        return this;
    }

    @Override // K4.H
    public final H b(int i10) {
        this.f4502c = 1;
        this.f4503d = (byte) (this.f4503d | 2);
        return this;
    }

    @Override // K4.H
    public final I c() {
        String str;
        if (this.f4503d == 3 && (str = this.f4500a) != null) {
            return new E(str, this.f4501b, this.f4502c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f4500a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f4503d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f4503d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final H d(String str) {
        this.f4500a = "common";
        return this;
    }
}
