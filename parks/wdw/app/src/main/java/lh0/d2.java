package lh0;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 {
    public final int a;
    public final int b;

    public d2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return this.a == d2Var.a && this.b == d2Var.b;
    }

    public final int hashCode() {
        return (this.a * 32713) + this.b;
    }
}
