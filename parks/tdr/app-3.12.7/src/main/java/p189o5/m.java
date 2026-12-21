package p189o5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f49428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f49429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f49430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f49431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f49432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f49433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<f> f49434g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<g> f49435h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f49436i;

    /* JADX INFO: compiled from: ShapePath.java */
    class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f49437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f49438c;

        a(List list, Matrix matrix) {
            this.f49437b = list;
            this.f49438c = matrix;
        }

        @Override // o5.m.g
        public void a(Matrix matrix, p176n5.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f49437b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f49438c, aVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f49440b;

        public b(d dVar) {
            this.f49440b = dVar;
        }

        @Override // o5.m.g
        public void a(Matrix matrix, p176n5.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f49440b.k(), this.f49440b.o(), this.f49440b.l(), this.f49440b.j()), i10, this.f49440b.m(), this.f49440b.n());
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class c extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f49441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f49442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f49443d;

        public c(e eVar, float f10, float f11) {
            this.f49441b = eVar;
            this.f49442c = f10;
            this.f49443d = f11;
        }

        @Override // o5.m.g
        public void a(Matrix matrix, p176n5.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f49441b.f49452c - this.f49443d, this.f49441b.f49451b - this.f49442c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f49442c, this.f49443d);
            matrix2.preRotate(c());
            aVar.b(canvas, matrix2, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f49441b.f49452c - this.f49443d) / (this.f49441b.f49451b - this.f49442c)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f49444h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f49445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f49446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f49447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f49448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f49449f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f49450g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f49448e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f49445b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f49447d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f49449f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f49450g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f49446c;
        }

        private void p(float f10) {
            this.f49448e = f10;
        }

        private void q(float f10) {
            this.f49445b = f10;
        }

        private void r(float f10) {
            this.f49447d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f49449f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f49450g = f10;
        }

        private void u(float f10) {
            this.f49446c = f10;
        }

        @Override // o5.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f49453a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f49444h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f49451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f49452c;

        @Override // o5.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f49453a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f49451b, this.f49452c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f49453a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Matrix f49454a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, p176n5.a aVar, int i10, Canvas canvas);

        public final void b(p176n5.a aVar, int i10, Canvas canvas) {
            a(f49454a, aVar, i10, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f49435h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f49435h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f49432e;
    }

    private float h() {
        return this.f49433f;
    }

    private void p(float f10) {
        this.f49432e = f10;
    }

    private void q(float f10) {
        this.f49433f = f10;
    }

    private void r(float f10) {
        this.f49430c = f10;
    }

    private void s(float f10) {
        this.f49431d = f10;
    }

    private void t(float f10) {
        this.f49428a = f10;
    }

    private void u(float f10) {
        this.f49429b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f49434g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f49434g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f49434g.get(i10).a(matrix, path);
        }
    }

    boolean e() {
        return this.f49436i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f49435h), new Matrix(matrix));
    }

    float i() {
        return this.f49430c;
    }

    float j() {
        return this.f49431d;
    }

    float k() {
        return this.f49428a;
    }

    float l() {
        return this.f49429b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f49451b = f10;
        eVar.f49452c = f11;
        this.f49434g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f49434g.clear();
        this.f49435h.clear();
        this.f49436i = false;
    }
}
