package p052ra;

import jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;
import p066w8.d;
import p070x8.D3;

/* JADX INFO: compiled from: TicketDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class y {
    public static void a(TicketDetailActivity ticketDetailActivity, D3 d3) {
        ticketDetailActivity.actionCreator = d3;
    }

    public static void b(TicketDetailActivity ticketDetailActivity, d dVar) {
        ticketDetailActivity.dispatcher = dVar;
    }

    public static void c(TicketDetailActivity ticketDetailActivity, TicketDetailScreenStore ticketDetailScreenStore) {
        ticketDetailActivity.sharedStore = ticketDetailScreenStore;
    }
}
