package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgramType;
import jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace;
import jp.tokyodisneyresort.portalapp.domain.data.Venue;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface Y1 {
    /* JADX INFO: renamed from: Df */
    MeetingPlace getMeetingPlace();

    void Eb(MeetingPlace meetingPlace);

    /* JADX INFO: renamed from: M */
    Area getArea();

    /* JADX INFO: renamed from: O */
    String getThumbnail();

    /* JADX INFO: renamed from: O2 */
    Venue getVenue();

    void P(Area area);

    /* JADX INFO: renamed from: Q */
    String getNameKana();

    void R(String str);

    void S(String str);

    void U(W<RealmString> w);

    /* JADX INFO: renamed from: W */
    String getSponsor();

    void X(String str);

    /* JADX INFO: renamed from: Z */
    W<RealmString> getImages();

    /* JADX INFO: renamed from: a */
    long getId();

    void b(String str);

    /* JADX INFO: renamed from: c */
    String getName();

    void d(long j);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    /* JADX INFO: renamed from: m3 */
    EventProgramType getType();

    void m7(Venue venue);

    void qf(EventProgramType eventProgramType);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void t(boolean z);
}
