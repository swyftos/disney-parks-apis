package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface Y2 {
    /* JADX INFO: renamed from: T1 */
    Date getDate();

    void T9(String str);

    /* JADX INFO: renamed from: Y9 */
    String getGroupUuid();

    void Za(W<PartyGroupMember> w10);

    void e2(Date date);

    /* JADX INFO: renamed from: ii */
    W<PartyGroupMember> getPartyGroupMembers();
}
