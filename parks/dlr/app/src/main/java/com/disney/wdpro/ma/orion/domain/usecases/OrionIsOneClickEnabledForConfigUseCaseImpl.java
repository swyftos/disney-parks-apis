package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOneClickConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;", "oneClickConfig", "", "invoke", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;)Z", "Lcom/disney/wdpro/commons/utils/a;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIsOneClickEnabledForConfigUseCaseImpl implements OrionIsOneClickEnabledForConfigUseCase {

    @NotNull
    private final a appVersionUtils;

    public OrionIsOneClickEnabledForConfigUseCaseImpl(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.appVersionUtils = aVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCase
    public boolean invoke(@NotNull OrionOneClickConfiguration oneClickConfig) {
        Intrinsics.checkNotNullParameter(oneClickConfig, "oneClickConfig");
        return oneClickConfig.getEnabled() && this.appVersionUtils.b(oneClickConfig.getMinAppVersion(), false);
    }
}
