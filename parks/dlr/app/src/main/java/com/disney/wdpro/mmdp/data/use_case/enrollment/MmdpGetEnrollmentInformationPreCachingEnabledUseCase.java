package com.disney.wdpro.mmdp.data.use_case.enrollment;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetEnrollmentInformationPreCachingEnabledUseCase;", "", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "configurationProvider", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "completionCache", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;Lcom/disney/wdpro/httpclient/authentication/f;)V", "", "isPreCachingEnabled", "()Z", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "Lcom/disney/wdpro/httpclient/authentication/f;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGetEnrollmentInformationPreCachingEnabledUseCase {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MmdpEnrollmentFlowCompletionCache completionCache;

    @NotNull
    private final MmdpConfigurationProvider configurationProvider;

    @Inject
    public MmdpGetEnrollmentInformationPreCachingEnabledUseCase(@NotNull MmdpConfigurationProvider mmdpConfigurationProvider, @NotNull MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mmdpConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(mmdpEnrollmentFlowCompletionCache, "completionCache");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.configurationProvider = mmdpConfigurationProvider;
        this.completionCache = mmdpEnrollmentFlowCompletionCache;
        this.authenticationManager = fVar;
    }

    public final boolean isPreCachingEnabled() {
        return (LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager) == null || this.completionCache.isCompleted() || !this.configurationProvider.getEnrollmentStatusPreCachingConfiguration().isEnabled() || this.configurationProvider.getEnrollmentStatusPreCachingConfiguration().getCacheTtlInMillis() == null) ? false : true;
    }
}
