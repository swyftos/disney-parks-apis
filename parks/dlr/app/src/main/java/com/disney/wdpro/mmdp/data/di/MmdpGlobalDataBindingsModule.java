package com.disney.wdpro.mmdp.data.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H!¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mmdp/data/di/MmdpGlobalDataBindingsModule;", "", "<init>", "()V", "bindMmdpSecretConfig", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "bindMmdpSecretConfig$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpGlobalDataBindingsModule {
    @NotNull
    public abstract MmdpSecretConfig bindMmdpSecretConfig$mmdp_data_release();
}
