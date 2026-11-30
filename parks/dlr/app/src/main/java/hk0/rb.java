package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rb {
    public final int a;
    public final long b;

    public rb(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) obj;
        return this.a == rbVar.a && this.b == rbVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ThreadMetadata(androidTid=" + this.a + ", creationElapsedTimeMs=" + this.b + ')';
    }
}
