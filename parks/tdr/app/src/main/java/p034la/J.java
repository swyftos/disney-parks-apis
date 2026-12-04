package p034la;

import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.qr.TicketQRScanActivity;
import p066w8.d;
import p066w8.q;
import p070x8.G3;
import p070x8.o4;

/* JADX INFO: compiled from: TicketQRScanActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class J {
    public static void a(TicketQRScanActivity ticketQRScanActivity, G3 g3) {
        ticketQRScanActivity.actionCreator = g3;
    }

    public static void b(TicketQRScanActivity ticketQRScanActivity, d dVar) {
        ticketQRScanActivity.asyncDispatcher = dVar;
    }

    public static void c(TicketQRScanActivity ticketQRScanActivity, TicketQRScanScreenStore ticketQRScanScreenStore) {
        ticketQRScanActivity.sharedStore = ticketQRScanScreenStore;
    }

    public static void d(TicketQRScanActivity ticketQRScanActivity, o4 o4Var) {
        ticketQRScanActivity.userActionCreator = o4Var;
    }

    public static void e(TicketQRScanActivity ticketQRScanActivity, q<User> qVar) {
        ticketQRScanActivity.userAsyncDispatcher = qVar;
    }
}
