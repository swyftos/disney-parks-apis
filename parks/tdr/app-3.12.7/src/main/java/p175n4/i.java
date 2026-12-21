package p175n4;

import android.content.Context;
import p123j4.b;
import p123j4.d;
import p188o4.f;
import p188o4.x;
import p201p4.InterfaceC4787d;
import p227r4.a;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements b<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Context> f48843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<InterfaceC4787d> f48844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<f> f48845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<a> f48846d;

    public i(p139k7.b<Context> bVar, p139k7.b<InterfaceC4787d> bVar2, p139k7.b<f> bVar3, p139k7.b<a> bVar4) {
        this.f48843a = bVar;
        this.f48844b = bVar2;
        this.f48845c = bVar3;
        this.f48846d = bVar4;
    }

    public static i a(p139k7.b<Context> bVar, p139k7.b<InterfaceC4787d> bVar2, p139k7.b<f> bVar3, p139k7.b<a> bVar4) {
        return new i(bVar, bVar2, bVar3, bVar4);
    }

    public static x c(Context context, InterfaceC4787d interfaceC4787d, f fVar, a aVar) {
        return (x) d.c(h.a(context, interfaceC4787d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c(this.f48843a.get(), this.f48844b.get(), this.f48845c.get(), this.f48846d.get());
    }
}
