package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.SeatImage;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface Q1 {
    void Bl(boolean z);

    /* JADX INFO: renamed from: C4 */
    W<EntryRequestSeatTypeInfo> getSeatTypeInfos();

    void C5(String str);

    /* JADX INFO: renamed from: F5 */
    W<SeatImage> getSeatImages();

    void G(String str);

    void G6(W<EntryRequestSeatTypeInfo> w);

    void I5(String str);

    /* JADX INFO: renamed from: Id */
    W<EntryRequestFacilityStage> getStages();

    /* JADX INFO: renamed from: J */
    String getCaution();

    void M3(String str);

    void M6(ServiceSpot serviceSpot);

    /* JADX INFO: renamed from: Q4 */
    String getDisplayText5();

    void Q5(String str);

    void W2(Entertainment entertainment);

    /* JADX INFO: renamed from: W3 */
    String getDescription();

    void Y3(long j);

    /* JADX INFO: renamed from: Y4 */
    String getDisplayText4();

    void b6(String str);

    void c5(W<SeatImage> w);

    /* JADX INFO: renamed from: d6 */
    ServiceSpot getEntryRequestVenue();

    /* JADX INFO: renamed from: e */
    long getWeight();

    void gf(W<EntryRequestFacilityStage> w);

    void h(long j);

    void h6(String str);

    void i3(String str);

    /* JADX INFO: renamed from: i4 */
    String getTip();

    /* JADX INFO: renamed from: j4 */
    String getDisplayText1();

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    /* JADX INFO: renamed from: l6 */
    String getWinningNote();

    /* JADX INFO: renamed from: n3 */
    long getShowId();

    void p5(String str);

    /* JADX INFO: renamed from: q2 */
    Entertainment getEntertainment();

    void q6(String str);

    /* JADX INFO: renamed from: r4 */
    String getDisplayText3();

    void r6(String str);

    /* JADX INFO: renamed from: rj */
    boolean getHasEntryRequested();

    /* JADX INFO: renamed from: s6 */
    String getShowVenue();

    /* JADX INFO: renamed from: t3 */
    String getShowName();

    void x6(String str);

    /* JADX INFO: renamed from: y5 */
    String getPerformanceTime();

    /* JADX INFO: renamed from: z4 */
    String getDisplayText2();
}
