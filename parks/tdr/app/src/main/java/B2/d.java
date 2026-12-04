package B2;

/* JADX INFO: compiled from: ScaleXY.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f236b;

    public d(float f5, float f6) {
        this.f235a = f5;
        this.f236b = f6;
    }

    public boolean a(float f5, float f6) {
        return this.f235a == f5 && this.f236b == f6;
    }

    public float b() {
        return this.f235a;
    }

    public float c() {
        return this.f236b;
    }

    public void d(float f5, float f6) {
        this.f235a = f5;
        this.f236b = f6;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
