package L4;

/* JADX INFO: renamed from: L4.v9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C1368v9 extends AbstractC1412z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6557c;

    /* synthetic */ C1368v9(String str, boolean z10, int i10, C1357u9 c1357u9) {
        this.f6555a = str;
        this.f6556b = z10;
        this.f6557c = i10;
    }

    @Override // L4.AbstractC1412z9
    public final int a() {
        return this.f6557c;
    }

    @Override // L4.AbstractC1412z9
    public final String b() {
        return this.f6555a;
    }

    @Override // L4.AbstractC1412z9
    public final boolean c() {
        return this.f6556b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1412z9) {
            AbstractC1412z9 abstractC1412z9 = (AbstractC1412z9) obj;
            if (this.f6555a.equals(abstractC1412z9.b()) && this.f6556b == abstractC1412z9.c() && this.f6557c == abstractC1412z9.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f6555a.hashCode() ^ 1000003;
        return this.f6557c ^ (((iHashCode * 1000003) ^ (true != this.f6556b ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f6555a + ", enableFirelog=" + this.f6556b + ", firelogEventType=" + this.f6557c + "}";
    }
}
