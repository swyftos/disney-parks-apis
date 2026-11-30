package f4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12410a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f12411b = 2.0d;

    @Override // f4.m
    public float getInterpolation(float f6) {
        return this.f12410a == 1.0f ? f6 * f6 : (float) Math.pow(f6, this.f12411b);
    }
}
