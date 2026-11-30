package com.disney.wdpro.ma.orion.ui.party.change.v2.di.fragment;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderInformationV2Repository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderInformationV2RepositoryImpl;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderWithItemInformationFromOrderWithItemResponseMapper;
import com.disney.wdpro.ma.orion.domain.usecases.OrionOrderInformationV2UseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionOrderInformationV2UseCaseImpl;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH\u0001¢\u0006\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/v2/di/fragment/OrionChangePartyGO2FragmentDomainModule;", "", "<init>", "()V", "providesGenieResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "apiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "providesOrionOrderWithItemInformationFromOrderWithItemResponseMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderWithItemInformationFromOrderWithItemResponseMapper;", "guestMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "provideOrionOrderInformationV2Repository", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderInformationV2Repository;", "orionOrderInformationV2RepositoryImpl", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderInformationV2RepositoryImpl;", "provideOrionOrderInformationV2Repository$orion_ui_release", "providesOrionOrderInformationV2UseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionOrderInformationV2UseCase;", "repository", "providesOrionOrderInformationV2UseCase$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionChangePartyGO2FragmentDomainModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionOrderInformationV2Repository provideOrionOrderInformationV2Repository$orion_ui_release(@NotNull OrionOrderInformationV2RepositoryImpl orionOrderInformationV2RepositoryImpl) {
        Intrinsics.checkNotNullParameter(orionOrderInformationV2RepositoryImpl, "orionOrderInformationV2RepositoryImpl");
        return orionOrderInformationV2RepositoryImpl;
    }

    @NotNull
    public final GenieResource providesGenieResource(@NotNull OrionVASEaApiClient apiClient) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        return apiClient.genieResource();
    }

    @NotNull
    public final OrionOrderInformationV2UseCase providesOrionOrderInformationV2UseCase$orion_ui_release(@NotNull OrionOrderInformationV2Repository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new OrionOrderInformationV2UseCaseImpl(repository);
    }

    @NotNull
    public final OrionOrderWithItemInformationFromOrderWithItemResponseMapper providesOrionOrderWithItemInformationFromOrderWithItemResponseMapper(@NotNull OrionGuestServiceModelToOrionGuestMapper guestMapper) {
        Intrinsics.checkNotNullParameter(guestMapper, "guestMapper");
        return new OrionOrderWithItemInformationFromOrderWithItemResponseMapper(guestMapper);
    }
}
