package dg0;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n2 implements i6 {
    public byte[] a;
    public final int b;
    public final int c;
    public boolean d;
    public boolean e;
    public RectF f;
    public long g = 0;
    public mf0.a h;
    public long i;

    public n2(int i, int i2, int i3) {
        this.a = null;
        this.b = i;
        this.c = i2;
        if (i3 > 0) {
            this.a = new byte[i3];
        }
    }

    @Override // dg0.i6
    public long a() {
        return this.g;
    }

    @Override // dg0.i6
    public void c() {
        this.f = null;
        this.h = null;
    }

    @Override // dg0.i6
    public final long d() {
        return this.i;
    }

    @Override // dg0.i6
    public final void f(RectF rectF) {
        this.f = rectF;
        m2.c(rectF);
    }

    @Override // dg0.i6
    public final void g(mf0.a aVar) {
        this.h = aVar;
    }
}
