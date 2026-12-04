package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketDetailScreenModule_ProvideAsyncTicketDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1827u7 implements p015f7.d<TicketDetailScreenStore> {
    private final C1818t7 a;
    private final p042o7.b<TicketDetailActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1827u7(C1818t7 c1818t7, p042o7.b<TicketDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1818t7;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1827u7 a(C1818t7 c1818t7, p042o7.b<TicketDetailActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1827u7(c1818t7, bVar, bVar2);
    }

    public static TicketDetailScreenStore c(C1818t7 c1818t7, TicketDetailActivity ticketDetailActivity, androidx.lifecycle.K.b bVar) {
        return (TicketDetailScreenStore) p015f7.g.e(c1818t7.a(ticketDetailActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketDetailScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
