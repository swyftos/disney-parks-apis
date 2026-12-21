package p329z2;

/* JADX INFO: compiled from: MeanCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f61263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61264b;

    public void a(float f10) {
        float f11 = this.f61263a + f10;
        this.f61263a = f11;
        int i10 = this.f61264b + 1;
        this.f61264b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f61263a = f11 / 2.0f;
            this.f61264b = i10 / 2;
        }
    }
}
