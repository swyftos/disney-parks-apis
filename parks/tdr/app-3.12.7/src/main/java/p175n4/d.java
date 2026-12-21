package p175n4;

import java.util.concurrent.Executor;
import p110i4.e;
import p123j4.b;
import p188o4.x;
import p201p4.InterfaceC4787d;
import p214q4.a;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Executor> f48837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<e> f48838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<x> f48839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<InterfaceC4787d> f48840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<a> f48841e;

    public d(p139k7.b<Executor> bVar, p139k7.b<e> bVar2, p139k7.b<x> bVar3, p139k7.b<InterfaceC4787d> bVar4, p139k7.b<a> bVar5) {
        this.f48837a = bVar;
        this.f48838b = bVar2;
        this.f48839c = bVar3;
        this.f48840d = bVar4;
        this.f48841e = bVar5;
    }

    public static d a(p139k7.b<Executor> bVar, p139k7.b<e> bVar2, p139k7.b<x> bVar3, p139k7.b<InterfaceC4787d> bVar4, p139k7.b<a> bVar5) {
        return new d(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static c c(Executor executor, e eVar, x xVar, InterfaceC4787d interfaceC4787d, a aVar) {
        return new c(executor, eVar, xVar, interfaceC4787d, aVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f48837a.get(), this.f48838b.get(), this.f48839c.get(), this.f48840d.get(), this.f48841e.get());
    }
}
