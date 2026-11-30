package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.service.business.UserApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetJwtUseCase {

    @NotNull
    private static final String UNABLE_TO_GET_JWT_MESSAGE = "Unable to get JWT token";

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @NotNull
    private final UserApiClient userApiClient;
    public static final int $stable = 8;

    @Inject
    public GetJwtUseCase(@NotNull UserApiClient userApiClient, @NotNull f fVar, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        this.userApiClient = userApiClient;
        this.authenticationManager = fVar;
        this.liveConfigurations = mobileOrderLiveConfigurations;
    }

    @Nullable
    public final Object invoke(@NotNull Continuation<? super String> continuation) throws Throwable {
        if (!this.liveConfigurations.isMobileOrderJwtTokenEnabled()) {
            return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String jwt = this.userApiClient.getJWT(a.a(this.authenticationManager), new UserApiClient.JwtClaim[]{UserApiClient.JwtClaim.SWID});
        if (jwt == null || StringsKt.isBlank(jwt)) {
            throw new Throwable(UNABLE_TO_GET_JWT_MESSAGE);
        }
        return jwt;
    }
}
