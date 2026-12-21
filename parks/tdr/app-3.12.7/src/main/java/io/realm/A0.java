package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface A0 {
    void H(String str);

    /* JADX INFO: renamed from: J7 */
    FutureMultiAssignUser getUser();

    /* JADX INFO: renamed from: K */
    String getTicketNo();

    void K3(W<FutureMultiAssignableGroup> w10);

    void Wg(FutureMultiAssignUser futureMultiAssignUser);

    /* JADX INFO: renamed from: d4 */
    W<FutureMultiAssignableGroup> getGroups();

    /* JADX INFO: renamed from: e9 */
    FutureMultiAssignedMember getAssignedMember();

    void xg(FutureMultiAssignedMember futureMultiAssignedMember);
}
