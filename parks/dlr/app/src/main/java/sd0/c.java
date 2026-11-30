package sd0;

import com.google.zxing.t;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class c {
    private final int a;
    private final int[] b;
    private final t[] c;

    public c(int i, int[] iArr, int i2, int i3, int i4) {
        this.a = i;
        this.b = iArr;
        float f = i2;
        float f2 = i4;
        this.c = new t[]{new t(f, f2), new t(i3, f2)};
    }

    public t[] a() {
        return this.c;
    }

    public int[] b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public int hashCode() {
        return this.a;
    }
}
