package com.disney.id.android.bundler;

import android.content.Context;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.SWID;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.BundlerService;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDBundler_MembersInjector implements MembersInjector<OneIDBundler> {
    private final Provider<Context> appContextProvider;
    private final Provider<BundlerService> bundlerServiceProvider;
    private final Provider<ConfigHandler> configHandlerProvider;
    private final Provider<ExposedStorage> exposedStorageProvider;
    private final Provider<GuestHandler> guestHandlerProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;

    public OneIDBundler_MembersInjector(Provider<Logger> provider, Provider<ConfigHandler> provider2, Provider<SWID> provider3, Provider<Tracker> provider4, Provider<BundlerService> provider5, Provider<GuestHandler> provider6, Provider<Context> provider7, Provider<ExposedStorage> provider8) {
        this.loggerProvider = provider;
        this.configHandlerProvider = provider2;
        this.swidProvider = provider3;
        this.trackerProvider = provider4;
        this.bundlerServiceProvider = provider5;
        this.guestHandlerProvider = provider6;
        this.appContextProvider = provider7;
        this.exposedStorageProvider = provider8;
    }

    public static MembersInjector<OneIDBundler> create(Provider<Logger> provider, Provider<ConfigHandler> provider2, Provider<SWID> provider3, Provider<Tracker> provider4, Provider<BundlerService> provider5, Provider<GuestHandler> provider6, Provider<Context> provider7, Provider<ExposedStorage> provider8) {
        return new OneIDBundler_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public void injectMembers(OneIDBundler oneIDBundler) {
        injectLogger(oneIDBundler, (Logger) this.loggerProvider.get());
        injectConfigHandler(oneIDBundler, (ConfigHandler) this.configHandlerProvider.get());
        injectSwid(oneIDBundler, (SWID) this.swidProvider.get());
        injectTracker(oneIDBundler, (Tracker) this.trackerProvider.get());
        injectBundlerService(oneIDBundler, (BundlerService) this.bundlerServiceProvider.get());
        injectGuestHandler(oneIDBundler, (GuestHandler) this.guestHandlerProvider.get());
        injectAppContext(oneIDBundler, (Context) this.appContextProvider.get());
        injectExposedStorage(oneIDBundler, (ExposedStorage) this.exposedStorageProvider.get());
    }

    public static void injectLogger(OneIDBundler oneIDBundler, Logger logger) {
        oneIDBundler.logger = logger;
    }

    public static void injectConfigHandler(OneIDBundler oneIDBundler, ConfigHandler configHandler) {
        oneIDBundler.configHandler = configHandler;
    }

    public static void injectSwid(OneIDBundler oneIDBundler, SWID swid) {
        oneIDBundler.swid = swid;
    }

    public static void injectTracker(OneIDBundler oneIDBundler, Tracker tracker) {
        oneIDBundler.tracker = tracker;
    }

    public static void injectBundlerService(OneIDBundler oneIDBundler, BundlerService bundlerService) {
        oneIDBundler.bundlerService = bundlerService;
    }

    public static void injectGuestHandler(OneIDBundler oneIDBundler, GuestHandler guestHandler) {
        oneIDBundler.guestHandler = guestHandler;
    }

    public static void injectAppContext(OneIDBundler oneIDBundler, Context context) {
        oneIDBundler.appContext = context;
    }

    public static void injectExposedStorage(OneIDBundler oneIDBundler, ExposedStorage exposedStorage) {
        oneIDBundler.exposedStorage = exposedStorage;
    }
}
