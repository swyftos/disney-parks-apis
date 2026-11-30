package io.flutter.plugins.webviewflutter;

import android.webkit.SslErrorHandler;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class SslErrorHandlerProxyApi extends PigeonApiSslErrorHandler {
    SslErrorHandlerProxyApi(ProxyApiRegistrar proxyApiRegistrar) {
        super(proxyApiRegistrar);
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiSslErrorHandler
    public void cancel(SslErrorHandler sslErrorHandler) {
        sslErrorHandler.cancel();
    }

    @Override // io.flutter.plugins.webviewflutter.PigeonApiSslErrorHandler
    public void proceed(SslErrorHandler sslErrorHandler) {
        sslErrorHandler.proceed();
    }
}
