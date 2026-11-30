package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
public interface HTTPHeaderInjectable {
    Map<String, String> getHTTPHeaders();

    void setHTTPHeaders(Map<String, String> map);
}
