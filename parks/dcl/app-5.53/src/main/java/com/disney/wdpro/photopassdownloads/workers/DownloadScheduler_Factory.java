package com.disney.wdpro.photopassdownloads.workers;

import androidx.work.WorkManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DownloadScheduler_Factory implements Factory<DownloadScheduler> {
    private final Provider<WorkManager> workManagerProvider;

    public DownloadScheduler_Factory(Provider<WorkManager> workManagerProvider) {
        this.workManagerProvider = workManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadScheduler m9970get() {
        return newInstance((WorkManager) this.workManagerProvider.get());
    }

    public static DownloadScheduler_Factory create(Provider<WorkManager> workManagerProvider) {
        return new DownloadScheduler_Factory(workManagerProvider);
    }

    public static DownloadScheduler newInstance(WorkManager workManager) {
        return new DownloadScheduler(workManager);
    }
}
