package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar;

import okhttp3.CookieJar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public interface ClearableCookieJar extends CookieJar {
    void clear();

    void clearSession();
}
