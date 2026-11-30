package com.disney.id.android.lightbox;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class WebViewBridgeV2_MembersInjector implements MembersInjector<WebViewBridgeV2> {
    private final Provider<Logger> loggerProvider;
    private final Provider<Tracker> trackerProvider;

    public WebViewBridgeV2_MembersInjector(Provider<Logger> provider, Provider<Tracker> provider2) {
        this.loggerProvider = provider;
        this.trackerProvider = provider2;
    }

    public static MembersInjector<WebViewBridgeV2> create(Provider<Logger> provider, Provider<Tracker> provider2) {
        return new WebViewBridgeV2_MembersInjector(provider, provider2);
    }

    public void injectMembers(WebViewBridgeV2 webViewBridgeV2) {
        injectLogger(webViewBridgeV2, (Logger) this.loggerProvider.get());
        injectTracker(webViewBridgeV2, (Tracker) this.trackerProvider.get());
    }

    public static void injectLogger(WebViewBridgeV2 webViewBridgeV2, Logger logger) {
        webViewBridgeV2.logger = logger;
    }

    public static void injectTracker(WebViewBridgeV2 webViewBridgeV2, Tracker tracker) {
        webViewBridgeV2.tracker = tracker;
    }
}
