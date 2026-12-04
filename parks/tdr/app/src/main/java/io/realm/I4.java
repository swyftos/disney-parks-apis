package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface I4 {
    void Kl(W<RealmString> w);

    /* JADX INFO: renamed from: W6 */
    W<RealmString> getBleIdentifierRealmList();

    void W9(Date date);

    /* JADX INFO: renamed from: Xa */
    boolean getGuestOptInPreference();

    void uk(boolean z);

    /* JADX INFO: renamed from: yb */
    Date getExpirationDateTime();
}
