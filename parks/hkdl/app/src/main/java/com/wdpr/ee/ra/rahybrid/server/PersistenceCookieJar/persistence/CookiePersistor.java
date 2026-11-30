package com.wdpr.ee.ra.rahybrid.server.PersistenceCookieJar.persistence;

import java.util.Collection;
import java.util.List;
import okhttp3.Cookie;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface CookiePersistor {
    void clear();

    List<Cookie> loadAll();

    void removeAll(Collection<Cookie> collection);

    void saveAll(Collection<Cookie> collection);
}
