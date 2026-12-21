package p188o4;

import java.util.concurrent.Executor;
import p123j4.b;
import p201p4.InterfaceC4787d;
import p214q4.a;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w implements b<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Executor> f49325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<InterfaceC4787d> f49326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<x> f49327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<a> f49328d;

    public w(p139k7.b<Executor> bVar, p139k7.b<InterfaceC4787d> bVar2, p139k7.b<x> bVar3, p139k7.b<a> bVar4) {
        this.f49325a = bVar;
        this.f49326b = bVar2;
        this.f49327c = bVar3;
        this.f49328d = bVar4;
    }

    public static w a(p139k7.b<Executor> bVar, p139k7.b<InterfaceC4787d> bVar2, p139k7.b<x> bVar3, p139k7.b<a> bVar4) {
        return new w(bVar, bVar2, bVar3, bVar4);
    }

    public static v c(Executor executor, InterfaceC4787d interfaceC4787d, x xVar, a aVar) {
        return new v(executor, interfaceC4787d, xVar, aVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c(this.f49325a.get(), this.f49326b.get(), this.f49327c.get(), this.f49328d.get());
    }
}
