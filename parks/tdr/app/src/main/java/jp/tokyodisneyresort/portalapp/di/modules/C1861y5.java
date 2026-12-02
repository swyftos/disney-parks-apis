package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1861y5 implements p015f7.d<TicketSelectScreenStore> {
    private final C1673d5 a;
    private final p042o7.b<PremierAccessScreenStore> b;

    public C1861y5(C1673d5 c1673d5, p042o7.b<PremierAccessScreenStore> bVar) {
        this.a = c1673d5;
        this.b = bVar;
    }

    public static C1861y5 a(C1673d5 c1673d5, p042o7.b<PremierAccessScreenStore> bVar) {
        return new C1861y5(c1673d5, bVar);
    }

    public static TicketSelectScreenStore c(C1673d5 c1673d5, PremierAccessScreenStore premierAccessScreenStore) {
        return (TicketSelectScreenStore) p015f7.g.e(c1673d5.i(premierAccessScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSelectScreenStore get() {
        return c(this.a, this.b.get());
    }
}
