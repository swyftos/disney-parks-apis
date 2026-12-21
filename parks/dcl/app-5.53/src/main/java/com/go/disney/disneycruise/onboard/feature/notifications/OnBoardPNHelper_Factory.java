package com.go.disney.disneycruise.onboard.feature.notifications;

import com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class OnBoardPNHelper_Factory implements Factory<OnBoardPNHelper> {
    private final Provider<OnBoardPNRepository> onBoardPNRepositoryProvider;

    private OnBoardPNHelper_Factory(Provider<OnBoardPNRepository> onBoardPNRepositoryProvider) {
        this.onBoardPNRepositoryProvider = onBoardPNRepositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardPNHelper m1455get() {
        return newInstance((OnBoardPNRepository) this.onBoardPNRepositoryProvider.get());
    }

    public static OnBoardPNHelper_Factory create(Provider<OnBoardPNRepository> onBoardPNRepositoryProvider) {
        return new OnBoardPNHelper_Factory(onBoardPNRepositoryProvider);
    }

    public static OnBoardPNHelper newInstance(OnBoardPNRepository onBoardPNRepository) {
        return new OnBoardPNHelper(onBoardPNRepository);
    }
}
