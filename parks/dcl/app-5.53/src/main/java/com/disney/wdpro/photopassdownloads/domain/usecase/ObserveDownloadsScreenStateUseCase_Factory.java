package com.disney.wdpro.photopassdownloads.domain.usecase;

import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class ObserveDownloadsScreenStateUseCase_Factory implements Factory<ObserveDownloadsScreenStateUseCase> {
    private final Provider<DownloadRepository> repositoryProvider;

    public ObserveDownloadsScreenStateUseCase_Factory(Provider<DownloadRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ObserveDownloadsScreenStateUseCase m9958get() {
        return newInstance((DownloadRepository) this.repositoryProvider.get());
    }

    public static ObserveDownloadsScreenStateUseCase_Factory create(Provider<DownloadRepository> repositoryProvider) {
        return new ObserveDownloadsScreenStateUseCase_Factory(repositoryProvider);
    }

    public static ObserveDownloadsScreenStateUseCase newInstance(DownloadRepository repository) {
        return new ObserveDownloadsScreenStateUseCase(repository);
    }
}
