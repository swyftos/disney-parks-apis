package com.go.disney.disneycruise.onboard.feature.notifications;

import com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class OnBoardPNHelper_Factory implements Factory<OnBoardPNHelper> {
    private final Provider<OnBoardPNRepository> onBoardPNRepositoryProvider;

    private OnBoardPNHelper_Factory(Provider<OnBoardPNRepository> onBoardPNRepositoryProvider) {
        this.onBoardPNRepositoryProvider = onBoardPNRepositoryProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardPNHelper get() {
        return newInstance(this.onBoardPNRepositoryProvider.get());
    }

    public static OnBoardPNHelper_Factory create(Provider<OnBoardPNRepository> onBoardPNRepositoryProvider) {
        return new OnBoardPNHelper_Factory(onBoardPNRepositoryProvider);
    }

    public static OnBoardPNHelper newInstance(OnBoardPNRepository onBoardPNRepository) {
        return new OnBoardPNHelper(onBoardPNRepository);
    }
}
