package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionType;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1632y1 {
    /* JADX INFO: renamed from: Ba */
    AttractionType getAttractionType();

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: C0 */
    W<Tag> getTags();

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void D0(W<Announcement> w);

    /* JADX INFO: renamed from: E8 */
    String getShowPlaceName();

    /* JADX INFO: renamed from: G1 */
    AttractionConditionV7 getCondition();

    /* JADX INFO: renamed from: H0 */
    String getOverview();

    void Hi(AttractionConditionV7 attractionConditionV7);

    void I0(boolean z);

    void J0(String str);

    void L0(W<Accessibility> w);

    void L6(W<AttractionEffect> w);

    /* JADX INFO: renamed from: M */
    Area getArea();

    void M0(String str);

    /* JADX INFO: renamed from: N0 */
    W<Accessibility> getAccessibilities();

    /* JADX INFO: renamed from: Nh */
    boolean getAutoRidePhotoLink();

    /* JADX INFO: renamed from: O */
    String getThumbnail();

    /* JADX INFO: renamed from: O0 */
    Boolean getPhotoMapFlg();

    void P(Area area);

    /* JADX INFO: renamed from: Q */
    String getNameKana();

    void R(String str);

    /* JADX INFO: renamed from: R0 */
    W<Announcement> getAnnouncements();

    /* JADX INFO: renamed from: Rm */
    W<Restriction> getRestrictions();

    void S(String str);

    void S0(boolean z);

    /* JADX INFO: renamed from: T */
    boolean getEntryRequest();

    void T0(Boolean bool);

    void U(W<RealmString> w);

    void U7(boolean z);

    /* JADX INFO: renamed from: W */
    String getSponsor();

    void X(String str);

    /* JADX INFO: renamed from: X4 */
    Integer getShowRunningTime();

    void Yg(String str);

    /* JADX INFO: renamed from: Z */
    W<RealmString> getImages();

    /* JADX INFO: renamed from: a */
    long getId();

    void a5(Integer num);

    void b(String str);

    void b0(boolean z);

    void b8(W<Restriction> w);

    /* JADX INFO: renamed from: c */
    String getName();

    void d(long j);

    /* JADX INFO: renamed from: e */
    long getWeight();

    void e0(String str);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    /* JADX INFO: renamed from: f0 */
    boolean getPremierAccess();

    void g(String str);

    /* JADX INFO: renamed from: g0 */
    String getNote();

    void h(long j);

    void i(String str);

    /* JADX INFO: renamed from: j */
    String getTitle();

    void ja(AttractionType attractionType);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    /* JADX INFO: renamed from: m */
    String getLatitude();

    void m0(W<RealmString> w);

    /* JADX INFO: renamed from: n */
    String getLongitude();

    /* JADX INFO: renamed from: n0 */
    W<RealmString> getFilters();

    void o(String str);

    /* JADX INFO: renamed from: o0 */
    boolean getStandbyPass();

    void p(String str);

    void q(String str);

    /* JADX INFO: renamed from: q0 */
    boolean getSouvenirMedal();

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    void r0(boolean z);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    /* JADX INFO: renamed from: s4 */
    boolean getPriorityPass();

    void t(boolean z);

    void th(boolean z);

    /* JADX INFO: renamed from: u0 */
    String getLocationCode();

    /* JADX INFO: renamed from: v */
    int getIconRes();

    /* JADX INFO: renamed from: w6 */
    W<AttractionEffect> getEffects();

    void x(int i);

    /* JADX INFO: renamed from: x0 */
    boolean getDummyFacility();

    void y(int i);

    void y0(boolean z);

    void z(String str);

    void z0(W<Tag> w);
}
