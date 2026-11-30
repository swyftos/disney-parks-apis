package ee;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import com.airbnb.lottie.p;
import de.o;
import ie.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ud.j;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class b implements wd.e, xd.a.b, be.f {
    private Paint A;
    float B;
    BlurMaskFilter C;
    vd.a D;
    private final Path a = new Path();
    private final Matrix b = new Matrix();
    private final Matrix c = new Matrix();
    private final Paint d = new vd.a(1);
    private final Paint e;
    private final Paint f;
    private final Paint g;
    private final Paint h;
    private final RectF i;
    private final RectF j;
    private final RectF k;
    private final RectF l;
    private final RectF m;
    private final String n;
    protected final Matrix o;
    final p p;
    final e q;
    private xd.h r;
    private xd.d s;
    private b t;
    private b u;
    private List<b> v;
    private final List<xd.a<?, ?>> w;
    public final xd.p x;
    private boolean y;
    private boolean z;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[de.i.a.values().length];
            b = iArr;
            try {
                iArr[de.i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[de.i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[de.i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[de.i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    b(p pVar, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new vd.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new vd.a(1, mode2);
        vd.a aVar = new vd.a(1);
        this.g = aVar;
        this.h = new vd.a(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.o = new Matrix();
        this.w = new ArrayList();
        this.y = true;
        this.B = 0.0f;
        this.p = pVar;
        this.q = eVar;
        this.n = eVar.j() + "#draw";
        if (eVar.i() == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        xd.p pVarB = eVar.x().b();
        this.x = pVarB;
        pVarB.b(this);
        if (eVar.h() != null && !eVar.h().isEmpty()) {
            xd.h hVar = new xd.h(eVar.h());
            this.r = hVar;
            Iterator<xd.a<o, Path>> it = hVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (xd.a<Integer, Integer> aVar2 : this.r.c()) {
                j(aVar2);
                aVar2.a(this);
            }
        }
        O();
    }

    private void D(RectF rectF, Matrix matrix) {
        this.k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (B()) {
            int size = this.r.b().size();
            for (int i = 0; i < size; i++) {
                de.i iVar = this.r.b().get(i);
                Path pathH = this.r.a().get(i).h();
                if (pathH != null) {
                    this.a.set(pathH);
                    this.a.transform(matrix);
                    int i2 = a.b[iVar.a().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && iVar.d()) {
                        return;
                    }
                    this.a.computeBounds(this.m, false);
                    if (i == 0) {
                        this.k.set(this.m);
                    } else {
                        RectF rectF2 = this.k;
                        rectF2.set(Math.min(rectF2.left, this.m.left), Math.min(this.k.top, this.m.top), Math.max(this.k.right, this.m.right), Math.max(this.k.bottom, this.m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void E(RectF rectF, Matrix matrix) {
        if (C() && this.q.i() != e.b.INVERT) {
            this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.t.b(this.l, matrix, true);
            if (rectF.intersect(this.l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void F() {
        this.p.invalidateSelf();
    }

    private void G(float f) {
        this.p.M().n().a(this.q.j(), f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(boolean z) {
        if (z != this.y) {
            this.y = z;
            F();
        }
    }

    private void O() {
        if (this.q.f().isEmpty()) {
            N(true);
            return;
        }
        xd.d dVar = new xd.d(this.q.f());
        this.s = dVar;
        dVar.m();
        this.s.a(new xd.a.b() { // from class: ee.a
            @Override // xd.a.b
            public final void d() {
                b bVar = this.a;
                bVar.N(bVar.s.r() == 1.0f);
            }
        });
        N(this.s.h().floatValue() == 1.0f);
        j(this.s);
    }

    private void k(Canvas canvas, Matrix matrix, xd.a<o, Path> aVar, xd.a<Integer, Integer> aVar2) {
        this.a.set(aVar.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
    }

    private void l(Canvas canvas, Matrix matrix, xd.a<o, Path> aVar, xd.a<Integer, Integer> aVar2) {
        l.n(canvas, this.i, this.e);
        this.a.set(aVar.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, xd.a<o, Path> aVar, xd.a<Integer, Integer> aVar2) {
        l.n(canvas, this.i, this.d);
        canvas.drawRect(this.i, this.d);
        this.a.set(aVar.h());
        this.a.transform(matrix);
        this.d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, xd.a<o, Path> aVar, xd.a<Integer, Integer> aVar2) {
        l.n(canvas, this.i, this.e);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.a.set(aVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix, xd.a<o, Path> aVar, xd.a<Integer, Integer> aVar2) {
        l.n(canvas, this.i, this.f);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.a.set(aVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    private void p(Canvas canvas, Matrix matrix) {
        if (ud.f.h()) {
            ud.f.b("Layer#saveLayer");
        }
        l.o(canvas, this.i, this.e, 19);
        if (ud.f.h()) {
            ud.f.c("Layer#saveLayer");
        }
        for (int i = 0; i < this.r.b().size(); i++) {
            de.i iVar = this.r.b().get(i);
            xd.a<o, Path> aVar = this.r.a().get(i);
            xd.a<Integer, Integer> aVar2 = this.r.c().get(i);
            int i2 = a.b[iVar.a().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.d.setColor(-16777216);
                        this.d.setAlpha(255);
                        canvas.drawRect(this.i, this.d);
                    }
                    if (iVar.d()) {
                        o(canvas, matrix, aVar, aVar2);
                    } else {
                        q(canvas, matrix, aVar);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (iVar.d()) {
                            m(canvas, matrix, aVar, aVar2);
                        } else {
                            k(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (iVar.d()) {
                    n(canvas, matrix, aVar, aVar2);
                } else {
                    l(canvas, matrix, aVar, aVar2);
                }
            } else if (r()) {
                this.d.setAlpha(255);
                canvas.drawRect(this.i, this.d);
            }
        }
        if (ud.f.h()) {
            ud.f.b("Layer#restoreLayer");
        }
        canvas.restore();
        if (ud.f.h()) {
            ud.f.c("Layer#restoreLayer");
        }
    }

    private void q(Canvas canvas, Matrix matrix, xd.a<o, Path> aVar) {
        this.a.set(aVar.h());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
    }

    private boolean r() {
        if (this.r.a().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.r.b().size(); i++) {
            if (this.r.b().get(i).a() != de.i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void s() {
        if (this.v != null) {
            return;
        }
        if (this.u == null) {
            this.v = Collections.EMPTY_LIST;
            return;
        }
        this.v = new ArrayList();
        for (b bVar = this.u; bVar != null; bVar = bVar.u) {
            this.v.add(bVar);
        }
    }

    private void t(Canvas canvas) {
        if (ud.f.h()) {
            ud.f.b("Layer#clearLayer");
        }
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        if (ud.f.h()) {
            ud.f.c("Layer#clearLayer");
        }
    }

    static b v(c cVar, e eVar, p pVar, j jVar) {
        switch (a.a[eVar.g().ordinal()]) {
            case 1:
                return new g(pVar, eVar, cVar, jVar);
            case 2:
                return new c(pVar, eVar, jVar.o(eVar.n()), jVar);
            case 3:
                return new h(pVar, eVar);
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return new d(pVar, eVar);
            case 5:
                return new f(pVar, eVar);
            case 6:
                return new i(pVar, eVar);
            default:
                ie.e.c("Unknown layer type " + eVar.g());
                return null;
        }
    }

    e A() {
        return this.q;
    }

    boolean B() {
        xd.h hVar = this.r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }

    boolean C() {
        return this.t != null;
    }

    public void H(xd.a<?, ?> aVar) {
        this.w.remove(aVar);
    }

    void I(be.e eVar, int i, List<be.e> list, be.e eVar2) {
    }

    void J(b bVar) {
        this.t = bVar;
    }

    void K(boolean z) {
        if (z && this.A == null) {
            this.A = new vd.a();
        }
        this.z = z;
    }

    void L(b bVar) {
        this.u = bVar;
    }

    void M(float f) {
        if (ud.f.h()) {
            ud.f.b("BaseLayer#setProgress");
            ud.f.b("BaseLayer#setProgress.transform");
        }
        this.x.j(f);
        if (ud.f.h()) {
            ud.f.c("BaseLayer#setProgress.transform");
        }
        if (this.r != null) {
            if (ud.f.h()) {
                ud.f.b("BaseLayer#setProgress.mask");
            }
            for (int i = 0; i < this.r.a().size(); i++) {
                this.r.a().get(i).n(f);
            }
            if (ud.f.h()) {
                ud.f.c("BaseLayer#setProgress.mask");
            }
        }
        if (this.s != null) {
            if (ud.f.h()) {
                ud.f.b("BaseLayer#setProgress.inout");
            }
            this.s.n(f);
            if (ud.f.h()) {
                ud.f.c("BaseLayer#setProgress.inout");
            }
        }
        if (this.t != null) {
            if (ud.f.h()) {
                ud.f.b("BaseLayer#setProgress.matte");
            }
            this.t.M(f);
            if (ud.f.h()) {
                ud.f.c("BaseLayer#setProgress.matte");
            }
        }
        if (ud.f.h()) {
            ud.f.b("BaseLayer#setProgress.animations." + this.w.size());
        }
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            this.w.get(i2).n(f);
        }
        if (ud.f.h()) {
            ud.f.c("BaseLayer#setProgress.animations." + this.w.size());
            ud.f.c("BaseLayer#setProgress");
        }
    }

    @Override // wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        s();
        this.o.set(matrix);
        if (z) {
            List<b> list = this.v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.o.preConcat(this.v.get(size).x.f());
                }
            } else {
                b bVar = this.u;
                if (bVar != null) {
                    this.o.preConcat(bVar.x.f());
                }
            }
        }
        this.o.preConcat(this.x.f());
    }

    @Override // xd.a.b
    public void d() {
        F();
    }

    @Override // wd.c
    public void e(List<wd.c> list, List<wd.c> list2) {
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        b bVar = this.t;
        if (bVar != null) {
            be.e eVarA = eVar2.a(bVar.getName());
            if (eVar.c(this.t.getName(), i)) {
                list.add(eVarA.i(this.t));
            }
            if (eVar.g(this.t.getName(), i) && eVar.h(getName(), i)) {
                this.t.I(eVar, eVar.e(this.t.getName(), i) + i, list, eVarA);
            }
        }
        if (eVar.g(getName(), i)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i)) {
                I(eVar, i + eVar.e(getName(), i), list, eVar2);
            }
        }
    }

    @Override // wd.c
    public String getName() {
        return this.q.j();
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        this.x.c(t, cVar);
    }

    @Override // wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        Paint paint;
        Integer numH;
        ud.f.b(this.n);
        if (!this.y || this.q.y()) {
            ud.f.c(this.n);
            return;
        }
        s();
        if (ud.f.h()) {
            ud.f.b("Layer#parentMatrix");
        }
        this.b.reset();
        this.b.set(matrix);
        for (int size = this.v.size() - 1; size >= 0; size--) {
            this.b.preConcat(this.v.get(size).x.f());
        }
        if (ud.f.h()) {
            ud.f.c("Layer#parentMatrix");
        }
        xd.a<?, Integer> aVarH = this.x.h();
        int iIntValue = (int) ((((i / 255.0f) * ((aVarH == null || (numH = aVarH.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!C() && !B() && w() == de.h.NORMAL) {
            this.b.preConcat(this.x.f());
            if (ud.f.h()) {
                ud.f.b("Layer#drawLayer");
            }
            u(canvas, this.b, iIntValue, bVar);
            if (ud.f.h()) {
                ud.f.c("Layer#drawLayer");
            }
            G(ud.f.c(this.n));
            return;
        }
        if (ud.f.h()) {
            ud.f.b("Layer#computeBounds");
        }
        b(this.i, this.b, false);
        E(this.i, matrix);
        this.b.preConcat(this.x.f());
        D(this.i, this.b);
        this.j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.c);
        if (!this.c.isIdentity()) {
            Matrix matrix2 = this.c;
            matrix2.invert(matrix2);
            this.c.mapRect(this.j);
        }
        if (!this.i.intersect(this.j)) {
            this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (ud.f.h()) {
            ud.f.c("Layer#computeBounds");
        }
        if (this.i.width() >= 1.0f && this.i.height() >= 1.0f) {
            if (ud.f.h()) {
                ud.f.b("Layer#saveLayer");
            }
            this.d.setAlpha(255);
            i4.f.b(this.d, w().toNativeBlendMode());
            l.n(canvas, this.i, this.d);
            if (ud.f.h()) {
                ud.f.c("Layer#saveLayer");
            }
            if (w() != de.h.MULTIPLY) {
                t(canvas);
            } else {
                if (this.D == null) {
                    vd.a aVar = new vd.a();
                    this.D = aVar;
                    aVar.setColor(-1);
                }
                RectF rectF = this.i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.D);
            }
            if (ud.f.h()) {
                ud.f.b("Layer#drawLayer");
            }
            u(canvas, this.b, iIntValue, bVar);
            if (ud.f.h()) {
                ud.f.c("Layer#drawLayer");
            }
            if (B()) {
                p(canvas, this.b);
            }
            if (C()) {
                if (ud.f.h()) {
                    ud.f.b("Layer#drawMatte");
                    ud.f.b("Layer#saveLayer");
                }
                l.o(canvas, this.i, this.g, 19);
                if (ud.f.h()) {
                    ud.f.c("Layer#saveLayer");
                }
                t(canvas);
                this.t.i(canvas, matrix, i, null);
                if (ud.f.h()) {
                    ud.f.b("Layer#restoreLayer");
                }
                canvas.restore();
                if (ud.f.h()) {
                    ud.f.c("Layer#restoreLayer");
                    ud.f.c("Layer#drawMatte");
                }
            }
            if (ud.f.h()) {
                ud.f.b("Layer#restoreLayer");
            }
            canvas.restore();
            if (ud.f.h()) {
                ud.f.c("Layer#restoreLayer");
            }
        }
        if (this.z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.i, this.A);
        }
        G(ud.f.c(this.n));
    }

    public void j(xd.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.w.add(aVar);
    }

    abstract void u(Canvas canvas, Matrix matrix, int i, ie.b bVar);

    public de.h w() {
        return this.q.a();
    }

    public de.a x() {
        return this.q.b();
    }

    public BlurMaskFilter y(float f) {
        if (this.B == f) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f;
        return blurMaskFilter;
    }

    public ge.j z() {
        return this.q.d();
    }
}
