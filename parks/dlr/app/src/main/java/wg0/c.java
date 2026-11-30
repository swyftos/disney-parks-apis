package wg0;

import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class c implements a {
    private float a;
    private float b;
    private int c;
    private int d;

    public c(float f, float f2, int i, int i2) {
        int i3;
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        while (true) {
            int i4 = this.c;
            if (i4 >= 0) {
                break;
            } else {
                this.c = i4 + 360;
            }
        }
        while (true) {
            i3 = this.d;
            if (i3 >= 0) {
                break;
            } else {
                this.d = i3 + 360;
            }
        }
        int i5 = this.c;
        if (i5 > i3) {
            this.c = i3;
            this.d = i5;
        }
    }

    @Override // wg0.a
    public void a(vg0.b bVar, Random random) {
        float fNextFloat = random.nextFloat();
        float f = this.b;
        float f2 = this.a;
        float f3 = (fNextFloat * (f - f2)) + f2;
        int i = this.d;
        int iNextInt = this.c;
        if (i != iNextInt) {
            iNextInt = random.nextInt(i - iNextInt) + this.c;
        }
        double d = f3;
        double d2 = (float) ((((double) iNextInt) * 3.141592653589793d) / 180.0d);
        bVar.h = (float) (Math.cos(d2) * d);
        bVar.i = (float) (d * Math.sin(d2));
    }
}
