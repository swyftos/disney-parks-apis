package com.disney.id.android;

import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneID_MembersInjector implements MembersInjector<OneID> {
    private final Provider<Bundler> bundlerProvider;
    private final Provider<ConfigHandler> configHandlerProvider;
    private final Provider<Connectivity> connectivityProvider;
    private final Provider<GCService> gcServiceProvider;
    private final Provider<GuestHandler> guestHandlerProvider;
    private final Provider<HeadlessListenerHolder> headlessListenerHolderProvider;
    private final Provider<InitializationCallbackHolder> initializationCallbackHolderProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<MigrationHandler> migrationHandlerProvider;
    private final Provider<OneIDWebViewFactory> oneIDWebViewFactoryProvider;
    private final Provider<ExposedStorage> oneIdStorageProvider;
    private final Provider<SCALPBundle> scalpBundleDownloaderProvider;
    private final Provider<SCALPController> scalpControllerProvider;
    private final Provider<Session> sessionProvider;
    private final Provider<LocalStorage> storageProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;

    public OneID_MembersInjector(Provider<Connectivity> provider, Provider<ConfigHandler> provider2, Provider<Logger> provider3, Provider<SWID> provider4, Provider<GuestHandler> provider5, Provider<MigrationHandler> provider6, Provider<Tracker> provider7, Provider<Session> provider8, Provider<SCALPController> provider9, Provider<OneIDWebViewFactory> provider10, Provider<Bundler> provider11, Provider<GCService> provider12, Provider<LocalStorage> provider13, Provider<ExposedStorage> provider14, Provider<InitializationCallbackHolder> provider15, Provider<HeadlessListenerHolder> provider16, Provider<SCALPBundle> provider17) {
        this.connectivityProvider = provider;
        this.configHandlerProvider = provider2;
        this.loggerProvider = provider3;
        this.swidProvider = provider4;
        this.guestHandlerProvider = provider5;
        this.migrationHandlerProvider = provider6;
        this.trackerProvider = provider7;
        this.sessionProvider = provider8;
        this.scalpControllerProvider = provider9;
        this.oneIDWebViewFactoryProvider = provider10;
        this.bundlerProvider = provider11;
        this.gcServiceProvider = provider12;
        this.storageProvider = provider13;
        this.oneIdStorageProvider = provider14;
        this.initializationCallbackHolderProvider = provider15;
        this.headlessListenerHolderProvider = provider16;
        this.scalpBundleDownloaderProvider = provider17;
    }

    public static MembersInjector<OneID> create(Provider<Connectivity> provider, Provider<ConfigHandler> provider2, Provider<Logger> provider3, Provider<SWID> provider4, Provider<GuestHandler> provider5, Provider<MigrationHandler> provider6, Provider<Tracker> provider7, Provider<Session> provider8, Provider<SCALPController> provider9, Provider<OneIDWebViewFactory> provider10, Provider<Bundler> provider11, Provider<GCService> provider12, Provider<LocalStorage> provider13, Provider<ExposedStorage> provider14, Provider<InitializationCallbackHolder> provider15, Provider<HeadlessListenerHolder> provider16, Provider<SCALPBundle> provider17) {
        return new OneID_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17);
    }

    public void injectMembers(OneID oneID) {
        injectConnectivity(oneID, (Connectivity) this.connectivityProvider.get());
        injectConfigHandler(oneID, (ConfigHandler) this.configHandlerProvider.get());
        injectLogger(oneID, (Logger) this.loggerProvider.get());
        injectSwid(oneID, (SWID) this.swidProvider.get());
        injectGuestHandler(oneID, (GuestHandler) this.guestHandlerProvider.get());
        injectMigrationHandler(oneID, (MigrationHandler) this.migrationHandlerProvider.get());
        injectTracker(oneID, (Tracker) this.trackerProvider.get());
        injectSession(oneID, (Session) this.sessionProvider.get());
        injectScalpController(oneID, (SCALPController) this.scalpControllerProvider.get());
        injectOneIDWebViewFactory(oneID, (OneIDWebViewFactory) this.oneIDWebViewFactoryProvider.get());
        injectBundler(oneID, (Bundler) this.bundlerProvider.get());
        injectGcService(oneID, (GCService) this.gcServiceProvider.get());
        injectStorage(oneID, (LocalStorage) this.storageProvider.get());
        injectOneIdStorage(oneID, (ExposedStorage) this.oneIdStorageProvider.get());
        injectInitializationCallbackHolder(oneID, (InitializationCallbackHolder) this.initializationCallbackHolderProvider.get());
        injectHeadlessListenerHolder(oneID, (HeadlessListenerHolder) this.headlessListenerHolderProvider.get());
        injectScalpBundleDownloader(oneID, (SCALPBundle) this.scalpBundleDownloaderProvider.get());
    }

    public static void injectConnectivity(OneID oneID, Connectivity connectivity) {
        oneID.connectivity = connectivity;
    }

    public static void injectConfigHandler(OneID oneID, ConfigHandler configHandler) {
        oneID.configHandler = configHandler;
    }

    public static void injectLogger(OneID oneID, Logger logger) {
        oneID.logger = logger;
    }

    public static void injectSwid(OneID oneID, SWID swid) {
        oneID.swid = swid;
    }

    public static void injectGuestHandler(OneID oneID, GuestHandler guestHandler) {
        oneID.guestHandler = guestHandler;
    }

    public static void injectMigrationHandler(OneID oneID, MigrationHandler migrationHandler) {
        oneID.migrationHandler = migrationHandler;
    }

    public static void injectTracker(OneID oneID, Tracker tracker) {
        oneID.tracker = tracker;
    }

    public static void injectSession(OneID oneID, Session session) {
        oneID.session = session;
    }

    public static void injectScalpController(OneID oneID, SCALPController sCALPController) {
        oneID.scalpController = sCALPController;
    }

    public static void injectOneIDWebViewFactory(OneID oneID, OneIDWebViewFactory oneIDWebViewFactory) {
        oneID.oneIDWebViewFactory = oneIDWebViewFactory;
    }

    public static void injectBundler(OneID oneID, Bundler bundler) {
        oneID.bundler = bundler;
    }

    public static void injectGcService(OneID oneID, GCService gCService) {
        oneID.gcService = gCService;
    }

    public static void injectStorage(OneID oneID, LocalStorage localStorage) {
        oneID.storage = localStorage;
    }

    public static void injectOneIdStorage(OneID oneID, ExposedStorage exposedStorage) {
        oneID.oneIdStorage = exposedStorage;
    }

    public static void injectInitializationCallbackHolder(OneID oneID, InitializationCallbackHolder initializationCallbackHolder) {
        oneID.initializationCallbackHolder = initializationCallbackHolder;
    }

    public static void injectHeadlessListenerHolder(OneID oneID, HeadlessListenerHolder headlessListenerHolder) {
        oneID.headlessListenerHolder = headlessListenerHolder;
    }

    public static void injectScalpBundleDownloader(OneID oneID, SCALPBundle sCALPBundle) {
        oneID.scalpBundleDownloader = sCALPBundle;
    }
}
