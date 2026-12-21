package com.disney.wdpro.photopassdownloads.workers;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadScheduler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/workers/DownloadScheduler;", "", "workManager", "Landroidx/work/WorkManager;", "<init>", "(Landroidx/work/WorkManager;)V", "enqueue", "", "cancel", "isRunning", "", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nDownloadScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadScheduler.kt\ncom/disney/wdpro/photopassdownloads/workers/DownloadScheduler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1761#2,3:42\n*S KotlinDebug\n*F\n+ 1 DownloadScheduler.kt\ncom/disney/wdpro/photopassdownloads/workers/DownloadScheduler\n*L\n32#1:42,3\n*E\n"})
public final class DownloadScheduler {
    private final WorkManager workManager;

    @Inject
    public DownloadScheduler(WorkManager workManager) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        this.workManager = workManager;
    }

    public final void enqueue() {
        this.workManager.enqueueUniqueWork("DpiPhotoDownloadWorker", ExistingWorkPolicy.KEEP, DpiPhotoDownloadWorker.INSTANCE.createWorkRequest());
    }

    public final void cancel() {
        this.workManager.cancelUniqueWork("DpiPhotoDownloadWorker");
    }

    public final boolean isRunning() {
        List list = (List) this.workManager.getWorkInfosForUniqueWork("DpiPhotoDownloadWorker").get();
        Intrinsics.checkNotNull(list);
        List<WorkInfo> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (WorkInfo workInfo : list2) {
            if (workInfo.getState() == WorkInfo.State.RUNNING || workInfo.getState() == WorkInfo.State.ENQUEUED) {
                return true;
            }
        }
        return false;
    }
}
