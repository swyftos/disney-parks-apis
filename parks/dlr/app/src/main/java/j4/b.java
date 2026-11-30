package j4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17098a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f17099b = 2.0d;

    @Override // j4.m
    public float getInterpolation(float f6) {
        return this.f17098a == 1.0f ? f6 * f6 : (float) Math.pow(f6, this.f17099b);
    }
}
