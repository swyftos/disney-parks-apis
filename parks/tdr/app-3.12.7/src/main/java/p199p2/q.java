package p199p2;

import android.graphics.Path;
import java.util.List;
import p212q2.a;
import p264u2.l;
import p264u2.o;

/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q implements m, a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f49960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f49961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.a f49962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, Path> f49963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f49964f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49959a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f49965g = new b();

    public q(com.airbnb.lottie.a aVar, p277v2.a aVar2, o oVar) {
        this.f49960b = oVar.b();
        this.f49961c = oVar.d();
        this.f49962d = aVar;
        a<l, Path> aVarA = oVar.c().a();
        this.f49963e = aVarA;
        aVar2.i(aVarA);
        aVarA.a(this);
    }

    private void c() {
        this.f49964f = false;
        this.f49962d.invalidateSelf();
    }

    @Override // q2.a.b
    public void a() {
        c();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == u2.q.a.SIMULTANEOUSLY) {
                    this.f49965g.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p199p2.m
    public Path getPath() {
        if (this.f49964f) {
            return this.f49959a;
        }
        this.f49959a.reset();
        if (this.f49961c) {
            this.f49964f = true;
            return this.f49959a;
        }
        this.f49959a.set(this.f49963e.h());
        this.f49959a.setFillType(Path.FillType.EVEN_ODD);
        this.f49965g.b(this.f49959a);
        this.f49964f = true;
        return this.f49959a;
    }
}
