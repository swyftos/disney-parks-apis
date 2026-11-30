package x5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f22969b;

    public d(int i6, float f6) {
        this.f22968a = i6;
        this.f22969b = f6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f22968a == dVar.f22968a && Float.compare(dVar.f22969b, this.f22969b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f22968a) * 31) + Float.floatToIntBits(this.f22969b);
    }
}
