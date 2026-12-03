package p082q2;

import java.util.ArrayList;
import java.util.List;
import p087r2.a;
import p106v2.q;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.b> f19536c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q.a f19537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, Float> f19538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a<?, Float> f19539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<?, Float> f19540g;

    public s(p110w2.a aVar, q qVar) {
        this.f19534a = qVar.c();
        this.f19535b = qVar.g();
        this.f19537d = qVar.f();
        a<Float, Float> aVarA = qVar.e().a();
        this.f19538e = aVarA;
        a<Float, Float> aVarA2 = qVar.b().a();
        this.f19539f = aVarA2;
        a<Float, Float> aVarA3 = qVar.d().a();
        this.f19540g = aVarA3;
        aVar.i(aVarA);
        aVar.i(aVarA2);
        aVar.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    @Override // r2.a.b
    public void a() {
        for (int i5 = 0; i5 < this.f19536c.size(); i5++) {
            this.f19536c.get(i5).a();
        }
    }

    void c(a.b bVar) {
        this.f19536c.add(bVar);
    }

    public a<?, Float> d() {
        return this.f19539f;
    }

    public a<?, Float> f() {
        return this.f19540g;
    }

    public a<?, Float> h() {
        return this.f19538e;
    }

    q.a i() {
        return this.f19537d;
    }

    public boolean j() {
        return this.f19535b;
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
    }
}
