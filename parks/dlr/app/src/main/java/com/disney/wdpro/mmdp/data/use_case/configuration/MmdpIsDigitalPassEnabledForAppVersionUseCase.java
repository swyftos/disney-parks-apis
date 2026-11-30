package com.disney.wdpro.mmdp.data.use_case.configuration;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.content.configuration.MmdpConfigurationProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "configurationProvider", "<init>", "(Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;)V", "", "invoke", "()Z", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/mmdp/data/repositories/content/configuration/MmdpConfigurationProvider;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpIsDigitalPassEnabledForAppVersionUseCase {

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final MmdpConfigurationProvider configurationProvider;

    @Inject
    public MmdpIsDigitalPassEnabledForAppVersionUseCase(@NotNull a aVar, @NotNull MmdpConfigurationProvider mmdpConfigurationProvider) {
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(mmdpConfigurationProvider, "configurationProvider");
        this.appVersionUtils = aVar;
        this.configurationProvider = mmdpConfigurationProvider;
    }

    public final boolean invoke() {
        return this.appVersionUtils.b(this.configurationProvider.getMinAppVersionForDigitalPass(), false);
    }
}
