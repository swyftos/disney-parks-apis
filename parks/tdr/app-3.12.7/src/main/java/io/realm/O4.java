package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface O4 {
    /* JADX INFO: renamed from: Jb */
    Date getExpirationDateTime();

    void Uk(boolean z10);

    /* JADX INFO: renamed from: W6 */
    W<RealmString> getBleIdentifierRealmList();

    void da(Date date);

    /* JADX INFO: renamed from: hb */
    boolean getGuestOptInPreference();

    void nm(W<RealmString> w10);
}
