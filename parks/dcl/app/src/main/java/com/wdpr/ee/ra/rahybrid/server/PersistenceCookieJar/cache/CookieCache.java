package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar.cache;

import java.util.Collection;
import okhttp3.Cookie;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes6.dex */
public interface CookieCache extends Iterable<Cookie> {
    void addAll(Collection<Cookie> collection);

    void clear();
}
