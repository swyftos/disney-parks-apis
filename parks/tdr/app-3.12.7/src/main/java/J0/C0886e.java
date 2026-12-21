package J0;

/* JADX INFO: renamed from: J0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuxEffectInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0886e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3350b;

    public C0886e(int i10, float f10) {
        this.f3349a = i10;
        this.f3350b = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0886e.class == obj.getClass()) {
            C0886e c0886e = (C0886e) obj;
            if (this.f3349a == c0886e.f3349a && Float.compare(c0886e.f3350b, this.f3350b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f3349a) * 31) + Float.floatToIntBits(this.f3350b);
    }
}
