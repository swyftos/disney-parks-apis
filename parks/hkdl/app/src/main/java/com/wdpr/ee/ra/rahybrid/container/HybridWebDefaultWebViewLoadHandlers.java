package com.wdpr.ee.ra.rahybrid.container;

import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.WebViewError;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface HybridWebDefaultWebViewLoadHandlers {
    default CallbackHandler<String> onExternalLoadHandler() {
        return null;
    }

    CallbackHandler<WebViewError> onPageErrorHandler();

    CallbackHandler<String> onPageFinishedHandler();

    CallbackHandler<WebViewError> onPageLoadTimedOutHandler();

    CallbackHandler<String> onPageStartedHandler();
}
