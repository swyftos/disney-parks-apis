package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_TicketGroupV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface p4 {
    /* JADX INFO: renamed from: R1 */
    Date getDate();

    void S5(W<TicketGroupTicketV3> w);

    void d2(Date date);

    /* JADX INFO: renamed from: m6 */
    W<TicketGroupTicketV3> getTickets();
}
