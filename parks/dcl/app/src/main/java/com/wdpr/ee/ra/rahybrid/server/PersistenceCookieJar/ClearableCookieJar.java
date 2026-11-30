package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar;

import okhttp3.CookieJar;

/* JADX INFO: loaded from: classes6.dex */
public interface ClearableCookieJar extends CookieJar {
    void clear();

    void clearSession();
}
