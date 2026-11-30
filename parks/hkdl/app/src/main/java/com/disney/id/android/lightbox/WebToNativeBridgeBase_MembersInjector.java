package com.disney.id.android.lightbox;

import android.content.Context;
import com.disney.id.android.BiometricSupport;
import com.disney.id.android.SCALPController;
import com.disney.id.android.SWID;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.Tracker;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class WebToNativeBridgeBase_MembersInjector implements bl0.b<WebToNativeBridgeBase> {
    private final Provider<Context> appContextProvider;
    private final Provider<BiometricSupport> biometricsProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<SCALPController> scalpControllerProvider;
    private final Provider<LocalStorage> storageProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;

    public WebToNativeBridgeBase_MembersInjector(Provider<Logger> provider, Provider<Context> provider2, Provider<Tracker> provider3, Provider<LocalStorage> provider4, Provider<SWID> provider5, Provider<BiometricSupport> provider6, Provider<SCALPController> provider7) {
        this.loggerProvider = provider;
        this.appContextProvider = provider2;
        this.trackerProvider = provider3;
        this.storageProvider = provider4;
        this.swidProvider = provider5;
        this.biometricsProvider = provider6;
        this.scalpControllerProvider = provider7;
    }

    public static bl0.b<WebToNativeBridgeBase> create(Provider<Logger> provider, Provider<Context> provider2, Provider<Tracker> provider3, Provider<LocalStorage> provider4, Provider<SWID> provider5, Provider<BiometricSupport> provider6, Provider<SCALPController> provider7) {
        return new WebToNativeBridgeBase_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static void injectAppContext(WebToNativeBridgeBase webToNativeBridgeBase, Context context) {
        webToNativeBridgeBase.appContext = context;
    }

    public static void injectBiometrics(WebToNativeBridgeBase webToNativeBridgeBase, BiometricSupport biometricSupport) {
        webToNativeBridgeBase.biometrics = biometricSupport;
    }

    public static void injectLogger(WebToNativeBridgeBase webToNativeBridgeBase, Logger logger) {
        webToNativeBridgeBase.logger = logger;
    }

    public static void injectScalpController(WebToNativeBridgeBase webToNativeBridgeBase, SCALPController sCALPController) {
        webToNativeBridgeBase.scalpController = sCALPController;
    }

    public static void injectStorage(WebToNativeBridgeBase webToNativeBridgeBase, LocalStorage localStorage) {
        webToNativeBridgeBase.storage = localStorage;
    }

    public static void injectSwid(WebToNativeBridgeBase webToNativeBridgeBase, SWID swid) {
        webToNativeBridgeBase.swid = swid;
    }

    public static void injectTracker(WebToNativeBridgeBase webToNativeBridgeBase, Tracker tracker) {
        webToNativeBridgeBase.tracker = tracker;
    }

    public void injectMembers(WebToNativeBridgeBase webToNativeBridgeBase) {
        injectLogger(webToNativeBridgeBase, (Logger) this.loggerProvider.get());
        injectAppContext(webToNativeBridgeBase, (Context) this.appContextProvider.get());
        injectTracker(webToNativeBridgeBase, (Tracker) this.trackerProvider.get());
        injectStorage(webToNativeBridgeBase, (LocalStorage) this.storageProvider.get());
        injectSwid(webToNativeBridgeBase, (SWID) this.swidProvider.get());
        injectBiometrics(webToNativeBridgeBase, (BiometricSupport) this.biometricsProvider.get());
        injectScalpController(webToNativeBridgeBase, (SCALPController) this.scalpControllerProvider.get());
    }
}
