package p110w2;

import A2.h;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p072o2.d;
import p082q2.e;
import p087r2.c;
import p087r2.g;
import p087r2.o;
import p097t2.f;
import p106v2.l;

/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a implements e, r2.a.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f20967a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f20968b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f20969c = new p077p2.a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f20970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f20971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f20972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f20973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f20974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f20975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f20976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f20977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f20978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Matrix f20979m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final com.airbnb.lottie.a f20980n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final d f20981o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f20982p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f20983q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f20984r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f20985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<a> f20986t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List<p087r2.a<?, ?>> f20987u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final o f20988v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20989w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20990x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Paint f20991y;

    /* JADX INFO: renamed from: w2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseLayer.java */
    class C0227a implements r2.a.b {
        C0227a() {
        }

        @Override // r2.a.b
        public void a() {
            a aVar = a.this;
            aVar.I(aVar.f20983q.p() == 1.0f);
        }
    }

    /* JADX INFO: compiled from: BaseLayer.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20994b;

        static {
            int[] iArr = new int[v2.g.a.values().length];
            f20994b = iArr;
            try {
                iArr[v2.g.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20994b[v2.g.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20994b[v2.g.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20994b[v2.g.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.a.values().length];
            f20993a = iArr2;
            try {
                iArr2[d.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20993a[d.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20993a[d.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20993a[d.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20993a[d.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20993a[d.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20993a[d.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    a(com.airbnb.lottie.a aVar, d dVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f20970d = new p077p2.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f20971e = new p077p2.a(1, mode2);
        p077p2.a aVar2 = new p077p2.a(1);
        this.f20972f = aVar2;
        this.f20973g = new p077p2.a(PorterDuff.Mode.CLEAR);
        this.f20974h = new RectF();
        this.f20975i = new RectF();
        this.f20976j = new RectF();
        this.f20977k = new RectF();
        this.f20979m = new Matrix();
        this.f20987u = new ArrayList();
        this.f20989w = true;
        this.f20980n = aVar;
        this.f20981o = dVar;
        this.f20978l = dVar.g() + "#draw";
        if (dVar.f() == d.b.INVERT) {
            aVar2.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar2.setXfermode(new PorterDuffXfermode(mode));
        }
        o oVarB = dVar.u().b();
        this.f20988v = oVarB;
        oVarB.b(this);
        if (dVar.e() != null && !dVar.e().isEmpty()) {
            g gVar = new g(dVar.e());
            this.f20982p = gVar;
            Iterator<p087r2.a<l, Path>> it = gVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (p087r2.a<Integer, Integer> aVar3 : this.f20982p.c()) {
                i(aVar3);
                aVar3.a(this);
            }
        }
        J();
    }

    private void A() {
        this.f20980n.invalidateSelf();
    }

    private void B(float f5) {
        this.f20980n.p().n().a(this.f20981o.g(), f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(boolean z4) {
        if (z4 != this.f20989w) {
            this.f20989w = z4;
            A();
        }
    }

    private void J() {
        if (this.f20981o.c().isEmpty()) {
            I(true);
            return;
        }
        c cVar = new c(this.f20981o.c());
        this.f20983q = cVar;
        cVar.l();
        this.f20983q.a(new C0227a());
        I(this.f20983q.h().floatValue() == 1.0f);
        i(this.f20983q);
    }

    private void j(Canvas canvas, Matrix matrix, p106v2.g gVar, p087r2.a<l, Path> aVar, p087r2.a<Integer, Integer> aVar2) {
        this.f20967a.set(aVar.h());
        this.f20967a.transform(matrix);
        this.f20969c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f20967a, this.f20969c);
    }

    private void k(Canvas canvas, Matrix matrix, p106v2.g gVar, p087r2.a<l, Path> aVar, p087r2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f20974h, this.f20970d);
        this.f20967a.set(aVar.h());
        this.f20967a.transform(matrix);
        this.f20969c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f20967a, this.f20969c);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, p106v2.g gVar, p087r2.a<l, Path> aVar, p087r2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f20974h, this.f20969c);
        canvas.drawRect(this.f20974h, this.f20969c);
        this.f20967a.set(aVar.h());
        this.f20967a.transform(matrix);
        this.f20969c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f20967a, this.f20971e);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, p106v2.g gVar, p087r2.a<l, Path> aVar, p087r2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f20974h, this.f20970d);
        canvas.drawRect(this.f20974h, this.f20969c);
        this.f20971e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f20967a.set(aVar.h());
        this.f20967a.transform(matrix);
        canvas.drawPath(this.f20967a, this.f20971e);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, p106v2.g gVar, p087r2.a<l, Path> aVar, p087r2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f20974h, this.f20971e);
        canvas.drawRect(this.f20974h, this.f20969c);
        this.f20971e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f20967a.set(aVar.h());
        this.f20967a.transform(matrix);
        canvas.drawPath(this.f20967a, this.f20971e);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        Canvas canvas2;
        Matrix matrix2;
        p072o2.c.a("Layer#saveLayer");
        h.n(canvas, this.f20974h, this.f20970d, 19);
        p072o2.c.b("Layer#saveLayer");
        int i5 = 0;
        while (i5 < this.f20982p.b().size()) {
            p106v2.g gVar = this.f20982p.b().get(i5);
            p087r2.a<l, Path> aVar = this.f20982p.a().get(i5);
            p087r2.a<Integer, Integer> aVar2 = this.f20982p.c().get(i5);
            int i6 = b.f20994b[gVar.a().ordinal()];
            if (i6 == 1) {
                canvas2 = canvas;
                matrix2 = matrix;
                if (this.q()) {
                    this.f20969c.setAlpha(255);
                    canvas2.drawRect(this.f20974h, this.f20969c);
                }
            } else if (i6 == 2) {
                canvas2 = canvas;
                matrix2 = matrix;
                if (i5 == 0) {
                    this.f20969c.setColor(-16777216);
                    this.f20969c.setAlpha(255);
                    canvas2.drawRect(this.f20974h, this.f20969c);
                }
                if (gVar.d()) {
                    this.n(canvas2, matrix2, gVar, aVar, aVar2);
                } else {
                    this.p(canvas2, matrix2, gVar, aVar, aVar2);
                }
            } else if (i6 == 3) {
                a aVar3 = this;
                canvas2 = canvas;
                matrix2 = matrix;
                if (gVar.d()) {
                    aVar3.m(canvas2, matrix2, gVar, aVar, aVar2);
                } else {
                    aVar3.k(canvas2, matrix2, gVar, aVar, aVar2);
                }
                this = aVar3;
            } else if (i6 != 4) {
                canvas2 = canvas;
                matrix2 = matrix;
            } else if (gVar.d()) {
                canvas2 = canvas;
                matrix2 = matrix;
                this.l(canvas2, matrix2, gVar, aVar, aVar2);
            } else {
                canvas2 = canvas;
                matrix2 = matrix;
                this.j(canvas2, matrix2, gVar, aVar, aVar2);
            }
            i5++;
            canvas = canvas2;
            matrix = matrix2;
        }
        p072o2.c.a("Layer#restoreLayer");
        canvas.restore();
        p072o2.c.b("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, p106v2.g gVar, p087r2.a<l, Path> aVar, p087r2.a<Integer, Integer> aVar2) {
        this.f20967a.set(aVar.h());
        this.f20967a.transform(matrix);
        canvas.drawPath(this.f20967a, this.f20971e);
    }

    private boolean q() {
        if (this.f20982p.a().isEmpty()) {
            return false;
        }
        for (int i5 = 0; i5 < this.f20982p.b().size(); i5++) {
            if (this.f20982p.b().get(i5).a() != v2.g.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void r() {
        if (this.f20986t != null) {
            return;
        }
        if (this.f20985s == null) {
            this.f20986t = Collections.EMPTY_LIST;
            return;
        }
        this.f20986t = new ArrayList();
        for (a aVar = this.f20985s; aVar != null; aVar = aVar.f20985s) {
            this.f20986t.add(aVar);
        }
    }

    private void s(Canvas canvas) {
        p072o2.c.a("Layer#clearLayer");
        RectF rectF = this.f20974h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f20973g);
        p072o2.c.b("Layer#clearLayer");
    }

    static a u(d dVar, com.airbnb.lottie.a aVar, d dVar2) {
        switch (b.f20993a[dVar.d().ordinal()]) {
            case 1:
                return new f(aVar, dVar);
            case 2:
                return new p110w2.b(aVar, dVar, dVar2.o(dVar.k()), dVar2);
            case 3:
                return new g(aVar, dVar);
            case 4:
                return new c(aVar, dVar);
            case 5:
                return new e(aVar, dVar);
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h(aVar, dVar);
            default:
                A2.d.c("Unknown layer type " + dVar.d());
                return null;
        }
    }

    private void y(RectF rectF, Matrix matrix) {
        this.f20975i.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (w()) {
            int size = this.f20982p.b().size();
            for (int i5 = 0; i5 < size; i5++) {
                p106v2.g gVar = this.f20982p.b().get(i5);
                this.f20967a.set(this.f20982p.a().get(i5).h());
                this.f20967a.transform(matrix);
                int i6 = b.f20994b[gVar.a().ordinal()];
                if (i6 == 1 || i6 == 2) {
                    return;
                }
                if ((i6 == 3 || i6 == 4) && gVar.d()) {
                    return;
                }
                this.f20967a.computeBounds(this.f20977k, false);
                if (i5 == 0) {
                    this.f20975i.set(this.f20977k);
                } else {
                    RectF rectF2 = this.f20975i;
                    rectF2.set(Math.min(rectF2.left, this.f20977k.left), Math.min(this.f20975i.top, this.f20977k.top), Math.max(this.f20975i.right, this.f20977k.right), Math.max(this.f20975i.bottom, this.f20977k.bottom));
                }
            }
            if (rectF.intersect(this.f20975i)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void z(RectF rectF, Matrix matrix) {
        if (x() && this.f20981o.f() != d.b.INVERT) {
            this.f20976j.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f20984r.e(this.f20976j, matrix, true);
            if (rectF.intersect(this.f20976j)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void C(p087r2.a<?, ?> aVar) {
        this.f20987u.remove(aVar);
    }

    void E(a aVar) {
        this.f20984r = aVar;
    }

    void F(boolean z4) {
        if (z4 && this.f20991y == null) {
            this.f20991y = new p077p2.a();
        }
        this.f20990x = z4;
    }

    void G(a aVar) {
        this.f20985s = aVar;
    }

    void H(float f5) {
        this.f20988v.j(f5);
        if (this.f20982p != null) {
            for (int i5 = 0; i5 < this.f20982p.a().size(); i5++) {
                this.f20982p.a().get(i5).m(f5);
            }
        }
        c cVar = this.f20983q;
        if (cVar != null) {
            cVar.m(f5);
        }
        a aVar = this.f20984r;
        if (aVar != null) {
            aVar.H(f5);
        }
        for (int i6 = 0; i6 < this.f20987u.size(); i6++) {
            this.f20987u.get(i6).m(f5);
        }
    }

    @Override // r2.a.b
    public void a() {
        A();
    }

    @Override // p097t2.f
    public <T> void c(T t5, B2.c<T> cVar) {
        this.f20988v.c(t5, cVar);
    }

    @Override // p097t2.f
    public void d(p097t2.e eVar, int i5, List<p097t2.e> list, p097t2.e eVar2) {
        a aVar = this.f20984r;
        if (aVar != null) {
            p097t2.e eVarA = eVar2.a(aVar.getName());
            if (eVar.c(this.f20984r.getName(), i5)) {
                list.add(eVarA.i(this.f20984r));
            }
            if (eVar.h(getName(), i5)) {
                this.f20984r.D(eVar, eVar.e(this.f20984r.getName(), i5) + i5, list, eVarA);
            }
        }
        if (eVar.g(getName(), i5)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i5)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i5)) {
                D(eVar, i5 + eVar.e(getName(), i5), list, eVar2);
            }
        }
    }

    @Override // p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        this.f20974h.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f20979m.set(matrix);
        if (z4) {
            List<a> list = this.f20986t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f20979m.preConcat(this.f20986t.get(size).f20988v.f());
                }
            } else {
                a aVar = this.f20985s;
                if (aVar != null) {
                    this.f20979m.preConcat(aVar.f20988v.f());
                }
            }
        }
        this.f20979m.preConcat(this.f20988v.f());
    }

    @Override // p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        Paint paint;
        p072o2.c.a(this.f20978l);
        if (!this.f20989w || this.f20981o.v()) {
            p072o2.c.b(this.f20978l);
            return;
        }
        r();
        p072o2.c.a("Layer#parentMatrix");
        this.f20968b.reset();
        this.f20968b.set(matrix);
        for (int size = this.f20986t.size() - 1; size >= 0; size--) {
            this.f20968b.preConcat(this.f20986t.get(size).f20988v.f());
        }
        p072o2.c.b("Layer#parentMatrix");
        int iIntValue = (int) ((((i5 / 255.0f) * (this.f20988v.h() == null ? 100 : this.f20988v.h().h().intValue())) / 100.0f) * 255.0f);
        if (!x() && !w()) {
            this.f20968b.preConcat(this.f20988v.f());
            p072o2.c.a("Layer#drawLayer");
            t(canvas, this.f20968b, iIntValue);
            p072o2.c.b("Layer#drawLayer");
            B(p072o2.c.b(this.f20978l));
            return;
        }
        p072o2.c.a("Layer#computeBounds");
        e(this.f20974h, this.f20968b, false);
        z(this.f20974h, matrix);
        this.f20968b.preConcat(this.f20988v.f());
        y(this.f20974h, this.f20968b);
        if (!this.f20974h.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
            this.f20974h.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        p072o2.c.b("Layer#computeBounds");
        if (this.f20974h.width() >= 1.0f && this.f20974h.height() >= 1.0f) {
            p072o2.c.a("Layer#saveLayer");
            this.f20969c.setAlpha(255);
            h.m(canvas, this.f20974h, this.f20969c);
            p072o2.c.b("Layer#saveLayer");
            s(canvas);
            p072o2.c.a("Layer#drawLayer");
            t(canvas, this.f20968b, iIntValue);
            p072o2.c.b("Layer#drawLayer");
            if (w()) {
                o(canvas, this.f20968b);
            }
            if (x()) {
                p072o2.c.a("Layer#drawMatte");
                p072o2.c.a("Layer#saveLayer");
                h.n(canvas, this.f20974h, this.f20972f, 19);
                p072o2.c.b("Layer#saveLayer");
                s(canvas);
                this.f20984r.g(canvas, matrix, iIntValue);
                p072o2.c.a("Layer#restoreLayer");
                canvas.restore();
                p072o2.c.b("Layer#restoreLayer");
                p072o2.c.b("Layer#drawMatte");
            }
            p072o2.c.a("Layer#restoreLayer");
            canvas.restore();
            p072o2.c.b("Layer#restoreLayer");
        }
        if (this.f20990x && (paint = this.f20991y) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f20991y.setColor(-251901);
            this.f20991y.setStrokeWidth(4.0f);
            canvas.drawRect(this.f20974h, this.f20991y);
            this.f20991y.setStyle(Paint.Style.FILL);
            this.f20991y.setColor(1357638635);
            canvas.drawRect(this.f20974h, this.f20991y);
        }
        B(p072o2.c.b(this.f20978l));
    }

    @Override // p082q2.c
    public String getName() {
        return this.f20981o.g();
    }

    public void i(p087r2.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f20987u.add(aVar);
    }

    abstract void t(Canvas canvas, Matrix matrix, int i5);

    d v() {
        return this.f20981o;
    }

    boolean w() {
        g gVar = this.f20982p;
        return (gVar == null || gVar.a().isEmpty()) ? false : true;
    }

    boolean x() {
        return this.f20984r != null;
    }

    @Override // p082q2.c
    public void b(List<p082q2.c> list, List<p082q2.c> list2) {
    }

    void D(p097t2.e eVar, int i5, List<p097t2.e> list, p097t2.e eVar2) {
    }
}
