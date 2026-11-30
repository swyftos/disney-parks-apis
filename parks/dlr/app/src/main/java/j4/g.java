package j4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class g implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17154a = 2.0f;

    @Override // j4.m
    public float getInterpolation(float f6) {
        float f7 = this.f17154a;
        return f6 * f6 * (((1.0f + f7) * f6) - f7);
    }
}
