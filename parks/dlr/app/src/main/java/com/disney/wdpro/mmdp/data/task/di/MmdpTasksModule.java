package com.disney.wdpro.mmdp.data.task.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.task.executor.MmdpTask;
import com.disney.wdpro.mmdp.data.task.precaching.MmdpEnrollmentStatusPreCachingTask;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/data/task/di/MmdpTasksModule;", "", "<init>", "()V", "provideEnrollmentInformationPollingTask", "Lcom/disney/wdpro/mmdp/data/task/executor/MmdpTask;", "enrollmentStatusPreCachingTask", "Lcom/disney/wdpro/mmdp/data/task/precaching/MmdpEnrollmentStatusPreCachingTask;", "provideEnrollmentInformationPollingTask$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpTasksModule {
    @Singleton
    @NotNull
    public abstract MmdpTask provideEnrollmentInformationPollingTask$mmdp_data_release(@NotNull MmdpEnrollmentStatusPreCachingTask enrollmentStatusPreCachingTask);
}
