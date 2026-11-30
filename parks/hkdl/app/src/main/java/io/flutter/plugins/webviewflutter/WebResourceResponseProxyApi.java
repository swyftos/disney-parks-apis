package io.flutter.plugins.webviewflutter;

import android.webkit.WebResourceResponse;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class WebResourceResponseProxyApi extends PigeonApiWebResourceResponse {
    public WebResourceResponseProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebResourceResponse
    public long statusCode(WebResourceResponse webResourceResponse) {
        return webResourceResponse.getStatusCode();
    }
}
