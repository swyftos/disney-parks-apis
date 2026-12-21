package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class PhotoPassWorkerFactory_Factory implements Factory<PhotoPassWorkerFactory> {
    private final Provider<DownloadRepository> downloadRepositoryProvider;
    private final Provider<DpiMediaDownloadEnvironment> environmentProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<NotificationManager> notificationManagerProvider;

    public PhotoPassWorkerFactory_Factory(Provider<DownloadRepository> downloadRepositoryProvider, Provider<NotificationManager> notificationManagerProvider, Provider<DpiMediaDownloadEnvironment> environmentProvider, Provider<Logger> loggerProvider) {
        this.downloadRepositoryProvider = downloadRepositoryProvider;
        this.notificationManagerProvider = notificationManagerProvider;
        this.environmentProvider = environmentProvider;
        this.loggerProvider = loggerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassWorkerFactory m9956get() {
        return newInstance((DownloadRepository) this.downloadRepositoryProvider.get(), (NotificationManager) this.notificationManagerProvider.get(), (DpiMediaDownloadEnvironment) this.environmentProvider.get(), (Logger) this.loggerProvider.get());
    }

    public static PhotoPassWorkerFactory_Factory create(Provider<DownloadRepository> downloadRepositoryProvider, Provider<NotificationManager> notificationManagerProvider, Provider<DpiMediaDownloadEnvironment> environmentProvider, Provider<Logger> loggerProvider) {
        return new PhotoPassWorkerFactory_Factory(downloadRepositoryProvider, notificationManagerProvider, environmentProvider, loggerProvider);
    }

    public static PhotoPassWorkerFactory newInstance(DownloadRepository downloadRepository, NotificationManager notificationManager, DpiMediaDownloadEnvironment environment, Logger logger) {
        return new PhotoPassWorkerFactory(downloadRepository, notificationManager, environment, logger);
    }
}
