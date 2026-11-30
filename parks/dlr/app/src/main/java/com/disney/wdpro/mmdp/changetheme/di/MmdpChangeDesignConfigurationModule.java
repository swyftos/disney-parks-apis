package com.disney.wdpro.mmdp.changetheme.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/di/MmdpChangeDesignConfigurationModule;", "", "<init>", "()V", "provideOverrideIsActiveFlag", "", "secretConfig", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "provideOverrideIsActiveFlag$mmdp_lib_release", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpChangeDesignConfigurationModule {
    @MmdpOverrideIsActive
    public final boolean provideOverrideIsActiveFlag$mmdp_lib_release(@NotNull MmdpSecretConfig secretConfig) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        return secretConfig.getOverrideMagicMobileIsActive();
    }
}
