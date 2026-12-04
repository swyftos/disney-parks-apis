package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface U1 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    void A9(EntryRequestFacilityMaster entryRequestFacilityMaster);

    /* JADX INFO: renamed from: Ac */
    W<RealmString> getTicketNos();

    void Al(W<RealmString> w);

    void C3(String str);

    void G3(Integer num);

    /* JADX INFO: renamed from: H3 */
    String getSeatBlockName();

    /* JADX INFO: renamed from: H5 */
    Date getCurtainAt();

    /* JADX INFO: renamed from: Ie */
    W<RealmString> getEntitlementIds();

    /* JADX INFO: renamed from: J3 */
    Integer getSeatAmount();

    void K0(String str);

    void K2(String str);

    void N4(String str);

    /* JADX INFO: renamed from: Oa */
    String getAreaId();

    /* JADX INFO: renamed from: T2 */
    String getShowSeatTypeValue();

    /* JADX INFO: renamed from: T3 */
    Integer getTicketUseSeatAmount();

    void X0(String str);

    void Y3(long j);

    void Y7(W<RealmString> w);

    /* JADX INFO: renamed from: Yb */
    String getStageNumber();

    /* JADX INFO: renamed from: b4 */
    W<RealmString> getSeats();

    void bd(W<EntryRequestOfferHistoryTicketInfo> w);

    void ci(String str);

    void cj(String str);

    /* JADX INFO: renamed from: d3 */
    String getResult();

    /* JADX INFO: renamed from: e4 */
    Integer getAdditionalSeatAmount();

    void g3(Integer num);

    /* JADX INFO: renamed from: gl */
    EntryRequestFacilityMaster getEntryRequestFacility();

    /* JADX INFO: renamed from: hi */
    W<RealmString> getEncryptTicketNos();

    /* JADX INFO: renamed from: hj */
    W<EntryRequestOfferHistoryTicketInfo> getTicketInfoList();

    void i6(Date date);

    void j3(String str);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    /* JADX INFO: renamed from: k4 */
    Date getOpenAt();

    void l(String str);

    /* JADX INFO: renamed from: n3 */
    long getShowId();

    /* JADX INFO: renamed from: n4 */
    String getStageId();

    /* JADX INFO: renamed from: p1 */
    String getOfferId();

    void rb(W<RealmString> w);

    void u3(Integer num);

    void u5(Date date);

    void v3(W<RealmString> w);
}
