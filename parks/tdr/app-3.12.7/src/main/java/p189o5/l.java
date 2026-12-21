package p189o5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f49410a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f49411b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f49412c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f49413d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f49414e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f49415f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f49416g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f49417h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f49418i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f49419j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f49420k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f49421l = true;

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f49422a = new l();
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    public interface b {
        void a(m mVar, Matrix matrix, int i10);

        void b(m mVar, Matrix matrix, int i10);
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f49423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f49424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f49425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f49426d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f49427e;

        c(k kVar, float f10, RectF rectF, b bVar, Path path) {
            this.f49426d = bVar;
            this.f49423a = kVar;
            this.f49427e = f10;
            this.f49425c = rectF;
            this.f49424b = path;
        }
    }

    public l() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f49410a[i10] = new m();
            this.f49411b[i10] = new Matrix();
            this.f49412c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return (i10 + 1) * 90;
    }

    private void b(c cVar, int i10) {
        this.f49417h[0] = this.f49410a[i10].k();
        this.f49417h[1] = this.f49410a[i10].l();
        this.f49411b[i10].mapPoints(this.f49417h);
        if (i10 == 0) {
            Path path = cVar.f49424b;
            float[] fArr = this.f49417h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f49424b;
            float[] fArr2 = this.f49417h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f49410a[i10].d(this.f49411b[i10], cVar.f49424b);
        b bVar = cVar.f49426d;
        if (bVar != null) {
            bVar.a(this.f49410a[i10], this.f49411b[i10], i10);
        }
    }

    private void c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f49417h[0] = this.f49410a[i10].i();
        this.f49417h[1] = this.f49410a[i10].j();
        this.f49411b[i10].mapPoints(this.f49417h);
        this.f49418i[0] = this.f49410a[i11].k();
        this.f49418i[1] = this.f49410a[i11].l();
        this.f49411b[i11].mapPoints(this.f49418i);
        float[] fArr = this.f49417h;
        float f10 = fArr[0];
        float[] fArr2 = this.f49418i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f49425c, i10);
        this.f49416g.n(0.0f, 0.0f);
        f fVarJ = j(i10, cVar.f49423a);
        fVarJ.d(fMax, fI, cVar.f49427e, this.f49416g);
        this.f49419j.reset();
        this.f49416g.d(this.f49412c[i10], this.f49419j);
        if (this.f49421l && (fVarJ.b() || l(this.f49419j, i10) || l(this.f49419j, i11))) {
            Path path = this.f49419j;
            path.op(path, this.f49415f, Path.Op.DIFFERENCE);
            this.f49417h[0] = this.f49416g.k();
            this.f49417h[1] = this.f49416g.l();
            this.f49412c[i10].mapPoints(this.f49417h);
            Path path2 = this.f49414e;
            float[] fArr3 = this.f49417h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f49416g.d(this.f49412c[i10], this.f49414e);
        } else {
            this.f49416g.d(this.f49412c[i10], cVar.f49424b);
        }
        b bVar = cVar.f49426d;
        if (bVar != null) {
            bVar.b(this.f49416g, this.f49412c[i10], i10);
        }
    }

    private void f(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private p189o5.c g(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.l();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.t() : kVar.r();
        }
        return kVar.j();
    }

    private d h(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.k();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.s() : kVar.q();
        }
        return kVar.i();
    }

    private float i(RectF rectF, int i10) {
        float[] fArr = this.f49417h;
        m mVar = this.f49410a[i10];
        fArr[0] = mVar.f49430c;
        fArr[1] = mVar.f49431d;
        this.f49411b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f49417h[0]) : Math.abs(rectF.centerY() - this.f49417h[1]);
    }

    private f j(int i10, k kVar) {
        if (i10 == 1) {
            return kVar.h();
        }
        if (i10 != 2) {
            return i10 != 3 ? kVar.o() : kVar.p();
        }
        return kVar.n();
    }

    public static l k() {
        return a.f49422a;
    }

    private boolean l(Path path, int i10) {
        this.f49420k.reset();
        this.f49410a[i10].d(this.f49411b[i10], this.f49420k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f49420k.computeBounds(rectF, true);
        path.op(this.f49420k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void m(c cVar, int i10) {
        h(i10, cVar.f49423a).b(this.f49410a[i10], 90.0f, cVar.f49427e, cVar.f49425c, g(i10, cVar.f49423a));
        float fA = a(i10);
        this.f49411b[i10].reset();
        f(i10, cVar.f49425c, this.f49413d);
        Matrix matrix = this.f49411b[i10];
        PointF pointF = this.f49413d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f49411b[i10].preRotate(fA);
    }

    private void n(int i10) {
        this.f49417h[0] = this.f49410a[i10].i();
        this.f49417h[1] = this.f49410a[i10].j();
        this.f49411b[i10].mapPoints(this.f49417h);
        float fA = a(i10);
        this.f49412c[i10].reset();
        Matrix matrix = this.f49412c[i10];
        float[] fArr = this.f49417h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f49412c[i10].preRotate(fA);
    }

    public void d(k kVar, float f10, RectF rectF, Path path) {
        e(kVar, f10, rectF, null, path);
    }

    public void e(k kVar, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f49414e.rewind();
        this.f49415f.rewind();
        this.f49415f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m(cVar, i10);
            n(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f49414e.close();
        if (this.f49414e.isEmpty()) {
            return;
        }
        path.op(this.f49414e, Path.Op.UNION);
    }
}
