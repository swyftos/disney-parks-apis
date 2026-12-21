package p199p2;

import A2.c;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p173n2.j;
import p212q2.a;
import p212q2.b;
import p212q2.p;
import p238s2.e;
import p264u2.m;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f49879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p277v2.a f49880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f49881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f49882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<m> f49883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Integer, Integer> f49884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<Integer, Integer> f49885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f49886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.airbnb.lottie.a f49887j;

    public g(com.airbnb.lottie.a aVar, p277v2.a aVar2, m mVar) {
        Path path = new Path();
        this.f49878a = path;
        this.f49879b = new p186o2.a(1);
        this.f49883f = new ArrayList();
        this.f49880c = aVar2;
        this.f49881d = mVar.d();
        this.f49882e = mVar.f();
        this.f49887j = aVar;
        if (mVar.b() == null || mVar.e() == null) {
            this.f49884g = null;
            this.f49885h = null;
            return;
        }
        path.setFillType(mVar.c());
        a<Integer, Integer> aVarA = mVar.b().a();
        this.f49884g = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
        a<Integer, Integer> aVarA2 = mVar.e().a();
        this.f49885h = aVarA2;
        aVarA2.a(this);
        aVar2.i(aVarA2);
    }

    @Override // q2.a.b
    public void a() {
        this.f49887j.invalidateSelf();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof m) {
                this.f49883f.add((m) cVar);
            }
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        p329z2.g.m(eVar, i10, list, eVar2, this);
    }

    @Override // p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        if (t10 == j.f48787a) {
            this.f49884g.n(cVar);
            return;
        }
        if (t10 == j.f48790d) {
            this.f49885h.n(cVar);
            return;
        }
        if (t10 == j.f48785E) {
            a<ColorFilter, ColorFilter> aVar = this.f49886i;
            if (aVar != null) {
                this.f49880c.C(aVar);
            }
            if (cVar == null) {
                this.f49886i = null;
                return;
            }
            p pVar = new p(cVar);
            this.f49886i = pVar;
            pVar.a(this);
            this.f49880c.i(this.f49886i);
        }
    }

    @Override // p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f49878a.reset();
        for (int i10 = 0; i10 < this.f49883f.size(); i10++) {
            this.f49878a.addPath(this.f49883f.get(i10).getPath(), matrix);
        }
        this.f49878a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (this.f49882e) {
            return;
        }
        p173n2.c.a("FillContent#draw");
        this.f49879b.setColor(((b) this.f49884g).p());
        this.f49879b.setAlpha(p329z2.g.d((int) ((((i10 / 255.0f) * this.f49885h.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        a<ColorFilter, ColorFilter> aVar = this.f49886i;
        if (aVar != null) {
            this.f49879b.setColorFilter(aVar.h());
        }
        this.f49878a.reset();
        for (int i11 = 0; i11 < this.f49883f.size(); i11++) {
            this.f49878a.addPath(this.f49883f.get(i11).getPath(), matrix);
        }
        canvas.drawPath(this.f49878a, this.f49879b);
        p173n2.c.b("FillContent#draw");
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49881d;
    }
}
