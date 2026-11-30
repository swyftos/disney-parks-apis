package com.disney.id.android;

import com.disney.id.android.tracker.Tracker;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class PeriodicSCALPBundlerWorker_MembersInjector implements bl0.b<PeriodicSCALPBundlerWorker> {
    private final Provider<InitializationCallbackHolder> initializationCallbackHolderProvider;
    private final Provider<SCALPBundle> oneIDSCALPBundleProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Tracker> trackerProvider;

    public PeriodicSCALPBundlerWorker_MembersInjector(Provider<Tracker> provider, Provider<SWID> provider2, Provider<InitializationCallbackHolder> provider3, Provider<SCALPBundle> provider4) {
        this.trackerProvider = provider;
        this.swidProvider = provider2;
        this.initializationCallbackHolderProvider = provider3;
        this.oneIDSCALPBundleProvider = provider4;
    }

    public static bl0.b<PeriodicSCALPBundlerWorker> create(Provider<Tracker> provider, Provider<SWID> provider2, Provider<InitializationCallbackHolder> provider3, Provider<SCALPBundle> provider4) {
        return new PeriodicSCALPBundlerWorker_MembersInjector(provider, provider2, provider3, provider4);
    }

    public static void injectInitializationCallbackHolder(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker, InitializationCallbackHolder initializationCallbackHolder) {
        periodicSCALPBundlerWorker.initializationCallbackHolder = initializationCallbackHolder;
    }

    public static void injectOneIDSCALPBundle(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker, SCALPBundle sCALPBundle) {
        periodicSCALPBundlerWorker.oneIDSCALPBundle = sCALPBundle;
    }

    public static void injectSwid(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker, SWID swid) {
        periodicSCALPBundlerWorker.swid = swid;
    }

    public static void injectTracker(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker, Tracker tracker) {
        periodicSCALPBundlerWorker.tracker = tracker;
    }

    public void injectMembers(PeriodicSCALPBundlerWorker periodicSCALPBundlerWorker) {
        injectTracker(periodicSCALPBundlerWorker, (Tracker) this.trackerProvider.get());
        injectSwid(periodicSCALPBundlerWorker, (SWID) this.swidProvider.get());
        injectInitializationCallbackHolder(periodicSCALPBundlerWorker, (InitializationCallbackHolder) this.initializationCallbackHolderProvider.get());
        injectOneIDSCALPBundle(periodicSCALPBundlerWorker, (SCALPBundle) this.oneIDSCALPBundleProvider.get());
    }
}
