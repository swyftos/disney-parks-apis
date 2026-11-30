package vg0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class b {
    protected Bitmap a;
    public float b;
    public float c;
    public float d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    private Matrix l;
    private Paint m;
    private float n;
    private float o;
    private float p;
    private long q;
    protected long r;
    private int s;
    private int t;
    private List<xg0.a> u;

    protected b() {
        this.d = 1.0f;
        this.e = 255;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.l = new Matrix();
        this.m = new Paint();
    }

    public b a(long j, List<xg0.a> list) {
        this.r = j;
        this.u = list;
        return this;
    }

    public void b(long j, float f, float f2) {
        this.s = this.a.getWidth() / 2;
        int height = this.a.getHeight() / 2;
        this.t = height;
        float f3 = f - this.s;
        this.n = f3;
        float f4 = f2 - height;
        this.o = f4;
        this.b = f3;
        this.c = f4;
        this.q = j;
    }

    public void c(Canvas canvas) {
        this.l.reset();
        this.l.postRotate(this.p, this.s, this.t);
        Matrix matrix = this.l;
        float f = this.d;
        matrix.postScale(f, f, this.s, this.t);
        this.l.postTranslate(this.b, this.c);
        this.m.setAlpha(this.e);
        canvas.drawBitmap(this.a, this.l, this.m);
    }

    public void d() {
        this.d = 1.0f;
        this.e = 255;
    }

    public boolean e(long j) {
        long j2 = j - this.r;
        if (j2 > this.q) {
            return false;
        }
        float f = j2;
        this.b = this.n + (this.h * f) + (this.j * f * f);
        this.c = this.o + (this.i * f) + (this.k * f * f);
        this.p = this.f + ((this.g * f) / 1000.0f);
        for (int i = 0; i < this.u.size(); i++) {
            this.u.get(i).a(this, j2);
        }
        return true;
    }

    public b(Bitmap bitmap) {
        this();
        this.a = bitmap;
    }
}
