package com.disney.id.android.lightbox;

import com.disney.id.android.ConfigHandler;
import com.disney.id.android.SWID;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LightboxActivity_MembersInjector implements MembersInjector<LightboxActivity> {
    private final Provider<ConfigHandler> configHandlerProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;
    private final Provider<OneIDWebViewFactory> webViewFactoryProvider;

    public LightboxActivity_MembersInjector(Provider<Logger> provider, Provider<SWID> provider2, Provider<Tracker> provider3, Provider<OneIDWebViewFactory> provider4, Provider<ConfigHandler> provider5) {
        this.loggerProvider = provider;
        this.swidProvider = provider2;
        this.trackerProvider = provider3;
        this.webViewFactoryProvider = provider4;
        this.configHandlerProvider = provider5;
    }

    public static MembersInjector<LightboxActivity> create(Provider<Logger> provider, Provider<SWID> provider2, Provider<Tracker> provider3, Provider<OneIDWebViewFactory> provider4, Provider<ConfigHandler> provider5) {
        return new LightboxActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(LightboxActivity lightboxActivity) {
        injectLogger(lightboxActivity, (Logger) this.loggerProvider.get());
        injectSwid(lightboxActivity, (SWID) this.swidProvider.get());
        injectTracker(lightboxActivity, (Tracker) this.trackerProvider.get());
        injectWebViewFactory(lightboxActivity, (OneIDWebViewFactory) this.webViewFactoryProvider.get());
        injectConfigHandler(lightboxActivity, (ConfigHandler) this.configHandlerProvider.get());
    }

    public static void injectLogger(LightboxActivity lightboxActivity, Logger logger) {
        lightboxActivity.logger = logger;
    }

    public static void injectSwid(LightboxActivity lightboxActivity, SWID swid) {
        lightboxActivity.swid = swid;
    }

    public static void injectTracker(LightboxActivity lightboxActivity, Tracker tracker) {
        lightboxActivity.tracker = tracker;
    }

    public static void injectWebViewFactory(LightboxActivity lightboxActivity, OneIDWebViewFactory oneIDWebViewFactory) {
        lightboxActivity.webViewFactory = oneIDWebViewFactory;
    }

    public static void injectConfigHandler(LightboxActivity lightboxActivity, ConfigHandler configHandler) {
        lightboxActivity.configHandler = configHandler;
    }
}
