package com.disney.wdpro.mmdp.data.repositories.content.configuration;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.configuration.MmdpEnrollmentStatusPreCachingConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u000f\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "", "getMaxPartySizeForSelection", "", "getEnrollmentStatusPreCachingConfiguration", "Lcom/disney/wdpro/mmdp/data/model/configuration/MmdpEnrollmentStatusPreCachingConfiguration;", "getMinAppVersionForDigitalPass", "", "isEnrollmentStatusApiEnabled", "", "()Ljava/lang/Boolean;", "isViewGooglePassesCtaEnabled", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpConfigurationProvider {
    @NotNull
    MmdpEnrollmentStatusPreCachingConfiguration getEnrollmentStatusPreCachingConfiguration();

    int getMaxPartySizeForSelection();

    @NotNull
    String getMinAppVersionForDigitalPass();

    @Nullable
    Boolean isEnrollmentStatusApiEnabled();

    @Nullable
    Boolean isViewGooglePassesCtaEnabled();
}
