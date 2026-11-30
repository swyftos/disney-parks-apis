package i30;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class k implements Comparable<k> {
    public final int height;
    public final int width;

    public k(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        int i = this.height * this.width;
        int i2 = kVar.height * kVar.width;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public k c() {
        return new k(this.height, this.width);
    }

    public k d(k kVar) {
        int i = this.width;
        int i2 = kVar.height;
        int i3 = i * i2;
        int i4 = kVar.width;
        int i5 = this.height;
        return i3 <= i4 * i5 ? new k(i4, (i5 * i4) / i) : new k((i * i2) / i5, i2);
    }

    public k e(k kVar) {
        int i = this.width;
        int i2 = kVar.height;
        int i3 = i * i2;
        int i4 = kVar.width;
        int i5 = this.height;
        return i3 >= i4 * i5 ? new k(i4, (i5 * i4) / i) : new k((i * i2) / i5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            k kVar = (k) obj;
            if (this.width == kVar.width && this.height == kVar.height) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
