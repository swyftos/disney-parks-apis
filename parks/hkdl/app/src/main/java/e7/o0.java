package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o0 {
    public static final o0 c = new o0(0, 0);
    public final long a;
    public final long b;

    public o0(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o0.class == obj.getClass()) {
            o0 o0Var = (o0) obj;
            if (this.a == o0Var.a && this.b == o0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.b + "]";
    }
}
