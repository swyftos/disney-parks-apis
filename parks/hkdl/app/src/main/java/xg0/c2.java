package xg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c2 {
    public final int a;
    public final int b;

    public c2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return this.a == c2Var.a && this.b == c2Var.b;
    }

    public final int hashCode() {
        return (this.a * 32713) + this.b;
    }
}
