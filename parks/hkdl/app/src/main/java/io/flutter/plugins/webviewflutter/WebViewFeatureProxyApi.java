package io.flutter.plugins.webviewflutter;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class WebViewFeatureProxyApi extends PigeonApiWebViewFeature {
    public WebViewFeatureProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiWebViewFeature
    public boolean isFeatureSupported(String str) {
        return u9.h.a(str);
    }
}
