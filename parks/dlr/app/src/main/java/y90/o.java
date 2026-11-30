package y90;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class o {
    private final p[] a = new p[4];
    private final Matrix[] b = new Matrix[4];
    private final Matrix[] c = new Matrix[4];
    private final PointF d = new PointF();
    private final Path e = new Path();
    private final Path f = new Path();
    private final p g = new p();
    private final float[] h = new float[2];
    private final float[] i = new float[2];
    private final Path j = new Path();
    private final Path k = new Path();
    private boolean l = true;

    private static class a {
        static final o a = new o();
    }

    public interface b {
        void a(p pVar, Matrix matrix, int i);

        void b(p pVar, Matrix matrix, int i);
    }

    static final class c {
        public final n a;
        public final Path b;
        public final RectF c;
        public final b d;
        public final float e;

        c(n nVar, float f, RectF rectF, b bVar, Path path) {
            this.d = bVar;
            this.a = nVar;
            this.e = f;
            this.c = rectF;
            this.b = path;
        }
    }

    public o() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new p();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    private float a(int i) {
        return ((i + 1) % 4) * 90;
    }

    private void b(c cVar, int i) {
        this.h[0] = this.a[i].k();
        this.h[1] = this.a[i].l();
        this.b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = cVar.b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.a[i].d(this.b[i], cVar.b);
        b bVar = cVar.d;
        if (bVar != null) {
            bVar.b(this.a[i], this.b[i], i);
        }
    }

    private void c(c cVar, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        this.i[0] = this.a[i2].k();
        this.i[1] = this.a[i2].l();
        this.b[i2].mapPoints(this.i);
        float[] fArr = this.h;
        float f = fArr[0];
        float[] fArr2 = this.i;
        float fMax = Math.max(((float) Math.hypot(f - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, BitmapDescriptorFactory.HUE_RED);
        float fJ = j(cVar.c, i);
        this.g.n(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        g gVarK = k(i, cVar.a);
        gVarK.b(fMax, fJ, cVar.e, this.g);
        this.j.reset();
        this.g.d(this.c[i], this.j);
        if (this.l && (gVarK.a() || m(this.j, i) || m(this.j, i2))) {
            Path path = this.j;
            path.op(path, this.f, Path.Op.DIFFERENCE);
            this.h[0] = this.g.k();
            this.h[1] = this.g.l();
            this.c[i].mapPoints(this.h);
            Path path2 = this.e;
            float[] fArr3 = this.h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.g.d(this.c[i], this.e);
        } else {
            this.g.d(this.c[i], cVar.b);
        }
        b bVar = cVar.d;
        if (bVar != null) {
            bVar.a(this.g, this.c[i], i);
        }
    }

    private void g(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private e i(int i, n nVar) {
        if (i == 1) {
            return nVar.k();
        }
        if (i != 2) {
            return i != 3 ? nVar.s() : nVar.q();
        }
        return nVar.i();
    }

    private float j(RectF rectF, int i) {
        float[] fArr = this.h;
        p pVar = this.a[i];
        fArr[0] = pVar.c;
        fArr[1] = pVar.d;
        this.b[i].mapPoints(fArr);
        return (i == 1 || i == 3) ? Math.abs(rectF.centerX() - this.h[0]) : Math.abs(rectF.centerY() - this.h[1]);
    }

    private g k(int i, n nVar) {
        if (i == 1) {
            return nVar.h();
        }
        if (i != 2) {
            return i != 3 ? nVar.o() : nVar.p();
        }
        return nVar.n();
    }

    public static o l() {
        return a.a;
    }

    private boolean m(Path path, int i) {
        this.k.reset();
        this.a[i].d(this.b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void n(c cVar, int i, float[] fArr) {
        i(i, cVar.a).b(this.a[i], 90.0f, cVar.e, cVar.c, fArr == null ? h(i, cVar.a) : new y90.c(fArr[i]));
        float fA = a(i);
        this.b[i].reset();
        g(i, cVar.c, this.d);
        Matrix matrix = this.b[i];
        PointF pointF = this.d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.b[i].preRotate(fA);
    }

    private void o(int i) {
        this.h[0] = this.a[i].i();
        this.h[1] = this.a[i].j();
        this.b[i].mapPoints(this.h);
        float fA = a(i);
        this.c[i].reset();
        Matrix matrix = this.c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.c[i].preRotate(fA);
    }

    public void d(n nVar, float f, RectF rectF, Path path) {
        e(nVar, f, rectF, null, path);
    }

    public void e(n nVar, float f, RectF rectF, b bVar, Path path) {
        f(nVar, null, f, rectF, bVar, path);
    }

    public void f(n nVar, float[] fArr, float f, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(nVar, f, rectF, bVar, path);
        for (int i = 0; i < 4; i++) {
            n(cVar, i, fArr);
            o(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(cVar, i2);
            c(cVar, i2);
        }
        path.close();
        this.e.close();
        if (this.e.isEmpty()) {
            return;
        }
        path.op(this.e, Path.Op.UNION);
    }

    d h(int i, n nVar) {
        if (i == 1) {
            return nVar.l();
        }
        if (i != 2) {
            return i != 3 ? nVar.t() : nVar.r();
        }
        return nVar.j();
    }
}
