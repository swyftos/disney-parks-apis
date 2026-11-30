package xg0;

import android.graphics.RectF;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class m2 implements h6 {
    public byte[] a;
    public final int b;
    public final int c;
    public boolean d;
    public boolean e;
    public RectF f;
    public long g = 0;
    public gg0.a h;
    public long i;

    public m2(int i, int i2, int i3) {
        this.a = null;
        this.b = i;
        this.c = i2;
        if (i3 > 0) {
            this.a = new byte[i3];
        }
    }

    @Override // xg0.h6
    public long a() {
        return this.g;
    }

    @Override // xg0.h6
    public void c() {
        this.f = null;
        this.h = null;
    }

    @Override // xg0.h6
    public final long d() {
        return this.i;
    }

    @Override // xg0.h6
    public final void f(gg0.a aVar) {
        this.h = aVar;
    }

    @Override // xg0.h6
    public final void g(RectF rectF) {
        this.f = rectF;
        l2.c(rectF);
    }
}
