package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_EntryRequestOfferResponseV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3579s0 {
    void C3(String str);

    void G3(Integer num);

    /* JADX INFO: renamed from: H3 */
    String getSeatBlockName();

    /* JADX INFO: renamed from: J3 */
    Integer getSeatAmount();

    void K2(String str);

    void Qm(EntryRequestOfferFastPass entryRequestOfferFastPass);

    /* JADX INFO: renamed from: T2 */
    String getShowSeatTypeValue();

    /* JADX INFO: renamed from: T3 */
    Integer getTicketUseSeatAmount();

    /* JADX INFO: renamed from: b4 */
    W<RealmString> getSeats();

    /* JADX INFO: renamed from: d3 */
    String getResult();

    /* JADX INFO: renamed from: e4 */
    Integer getAdditionalSeatAmount();

    void g3(Integer num);

    void j3(String str);

    void u3(Integer num);

    void v3(W<RealmString> w10);

    /* JADX INFO: renamed from: wn */
    EntryRequestOfferFastPass getFastPass();
}
