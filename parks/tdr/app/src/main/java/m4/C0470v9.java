package M4;

/* JADX INFO: renamed from: M4.v9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0470v9 extends AbstractC0514z9 {
    private final String a;
    private final boolean b;
    private final int c;

    /* synthetic */ C0470v9(String str, boolean z, int i, C0459u9 c0459u9) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // M4.AbstractC0514z9
    public final int a() {
        return this.c;
    }

    @Override // M4.AbstractC0514z9
    public final String b() {
        return this.a;
    }

    @Override // M4.AbstractC0514z9
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0514z9) {
            AbstractC0514z9 abstractC0514z9 = (AbstractC0514z9) obj;
            if (this.a.equals(abstractC0514z9.b()) && this.b == abstractC0514z9.c() && this.c == abstractC0514z9.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        return this.c ^ (((iHashCode * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.a + ", enableFirelog=" + this.b + ", firelogEventType=" + this.c + "}";
    }
}
