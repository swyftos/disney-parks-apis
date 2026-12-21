package p199p2;

import java.util.ArrayList;
import java.util.List;
import p212q2.a;
import p264u2.q;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.b> f49973c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q.a f49974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, Float> f49975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a<?, Float> f49976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<?, Float> f49977g;

    public s(p277v2.a aVar, q qVar) {
        this.f49971a = qVar.c();
        this.f49972b = qVar.g();
        this.f49974d = qVar.f();
        a<Float, Float> aVarA = qVar.e().a();
        this.f49975e = aVarA;
        a<Float, Float> aVarA2 = qVar.b().a();
        this.f49976f = aVarA2;
        a<Float, Float> aVarA3 = qVar.d().a();
        this.f49977g = aVarA3;
        aVar.i(aVarA);
        aVar.i(aVarA2);
        aVar.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    @Override // q2.a.b
    public void a() {
        for (int i10 = 0; i10 < this.f49973c.size(); i10++) {
            this.f49973c.get(i10).a();
        }
    }

    void c(a.b bVar) {
        this.f49973c.add(bVar);
    }

    public a<?, Float> d() {
        return this.f49976f;
    }

    public a<?, Float> f() {
        return this.f49977g;
    }

    public a<?, Float> h() {
        return this.f49975e;
    }

    q.a i() {
        return this.f49974d;
    }

    public boolean j() {
        return this.f49972b;
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
    }
}
