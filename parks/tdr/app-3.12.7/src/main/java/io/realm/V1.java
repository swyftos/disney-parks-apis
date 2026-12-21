package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface V1 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    void Bb(W<RealmString> w10);

    void C3(String str);

    void Cj(String str);

    /* JADX INFO: renamed from: Ei */
    W<RealmString> getEncryptTicketNos();

    void G3(Integer num);

    /* JADX INFO: renamed from: H3 */
    String getSeatBlockName();

    /* JADX INFO: renamed from: H5 */
    Date getCurtainAt();

    void H9(EntryRequestFacilityMaster entryRequestFacilityMaster);

    /* JADX INFO: renamed from: Hj */
    W<EntryRequestOfferHistoryTicketInfo> getTicketInfoList();

    /* JADX INFO: renamed from: Il */
    EntryRequestFacilityMaster getEntryRequestFacility();

    /* JADX INFO: renamed from: J3 */
    Integer getSeatAmount();

    void K0(String str);

    void K2(String str);

    void N4(String str);

    /* JADX INFO: renamed from: Nc */
    W<RealmString> getTicketNos();

    /* JADX INFO: renamed from: T2 */
    String getShowSeatTypeValue();

    /* JADX INFO: renamed from: T3 */
    Integer getTicketUseSeatAmount();

    void X0(String str);

    void Y3(long j10);

    /* JADX INFO: renamed from: Ya */
    String getAreaId();

    /* JADX INFO: renamed from: Ye */
    W<RealmString> getEntitlementIds();

    /* JADX INFO: renamed from: b4 */
    W<RealmString> getSeats();

    void b8(W<RealmString> w10);

    /* JADX INFO: renamed from: d3 */
    String getResult();

    void dm(W<RealmString> w10);

    /* JADX INFO: renamed from: e4 */
    Integer getAdditionalSeatAmount();

    void g3(Integer num);

    void i6(Date date);

    void j3(String str);

    /* JADX INFO: renamed from: jc */
    String getStageNumber();

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    /* JADX INFO: renamed from: k4 */
    Date getOpenAt();

    void l(String str);

    /* JADX INFO: renamed from: n3 */
    long getShowId();

    /* JADX INFO: renamed from: n4 */
    String getStageId();

    void od(W<EntryRequestOfferHistoryTicketInfo> w10);

    /* JADX INFO: renamed from: p1 */
    String getOfferId();

    void u3(Integer num);

    void u5(Date date);

    void v3(W<RealmString> w10);

    void yi(String str);
}
