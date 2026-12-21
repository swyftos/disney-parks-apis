package p277v2;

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
import p173n2.d;
import p199p2.e;
import p212q2.c;
import p212q2.g;
import p212q2.o;
import p238s2.f;
import p264u2.l;
import p329z2.h;

/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a implements e, q2.a.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f57197a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f57198b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f57199c = new p186o2.a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f57200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f57201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f57202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f57203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f57204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f57205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f57206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f57207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f57208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Matrix f57209m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final com.airbnb.lottie.a f57210n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final d f57211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f57212p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f57213q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f57214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f57215s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<a> f57216t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List<p212q2.a<?, ?>> f57217u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final o f57218v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f57219w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f57220x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Paint f57221y;

    /* JADX INFO: renamed from: v2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseLayer.java */
    class C0539a implements q2.a.b {
        C0539a() {
        }

        @Override // q2.a.b
        public void a() {
            a aVar = a.this;
            aVar.I(aVar.f57213q.p() == 1.0f);
        }
    }

    /* JADX INFO: compiled from: BaseLayer.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f57223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f57224b;

        static {
            int[] iArr = new int[u2.g.a.values().length];
            f57224b = iArr;
            try {
                iArr[u2.g.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57224b[u2.g.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57224b[u2.g.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57224b[u2.g.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.a.values().length];
            f57223a = iArr2;
            try {
                iArr2[d.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57223a[d.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57223a[d.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57223a[d.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57223a[d.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57223a[d.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57223a[d.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    a(com.airbnb.lottie.a aVar, d dVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f57200d = new p186o2.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f57201e = new p186o2.a(1, mode2);
        p186o2.a aVar2 = new p186o2.a(1);
        this.f57202f = aVar2;
        this.f57203g = new p186o2.a(PorterDuff.Mode.CLEAR);
        this.f57204h = new RectF();
        this.f57205i = new RectF();
        this.f57206j = new RectF();
        this.f57207k = new RectF();
        this.f57209m = new Matrix();
        this.f57217u = new ArrayList();
        this.f57219w = true;
        this.f57210n = aVar;
        this.f57211o = dVar;
        this.f57208l = dVar.g() + "#draw";
        if (dVar.f() == d.b.INVERT) {
            aVar2.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar2.setXfermode(new PorterDuffXfermode(mode));
        }
        o oVarB = dVar.u().b();
        this.f57218v = oVarB;
        oVarB.b(this);
        if (dVar.e() != null && !dVar.e().isEmpty()) {
            g gVar = new g(dVar.e());
            this.f57212p = gVar;
            Iterator<p212q2.a<l, Path>> it = gVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (p212q2.a<Integer, Integer> aVar3 : this.f57212p.c()) {
                i(aVar3);
                aVar3.a(this);
            }
        }
        J();
    }

    private void A() {
        this.f57210n.invalidateSelf();
    }

    private void B(float f10) {
        this.f57210n.p().n().a(this.f57211o.g(), f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(boolean z10) {
        if (z10 != this.f57219w) {
            this.f57219w = z10;
            A();
        }
    }

    private void J() {
        if (this.f57211o.c().isEmpty()) {
            I(true);
            return;
        }
        c cVar = new c(this.f57211o.c());
        this.f57213q = cVar;
        cVar.l();
        this.f57213q.a(new C0539a());
        I(this.f57213q.h().floatValue() == 1.0f);
        i(this.f57213q);
    }

    private void j(Canvas canvas, Matrix matrix, p264u2.g gVar, p212q2.a<l, Path> aVar, p212q2.a<Integer, Integer> aVar2) {
        this.f57197a.set(aVar.h());
        this.f57197a.transform(matrix);
        this.f57199c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f57197a, this.f57199c);
    }

    private void k(Canvas canvas, Matrix matrix, p264u2.g gVar, p212q2.a<l, Path> aVar, p212q2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f57204h, this.f57200d);
        this.f57197a.set(aVar.h());
        this.f57197a.transform(matrix);
        this.f57199c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f57197a, this.f57199c);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, p264u2.g gVar, p212q2.a<l, Path> aVar, p212q2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f57204h, this.f57199c);
        canvas.drawRect(this.f57204h, this.f57199c);
        this.f57197a.set(aVar.h());
        this.f57197a.transform(matrix);
        this.f57199c.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f57197a, this.f57201e);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, p264u2.g gVar, p212q2.a<l, Path> aVar, p212q2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f57204h, this.f57200d);
        canvas.drawRect(this.f57204h, this.f57199c);
        this.f57201e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f57197a.set(aVar.h());
        this.f57197a.transform(matrix);
        canvas.drawPath(this.f57197a, this.f57201e);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, p264u2.g gVar, p212q2.a<l, Path> aVar, p212q2.a<Integer, Integer> aVar2) {
        h.m(canvas, this.f57204h, this.f57201e);
        canvas.drawRect(this.f57204h, this.f57199c);
        this.f57201e.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f57197a.set(aVar.h());
        this.f57197a.transform(matrix);
        canvas.drawPath(this.f57197a, this.f57201e);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        Canvas canvas2;
        Matrix matrix2;
        p173n2.c.a("Layer#saveLayer");
        h.n(canvas, this.f57204h, this.f57200d, 19);
        p173n2.c.b("Layer#saveLayer");
        int i10 = 0;
        while (i10 < this.f57212p.b().size()) {
            p264u2.g gVar = this.f57212p.b().get(i10);
            p212q2.a<l, Path> aVar = this.f57212p.a().get(i10);
            p212q2.a<Integer, Integer> aVar2 = this.f57212p.c().get(i10);
            int i11 = b.f57224b[gVar.a().ordinal()];
            if (i11 == 1) {
                canvas2 = canvas;
                matrix2 = matrix;
                if (this.q()) {
                    this.f57199c.setAlpha(255);
                    canvas2.drawRect(this.f57204h, this.f57199c);
                }
            } else if (i11 == 2) {
                canvas2 = canvas;
                matrix2 = matrix;
                if (i10 == 0) {
                    this.f57199c.setColor(-16777216);
                    this.f57199c.setAlpha(255);
                    canvas2.drawRect(this.f57204h, this.f57199c);
                }
                if (gVar.d()) {
                    this.n(canvas2, matrix2, gVar, aVar, aVar2);
                } else {
                    this.p(canvas2, matrix2, gVar, aVar, aVar2);
                }
            } else if (i11 == 3) {
                a aVar3 = this;
                canvas2 = canvas;
                matrix2 = matrix;
                if (gVar.d()) {
                    aVar3.m(canvas2, matrix2, gVar, aVar, aVar2);
                } else {
                    aVar3.k(canvas2, matrix2, gVar, aVar, aVar2);
                }
                this = aVar3;
            } else if (i11 != 4) {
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
            i10++;
            canvas = canvas2;
            matrix = matrix2;
        }
        p173n2.c.a("Layer#restoreLayer");
        canvas.restore();
        p173n2.c.b("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, p264u2.g gVar, p212q2.a<l, Path> aVar, p212q2.a<Integer, Integer> aVar2) {
        this.f57197a.set(aVar.h());
        this.f57197a.transform(matrix);
        canvas.drawPath(this.f57197a, this.f57201e);
    }

    private boolean q() {
        if (this.f57212p.a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f57212p.b().size(); i10++) {
            if (this.f57212p.b().get(i10).a() != u2.g.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void r() {
        if (this.f57216t != null) {
            return;
        }
        if (this.f57215s == null) {
            this.f57216t = Collections.EMPTY_LIST;
            return;
        }
        this.f57216t = new ArrayList();
        for (a aVar = this.f57215s; aVar != null; aVar = aVar.f57215s) {
            this.f57216t.add(aVar);
        }
    }

    private void s(Canvas canvas) {
        p173n2.c.a("Layer#clearLayer");
        RectF rectF = this.f57204h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f57203g);
        p173n2.c.b("Layer#clearLayer");
    }

    static a u(d dVar, com.airbnb.lottie.a aVar, d dVar2) {
        switch (b.f57223a[dVar.d().ordinal()]) {
            case 1:
                return new f(aVar, dVar);
            case 2:
                return new p277v2.b(aVar, dVar, dVar2.o(dVar.k()), dVar2);
            case 3:
                return new g(aVar, dVar);
            case 4:
                return new c(aVar, dVar);
            case 5:
                return new e(aVar, dVar);
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return new h(aVar, dVar);
            default:
                p329z2.d.c("Unknown layer type " + dVar.d());
                return null;
        }
    }

    private void y(RectF rectF, Matrix matrix) {
        this.f57205i.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (w()) {
            int size = this.f57212p.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                p264u2.g gVar = this.f57212p.b().get(i10);
                this.f57197a.set(this.f57212p.a().get(i10).h());
                this.f57197a.transform(matrix);
                int i11 = b.f57224b[gVar.a().ordinal()];
                if (i11 == 1 || i11 == 2) {
                    return;
                }
                if ((i11 == 3 || i11 == 4) && gVar.d()) {
                    return;
                }
                this.f57197a.computeBounds(this.f57207k, false);
                if (i10 == 0) {
                    this.f57205i.set(this.f57207k);
                } else {
                    RectF rectF2 = this.f57205i;
                    rectF2.set(Math.min(rectF2.left, this.f57207k.left), Math.min(this.f57205i.top, this.f57207k.top), Math.max(this.f57205i.right, this.f57207k.right), Math.max(this.f57205i.bottom, this.f57207k.bottom));
                }
            }
            if (rectF.intersect(this.f57205i)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void z(RectF rectF, Matrix matrix) {
        if (x() && this.f57211o.f() != d.b.INVERT) {
            this.f57206j.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f57214r.e(this.f57206j, matrix, true);
            if (rectF.intersect(this.f57206j)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void C(p212q2.a<?, ?> aVar) {
        this.f57217u.remove(aVar);
    }

    void E(a aVar) {
        this.f57214r = aVar;
    }

    void F(boolean z10) {
        if (z10 && this.f57221y == null) {
            this.f57221y = new p186o2.a();
        }
        this.f57220x = z10;
    }

    void G(a aVar) {
        this.f57215s = aVar;
    }

    void H(float f10) {
        this.f57218v.j(f10);
        if (this.f57212p != null) {
            for (int i10 = 0; i10 < this.f57212p.a().size(); i10++) {
                this.f57212p.a().get(i10).m(f10);
            }
        }
        c cVar = this.f57213q;
        if (cVar != null) {
            cVar.m(f10);
        }
        a aVar = this.f57214r;
        if (aVar != null) {
            aVar.H(f10);
        }
        for (int i11 = 0; i11 < this.f57217u.size(); i11++) {
            this.f57217u.get(i11).m(f10);
        }
    }

    @Override // q2.a.b
    public void a() {
        A();
    }

    @Override // p238s2.f
    public void c(p238s2.e eVar, int i10, List<p238s2.e> list, p238s2.e eVar2) {
        a aVar = this.f57214r;
        if (aVar != null) {
            p238s2.e eVarA = eVar2.a(aVar.getName());
            if (eVar.c(this.f57214r.getName(), i10)) {
                list.add(eVarA.i(this.f57214r));
            }
            if (eVar.h(getName(), i10)) {
                this.f57214r.D(eVar, eVar.e(this.f57214r.getName(), i10) + i10, list, eVarA);
            }
        }
        if (eVar.g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                D(eVar, i10 + eVar.e(getName(), i10), list, eVar2);
            }
        }
    }

    @Override // p238s2.f
    public <T> void d(T t10, A2.c<T> cVar) {
        this.f57218v.c(t10, cVar);
    }

    @Override // p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f57204h.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f57209m.set(matrix);
        if (z10) {
            List<a> list = this.f57216t;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f57209m.preConcat(this.f57216t.get(size).f57218v.f());
                }
            } else {
                a aVar = this.f57215s;
                if (aVar != null) {
                    this.f57209m.preConcat(aVar.f57218v.f());
                }
            }
        }
        this.f57209m.preConcat(this.f57218v.f());
    }

    @Override // p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        p173n2.c.a(this.f57208l);
        if (!this.f57219w || this.f57211o.v()) {
            p173n2.c.b(this.f57208l);
            return;
        }
        r();
        p173n2.c.a("Layer#parentMatrix");
        this.f57198b.reset();
        this.f57198b.set(matrix);
        for (int size = this.f57216t.size() - 1; size >= 0; size--) {
            this.f57198b.preConcat(this.f57216t.get(size).f57218v.f());
        }
        p173n2.c.b("Layer#parentMatrix");
        int iIntValue = (int) ((((i10 / 255.0f) * (this.f57218v.h() == null ? 100 : this.f57218v.h().h().intValue())) / 100.0f) * 255.0f);
        if (!x() && !w()) {
            this.f57198b.preConcat(this.f57218v.f());
            p173n2.c.a("Layer#drawLayer");
            t(canvas, this.f57198b, iIntValue);
            p173n2.c.b("Layer#drawLayer");
            B(p173n2.c.b(this.f57208l));
            return;
        }
        p173n2.c.a("Layer#computeBounds");
        e(this.f57204h, this.f57198b, false);
        z(this.f57204h, matrix);
        this.f57198b.preConcat(this.f57218v.f());
        y(this.f57204h, this.f57198b);
        if (!this.f57204h.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
            this.f57204h.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        p173n2.c.b("Layer#computeBounds");
        if (this.f57204h.width() >= 1.0f && this.f57204h.height() >= 1.0f) {
            p173n2.c.a("Layer#saveLayer");
            this.f57199c.setAlpha(255);
            h.m(canvas, this.f57204h, this.f57199c);
            p173n2.c.b("Layer#saveLayer");
            s(canvas);
            p173n2.c.a("Layer#drawLayer");
            t(canvas, this.f57198b, iIntValue);
            p173n2.c.b("Layer#drawLayer");
            if (w()) {
                o(canvas, this.f57198b);
            }
            if (x()) {
                p173n2.c.a("Layer#drawMatte");
                p173n2.c.a("Layer#saveLayer");
                h.n(canvas, this.f57204h, this.f57202f, 19);
                p173n2.c.b("Layer#saveLayer");
                s(canvas);
                this.f57214r.g(canvas, matrix, iIntValue);
                p173n2.c.a("Layer#restoreLayer");
                canvas.restore();
                p173n2.c.b("Layer#restoreLayer");
                p173n2.c.b("Layer#drawMatte");
            }
            p173n2.c.a("Layer#restoreLayer");
            canvas.restore();
            p173n2.c.b("Layer#restoreLayer");
        }
        if (this.f57220x && (paint = this.f57221y) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f57221y.setColor(-251901);
            this.f57221y.setStrokeWidth(4.0f);
            canvas.drawRect(this.f57204h, this.f57221y);
            this.f57221y.setStyle(Paint.Style.FILL);
            this.f57221y.setColor(1357638635);
            canvas.drawRect(this.f57204h, this.f57221y);
        }
        B(p173n2.c.b(this.f57208l));
    }

    @Override // p199p2.c
    public String getName() {
        return this.f57211o.g();
    }

    public void i(p212q2.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f57217u.add(aVar);
    }

    abstract void t(Canvas canvas, Matrix matrix, int i10);

    d v() {
        return this.f57211o;
    }

    boolean w() {
        g gVar = this.f57212p;
        return (gVar == null || gVar.a().isEmpty()) ? false : true;
    }

    boolean x() {
        return this.f57214r != null;
    }

    @Override // p199p2.c
    public void b(List<p199p2.c> list, List<p199p2.c> list2) {
    }

    void D(p238s2.e eVar, int i10, List<p238s2.e> list, p238s2.e eVar2) {
    }
}
