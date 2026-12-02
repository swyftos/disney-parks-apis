package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;

/* JADX INFO: compiled from: PushLoadingScreenModule_ProvidePushLoadingScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U5 implements p015f7.d<PushLoadingScreenStore> {
    private final S5 a;
    private final p042o7.b<PushLoadingActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public U5(S5 s9, p042o7.b<PushLoadingActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = s9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static U5 a(S5 s9, p042o7.b<PushLoadingActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new U5(s9, bVar, bVar2);
    }

    public static PushLoadingScreenStore c(S5 s9, PushLoadingActivity pushLoadingActivity, androidx.lifecycle.K.b bVar) {
        return (PushLoadingScreenStore) p015f7.g.e(s9.b(pushLoadingActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PushLoadingScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
