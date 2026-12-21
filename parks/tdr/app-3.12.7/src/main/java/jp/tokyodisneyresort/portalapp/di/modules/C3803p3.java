package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3803p3 implements p022b7.d<TicketSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3758k3 f38236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<MobileOrderTicketSelectScreenStore> f38237b;

    public C3803p3(C3758k3 c3758k3, p139k7.b<MobileOrderTicketSelectScreenStore> bVar) {
        this.f38236a = c3758k3;
        this.f38237b = bVar;
    }

    public static C3803p3 a(C3758k3 c3758k3, p139k7.b<MobileOrderTicketSelectScreenStore> bVar) {
        return new C3803p3(c3758k3, bVar);
    }

    public static TicketSelectScreenStore c(C3758k3 c3758k3, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore) {
        return (TicketSelectScreenStore) p022b7.g.e(c3758k3.d(mobileOrderTicketSelectScreenStore));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSelectScreenStore get() {
        return c(this.f38236a, this.f38237b.get());
    }
}
