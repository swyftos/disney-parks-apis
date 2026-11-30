package com.disney.wdpro.mmdp.data.cache.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionPreferenceCache;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationCache;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentInformationPreferencesCache;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH!¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/data/cache/di/MmdpEnrollmentCacheModule;", "", "<init>", "()V", "provideEnrollmentInformationCache", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationCache;", "enrollmentInformationPreferencesCache", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentInformationPreferencesCache;", "provideEnrollmentInformationCache$mmdp_data_release", "provideEnrollmentCompletionCache", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "enrollmentFlowCompletionCache", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionPreferenceCache;", "provideEnrollmentCompletionCache$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpEnrollmentCacheModule {
    @Singleton
    @NotNull
    public abstract MmdpEnrollmentFlowCompletionCache provideEnrollmentCompletionCache$mmdp_data_release(@NotNull MmdpEnrollmentFlowCompletionPreferenceCache enrollmentFlowCompletionCache);

    @Singleton
    @NotNull
    public abstract MmdpEnrollmentInformationCache provideEnrollmentInformationCache$mmdp_data_release(@NotNull MmdpEnrollmentInformationPreferencesCache enrollmentInformationPreferencesCache);
}
