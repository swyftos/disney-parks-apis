package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnlineCheckInScreenModule_ProvideOnlineCheckInScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3813q4 implements p022b7.d<OnlineCheckInScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3714f4 f38246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<OnlineCheckInActivity> f38247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38248c;

    public C3813q4(C3714f4 c3714f4, p139k7.b<OnlineCheckInActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38246a = c3714f4;
        this.f38247b = bVar;
        this.f38248c = bVar2;
    }

    public static C3813q4 a(C3714f4 c3714f4, p139k7.b<OnlineCheckInActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3813q4(c3714f4, bVar, bVar2);
    }

    public static OnlineCheckInScreenStore c(C3714f4 c3714f4, OnlineCheckInActivity onlineCheckInActivity, androidx.lifecycle.K.b bVar) {
        return (OnlineCheckInScreenStore) p022b7.g.e(c3714f4.a(onlineCheckInActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnlineCheckInScreenStore get() {
        return c(this.f38246a, this.f38247b.get(), this.f38248c.get());
    }
}
