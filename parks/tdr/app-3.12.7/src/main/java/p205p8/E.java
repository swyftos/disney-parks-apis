package p205p8;

import jp.tokyodisneyresort.portalapp.domain.apis.AuthorizationTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenIfNeedTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenTicketService;
import jp.tokyodisneyresort.portalapp.domain.apis.TicketService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: TicketLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E implements d<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<TicketService> f50073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<CtokenTicketService> f50074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<CtokenIfNeedTicketService> f50075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b<AuthorizationTicketService> f50076d;

    public E(b<TicketService> bVar, b<CtokenTicketService> bVar2, b<CtokenIfNeedTicketService> bVar3, b<AuthorizationTicketService> bVar4) {
        this.f50073a = bVar;
        this.f50074b = bVar2;
        this.f50075c = bVar3;
        this.f50076d = bVar4;
    }

    public static E a(b<TicketService> bVar, b<CtokenTicketService> bVar2, b<CtokenIfNeedTicketService> bVar3, b<AuthorizationTicketService> bVar4) {
        return new E(bVar, bVar2, bVar3, bVar4);
    }

    public static C c(TicketService ticketService, CtokenTicketService ctokenTicketService, CtokenIfNeedTicketService ctokenIfNeedTicketService, AuthorizationTicketService authorizationTicketService) {
        return new C(ticketService, ctokenTicketService, ctokenIfNeedTicketService, authorizationTicketService);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C get() {
        return c(this.f50073a.get(), this.f50074b.get(), this.f50075c.get(), this.f50076d.get());
    }
}
