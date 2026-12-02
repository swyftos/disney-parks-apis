package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvidePremierAccessScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1834v5 implements p015f7.d<PremierAccessScreenStore> {
    private final C1673d5 a;
    private final p042o7.b<PremierAccessActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1834v5(C1673d5 c1673d5, p042o7.b<PremierAccessActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1673d5;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1834v5 a(C1673d5 c1673d5, p042o7.b<PremierAccessActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1834v5(c1673d5, bVar, bVar2);
    }

    public static PremierAccessScreenStore c(C1673d5 c1673d5, PremierAccessActivity premierAccessActivity, androidx.lifecycle.K.b bVar) {
        return (PremierAccessScreenStore) p015f7.g.e(c1673d5.f(premierAccessActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PremierAccessScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
