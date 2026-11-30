package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ij {
    public final int a;
    public final int b;

    public ij(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij)) {
            return false;
        }
        ij ijVar = (ij) obj;
        return this.a == ijVar.a && this.b == ijVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "HevcTierLevel(tier=" + this.a + ", level=" + this.b + ')';
    }
}
