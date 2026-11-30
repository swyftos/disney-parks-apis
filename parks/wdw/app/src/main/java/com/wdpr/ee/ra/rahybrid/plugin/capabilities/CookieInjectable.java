package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import java.net.HttpCookie;
import java.util.List;

/* JADX INFO: loaded from: classes31.dex */
public interface CookieInjectable {
    List<HttpCookie> getCookies();

    void setCookies(List<HttpCookie> list);
}
