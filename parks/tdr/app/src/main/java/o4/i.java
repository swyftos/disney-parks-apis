package o4;

import android.content.Context;
import p4.x;
import q4.InterfaceC1360d;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements k4.b<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o7.b<Context> f19249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<InterfaceC1360d> f19250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<p4.f> f19251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o7.b<s4.a> f19252d;

    public i(o7.b<Context> bVar, o7.b<InterfaceC1360d> bVar2, o7.b<p4.f> bVar3, o7.b<s4.a> bVar4) {
        this.f19249a = bVar;
        this.f19250b = bVar2;
        this.f19251c = bVar3;
        this.f19252d = bVar4;
    }

    public static i a(o7.b<Context> bVar, o7.b<InterfaceC1360d> bVar2, o7.b<p4.f> bVar3, o7.b<s4.a> bVar4) {
        return new i(bVar, bVar2, bVar3, bVar4);
    }

    public static x c(Context context, InterfaceC1360d interfaceC1360d, p4.f fVar, s4.a aVar) {
        return (x) k4.d.c(h.a(context, interfaceC1360d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f19249a.get(), (InterfaceC1360d) this.f19250b.get(), (p4.f) this.f19251c.get(), (s4.a) this.f19252d.get());
    }
}
