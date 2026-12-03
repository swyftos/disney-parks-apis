package p023e1;

/* JADX INFO: compiled from: SeekPoint.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f16999c = new K(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17001b;

    public K(long j5, long j6) {
        this.f17000a = j5;
        this.f17001b = j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k5 = (K) obj;
            if (this.f17000a == k5.f17000a && this.f17001b == k5.f17001b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f17000a) * 31) + ((int) this.f17001b);
    }

    public String toString() {
        return "[timeUs=" + this.f17000a + ", position=" + this.f17001b + "]";
    }
}
