package p4;

import android.content.Context;
import java.util.concurrent.Executor;
import q4.InterfaceC1359c;
import q4.InterfaceC1360d;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s implements k4.b<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o7.b<Context> f19371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<j4.e> f19372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<InterfaceC1360d> f19373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o7.b<x> f19374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o7.b<Executor> f19375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o7.b<r4.a> f19376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o7.b<s4.a> f19377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o7.b<s4.a> f19378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o7.b<InterfaceC1359c> f19379i;

    public s(o7.b<Context> bVar, o7.b<j4.e> bVar2, o7.b<InterfaceC1360d> bVar3, o7.b<x> bVar4, o7.b<Executor> bVar5, o7.b<r4.a> bVar6, o7.b<s4.a> bVar7, o7.b<s4.a> bVar8, o7.b<InterfaceC1359c> bVar9) {
        this.f19371a = bVar;
        this.f19372b = bVar2;
        this.f19373c = bVar3;
        this.f19374d = bVar4;
        this.f19375e = bVar5;
        this.f19376f = bVar6;
        this.f19377g = bVar7;
        this.f19378h = bVar8;
        this.f19379i = bVar9;
    }

    public static s a(o7.b<Context> bVar, o7.b<j4.e> bVar2, o7.b<InterfaceC1360d> bVar3, o7.b<x> bVar4, o7.b<Executor> bVar5, o7.b<r4.a> bVar6, o7.b<s4.a> bVar7, o7.b<s4.a> bVar8, o7.b<InterfaceC1359c> bVar9) {
        return new s(bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9);
    }

    public static r c(Context context, j4.e eVar, InterfaceC1360d interfaceC1360d, x xVar, Executor executor, r4.a aVar, s4.a aVar2, s4.a aVar3, InterfaceC1359c interfaceC1359c) {
        return new r(context, eVar, interfaceC1360d, xVar, executor, aVar, aVar2, aVar3, interfaceC1359c);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f19371a.get(), (j4.e) this.f19372b.get(), (InterfaceC1360d) this.f19373c.get(), (x) this.f19374d.get(), (Executor) this.f19375e.get(), (r4.a) this.f19376f.get(), (s4.a) this.f19377g.get(), (s4.a) this.f19378h.get(), (InterfaceC1359c) this.f19379i.get());
    }
}
