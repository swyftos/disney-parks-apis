package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideMobileOrderTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3776m3 implements p022b7.d<MobileOrderTicketSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3758k3 f38208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MobileOrderTicketSelectActivity> f38209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38210c;

    public C3776m3(C3758k3 c3758k3, p139k7.b<MobileOrderTicketSelectActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38208a = c3758k3;
        this.f38209b = bVar;
        this.f38210c = bVar2;
    }

    public static C3776m3 a(C3758k3 c3758k3, p139k7.b<MobileOrderTicketSelectActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3776m3(c3758k3, bVar, bVar2);
    }

    public static MobileOrderTicketSelectScreenStore c(C3758k3 c3758k3, MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, androidx.lifecycle.K.b bVar) {
        return (MobileOrderTicketSelectScreenStore) p022b7.g.e(c3758k3.a(mobileOrderTicketSelectActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderTicketSelectScreenStore get() {
        return c(this.f38208a, this.f38209b.get(), this.f38210c.get());
    }
}
