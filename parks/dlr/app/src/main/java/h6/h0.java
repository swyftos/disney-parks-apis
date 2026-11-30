package h6;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h0 extends IllegalStateException {
    public final int a;
    public final int b;

    public h0(int i, int i2) {
        super(a(i, i2));
        this.a = i;
        this.b = i2;
    }

    private static String a(int i, int i2) {
        if (i == 0) {
            return "Player stuck buffering and not loading for " + i2 + " ms";
        }
        if (i == 1) {
            return "Player stuck buffering with no progress for " + i2 + " ms";
        }
        if (i == 2) {
            return "Player stuck playing with no progress for " + i2 + " ms";
        }
        if (i == 3) {
            return "Player stuck playing without ending for " + i2 + " ms";
        }
        if (i != 4) {
            throw new IllegalStateException();
        }
        return "Player stuck suppressed for " + i2 + " ms";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h0.class == obj.getClass()) {
            h0 h0Var = (h0) obj;
            if (this.a == h0Var.a && this.b == h0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
