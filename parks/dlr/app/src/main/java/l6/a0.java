package l6;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a0 {
    public static final a0 c = new a0(0, false);
    public final int a;
    public final boolean b;

    public a0(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a0.class == obj.getClass()) {
            a0 a0Var = (a0) obj;
            if (this.a == a0Var.a && this.b == a0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
