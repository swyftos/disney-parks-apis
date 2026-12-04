package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnlineCheckInScreenModule_ProvideOnlineCheckInScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1771o4 implements p015f7.d<OnlineCheckInScreenStore> {
    private final C1672d4 a;
    private final p042o7.b<OnlineCheckInActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1771o4(C1672d4 c1672d4, p042o7.b<OnlineCheckInActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1672d4;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1771o4 a(C1672d4 c1672d4, p042o7.b<OnlineCheckInActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1771o4(c1672d4, bVar, bVar2);
    }

    public static OnlineCheckInScreenStore c(C1672d4 c1672d4, OnlineCheckInActivity onlineCheckInActivity, androidx.lifecycle.K.b bVar) {
        return (OnlineCheckInScreenStore) p015f7.g.e(c1672d4.a(onlineCheckInActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlineCheckInScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
