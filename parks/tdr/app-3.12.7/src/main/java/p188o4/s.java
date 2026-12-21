package p188o4;

import android.content.Context;
import java.util.concurrent.Executor;
import p110i4.e;
import p123j4.b;
import p201p4.InterfaceC4786c;
import p201p4.InterfaceC4787d;
import p214q4.a;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s implements b<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f49310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<e> f49311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<InterfaceC4787d> f49312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<x> f49313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<Executor> f49314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p139k7.b<a> f49315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p139k7.b<p227r4.a> f49316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p139k7.b<p227r4.a> f49317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p139k7.b<InterfaceC4786c> f49318i;

    public s(p139k7.b<Context> bVar, p139k7.b<e> bVar2, p139k7.b<InterfaceC4787d> bVar3, p139k7.b<x> bVar4, p139k7.b<Executor> bVar5, p139k7.b<a> bVar6, p139k7.b<p227r4.a> bVar7, p139k7.b<p227r4.a> bVar8, p139k7.b<InterfaceC4786c> bVar9) {
        this.f49310a = bVar;
        this.f49311b = bVar2;
        this.f49312c = bVar3;
        this.f49313d = bVar4;
        this.f49314e = bVar5;
        this.f49315f = bVar6;
        this.f49316g = bVar7;
        this.f49317h = bVar8;
        this.f49318i = bVar9;
    }

    public static s a(p139k7.b<Context> bVar, p139k7.b<e> bVar2, p139k7.b<InterfaceC4787d> bVar3, p139k7.b<x> bVar4, p139k7.b<Executor> bVar5, p139k7.b<a> bVar6, p139k7.b<p227r4.a> bVar7, p139k7.b<p227r4.a> bVar8, p139k7.b<InterfaceC4786c> bVar9) {
        return new s(bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9);
    }

    public static r c(Context context, e eVar, InterfaceC4787d interfaceC4787d, x xVar, Executor executor, a aVar, p227r4.a aVar2, p227r4.a aVar3, InterfaceC4786c interfaceC4786c) {
        return new r(context, eVar, interfaceC4787d, xVar, executor, aVar, aVar2, aVar3, interfaceC4786c);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c(this.f49310a.get(), this.f49311b.get(), this.f49312c.get(), this.f49313d.get(), this.f49314e.get(), this.f49315f.get(), this.f49316g.get(), this.f49317h.get(), this.f49318i.get());
    }
}
