package com.wdpr.ee.ra.rahybrid;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.wdpr.ee.ra.rahybrid.model.WebServerConfig;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface WebServer {
    WebServerConfig getWebServerConfig();

    void hostContentBundle();

    WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest);
}
