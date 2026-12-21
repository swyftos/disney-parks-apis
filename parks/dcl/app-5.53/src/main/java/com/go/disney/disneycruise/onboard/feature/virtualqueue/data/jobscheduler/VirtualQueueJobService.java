package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.ComponentCallbacks2;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueLifecycleObserver;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueJobService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/jobscheduler/VirtualQueueJobService;", "Landroid/app/job/JobService;", "<init>", "()V", "repository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "getRepository", "()Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "setRepository", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;)V", "lifecycleObserver", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueLifecycleObserver;", "getLifecycleObserver", "()Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueLifecycleObserver;", "setLifecycleObserver", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueLifecycleObserver;)V", "onCreate", "", "onStartJob", "", "params", "Landroid/app/job/JobParameters;", "onStopJob", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueJobService extends JobService {

    @Inject
    public VirtualQueueLifecycleObserver lifecycleObserver;

    @Inject
    public VirtualQueueRepository repository;

    public final VirtualQueueRepository getRepository() {
        VirtualQueueRepository virtualQueueRepository = this.repository;
        if (virtualQueueRepository != null) {
            return virtualQueueRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    public final void setRepository(VirtualQueueRepository virtualQueueRepository) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "<set-?>");
        this.repository = virtualQueueRepository;
    }

    public final VirtualQueueLifecycleObserver getLifecycleObserver() {
        VirtualQueueLifecycleObserver virtualQueueLifecycleObserver = this.lifecycleObserver;
        if (virtualQueueLifecycleObserver != null) {
            return virtualQueueLifecycleObserver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleObserver");
        return null;
    }

    public final void setLifecycleObserver(VirtualQueueLifecycleObserver virtualQueueLifecycleObserver) {
        Intrinsics.checkNotNullParameter(virtualQueueLifecycleObserver, "<set-?>");
        this.lifecycleObserver = virtualQueueLifecycleObserver;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider");
        ((DclOnBoardVirtualQueueComponentProvider) application).getDclOnBoardVirtualQueueComponent().inject(this);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        String string;
        if (params != null && (string = params.getExtras().getString(VirtualQueueJobServiceHelper.BUNDLE_KEY_QUEUE_NAME)) != null) {
            if (getLifecycleObserver().getIsForeground()) {
                VirtualQueueRepository.getQueueStatus$default(getRepository(), string, null, 2, null);
            } else {
                getRepository().updateRequireRefresh(string);
            }
        }
        DLog.d("virtual Queue Job Started", new Object[0]);
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        jobFinished(params, false);
        DLog.d("virtual Queue Job Stopped", new Object[0]);
        return false;
    }
}
