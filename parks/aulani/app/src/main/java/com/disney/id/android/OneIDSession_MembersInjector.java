package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.Tracker;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDSession_MembersInjector implements MembersInjector<OneIDSession> {
    private final Provider<Context> appContextProvider;
    private final Provider<ConfigHandler> configHandlerProvider;
    private final Provider<Connectivity> connectivityProvider;
    private final Provider<GCService> gcServiceProvider;
    private final Provider<GuestHandler> guestHandlerProvider;
    private final Provider<HeadlessListenerHolder> headlessListenerHolderProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<ExposedStorage> oneIdStorageProvider;
    private final Provider<RecoveryContext> recoveryContextProvider;
    private final Provider<SCALPController> scalpControllerProvider;
    private final Provider<LocalStorage> storageProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;

    public OneIDSession_MembersInjector(Provider<Context> provider, Provider<Logger> provider2, Provider<Connectivity> provider3, Provider<LocalStorage> provider4, Provider<ExposedStorage> provider5, Provider<ConfigHandler> provider6, Provider<SWID> provider7, Provider<GuestHandler> provider8, Provider<Tracker> provider9, Provider<GCService> provider10, Provider<SCALPController> provider11, Provider<RecoveryContext> provider12, Provider<HeadlessListenerHolder> provider13) {
        this.appContextProvider = provider;
        this.loggerProvider = provider2;
        this.connectivityProvider = provider3;
        this.storageProvider = provider4;
        this.oneIdStorageProvider = provider5;
        this.configHandlerProvider = provider6;
        this.swidProvider = provider7;
        this.guestHandlerProvider = provider8;
        this.trackerProvider = provider9;
        this.gcServiceProvider = provider10;
        this.scalpControllerProvider = provider11;
        this.recoveryContextProvider = provider12;
        this.headlessListenerHolderProvider = provider13;
    }

    public static MembersInjector<OneIDSession> create(Provider<Context> provider, Provider<Logger> provider2, Provider<Connectivity> provider3, Provider<LocalStorage> provider4, Provider<ExposedStorage> provider5, Provider<ConfigHandler> provider6, Provider<SWID> provider7, Provider<GuestHandler> provider8, Provider<Tracker> provider9, Provider<GCService> provider10, Provider<SCALPController> provider11, Provider<RecoveryContext> provider12, Provider<HeadlessListenerHolder> provider13) {
        return new OneIDSession_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public void injectMembers(OneIDSession oneIDSession) {
        injectAppContext(oneIDSession, (Context) this.appContextProvider.get());
        injectLogger(oneIDSession, (Logger) this.loggerProvider.get());
        injectConnectivity(oneIDSession, (Connectivity) this.connectivityProvider.get());
        injectStorage(oneIDSession, (LocalStorage) this.storageProvider.get());
        injectOneIdStorage(oneIDSession, (ExposedStorage) this.oneIdStorageProvider.get());
        injectConfigHandler(oneIDSession, (ConfigHandler) this.configHandlerProvider.get());
        injectSwid(oneIDSession, (SWID) this.swidProvider.get());
        injectGuestHandler(oneIDSession, (GuestHandler) this.guestHandlerProvider.get());
        injectTracker(oneIDSession, (Tracker) this.trackerProvider.get());
        injectGcService(oneIDSession, (GCService) this.gcServiceProvider.get());
        injectScalpController(oneIDSession, (SCALPController) this.scalpControllerProvider.get());
        injectRecoveryContext(oneIDSession, (RecoveryContext) this.recoveryContextProvider.get());
        injectHeadlessListenerHolder(oneIDSession, (HeadlessListenerHolder) this.headlessListenerHolderProvider.get());
    }

    public static void injectAppContext(OneIDSession oneIDSession, Context context) {
        oneIDSession.appContext = context;
    }

    public static void injectLogger(OneIDSession oneIDSession, Logger logger) {
        oneIDSession.logger = logger;
    }

    public static void injectConnectivity(OneIDSession oneIDSession, Connectivity connectivity) {
        oneIDSession.connectivity = connectivity;
    }

    public static void injectStorage(OneIDSession oneIDSession, LocalStorage localStorage) {
        oneIDSession.storage = localStorage;
    }

    public static void injectOneIdStorage(OneIDSession oneIDSession, ExposedStorage exposedStorage) {
        oneIDSession.oneIdStorage = exposedStorage;
    }

    public static void injectConfigHandler(OneIDSession oneIDSession, ConfigHandler configHandler) {
        oneIDSession.configHandler = configHandler;
    }

    public static void injectSwid(OneIDSession oneIDSession, SWID swid) {
        oneIDSession.swid = swid;
    }

    public static void injectGuestHandler(OneIDSession oneIDSession, GuestHandler guestHandler) {
        oneIDSession.guestHandler = guestHandler;
    }

    public static void injectTracker(OneIDSession oneIDSession, Tracker tracker) {
        oneIDSession.tracker = tracker;
    }

    public static void injectGcService(OneIDSession oneIDSession, GCService gCService) {
        oneIDSession.gcService = gCService;
    }

    public static void injectScalpController(OneIDSession oneIDSession, SCALPController sCALPController) {
        oneIDSession.scalpController = sCALPController;
    }

    public static void injectRecoveryContext(OneIDSession oneIDSession, RecoveryContext recoveryContext) {
        oneIDSession.recoveryContext = recoveryContext;
    }

    public static void injectHeadlessListenerHolder(OneIDSession oneIDSession, HeadlessListenerHolder headlessListenerHolder) {
        oneIDSession.headlessListenerHolder = headlessListenerHolder;
    }
}
