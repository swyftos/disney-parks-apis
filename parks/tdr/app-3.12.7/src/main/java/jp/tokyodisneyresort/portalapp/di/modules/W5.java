package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PushLoadingScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fcm.PushLoadingActivity;

/* JADX INFO: compiled from: PushLoadingScreenModule_ProvidePushLoadingScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W5 implements p022b7.d<PushLoadingScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U5 f38046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PushLoadingActivity> f38047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38048c;

    public W5(U5 u10, p139k7.b<PushLoadingActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38046a = u10;
        this.f38047b = bVar;
        this.f38048c = bVar2;
    }

    public static W5 a(U5 u10, p139k7.b<PushLoadingActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new W5(u10, bVar, bVar2);
    }

    public static PushLoadingScreenStore c(U5 u10, PushLoadingActivity pushLoadingActivity, androidx.lifecycle.K.b bVar) {
        return (PushLoadingScreenStore) p022b7.g.e(u10.b(pushLoadingActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PushLoadingScreenStore get() {
        return c(this.f38046a, this.f38047b.get(), this.f38048c.get());
    }
}
