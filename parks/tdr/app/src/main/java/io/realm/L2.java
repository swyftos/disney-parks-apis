package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface L2 {
    void Fc(int i);

    /* JADX INFO: renamed from: J8 */
    W<OnlineCheckinAssignedMember> getOnlineCheckinAssignedMembers();

    /* JADX INFO: renamed from: Mg */
    int getRoomSequenceNumber();

    void Rc(String str);

    /* JADX INFO: renamed from: T6 */
    int getMaxAssignCount();

    void Uf(OnlineCheckinReserver onlineCheckinReserver);

    /* JADX INFO: renamed from: Xi */
    OnlineCheckinReserver getReserver();

    void aa(W<OnlineCheckinAssignedMember> w);

    void r8(int i);

    /* JADX INFO: renamed from: xh */
    String getReservationNumber();
}
