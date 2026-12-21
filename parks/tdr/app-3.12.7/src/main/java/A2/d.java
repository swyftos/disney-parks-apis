package A2;

/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f130b;

    public d(float f10, float f11) {
        this.f129a = f10;
        this.f130b = f11;
    }

    public boolean a(float f10, float f11) {
        return this.f129a == f10 && this.f130b == f11;
    }

    public float b() {
        return this.f129a;
    }

    public float c() {
        return this.f130b;
    }

    public void d(float f10, float f11) {
        this.f129a = f10;
        this.f130b = f11;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
