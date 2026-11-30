package dg0;

import android.graphics.RectF;
import android.media.Image;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r1 implements i6 {
    public Image a;
    public final a b;
    public u c;
    public boolean d;
    public boolean e;
    public RectF f;
    public long g = 0;
    public double h = -1.0d;
    public mf0.a i;
    public long j;

    public r1(a aVar) {
        this.b = aVar;
    }

    @Override // dg0.i6
    public final long a() {
        return this.g;
    }

    @Override // dg0.i6
    public final void b() {
        e3 e3Var = this.b.a;
        synchronized (e3Var) {
            try {
                com.microblink.blinkcard.util.b.k(this, "Finalizing frame ID: {}", Long.valueOf(this.j));
                Image image = this.a;
                if (image != null) {
                    this.c.a(image);
                    this.c = null;
                }
                int i = e3Var.d;
                if (i < e3Var.a) {
                    int i2 = i + 1;
                    e3Var.d = i2;
                    e3Var.c[i2] = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // dg0.i6
    public final void c() {
        this.a = null;
        this.c = null;
        this.f = null;
        this.i = null;
        this.h = -1.0d;
    }

    @Override // dg0.i6
    public final long d() {
        return this.j;
    }

    @Override // dg0.i6
    public final double e() {
        if (this.h < 0.0d) {
            long j = this.g;
            if (j == 0) {
                throw new IllegalStateException("Prior calling getFrameQuality make sure you have initialized native part of frame");
            }
            this.h = i(j);
        }
        return this.h;
    }

    @Override // dg0.i6
    public final void f(RectF rectF) {
        this.f = rectF;
        m2.c(rectF);
    }

    public final void finalize() throws Throwable {
        com.microblink.blinkcard.util.b.k(this, "Disposing frame ID: {}", Long.valueOf(this.j));
        k(this.g);
        this.g = 0L;
        super.finalize();
    }

    @Override // dg0.i6
    public final void g(mf0.a aVar) {
        this.i = aVar;
    }

    @Override // dg0.i6
    public final boolean h(long j) {
        long j2 = this.g;
        if (j2 != 0) {
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            boolean z = this.d;
            boolean z2 = this.e;
            int iIntValue = this.i.intValue();
            RectF rectF = this.f;
            j(j2, width, height, z, z2, iIntValue, rectF.left, rectF.top, rectF.width(), this.f.height(), this.a.getPlanes()[0].getBuffer(), this.a.getPlanes()[0].getRowStride(), this.a.getPlanes()[0].getPixelStride(), this.a.getPlanes()[1].getBuffer(), this.a.getPlanes()[1].getRowStride(), this.a.getPlanes()[1].getPixelStride(), this.a.getPlanes()[2].getBuffer(), this.a.getPlanes()[2].getRowStride(), this.a.getPlanes()[2].getPixelStride());
            return true;
        }
        int width2 = this.a.getWidth();
        int height2 = this.a.getHeight();
        boolean z3 = this.d;
        boolean z4 = this.e;
        int iIntValue2 = this.i.intValue();
        RectF rectF2 = this.f;
        long jL = l(j, width2, height2, z3, z4, iIntValue2, rectF2.left, rectF2.top, rectF2.width(), this.f.height(), this.a.getPlanes()[0].getBuffer(), this.a.getPlanes()[0].getRowStride(), this.a.getPlanes()[0].getPixelStride(), this.a.getPlanes()[1].getBuffer(), this.a.getPlanes()[1].getRowStride(), this.a.getPlanes()[1].getPixelStride(), this.a.getPlanes()[2].getBuffer(), this.a.getPlanes()[2].getRowStride(), this.a.getPlanes()[2].getPixelStride());
        this.g = jL;
        return jL != 0;
    }

    public abstract double i(long j);

    public abstract void j(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);

    public abstract void k(long j);

    public abstract long l(long j, int i, int i2, boolean z, boolean z2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);
}
