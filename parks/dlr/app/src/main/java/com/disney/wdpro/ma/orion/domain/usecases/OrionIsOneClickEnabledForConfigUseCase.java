package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOneClickConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦\u0002¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;", "", "invoke", "", "oneClickConfig", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOneClickConfiguration;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionIsOneClickEnabledForConfigUseCase {
    boolean invoke(@NotNull OrionOneClickConfiguration oneClickConfig);
}
