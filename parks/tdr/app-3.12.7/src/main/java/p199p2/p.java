package p199p2;

import A2.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p173n2.j;
import p212q2.a;
import p212q2.o;
import p238s2.e;
import p264u2.k;
import p329z2.g;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p implements e, m, j, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f49949a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f49950b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.a f49951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p277v2.a f49952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f49953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f49954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Float, Float> f49955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<Float, Float> f49956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f49957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f49958j;

    public p(com.airbnb.lottie.a aVar, p277v2.a aVar2, k kVar) {
        this.f49951c = aVar;
        this.f49952d = aVar2;
        this.f49953e = kVar.c();
        this.f49954f = kVar.f();
        a<Float, Float> aVarA = kVar.b().a();
        this.f49955g = aVarA;
        aVar2.i(aVarA);
        aVarA.a(this);
        a<Float, Float> aVarA2 = kVar.d().a();
        this.f49956h = aVarA2;
        aVar2.i(aVarA2);
        aVarA2.a(this);
        o oVarB = kVar.e().b();
        this.f49957i = oVarB;
        oVarB.a(aVar2);
        oVarB.b(this);
    }

    @Override // q2.a.b
    public void a() {
        this.f49951c.invalidateSelf();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        this.f49958j.b(list, list2);
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        g.m(eVar, i10, list, eVar2, this);
    }

    @Override // p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        if (this.f49957i.c(t10, cVar)) {
            return;
        }
        if (t10 == j.f48805s) {
            this.f49955g.n(cVar);
        } else if (t10 == j.f48806t) {
            this.f49956h.n(cVar);
        }
    }

    @Override // p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f49958j.e(rectF, matrix, z10);
    }

    @Override // p199p2.j
    public void f(ListIterator<c> listIterator) {
        if (this.f49958j != null) {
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
        this.f49958j = new d(this.f49951c, this.f49952d, "Repeater", this.f49954f, arrayList, null);
    }

    @Override // p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f49955g.h().floatValue();
        float fFloatValue2 = this.f49956h.h().floatValue();
        float fFloatValue3 = this.f49957i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.f49957i.e().h().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f49949a.set(matrix);
            float f10 = i11;
            this.f49949a.preConcat(this.f49957i.g(f10 + fFloatValue2));
            this.f49958j.g(canvas, this.f49949a, (int) (i10 * g.k(fFloatValue3, fFloatValue4, f10 / fFloatValue)));
        }
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49953e;
    }

    @Override // p199p2.m
    public Path getPath() {
        Path path = this.f49958j.getPath();
        this.f49950b.reset();
        float fFloatValue = this.f49955g.h().floatValue();
        float fFloatValue2 = this.f49956h.h().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f49949a.set(this.f49957i.g(i10 + fFloatValue2));
            this.f49950b.addPath(path, this.f49949a);
        }
        return this.f49950b;
    }
}
