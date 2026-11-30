package u80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class h extends n {
    private final long a;

    h(long j) {
        this.a = j;
    }

    @Override // u80.n
    public long c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.a == ((n) obj).c();
    }

    public int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.a + "}";
    }
}
