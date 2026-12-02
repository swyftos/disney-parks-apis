package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1761n3 implements p015f7.d<TicketSelectScreenStore> {
    private final C1716i3 a;
    private final p042o7.b<MobileOrderTicketSelectScreenStore> b;

    public C1761n3(C1716i3 c1716i3, p042o7.b<MobileOrderTicketSelectScreenStore> bVar) {
        this.a = c1716i3;
        this.b = bVar;
    }

    public static C1761n3 a(C1716i3 c1716i3, p042o7.b<MobileOrderTicketSelectScreenStore> bVar) {
        return new C1761n3(c1716i3, bVar);
    }

    public static TicketSelectScreenStore c(C1716i3 c1716i3, MobileOrderTicketSelectScreenStore mobileOrderTicketSelectScreenStore) {
        return (TicketSelectScreenStore) p015f7.g.e(c1716i3.d(mobileOrderTicketSelectScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSelectScreenStore get() {
        return c(this.a, this.b.get());
    }
}
