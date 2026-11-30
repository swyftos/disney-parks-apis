package com.disney.wdpro.tangram.config.viewModel;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/tangram/config/viewModel/JobResult;", "", "jobStatus", "Lcom/disney/wdpro/tangram/config/viewModel/JobStatus;", "<init>", "(Lcom/disney/wdpro/tangram/config/viewModel/JobStatus;)V", "getJobStatus", "()Lcom/disney/wdpro/tangram/config/viewModel/JobStatus;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class JobResult {
    private final JobStatus jobStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public JobResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public JobResult(JobStatus jobStatus) {
        Intrinsics.checkNotNullParameter(jobStatus, "jobStatus");
        this.jobStatus = jobStatus;
    }

    public /* synthetic */ JobResult(JobStatus jobStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? JobStatus.NO_ENQUEUED : jobStatus);
    }

    public static /* synthetic */ JobResult copy$default(JobResult jobResult, JobStatus jobStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            jobStatus = jobResult.jobStatus;
        }
        return jobResult.copy(jobStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JobStatus getJobStatus() {
        return this.jobStatus;
    }

    public final JobResult copy(JobStatus jobStatus) {
        Intrinsics.checkNotNullParameter(jobStatus, "jobStatus");
        return new JobResult(jobStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof JobResult) && this.jobStatus == ((JobResult) other).jobStatus;
    }

    public final JobStatus getJobStatus() {
        return this.jobStatus;
    }

    public int hashCode() {
        return this.jobStatus.hashCode();
    }

    public String toString() {
        return "JobResult(jobStatus=" + this.jobStatus + ")";
    }
}
