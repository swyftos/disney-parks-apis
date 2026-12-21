package com.disney.id.android.lightbox;

import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class WebViewBridgeV2_MembersInjector implements MembersInjector<WebViewBridgeV2> {
    private final Provider loggerProvider;
    private final Provider trackerProvider;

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

    @InjectedFieldSignature("com.disney.id.android.lightbox.WebViewBridgeV2.logger")
    public static void injectLogger(WebViewBridgeV2 webViewBridgeV2, Logger logger) {
        webViewBridgeV2.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.WebViewBridgeV2.tracker")
    public static void injectTracker(WebViewBridgeV2 webViewBridgeV2, Tracker tracker) {
        webViewBridgeV2.tracker = tracker;
    }
}
