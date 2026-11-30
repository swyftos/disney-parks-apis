package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar.cache;

import java.util.Collection;
import okhttp3.Cookie;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface CookieCache extends Iterable<Cookie> {
    void addAll(Collection<Cookie> collection);

    void clear();
}
