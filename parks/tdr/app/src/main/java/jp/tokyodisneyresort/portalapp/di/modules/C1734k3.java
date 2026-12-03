package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderTicketSelectActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideMobileOrderTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1734k3 implements p015f7.d<MobileOrderTicketSelectScreenStore> {
    private final C1716i3 a;
    private final p042o7.b<MobileOrderTicketSelectActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1734k3(C1716i3 c1716i3, p042o7.b<MobileOrderTicketSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1716i3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1734k3 a(C1716i3 c1716i3, p042o7.b<MobileOrderTicketSelectActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1734k3(c1716i3, bVar, bVar2);
    }

    public static MobileOrderTicketSelectScreenStore c(C1716i3 c1716i3, MobileOrderTicketSelectActivity mobileOrderTicketSelectActivity, androidx.lifecycle.K.b bVar) {
        return (MobileOrderTicketSelectScreenStore) p015f7.g.e(c1716i3.a(mobileOrderTicketSelectActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderTicketSelectScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
