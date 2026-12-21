package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface P2 {
    /* JADX INFO: renamed from: N8 */
    W<OnlineCheckinAssignedMember> getOnlineCheckinAssignedMembers();

    void Sc(int i10);

    /* JADX INFO: renamed from: T6 */
    int getMaxAssignCount();

    /* JADX INFO: renamed from: Th */
    String getReservationNumber();

    void ed(String str);

    /* JADX INFO: renamed from: fh */
    int getRoomSequenceNumber();

    void ha(W<OnlineCheckinAssignedMember> w10);

    void lg(OnlineCheckinReserver onlineCheckinReserver);

    void v8(int i10);

    /* JADX INFO: renamed from: xj */
    OnlineCheckinReserver getReserver();
}
