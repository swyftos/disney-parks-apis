package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityStageRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface Q1 {
    void Bl(String str);

    /* JADX INFO: renamed from: D7 */
    Date getOfferEndAt();

    /* JADX INFO: renamed from: Dj */
    Boolean getOfferEnabled();

    /* JADX INFO: renamed from: Ed */
    String getAnnouncement();

    /* JADX INFO: renamed from: Gb */
    Boolean getAnnouncementFlg();

    /* JADX INFO: renamed from: H5 */
    Date getCurtainAt();

    void Jd(W<EntryRequestAreaInfo> w10);

    /* JADX INFO: renamed from: Je */
    Boolean getStageEnabled();

    void M7(Boolean bool);

    void Mb(Boolean bool);

    void N4(String str);

    void Og(Date date);

    void Vl(Date date);

    void W9(Boolean bool);

    /* JADX INFO: renamed from: cb */
    W<EntryRequestAreaInfo> getAreaInfos();

    void ce(String str);

    /* JADX INFO: renamed from: ge */
    String getStatusMessage();

    void i6(Date date);

    /* JADX INFO: renamed from: k4 */
    Date getOpenAt();

    /* JADX INFO: renamed from: n4 */
    String getStageId();

    /* JADX INFO: renamed from: pi */
    Date getOfferStartAt();

    void u5(Date date);
}
