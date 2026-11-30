package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.api.BookingApiClient;
import com.disney.wdpro.commercecheckout.ui.handlers.BookingErrorMessageHandler;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.UserApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class CommerceCheckoutDataManagerImpl_Factory implements e<CommerceCheckoutDataManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<BookingApiClient> bookingApiClientProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<o> crashHelperProvider;
    private final j<LambdaApiClient> lambdaApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<x> timeProvider;
    private final j<UserApiClient> userApiClientProvider;

    private CommerceCheckoutDataManagerImpl_Factory(j<AuthenticationManager> jVar, j<x> jVar2, j<BookingApiClient> jVar3, j<UserApiClient> jVar4, j<o> jVar5, j<RemoteConfiguration> jVar6, j<LambdaApiClient> jVar7, j<BookingErrorMessageHandler> jVar8) {
        this.authenticationManagerProvider = jVar;
        this.timeProvider = jVar2;
        this.bookingApiClientProvider = jVar3;
        this.userApiClientProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
        this.lambdaApiClientProvider = jVar7;
        this.bookingErrorMessageHandlerProvider = jVar8;
    }

    public static CommerceCheckoutDataManagerImpl_Factory create(j<AuthenticationManager> jVar, j<x> jVar2, j<BookingApiClient> jVar3, j<UserApiClient> jVar4, j<o> jVar5, j<RemoteConfiguration> jVar6, j<LambdaApiClient> jVar7, j<BookingErrorMessageHandler> jVar8) {
        return new CommerceCheckoutDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CommerceCheckoutDataManagerImpl newInstance(AuthenticationManager authenticationManager, x xVar, BookingApiClient bookingApiClient, UserApiClient userApiClient, o oVar, RemoteConfiguration remoteConfiguration, LambdaApiClient lambdaApiClient, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new CommerceCheckoutDataManagerImpl(authenticationManager, xVar, bookingApiClient, userApiClient, oVar, remoteConfiguration, lambdaApiClient, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutDataManagerImpl m70get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (BookingApiClient) this.bookingApiClientProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (LambdaApiClient) this.lambdaApiClientProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
