package K0;

/* JADX INFO: renamed from: K0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuxEffectInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0398e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1795b;

    public C0398e(int i5, float f5) {
        this.f1794a = i5;
        this.f1795b = f5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0398e.class == obj.getClass()) {
            C0398e c0398e = (C0398e) obj;
            if (this.f1794a == c0398e.f1794a && Float.compare(c0398e.f1795b, this.f1795b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f1794a) * 31) + Float.floatToIntBits(this.f1795b);
    }
}
