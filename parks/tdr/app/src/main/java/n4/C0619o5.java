package N4;

/* JADX INFO: renamed from: N4.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0619o5 extends AbstractC0646s5 {
    private final String a;
    private final boolean b;
    private final int c;

    /* synthetic */ C0619o5(String str, boolean z, int i, C0605m5 c0605m5) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // N4.AbstractC0646s5
    public final int a() {
        return this.c;
    }

    @Override // N4.AbstractC0646s5
    public final String b() {
        return this.a;
    }

    @Override // N4.AbstractC0646s5
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0646s5) {
            AbstractC0646s5 abstractC0646s5 = (AbstractC0646s5) obj;
            if (this.a.equals(abstractC0646s5.b()) && this.b == abstractC0646s5.c() && this.c == abstractC0646s5.a()) {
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
