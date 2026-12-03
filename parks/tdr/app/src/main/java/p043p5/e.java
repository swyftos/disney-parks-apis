package p043p5;

/* JADX INFO: compiled from: CutCornerTreatment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class e extends d {
    float a = -1.0f;

    @Override // p043p5.d
    public void a(m mVar, float f, float f2, float f3) {
        mVar.o(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double d = f3;
        double d2 = f2;
        mVar.m((float) (Math.sin(Math.toRadians(f)) * d * d2), (float) (Math.sin(Math.toRadians(90.0f - f)) * d * d2));
    }
}
