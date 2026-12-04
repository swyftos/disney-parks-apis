package p082q2;

import A2.g;
import B2.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p072o2.j;
import p087r2.a;
import p087r2.o;
import p097t2.e;
import p106v2.k;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p implements e, m, j, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f19512a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f19513b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.a f19514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p110w2.a f19515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f19517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Float, Float> f19518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<Float, Float> f19519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f19520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f19521j;

    public p(com.airbnb.lottie.a aVar, p110w2.a aVar2, k kVar) {
        this.f19514c = aVar;
        this.f19515d = aVar2;
        this.f19516e = kVar.c();
        this.f19517f = kVar.f();
        a<Float, Float> aVarA = kVar.b().a();
        this.f19518g = aVarA;
        aVar2.i(aVarA);
        aVarA.a(this);
        a<Float, Float> aVarA2 = kVar.d().a();
        this.f19519h = aVarA2;
        aVar2.i(aVarA2);
        aVarA2.a(this);
        o oVarB = kVar.e().b();
        this.f19520i = oVarB;
        oVarB.a(aVar2);
        oVarB.b(this);
    }

    @Override // r2.a.b
    public void a() {
        this.f19514c.invalidateSelf();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        this.f19521j.b(list, list2);
    }

    @Override // p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        if (this.f19520i.c(t5, cVar)) {
            return;
        }
        if (t5 == j.f19211s) {
            this.f19518g.n(cVar);
        } else if (t5 == j.f19212t) {
            this.f19519h.n(cVar);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        this.f19521j.e(rectF, matrix, z4);
    }

    @Override // p082q2.j
    public void f(ListIterator<c> listIterator) {
        if (this.f19521j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f19521j = new d(this.f19514c, this.f19515d, "Repeater", this.f19517f, arrayList, null);
    }

    @Override // p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        float fFloatValue = this.f19518g.h().floatValue();
        float fFloatValue2 = this.f19519h.h().floatValue();
        float fFloatValue3 = this.f19520i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.f19520i.e().h().floatValue() / 100.0f;
        for (int i6 = ((int) fFloatValue) - 1; i6 >= 0; i6--) {
            this.f19512a.set(matrix);
            float f5 = i6;
            this.f19512a.preConcat(this.f19520i.g(f5 + fFloatValue2));
            this.f19521j.g(canvas, this.f19512a, (int) (i5 * g.k(fFloatValue3, fFloatValue4, f5 / fFloatValue)));
        }
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19516e;
    }

    @Override // p082q2.m
    public Path getPath() {
        Path path = this.f19521j.getPath();
        this.f19513b.reset();
        float fFloatValue = this.f19518g.h().floatValue();
        float fFloatValue2 = this.f19519h.h().floatValue();
        for (int i5 = ((int) fFloatValue) - 1; i5 >= 0; i5--) {
            this.f19512a.set(this.f19520i.g(i5 + fFloatValue2));
            this.f19513b.addPath(path, this.f19512a);
        }
        return this.f19513b;
    }
}
