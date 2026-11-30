package com.disney.wdpro.mmdp.data.use_case.enrollment;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetEnrollmentInformationPreCachingEnabledUseCase;", "", "configurationProvider", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "completionCache", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "isPreCachingEnabled", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGetEnrollmentInformationPreCachingEnabledUseCase {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MmdpEnrollmentFlowCompletionCache completionCache;

    @NotNull
    private final MmdpConfigurationProvider configurationProvider;

    @Inject
    public MmdpGetEnrollmentInformationPreCachingEnabledUseCase(@NotNull MmdpConfigurationProvider mmdpConfigurationProvider, @NotNull MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mmdpConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(mmdpEnrollmentFlowCompletionCache, "completionCache");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.configurationProvider = mmdpConfigurationProvider;
        this.completionCache = mmdpEnrollmentFlowCompletionCache;
        this.authenticationManager = authenticationManager;
    }

    public final boolean isPreCachingEnabled() {
        return (LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager) == null || this.completionCache.isCompleted() || !this.configurationProvider.getEnrollmentStatusPreCachingConfiguration().isEnabled() || this.configurationProvider.getEnrollmentStatusPreCachingConfiguration().getCacheTtlInMillis() == null) ? false : true;
    }
}
