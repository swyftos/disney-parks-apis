package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.api.BookingApiClient;
import com.disney.wdpro.commercecheckout.ui.handlers.BookingErrorMessageHandler;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CommerceCheckoutDataManagerImpl_Factory implements e<CommerceCheckoutDataManagerImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<BookingApiClient> bookingApiClientProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<o> crashHelperProvider;
    private final j<LambdaApiClient> lambdaApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<x> timeProvider;
    private final j<UserApiClient> userApiClientProvider;

    private CommerceCheckoutDataManagerImpl_Factory(j<f> jVar, j<x> jVar2, j<BookingApiClient> jVar3, j<UserApiClient> jVar4, j<o> jVar5, j<RemoteConfiguration> jVar6, j<LambdaApiClient> jVar7, j<BookingErrorMessageHandler> jVar8) {
        this.authenticationManagerProvider = jVar;
        this.timeProvider = jVar2;
        this.bookingApiClientProvider = jVar3;
        this.userApiClientProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
        this.lambdaApiClientProvider = jVar7;
        this.bookingErrorMessageHandlerProvider = jVar8;
    }

    public static CommerceCheckoutDataManagerImpl_Factory create(j<f> jVar, j<x> jVar2, j<BookingApiClient> jVar3, j<UserApiClient> jVar4, j<o> jVar5, j<RemoteConfiguration> jVar6, j<LambdaApiClient> jVar7, j<BookingErrorMessageHandler> jVar8) {
        return new CommerceCheckoutDataManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static CommerceCheckoutDataManagerImpl newInstance(f fVar, x xVar, BookingApiClient bookingApiClient, UserApiClient userApiClient, o oVar, RemoteConfiguration remoteConfiguration, LambdaApiClient lambdaApiClient, BookingErrorMessageHandler bookingErrorMessageHandler) {
        return new CommerceCheckoutDataManagerImpl(fVar, xVar, bookingApiClient, userApiClient, oVar, remoteConfiguration, lambdaApiClient, bookingErrorMessageHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutDataManagerImpl m34get() {
        return newInstance((f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get(), (BookingApiClient) this.bookingApiClientProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (LambdaApiClient) this.lambdaApiClientProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get());
    }
}
