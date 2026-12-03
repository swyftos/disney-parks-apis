package p4;

import java.util.concurrent.Executor;
import q4.InterfaceC1360d;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w implements k4.b<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o7.b<Executor> f19386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<InterfaceC1360d> f19387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<x> f19388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o7.b<r4.a> f19389d;

    public w(o7.b<Executor> bVar, o7.b<InterfaceC1360d> bVar2, o7.b<x> bVar3, o7.b<r4.a> bVar4) {
        this.f19386a = bVar;
        this.f19387b = bVar2;
        this.f19388c = bVar3;
        this.f19389d = bVar4;
    }

    public static w a(o7.b<Executor> bVar, o7.b<InterfaceC1360d> bVar2, o7.b<x> bVar3, o7.b<r4.a> bVar4) {
        return new w(bVar, bVar2, bVar3, bVar4);
    }

    public static v c(Executor executor, InterfaceC1360d interfaceC1360d, x xVar, r4.a aVar) {
        return new v(executor, interfaceC1360d, xVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f19386a.get(), (InterfaceC1360d) this.f19387b.get(), (x) this.f19388c.get(), (r4.a) this.f19389d.get());
    }
}
