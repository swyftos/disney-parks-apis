package L4;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class E extends I {
    private final String a;
    private final boolean b;
    private final int c;

    /* synthetic */ E(String str, boolean z, int i, D d) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // L4.I
    public final int a() {
        return this.c;
    }

    @Override // L4.I
    public final String b() {
        return this.a;
    }

    @Override // L4.I
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof I) {
            I i = (I) obj;
            if (this.a.equals(i.b()) && this.b == i.c() && this.c == i.a()) {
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
