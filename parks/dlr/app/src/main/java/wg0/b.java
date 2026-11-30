package wg0;

import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class b implements a {
    private float a;
    private float b;

    public b(float f, float f2) {
        this.b = f;
        this.a = f2;
    }

    @Override // wg0.a
    public void a(vg0.b bVar, Random random) {
        float fNextFloat = random.nextFloat();
        float f = this.a;
        float f2 = this.b;
        bVar.d = (fNextFloat * (f - f2)) + f2;
    }
}
