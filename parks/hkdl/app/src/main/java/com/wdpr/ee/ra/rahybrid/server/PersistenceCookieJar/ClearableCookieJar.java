package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar;

import okhttp3.CookieJar;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface ClearableCookieJar extends CookieJar {
    void clear();

    void clearSession();
}
