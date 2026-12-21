package com.disney.wdpro.photopassdownloads.di;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerFactory;
import androidx.work.WorkerParameters;
import com.disney.wdpro.photopassdownloads.config.DpiMediaDownloadEnvironment;
import com.disney.wdpro.photopassdownloads.data.repository.DownloadRepository;
import com.disney.wdpro.photopassdownloads.notifications.NotificationManager;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import com.disney.wdpro.photopassdownloads.workers.DpiPhotoDownloadWorker;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoPassWorkerFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/di/PhotoPassWorkerFactory;", "Landroidx/work/WorkerFactory;", "downloadRepository", "Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;", "notificationManager", "Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;", "environment", "Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;", "logger", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "<init>", "(Lcom/disney/wdpro/photopassdownloads/data/repository/DownloadRepository;Lcom/disney/wdpro/photopassdownloads/notifications/NotificationManager;Lcom/disney/wdpro/photopassdownloads/config/DpiMediaDownloadEnvironment;Lcom/disney/wdpro/photopassdownloads/utils/Logger;)V", "createWorker", "Landroidx/work/ListenableWorker;", "appContext", "Landroid/content/Context;", "workerClassName", "", "workerParameters", "Landroidx/work/WorkerParameters;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoPassWorkerFactory extends WorkerFactory {
    private final DownloadRepository downloadRepository;
    private final DpiMediaDownloadEnvironment environment;
    private final Logger logger;
    private final NotificationManager notificationManager;

    @Inject
    public PhotoPassWorkerFactory(DownloadRepository downloadRepository, NotificationManager notificationManager, DpiMediaDownloadEnvironment environment, Logger logger) {
        Intrinsics.checkNotNullParameter(downloadRepository, "downloadRepository");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.downloadRepository = downloadRepository;
        this.notificationManager = notificationManager;
        this.environment = environment;
        this.logger = logger;
    }

    public ListenableWorker createWorker(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        if (Intrinsics.areEqual(workerClassName, DpiPhotoDownloadWorker.class.getName())) {
            return new DpiPhotoDownloadWorker(appContext, workerParameters, this.downloadRepository, this.notificationManager, this.environment, this.logger);
        }
        return null;
    }
}
