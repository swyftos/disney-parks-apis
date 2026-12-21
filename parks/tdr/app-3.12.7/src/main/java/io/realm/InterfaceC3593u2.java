package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3593u2 {
    /* JADX INFO: renamed from: B6 */
    GreetingSchedule getSchedule();

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: C0 */
    W<Tag> getTags();

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void D0(W<Announcement> w10);

    /* JADX INFO: renamed from: H0 */
    String getOverview();

    void I0(boolean z10);

    /* JADX INFO: renamed from: I1 */
    GreetingConditionV5 getCondition();

    void J0(String str);

    void L0(W<Accessibility> w10);

    /* JADX INFO: renamed from: M */
    Area getArea();

    void M0(String str);

    /* JADX INFO: renamed from: N0 */
    W<Accessibility> getAccessibilities();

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

    void S(String str);

    void S0(boolean z10);

    /* JADX INFO: renamed from: T */
    boolean getEntryRequest();

    void T0(Boolean bool);

    void U(W<RealmString> w10);

    /* JADX INFO: renamed from: W */
    String getSponsor();

    void X(String str);

    /* JADX INFO: renamed from: Z */
    W<RealmString> getImages();

    void Z6(GreetingConditionV5 greetingConditionV5);

    /* JADX INFO: renamed from: a */
    long getId();

    void b(String str);

    void b0(boolean z10);

    /* JADX INFO: renamed from: c */
    String getName();

    void d(long j10);

    void dh(CharacterSpecify characterSpecify);

    /* JADX INFO: renamed from: e */
    long getWeight();

    void e0(String str);

    /* JADX INFO: renamed from: eh */
    CharacterSpecify getCharacterSpecify();

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    /* JADX INFO: renamed from: f0 */
    boolean getPremierAccess();

    void g(String str);

    /* JADX INFO: renamed from: g0 */
    String getNote();

    void h(String str);

    /* JADX INFO: renamed from: i */
    String getTitle();

    void j(long j10);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    /* JADX INFO: renamed from: m */
    String getLatitude();

    void m0(W<RealmString> w10);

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

    void r0(boolean z10);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void t(boolean z10);

    /* JADX INFO: renamed from: u0 */
    String getLocationCode();

    /* JADX INFO: renamed from: v */
    int getIconRes();

    void vn(GreetingSchedule greetingSchedule);

    void x(int i10);

    /* JADX INFO: renamed from: x0 */
    boolean getDummyFacility();

    void y(int i10);

    void y0(boolean z10);

    void z(String str);

    void z0(W<Tag> w10);
}
