package p082q2;

import android.graphics.Path;
import java.util.List;
import p087r2.a;
import p106v2.l;
import p106v2.o;

/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q implements m, a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.a f19525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, Path> f19526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19527f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f19522a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f19528g = new b();

    public q(com.airbnb.lottie.a aVar, p110w2.a aVar2, o oVar) {
        this.f19523b = oVar.b();
        this.f19524c = oVar.d();
        this.f19525d = aVar;
        a<l, Path> aVarA = oVar.c().a();
        this.f19526e = aVarA;
        aVar2.i(aVarA);
        aVarA.a(this);
    }

    private void c() {
        this.f19527f = false;
        this.f19525d.invalidateSelf();
    }

    @Override // r2.a.b
    public void a() {
        c();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            c cVar = list.get(i5);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == v2.q.a.SIMULTANEOUSLY) {
                    this.f19528g.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p082q2.m
    public Path getPath() {
        if (this.f19527f) {
            return this.f19522a;
        }
        this.f19522a.reset();
        if (this.f19524c) {
            this.f19527f = true;
            return this.f19522a;
        }
        this.f19522a.set(this.f19526e.h());
        this.f19522a.setFillType(Path.FillType.EVEN_ODD);
        this.f19528g.b(this.f19522a);
        this.f19527f = true;
        return this.f19522a;
    }
}
