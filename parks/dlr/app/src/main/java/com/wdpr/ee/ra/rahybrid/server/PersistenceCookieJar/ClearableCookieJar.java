package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar;

import okhttp3.CookieJar;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface ClearableCookieJar extends CookieJar {
    void clear();

    void clearSession();
}
