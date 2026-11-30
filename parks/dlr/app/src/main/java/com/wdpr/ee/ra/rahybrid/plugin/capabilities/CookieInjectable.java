package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import java.net.HttpCookie;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface CookieInjectable {
    List<HttpCookie> getCookies();

    void setCookies(List<HttpCookie> list);
}
