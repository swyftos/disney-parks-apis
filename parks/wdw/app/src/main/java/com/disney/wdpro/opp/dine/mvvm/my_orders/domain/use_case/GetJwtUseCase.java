package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.service.business.UserApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/my_orders/domain/use_case/GetJwtUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "userApiClient", "Lcom/disney/wdpro/service/business/UserApiClient;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "liveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "<init>", "(Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetJwtUseCase {

    @NotNull
    private static final String UNABLE_TO_GET_JWT_MESSAGE = "Unable to get JWT token";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @NotNull
    private final UserApiClient userApiClient;
    public static final int $stable = 8;

    @Inject
    public GetJwtUseCase(@NotNull UserApiClient userApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        this.userApiClient = userApiClient;
        this.authenticationManager = authenticationManager;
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
