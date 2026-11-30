package com.disney.id.android.lightbox;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class WebViewBridgeV2_MembersInjector implements bl0.b<WebViewBridgeV2> {
    private final Provider<Logger> loggerProvider;
    private final Provider<Tracker> trackerProvider;

    public WebViewBridgeV2_MembersInjector(Provider<Logger> provider, Provider<Tracker> provider2) {
        this.loggerProvider = provider;
        this.trackerProvider = provider2;
    }

    public static bl0.b<WebViewBridgeV2> create(Provider<Logger> provider, Provider<Tracker> provider2) {
        return new WebViewBridgeV2_MembersInjector(provider, provider2);
    }

    public static void injectLogger(WebViewBridgeV2 webViewBridgeV2, Logger logger) {
        webViewBridgeV2.logger = logger;
    }

    public static void injectTracker(WebViewBridgeV2 webViewBridgeV2, Tracker tracker) {
        webViewBridgeV2.tracker = tracker;
    }

    public void injectMembers(WebViewBridgeV2 webViewBridgeV2) {
        injectLogger(webViewBridgeV2, (Logger) this.loggerProvider.get());
        injectTracker(webViewBridgeV2, (Tracker) this.trackerProvider.get());
    }
}
