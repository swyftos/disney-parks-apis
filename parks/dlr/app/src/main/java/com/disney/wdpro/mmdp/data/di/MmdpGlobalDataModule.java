package com.disney.wdpro.mmdp.data.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.mmdp.data.endpoints.MmdpEnrollmentInformationService;
import com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService;
import com.disney.wdpro.mmdp.data.endpoints.MmdpOverrideableEligibilityInformationService;
import com.disney.wdpro.mmdp.data.endpoints.MmdpUppEnrollmentInformationService;
import com.disney.wdpro.mmdp.data.endpoints.MmdpUppGuestDigitalPassInformationService;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProviderImpl;
import com.disney.wdpro.mmdp.services.MmdpApiClient;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0005\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/data/di/MmdpGlobalDataModule;", "", "<init>", "()V", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService;", "impl", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpGuestDigitalPassInformationService;", "provideDigitalPassInformationService$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/endpoints/MmdpUppGuestDigitalPassInformationService;)Lcom/disney/wdpro/mmdp/data/endpoints/MmdpGuestDigitalPassInformationService;", "provideDigitalPassInformationService", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProviderImpl;", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "provideVendomaticWrapper$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProviderImpl;)Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "provideVendomaticWrapper", "Lcom/disney/wdpro/mmdp/services/MmdpApiClient;", "mmdpApiClient", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "mmdpSecretConfig", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpUppEnrollmentInformationService;", "Lcom/disney/wdpro/mmdp/data/endpoints/MmdpEnrollmentInformationService;", "provideEnrollmentInformationService$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/services/MmdpApiClient;Lcom/google/common/base/p;Lcom/disney/wdpro/mmdp/data/endpoints/MmdpUppEnrollmentInformationService;)Lcom/disney/wdpro/mmdp/data/endpoints/MmdpEnrollmentInformationService;", "provideEnrollmentInformationService", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGlobalDataModule {
    @NotNull
    public final MmdpGuestDigitalPassInformationService provideDigitalPassInformationService$mmdp_data_release(@NotNull MmdpUppGuestDigitalPassInformationService impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpEnrollmentInformationService provideEnrollmentInformationService$mmdp_data_release(@NotNull MmdpApiClient mmdpApiClient, @NotNull p<MmdpSecretConfig> mmdpSecretConfig, @NotNull MmdpUppEnrollmentInformationService impl) {
        Intrinsics.checkNotNullParameter(mmdpApiClient, "mmdpApiClient");
        Intrinsics.checkNotNullParameter(mmdpSecretConfig, "mmdpSecretConfig");
        Intrinsics.checkNotNullParameter(impl, "impl");
        if (!mmdpSecretConfig.d()) {
            return impl;
        }
        Object objC = mmdpSecretConfig.c();
        Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
        return new MmdpOverrideableEligibilityInformationService(mmdpApiClient, (MmdpSecretConfig) objC);
    }

    @NotNull
    public final MmdpConfigurationProvider provideVendomaticWrapper$mmdp_data_release(@NotNull MmdpConfigurationProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
