package com.wdpr.ee.ra.rahybrid.plugin.capabilities;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface HTTPHeaderInjectable {
    Map<String, String> getHTTPHeaders();

    void setHTTPHeaders(Map<String, String> map);
}
