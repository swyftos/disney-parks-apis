package A2;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f83a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84b;

    public void a(float f5) {
        float f6 = this.f83a + f5;
        this.f83a = f6;
        int i5 = this.f84b + 1;
        this.f84b = i5;
        if (i5 == Integer.MAX_VALUE) {
            this.f83a = f6 / 2.0f;
            this.f84b = i5 / 2;
        }
    }
}
