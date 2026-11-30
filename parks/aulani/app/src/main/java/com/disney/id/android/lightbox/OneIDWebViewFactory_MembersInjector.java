package com.disney.id.android.lightbox;

import com.disney.id.android.SWID;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDWebViewFactory_MembersInjector implements MembersInjector<OneIDWebViewFactory> {
    private final Provider<Logger> loggerProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;

    public OneIDWebViewFactory_MembersInjector(Provider<Logger> provider, Provider<Tracker> provider2, Provider<SWID> provider3) {
        this.loggerProvider = provider;
        this.trackerProvider = provider2;
        this.swidProvider = provider3;
    }

    public static MembersInjector<OneIDWebViewFactory> create(Provider<Logger> provider, Provider<Tracker> provider2, Provider<SWID> provider3) {
        return new OneIDWebViewFactory_MembersInjector(provider, provider2, provider3);
    }

    public void injectMembers(OneIDWebViewFactory oneIDWebViewFactory) {
        injectLogger(oneIDWebViewFactory, (Logger) this.loggerProvider.get());
        injectTracker(oneIDWebViewFactory, (Tracker) this.trackerProvider.get());
        injectSwid(oneIDWebViewFactory, (SWID) this.swidProvider.get());
    }

    public static void injectLogger(OneIDWebViewFactory oneIDWebViewFactory, Logger logger) {
        oneIDWebViewFactory.logger = logger;
    }

    public static void injectTracker(OneIDWebViewFactory oneIDWebViewFactory, Tracker tracker) {
        oneIDWebViewFactory.tracker = tracker;
    }

    public static void injectSwid(OneIDWebViewFactory oneIDWebViewFactory, SWID swid) {
        oneIDWebViewFactory.swid = swid;
    }
}
