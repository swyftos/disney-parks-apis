package l6;

/* JADX INFO: loaded from: classes13.dex */
public final class c0 {
    public static final c0 c = new c0(0, false);
    public final int a;
    public final boolean b;

    public c0(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0.class == obj.getClass()) {
            c0 c0Var = (c0) obj;
            if (this.a == c0Var.a && this.b == c0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
