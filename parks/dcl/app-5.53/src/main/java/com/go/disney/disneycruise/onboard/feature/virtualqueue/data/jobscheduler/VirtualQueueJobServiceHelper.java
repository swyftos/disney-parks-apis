package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler;

import android.app.Application;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueJobServiceHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/jobscheduler/VirtualQueueJobServiceHelper;", "", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getApplication", "()Landroid/app/Application;", "scheduleJob", "", "jobId", "", "virtualQueues", "", "refreshInterval", "stopVQJobScheduler", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueJobServiceHelper {
    public static final String BUNDLE_KEY_QUEUE_NAME = "BUNDLE_KEY_QUEUE_NAME";
    public static final int DEFAULT_DELAY = 90;
    private final Application application;

    @Inject
    public VirtualQueueJobServiceHelper(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }

    public final Application getApplication() {
        return this.application;
    }

    public static /* synthetic */ void scheduleJob$default(VirtualQueueJobServiceHelper virtualQueueJobServiceHelper, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 90;
        }
        virtualQueueJobServiceHelper.scheduleJob(i, str, i2);
    }

    public final void scheduleJob(int jobId, String virtualQueues, int refreshInterval) {
        Intrinsics.checkNotNullParameter(virtualQueues, "virtualQueues");
        long j = ((long) refreshInterval) * 1000;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(BUNDLE_KEY_QUEUE_NAME, virtualQueues);
        JobInfo.Builder builder = new JobInfo.Builder(jobId, new ComponentName(this.application, (Class<?>) VirtualQueueJobService.class));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setExtras(persistableBundle);
        Object systemService = this.application.getSystemService("jobscheduler");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        if (((JobScheduler) systemService).schedule(builder.build()) == 1) {
            DLog.d("virtual Queue Job Scheduled", new Object[0]);
        } else {
            DLog.d("virtual Queue Job Schedule Failed", new Object[0]);
        }
    }

    public final void stopVQJobScheduler(int jobId) {
        Object systemService = this.application.getSystemService("jobscheduler");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        ((JobScheduler) systemService).cancel(jobId);
        DLog.d("virtual Queue Job Cancelled", new Object[0]);
    }
}
