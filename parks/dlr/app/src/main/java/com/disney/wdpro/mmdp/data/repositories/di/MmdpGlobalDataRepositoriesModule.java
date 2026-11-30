package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpCachedEligibilityInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.enrollment.MmdpEligibilityInformationRepository;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/di/MmdpGlobalDataRepositoriesModule;", "", "<init>", "()V", "provideEnrollmentInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpEligibilityInformationRepository;", "enrollmentInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/enrollment/MmdpCachedEligibilityInformationRepository;", "provideEnrollmentInformationRepository$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGlobalDataRepositoriesModule {
    @Singleton
    @NotNull
    public final MmdpEligibilityInformationRepository provideEnrollmentInformationRepository$mmdp_data_release(@NotNull MmdpCachedEligibilityInformationRepository enrollmentInformationRepository) {
        Intrinsics.checkNotNullParameter(enrollmentInformationRepository, "enrollmentInformationRepository");
        return enrollmentInformationRepository;
    }
}
