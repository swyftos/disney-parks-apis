package K4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class E extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4506c;

    /* synthetic */ E(String str, boolean z10, int i10, D d10) {
        this.f4504a = str;
        this.f4505b = z10;
        this.f4506c = i10;
    }

    @Override // K4.I
    public final int a() {
        return this.f4506c;
    }

    @Override // K4.I
    public final String b() {
        return this.f4504a;
    }

    @Override // K4.I
    public final boolean c() {
        return this.f4505b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof I) {
            I i10 = (I) obj;
            if (this.f4504a.equals(i10.b()) && this.f4505b == i10.c() && this.f4506c == i10.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4504a.hashCode() ^ 1000003;
        return this.f4506c ^ (((iHashCode * 1000003) ^ (true != this.f4505b ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f4504a + ", enableFirelog=" + this.f4505b + ", firelogEventType=" + this.f4506c + "}";
    }
}
