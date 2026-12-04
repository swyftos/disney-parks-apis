package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface K3 {
    void B(Date date);

    void E(Date date);

    /* JADX INFO: renamed from: F */
    Date getEndAt();

    void G(String str);

    /* JADX INFO: renamed from: J */
    String getCaution();

    void X0(String str);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void g(String str);

    /* JADX INFO: renamed from: p1 */
    String getOfferId();

    void t2(W<RealmString> w);

    /* JADX INFO: renamed from: w */
    Date getStartAt();

    /* JADX INFO: renamed from: w2 */
    W<RealmString> getConflicts();
}
