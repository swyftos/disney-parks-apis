package com.disney.wdpro.mmdp.data.task.di;

import androidx.lifecycle.m0;
import com.disney.wdpro.ma.support.authentication.AuthenticationEvent;
import com.disney.wdpro.ma.support.authentication.AuthenticationLiveData;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/mmdp/data/task/di/MmpdPreCachingModule;", "", "<init>", "()V", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase;", "impl", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "provideGetEnrollmentStatusUseCase$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase;)Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "provideGetEnrollmentStatusUseCase", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationLiveData;", "authenticationLiveData", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent;", "provideAuthenticationLiveData$mmdp_data_release", "(Lcom/disney/wdpro/ma/support/authentication/AuthenticationLiveData;)Landroidx/lifecycle/m0;", "provideAuthenticationLiveData", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "configurationProvider", "", "provideEnrollmentStatusCacheTtl$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;)Ljava/lang/Long;", "provideEnrollmentStatusCacheTtl", "", "provideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_release", "()Ljava/lang/String;", "provideEnrollmentStatusRefreshTimestampPreferenceKey", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmpdPreCachingModule {

    @NotNull
    private static final String ENROLLMENT_STATUS_REFRESH_TIMESTAMP_KEY = "ENROLLMENT_STATUS_REFRESH_TIMESTAMP_KEY";

    @Singleton
    @NotNull
    public final m0<AuthenticationEvent> provideAuthenticationLiveData$mmdp_data_release(@NotNull AuthenticationLiveData authenticationLiveData) {
        Intrinsics.checkNotNullParameter(authenticationLiveData, "authenticationLiveData");
        return authenticationLiveData;
    }

    @Singleton
    @MmdpEligibilityCacheTtl
    @Nullable
    public final Long provideEnrollmentStatusCacheTtl$mmdp_data_release(@NotNull MmdpConfigurationProvider configurationProvider) {
        Intrinsics.checkNotNullParameter(configurationProvider, "configurationProvider");
        return configurationProvider.getEnrollmentStatusPreCachingConfiguration().getCacheTtlInMillis();
    }

    @Singleton
    @MmdpEnrollmentStatusRefreshTimestampPreferenceKey
    @NotNull
    public final String provideEnrollmentStatusRefreshTimestampPreferenceKey$mmdp_data_release() {
        return ENROLLMENT_STATUS_REFRESH_TIMESTAMP_KEY;
    }

    @Singleton
    @NotNull
    public final MmdpGetGuestEligibilityInformation provideGetEnrollmentStatusUseCase$mmdp_data_release(@NotNull MmdpGetGuestEligibilityInformationWithCacheRefreshUseCase impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
