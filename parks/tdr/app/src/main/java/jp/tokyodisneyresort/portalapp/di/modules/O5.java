package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O5 implements p015f7.d<TicketSelectScreenStore> {
    private final C5 a;
    private final p042o7.b<PriorityPassScreenStore> b;

    public O5(C5 c9, p042o7.b<PriorityPassScreenStore> bVar) {
        this.a = c9;
        this.b = bVar;
    }

    public static O5 a(C5 c9, p042o7.b<PriorityPassScreenStore> bVar) {
        return new O5(c9, bVar);
    }

    public static TicketSelectScreenStore c(C5 c9, PriorityPassScreenStore priorityPassScreenStore) {
        return (TicketSelectScreenStore) p015f7.g.e(c9.g(priorityPassScreenStore));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSelectScreenStore get() {
        return c(this.a, this.b.get());
    }
}
