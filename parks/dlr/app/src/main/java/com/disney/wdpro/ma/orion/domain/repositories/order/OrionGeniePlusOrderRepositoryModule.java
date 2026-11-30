package com.disney.wdpro.ma.orion.domain.repositories.order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.order.mapper.OrionGeniePlusOrderDetailsMapper;
import com.disney.wdpro.ma.orion.domain.repositories.order.mapper.OrionGeniePlusV2CheckoutResponseMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusV2CheckoutResponseMapper;", "checkoutMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl;", "provideOrionGeniePlusOrderDetailsRepository$orion_domain_release", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper;Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusV2CheckoutResponseMapper;)Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl;", "provideOrionGeniePlusOrderDetailsRepository", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusOrderRepositoryModule {
    @NotNull
    public final OrionGeniePlusOrderRepositoryImpl provideOrionGeniePlusOrderDetailsRepository$orion_domain_release(@NotNull OrionVASEaApiClient apiClient, @NotNull o crashHelper, @NotNull OrionGeniePlusOrderDetailsMapper mapper, @NotNull OrionGeniePlusV2CheckoutResponseMapper checkoutMapper) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(checkoutMapper, "checkoutMapper");
        return new OrionGeniePlusOrderRepositoryImpl(apiClient, crashHelper, mapper, checkoutMapper);
    }
}
