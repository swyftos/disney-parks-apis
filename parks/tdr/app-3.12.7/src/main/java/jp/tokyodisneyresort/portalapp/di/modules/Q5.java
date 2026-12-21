package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.ticketselect.TicketSelectScreenStore;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvideTicketSelectScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q5 implements p022b7.d<TicketSelectScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E5 f37971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PriorityPassScreenStore> f37972b;

    public Q5(E5 e10, p139k7.b<PriorityPassScreenStore> bVar) {
        this.f37971a = e10;
        this.f37972b = bVar;
    }

    public static Q5 a(E5 e10, p139k7.b<PriorityPassScreenStore> bVar) {
        return new Q5(e10, bVar);
    }

    public static TicketSelectScreenStore c(E5 e10, PriorityPassScreenStore priorityPassScreenStore) {
        return (TicketSelectScreenStore) p022b7.g.e(e10.g(priorityPassScreenStore));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketSelectScreenStore get() {
        return c(this.f37971a, this.f37972b.get());
    }
}
