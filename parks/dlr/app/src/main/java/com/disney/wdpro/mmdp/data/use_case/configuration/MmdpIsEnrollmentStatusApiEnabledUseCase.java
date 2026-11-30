package com.disney.wdpro.mmdp.data.use_case.configuration;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsEnrollmentStatusApiEnabledUseCase;", "", "configurationProvider", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;)V", "invoke", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpIsEnrollmentStatusApiEnabledUseCase {

    @NotNull
    private final MmdpConfigurationProvider configurationProvider;

    @Inject
    public MmdpIsEnrollmentStatusApiEnabledUseCase(@NotNull MmdpConfigurationProvider mmdpConfigurationProvider) {
        Intrinsics.checkNotNullParameter(mmdpConfigurationProvider, "configurationProvider");
        this.configurationProvider = mmdpConfigurationProvider;
    }

    public final boolean invoke() {
        Boolean boolIsEnrollmentStatusApiEnabled = this.configurationProvider.isEnrollmentStatusApiEnabled();
        if (boolIsEnrollmentStatusApiEnabled != null) {
            return boolIsEnrollmentStatusApiEnabled.booleanValue();
        }
        return false;
    }
}
