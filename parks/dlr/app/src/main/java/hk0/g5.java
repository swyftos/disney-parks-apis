package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g5 {
    public final int a;
    public final int b;

    public /* synthetic */ g5() {
        this(0, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) obj;
        return this.a == g5Var.a && this.b == g5Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AsyncRecordingConfig(asyncVideoFlag=" + this.a + ", asyncAudioFlag=" + this.b + ')';
    }

    public g5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
