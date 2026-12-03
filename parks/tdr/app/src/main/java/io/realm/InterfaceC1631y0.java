package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;

/* JADX INFO: renamed from: io.realm.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_FastPassEntitlementResponseV6RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1631y0 {
    /* JADX INFO: renamed from: Bi */
    W<PremierAccessContentV3> getPremierAccesses();

    void C9(Date date);

    /* JADX INFO: renamed from: Lm */
    W<FastPassNonStandardV3> getNonStandards();

    /* JADX INFO: renamed from: Pl */
    W<SbpAttractionSelectionTime> getSbpAttractionsSelectionTime();

    void Td(W<PriorityPassSelectionTime> w);

    /* JADX INFO: renamed from: V7 */
    Date getCurrentDateTime();

    void We(W<FastPassNonStandardV3> w);

    void la(W<PremierAccessSelectionTime> w);

    /* JADX INFO: renamed from: q8 */
    W<PremierAccessSelectionTime> getPremierAccessesSelectionTime();

    /* JADX INFO: renamed from: q9 */
    W<PriorityPassSelectionTime> getPriorityPassesSelectionTime();

    void rd(W<PremierAccessContentV3> w);

    /* JADX INFO: renamed from: re */
    W<FastPassStandardV2> getStandards();

    void u8(W<FastPassStandardV2> w);

    void y9(W<SbpAttractionSelectionTime> w);
}
