package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassActivity;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvidePriorityPassScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L5 implements p015f7.d<PriorityPassScreenStore> {
    private final C5 a;
    private final p042o7.b<PriorityPassActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public L5(C5 c9, p042o7.b<PriorityPassActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static L5 a(C5 c9, p042o7.b<PriorityPassActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new L5(c9, bVar, bVar2);
    }

    public static PriorityPassScreenStore c(C5 c9, PriorityPassActivity priorityPassActivity, androidx.lifecycle.K.b bVar) {
        return (PriorityPassScreenStore) p015f7.g.e(c9.d(priorityPassActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PriorityPassScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
