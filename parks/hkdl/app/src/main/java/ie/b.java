package ie;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b {
    private float a;
    private float b;
    private float c;
    private int d;
    private float[] e = null;

    public b(float f, float f2, float f3, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
    }

    public void a(Paint paint) {
        if (Color.alpha(this.d) > 0) {
            paint.setShadowLayer(Math.max(this.a, Float.MIN_VALUE), this.b, this.c, this.d);
        } else {
            paint.clearShadowLayer();
        }
    }

    public void b(k.a aVar) {
        if (Color.alpha(this.d) > 0) {
            aVar.d = this;
        } else {
            aVar.d = null;
        }
    }

    public void c(int i, Paint paint) {
        int iL = l.l(Color.alpha(this.d), j.c(i, 0, 255));
        if (iL <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.a, Float.MIN_VALUE), this.b, this.c, Color.argb(iL, Color.red(this.d), Color.green(this.d), Color.blue(this.d)));
        }
    }

    public void d(int i, k.a aVar) {
        b bVar = new b(this);
        aVar.d = bVar;
        bVar.i(i);
    }

    public int e() {
        return this.d;
    }

    public float f() {
        return this.b;
    }

    public float g() {
        return this.c;
    }

    public float h() {
        return this.a;
    }

    public void i(int i) {
        this.d = Color.argb(Math.round((Color.alpha(this.d) * j.c(i, 0, 255)) / 255.0f), Color.red(this.d), Color.green(this.d), Color.blue(this.d));
    }

    public boolean j(b bVar) {
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
    }

    public void k(Matrix matrix) {
        if (this.e == null) {
            this.e = new float[2];
        }
        float[] fArr = this.e;
        fArr[0] = this.b;
        fArr[1] = this.c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.e;
        this.b = fArr2[0];
        this.c = fArr2[1];
        this.a = matrix.mapRadius(this.a);
    }

    public b(b bVar) {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
    }
}
