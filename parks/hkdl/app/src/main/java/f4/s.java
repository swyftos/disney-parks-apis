package f4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class s implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12481a = 2.0f;

    @Override // f4.m
    public float getInterpolation(float f6) {
        float f7 = f6 - 1.0f;
        float f8 = this.f12481a;
        return (f7 * f7 * (((f8 + 1.0f) * f7) + f8)) + 1.0f;
    }
}
