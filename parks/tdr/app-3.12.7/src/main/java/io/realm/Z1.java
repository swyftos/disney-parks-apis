package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.EventProgramType;
import jp.tokyodisneyresort.portalapp.domain.data.MeetingPlace;
import jp.tokyodisneyresort.portalapp.domain.data.Venue;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EventProgramRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface Z1 {
    void Gf(EventProgramType eventProgramType);

    /* JADX INFO: renamed from: M */
    Area getArea();

    /* JADX INFO: renamed from: O */
    String getThumbnail();

    /* JADX INFO: renamed from: O2 */
    Venue getVenue();

    void P(Area area);

    void Pb(MeetingPlace meetingPlace);

    /* JADX INFO: renamed from: Q */
    String getNameKana();

    void R(String str);

    void S(String str);

    void U(W<RealmString> w10);

    /* JADX INFO: renamed from: Uf */
    MeetingPlace getMeetingPlace();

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

    void d(long j10);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    /* JADX INFO: renamed from: m3 */
    EventProgramType getType();

    void n7(Venue venue);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void t(boolean z10);
}
