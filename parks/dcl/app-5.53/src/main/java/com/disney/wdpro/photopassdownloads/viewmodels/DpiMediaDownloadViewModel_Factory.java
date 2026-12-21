package com.disney.wdpro.photopassdownloads.viewmodels;

import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.domain.usecase.ObserveDownloadsScreenStateUseCase;
import com.disney.wdpro.photopassdownloads.interfaces.MediaListSource;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import com.disney.wdpro.photopassdownloads.workers.DownloadScheduler;
import dagger.internal.Factory;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DpiMediaDownloadViewModel_Factory implements Factory<DpiMediaDownloadViewModel> {
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<DownloadScheduler> downloadSchedulerProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<MediaListSource> mediaListSourceProvider;
    private final Provider<NotificationManager> notificationManagerProvider;
    private final Provider<ObserveDownloadsScreenStateUseCase> observeDownloadsScreenStateProvider;
    private final Provider<DownloadRepository> repositoryProvider;

    public DpiMediaDownloadViewModel_Factory(Provider<ObserveDownloadsScreenStateUseCase> observeDownloadsScreenStateProvider, Provider<DownloadRepository> repositoryProvider, Provider<MediaListSource> mediaListSourceProvider, Provider<NotificationManager> notificationManagerProvider, Provider<DownloadScheduler> downloadSchedulerProvider, Provider<Logger> loggerProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.observeDownloadsScreenStateProvider = observeDownloadsScreenStateProvider;
        this.repositoryProvider = repositoryProvider;
        this.mediaListSourceProvider = mediaListSourceProvider;
        this.notificationManagerProvider = notificationManagerProvider;
        this.downloadSchedulerProvider = downloadSchedulerProvider;
        this.loggerProvider = loggerProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DpiMediaDownloadViewModel m9969get() {
        return newInstance((ObserveDownloadsScreenStateUseCase) this.observeDownloadsScreenStateProvider.get(), (DownloadRepository) this.repositoryProvider.get(), (MediaListSource) this.mediaListSourceProvider.get(), (NotificationManager) this.notificationManagerProvider.get(), (DownloadScheduler) this.downloadSchedulerProvider.get(), (Logger) this.loggerProvider.get(), (CoroutineDispatcher) this.dispatcherProvider.get());
    }

    public static DpiMediaDownloadViewModel_Factory create(Provider<ObserveDownloadsScreenStateUseCase> observeDownloadsScreenStateProvider, Provider<DownloadRepository> repositoryProvider, Provider<MediaListSource> mediaListSourceProvider, Provider<NotificationManager> notificationManagerProvider, Provider<DownloadScheduler> downloadSchedulerProvider, Provider<Logger> loggerProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new DpiMediaDownloadViewModel_Factory(observeDownloadsScreenStateProvider, repositoryProvider, mediaListSourceProvider, notificationManagerProvider, downloadSchedulerProvider, loggerProvider, dispatcherProvider);
    }

    public static DpiMediaDownloadViewModel newInstance(ObserveDownloadsScreenStateUseCase observeDownloadsScreenState, DownloadRepository repository, MediaListSource mediaListSource, NotificationManager notificationManager, DownloadScheduler downloadScheduler, Logger logger, CoroutineDispatcher dispatcher) {
        return new DpiMediaDownloadViewModel(observeDownloadsScreenState, repository, mediaListSource, notificationManager, downloadScheduler, logger, dispatcher);
    }
}
