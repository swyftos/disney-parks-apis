package M4;

/* JADX INFO: renamed from: M4.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1578o5 extends AbstractC1605s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8430c;

    /* synthetic */ C1578o5(String str, boolean z10, int i10, C1564m5 c1564m5) {
        this.f8428a = str;
        this.f8429b = z10;
        this.f8430c = i10;
    }

    @Override // M4.AbstractC1605s5
    public final int a() {
        return this.f8430c;
    }

    @Override // M4.AbstractC1605s5
    public final String b() {
        return this.f8428a;
    }

    @Override // M4.AbstractC1605s5
    public final boolean c() {
        return this.f8429b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1605s5) {
            AbstractC1605s5 abstractC1605s5 = (AbstractC1605s5) obj;
            if (this.f8428a.equals(abstractC1605s5.b()) && this.f8429b == abstractC1605s5.c() && this.f8430c == abstractC1605s5.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f8428a.hashCode() ^ 1000003;
        return this.f8430c ^ (((iHashCode * 1000003) ^ (true != this.f8429b ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f8428a + ", enableFirelog=" + this.f8429b + ", firelogEventType=" + this.f8430c + "}";
    }
}
