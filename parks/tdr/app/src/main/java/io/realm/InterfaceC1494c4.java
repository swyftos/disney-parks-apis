package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;

/* JADX INFO: renamed from: io.realm.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1494c4 {
    void Ai(String str);

    /* JADX INFO: renamed from: Jh */
    String getSpotlightIdentifierValue();

    void Ji(SpotlightButton spotlightButton);

    /* JADX INFO: renamed from: Oe */
    SpotlightBanner getBanner();

    void V9(String str);

    /* JADX INFO: renamed from: Yj */
    SpotlightButton getButton();

    /* JADX INFO: renamed from: e */
    long getWeight();

    void h(long j);

    void pb(SpotlightBanner spotlightBanner);

    void q(String str);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    /* JADX INFO: renamed from: t7 */
    String getBodyTextUrl();
}
