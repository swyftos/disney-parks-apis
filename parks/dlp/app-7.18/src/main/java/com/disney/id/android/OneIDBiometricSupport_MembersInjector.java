package com.disney.id.android;

import com.disney.id.android.localdata.LocalStorage;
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
public final class OneIDBiometricSupport_MembersInjector implements MembersInjector<OneIDBiometricSupport> {
    private final Provider loggerProvider;
    private final Provider scalpControllerProvider;
    private final Provider storageProvider;
    private final Provider swidProvider;
    private final Provider trackerProvider;

    public OneIDBiometricSupport_MembersInjector(Provider<LocalStorage> provider, Provider<Logger> provider2, Provider<SCALPController> provider3, Provider<Tracker> provider4, Provider<SWID> provider5) {
        this.storageProvider = provider;
        this.loggerProvider = provider2;
        this.scalpControllerProvider = provider3;
        this.trackerProvider = provider4;
        this.swidProvider = provider5;
    }

    public static MembersInjector<OneIDBiometricSupport> create(Provider<LocalStorage> provider, Provider<Logger> provider2, Provider<SCALPController> provider3, Provider<Tracker> provider4, Provider<SWID> provider5) {
        return new OneIDBiometricSupport_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(OneIDBiometricSupport oneIDBiometricSupport) {
        injectStorage(oneIDBiometricSupport, (LocalStorage) this.storageProvider.get());
        injectLogger(oneIDBiometricSupport, (Logger) this.loggerProvider.get());
        injectScalpController(oneIDBiometricSupport, (SCALPController) this.scalpControllerProvider.get());
        injectTracker(oneIDBiometricSupport, (Tracker) this.trackerProvider.get());
        injectSwid(oneIDBiometricSupport, (SWID) this.swidProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDBiometricSupport.storage")
    public static void injectStorage(OneIDBiometricSupport oneIDBiometricSupport, LocalStorage localStorage) {
        oneIDBiometricSupport.storage = localStorage;
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDBiometricSupport.logger")
    public static void injectLogger(OneIDBiometricSupport oneIDBiometricSupport, Logger logger) {
        oneIDBiometricSupport.logger = logger;
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDBiometricSupport.scalpController")
    public static void injectScalpController(OneIDBiometricSupport oneIDBiometricSupport, SCALPController sCALPController) {
        oneIDBiometricSupport.scalpController = sCALPController;
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDBiometricSupport.tracker")
    public static void injectTracker(OneIDBiometricSupport oneIDBiometricSupport, Tracker tracker) {
        oneIDBiometricSupport.tracker = tracker;
    }

    @InjectedFieldSignature("com.disney.id.android.OneIDBiometricSupport.swid")
    public static void injectSwid(OneIDBiometricSupport oneIDBiometricSupport, SWID swid) {
        oneIDBiometricSupport.swid = swid;
    }
}
