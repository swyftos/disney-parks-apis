package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface A0 {
    void Dg(FutureMultiAssignUser futureMultiAssignUser);

    void H(String str);

    /* JADX INFO: renamed from: H7 */
    FutureMultiAssignUser getUser();

    /* JADX INFO: renamed from: K */
    String getTicketNo();

    void K3(W<FutureMultiAssignableGroup> w);

    /* JADX INFO: renamed from: a9 */
    FutureMultiAssignedMember getAssignedMember();

    /* JADX INFO: renamed from: d4 */
    W<FutureMultiAssignableGroup> getGroups();

    void fg(FutureMultiAssignedMember futureMultiAssignedMember);
}
