package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1609t3 {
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
