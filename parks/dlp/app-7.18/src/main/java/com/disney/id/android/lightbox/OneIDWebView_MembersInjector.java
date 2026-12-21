package com.disney.id.android.lightbox;

import com.disney.id.android.SWID;
import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.localdata.ExposedStorage;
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
public final class OneIDWebView_MembersInjector implements MembersInjector<OneIDWebView> {
    private final Provider bundleProvider;
    private final Provider loggerProvider;
    private final Provider oneIDStorageProvider;
    private final Provider swidProvider;
    private final Provider trackerProvider;

    public OneIDWebView_MembersInjector(Provider<ExposedStorage> provider, Provider<Logger> provider2, Provider<Bundler> provider3, Provider<Tracker> provider4, Provider<SWID> provider5) {
        this.oneIDStorageProvider = provider;
        this.loggerProvider = provider2;
        this.bundleProvider = provider3;
        this.trackerProvider = provider4;
        this.swidProvider = provider5;
    }

    public static MembersInjector<OneIDWebView> create(Provider<ExposedStorage> provider, Provider<Logger> provider2, Provider<Bundler> provider3, Provider<Tracker> provider4, Provider<SWID> provider5) {
        return new OneIDWebView_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(OneIDWebView oneIDWebView) {
        injectOneIDStorage(oneIDWebView, (ExposedStorage) this.oneIDStorageProvider.get());
        injectLogger(oneIDWebView, (Logger) this.loggerProvider.get());
        injectBundle(oneIDWebView, (Bundler) this.bundleProvider.get());
        injectTracker(oneIDWebView, (Tracker) this.trackerProvider.get());
        injectSwid(oneIDWebView, (SWID) this.swidProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.OneIDWebView.oneIDStorage")
    public static void injectOneIDStorage(OneIDWebView oneIDWebView, ExposedStorage exposedStorage) {
        oneIDWebView.oneIDStorage = exposedStorage;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.OneIDWebView.logger")
    public static void injectLogger(OneIDWebView oneIDWebView, Logger logger) {
        oneIDWebView.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.OneIDWebView.bundle")
    public static void injectBundle(OneIDWebView oneIDWebView, Bundler bundler) {
        oneIDWebView.bundle = bundler;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.OneIDWebView.tracker")
    public static void injectTracker(OneIDWebView oneIDWebView, Tracker tracker) {
        oneIDWebView.tracker = tracker;
    }

    @InjectedFieldSignature("com.disney.id.android.lightbox.OneIDWebView.swid")
    public static void injectSwid(OneIDWebView oneIDWebView, SWID swid) {
        oneIDWebView.swid = swid;
    }
}
