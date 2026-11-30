package f6;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i0 {
    public static final i0 c = new i0(0, false);
    public final int a;
    public final boolean b;

    public i0(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i0.class == obj.getClass()) {
            i0 i0Var = (i0) obj;
            if (this.a == i0Var.a && this.b == i0Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
