package p8;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.TicketService;

/* JADX INFO: compiled from: TicketLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class r implements p015f7.d<q> {
    private final p042o7.b<TicketService> a;
    private final p042o7.b<CtokenTicketService> b;
    private final p042o7.b<CtokenIfNeedTicketService> c;
    private final p042o7.b<AuthorizationTicketService> d;

    public r(p042o7.b<TicketService> bVar, p042o7.b<CtokenTicketService> bVar2, p042o7.b<CtokenIfNeedTicketService> bVar3, p042o7.b<AuthorizationTicketService> bVar4) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
        this.d = bVar4;
    }

    public static r a(p042o7.b<TicketService> bVar, p042o7.b<CtokenTicketService> bVar2, p042o7.b<CtokenIfNeedTicketService> bVar3, p042o7.b<AuthorizationTicketService> bVar4) {
        return new r(bVar, bVar2, bVar3, bVar4);
    }

    public static q c(TicketService ticketService, CtokenTicketService ctokenTicketService, CtokenIfNeedTicketService ctokenIfNeedTicketService, AuthorizationTicketService authorizationTicketService) {
        return new q(ticketService, ctokenTicketService, ctokenIfNeedTicketService, authorizationTicketService);
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
