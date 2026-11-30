package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import androidx.fragment.app.r;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformationRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionIsOneClickEnabledForConfigUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestLightboxAuthTokenUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentDPayGetOneClickEligibilityUseCase;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentGetOneClickEligibilityUseCase;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010$\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/di/OrionReviewSelectionDomainModule;", "", "Landroidx/fragment/app/r;", "activity", "<init>", "(Landroidx/fragment/app/r;)V", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "provideOneClickEligibilityUseCase$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "provideOneClickEligibilityUseCase", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "provideGetGuestAuthTokenUseCase$orion_ui_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Lcom/disney/wdpro/ma/orion/domain/usecases/OrionPaymentGetGuestAuthTokenUseCase;", "provideGetGuestAuthTokenUseCase", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepositoryImpl;", "orionOrderInformationRepositoryImpl", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepository;", "provideOrderInfoRepository", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepositoryImpl;)Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformationRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "vasEaApiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "provideIndividualResource$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;)Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "provideIndividualResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "provideGenieResource$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;)Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "provideGenieResource", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;", "provideIsOneClickEnabledForConfigUseCase$orion_ui_release", "(Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/ma/orion/domain/usecases/OrionIsOneClickEnabledForConfigUseCase;", "provideIsOneClickEnabledForConfigUseCase", "Landroidx/fragment/app/r;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReviewSelectionDomainModule {
    public static final int $stable = 8;

    @NotNull
    private final r activity;

    public OrionReviewSelectionDomainModule(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        this.activity = rVar;
    }

    @NotNull
    public final GenieResource provideGenieResource$orion_ui_release(@NotNull OrionVASEaApiClient vasEaApiClient) {
        Intrinsics.checkNotNullParameter(vasEaApiClient, "vasEaApiClient");
        return vasEaApiClient.genieResource();
    }

    @NotNull
    public final OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_ui_release(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new OrionPaymentGetGuestLightboxAuthTokenUseCase(authenticationManager);
    }

    @NotNull
    public final IndividualsResource provideIndividualResource$orion_ui_release(@NotNull OrionVASEaApiClient vasEaApiClient) {
        Intrinsics.checkNotNullParameter(vasEaApiClient, "vasEaApiClient");
        return vasEaApiClient.individualsResource();
    }

    @NotNull
    public final OrionIsOneClickEnabledForConfigUseCase provideIsOneClickEnabledForConfigUseCase$orion_ui_release(@NotNull a appVersionUtils) {
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return new OrionIsOneClickEnabledForConfigUseCaseImpl(appVersionUtils);
    }

    @NotNull
    public final OrionPaymentGetOneClickEligibilityUseCase provideOneClickEligibilityUseCase$orion_ui_release() {
        return new OrionPaymentDPayGetOneClickEligibilityUseCase(new PaymentFragment.Checkout(), this.activity);
    }

    @NotNull
    public final OrionOrderInformationRepository provideOrderInfoRepository(@NotNull OrionOrderInformationRepositoryImpl orionOrderInformationRepositoryImpl) {
        Intrinsics.checkNotNullParameter(orionOrderInformationRepositoryImpl, "orionOrderInformationRepositoryImpl");
        return orionOrderInformationRepositoryImpl;
    }
}
