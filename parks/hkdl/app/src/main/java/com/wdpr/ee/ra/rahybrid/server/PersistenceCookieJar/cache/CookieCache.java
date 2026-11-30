package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar.cache;

import java.util.Collection;
import okhttp3.Cookie;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface CookieCache extends Iterable<Cookie> {
    void addAll(Collection<Cookie> collection);

    void clear();
}
