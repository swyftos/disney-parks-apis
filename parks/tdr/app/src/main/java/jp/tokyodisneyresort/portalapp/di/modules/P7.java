package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.UseDateSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;

/* JADX INFO: compiled from: UseDateSelectScreenModule_ProvideUseDateSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P7 implements p015f7.d<UseDateSelectScreenStore> {
    private final N7 a;
    private final p042o7.b<UseDateSelectActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public P7(N7 n9, p042o7.b<UseDateSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = n9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static P7 a(N7 n9, p042o7.b<UseDateSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new P7(n9, bVar, bVar2);
    }

    public static UseDateSelectScreenStore c(N7 n9, UseDateSelectActivity useDateSelectActivity, androidx.lifecycle.K.b bVar) {
        return (UseDateSelectScreenStore) p015f7.g.e(n9.b(useDateSelectActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UseDateSelectScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
