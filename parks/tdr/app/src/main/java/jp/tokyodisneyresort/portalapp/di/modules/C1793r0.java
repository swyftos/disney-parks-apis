package jp.tokyodisneyresort.portalapp.di.modules;

import android.content.Context;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideGaTrackerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1793r0 implements p015f7.d<p069w7.U> {
    private final p042o7.b<Context> a;
    private final p042o7.b<Xa.a> b;

    public C1793r0(p042o7.b<Context> bVar, p042o7.b<Xa.a> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static C1793r0 a(p042o7.b<Context> bVar, p042o7.b<Xa.a> bVar2) {
        return new C1793r0(bVar, bVar2);
    }

    public static p069w7.U c(Context context, Xa.a aVar) {
        return (p069w7.U) p015f7.g.e(C1677e0.INSTANCE.m(context, aVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p069w7.U get() {
        return c(this.a.get(), this.b.get());
    }
}
