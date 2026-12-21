package p042d1;

/* JADX INFO: compiled from: SeekPoint.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f32506c = new K(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f32507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32508b;

    public K(long j10, long j11) {
        this.f32507a = j10;
        this.f32508b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k10 = (K) obj;
            if (this.f32507a == k10.f32507a && this.f32508b == k10.f32508b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f32507a) * 31) + ((int) this.f32508b);
    }

    public String toString() {
        return "[timeUs=" + this.f32507a + ", position=" + this.f32508b + "]";
    }
}
