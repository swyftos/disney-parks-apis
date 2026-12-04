package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface U2 {
    void M9(String str);

    /* JADX INFO: renamed from: Mh */
    W<PartyGroupMember> getPartyGroupMembers();

    void Pa(W<PartyGroupMember> w);

    /* JADX INFO: renamed from: R1 */
    Date getDate();

    /* JADX INFO: renamed from: R9 */
    String getGroupUuid();

    void d2(Date date);
}
