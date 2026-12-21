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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3612y0 {
    void F9(W<SbpAttractionSelectionTime> w10);

    void Fd(W<PremierAccessContentV3> w10);

    /* JADX INFO: renamed from: Ge */
    W<FastPassStandardV2> getStandards();

    void J9(Date date);

    /* JADX INFO: renamed from: Y7 */
    Date getCurrentDateTime();

    /* JADX INFO: renamed from: Zi */
    W<PremierAccessContentV3> getPremierAccesses();

    void he(W<PriorityPassSelectionTime> w10);

    void mf(W<FastPassNonStandardV3> w10);

    /* JADX INFO: renamed from: rn */
    W<FastPassNonStandardV3> getNonStandards();

    void sa(W<PremierAccessSelectionTime> w10);

    /* JADX INFO: renamed from: sm */
    W<SbpAttractionSelectionTime> getSbpAttractionsSelectionTime();

    /* JADX INFO: renamed from: u8 */
    W<PremierAccessSelectionTime> getPremierAccessesSelectionTime();

    /* JADX INFO: renamed from: u9 */
    W<PriorityPassSelectionTime> getPriorityPassesSelectionTime();

    void y8(W<FastPassStandardV2> w10);
}
