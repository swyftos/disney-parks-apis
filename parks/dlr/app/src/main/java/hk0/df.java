package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class df implements Cloneable {
    public long[] a;
    public int b;

    public df() {
        this(10);
    }

    public final void a(long j) {
        long[] jArr = this.a;
        int length = jArr.length;
        if (this.b + 1 > length) {
            long[] jArr2 = new long[length * 2];
            System.arraycopy(jArr, 0, jArr2, 0, length);
            this.a = jArr2;
        }
        long[] jArr3 = this.a;
        int i = this.b;
        this.b = i + 1;
        jArr3[i] = j;
    }

    public final Object clone() {
        df dfVar = new df(this.b);
        System.arraycopy(this.a, 0, dfVar.a, 0, this.b);
        dfVar.b = this.b;
        return dfVar;
    }

    public final String toString() {
        if (this.b == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a[0]);
        for (int i = 1; i != this.b; i++) {
            sb.append(", ");
            sb.append(this.a[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    public df(int i) {
        if (i >= 1) {
            this.a = new long[i];
            this.b = 0;
        } else {
            throw new IllegalArgumentException("The capacity should be positive:" + i);
        }
    }
}
