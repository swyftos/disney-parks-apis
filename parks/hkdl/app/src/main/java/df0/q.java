package df0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class q implements v {
    private final long a;

    q(long j) {
        this.a = j;
    }

    public long a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && q.class == obj.getClass() && this.a == ((q) obj).a;
    }

    public int hashCode() {
        return (int) this.a;
    }

    public String toString() {
        return "SetRetryDelayEvent(" + this.a + ")";
    }
}
