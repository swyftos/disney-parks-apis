package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;

/* JADX INFO: renamed from: io.realm.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_SbpAttractionBookOfferResponseRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1515g1 {
    /* JADX INFO: renamed from: A1 */
    W<SbpAttractionSelectionTime> getTicketsSelectionTime();

    /* JADX INFO: renamed from: U3 */
    FastPassStandardV2 getStandard();

    void p3(FastPassStandardV2 fastPassStandardV2);

    void w1(W<SbpAttractionSelectionTime> w);
}
