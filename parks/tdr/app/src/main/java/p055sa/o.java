package p055sa;

import jp.tokyodisneyresort.portalapp.flux.stores.TpsTicketSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.tpsticketselect.TpsTicketSelectActivity;
import p066w8.d;
import p070x8.H3;

/* JADX INFO: compiled from: TpsTicketSelectActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class o {
    public static void a(TpsTicketSelectActivity tpsTicketSelectActivity, H3 h3) {
        tpsTicketSelectActivity.actionCreator = h3;
    }

    public static void b(TpsTicketSelectActivity tpsTicketSelectActivity, d dVar) {
        tpsTicketSelectActivity.dispatcher = dVar;
    }

    public static void c(TpsTicketSelectActivity tpsTicketSelectActivity, TpsTicketSelectScreenStore tpsTicketSelectScreenStore) {
        tpsTicketSelectActivity.store = tpsTicketSelectScreenStore;
    }
}
