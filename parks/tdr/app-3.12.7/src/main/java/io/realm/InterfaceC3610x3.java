package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_PriorityPassOfferRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3610x3 {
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

    void t2(W<RealmString> w10);

    /* JADX INFO: renamed from: w */
    Date getStartAt();

    /* JADX INFO: renamed from: w2 */
    W<RealmString> getConflicts();
}
