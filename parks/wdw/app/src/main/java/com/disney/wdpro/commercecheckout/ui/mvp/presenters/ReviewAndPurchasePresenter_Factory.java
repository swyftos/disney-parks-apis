package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterFactory;
import com.disney.wdpro.commercecheckout.ui.handlers.BookingErrorMessageHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ReviewAndPurchaseModulePresenterHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager;
import com.disney.wdpro.commercecheckout.ui.managers.FastPassCheckoutManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.Bus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class ReviewAndPurchasePresenter_Factory implements e<ReviewAndPurchasePresenter> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<BookingErrorMessageHandler> bookingErrorMessageHandlerProvider;
    private final j<Bus> busProvider;
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;
    private final j<DirtyWordCheckManager> dirtyWordCheckManagerProvider;
    private final j<FastPassCheckoutManager> fastPassCheckoutManagerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<ReviewAndPurchasePresenterFactory> presenterFactoryProvider;
    private final j<ReviewAndPurchaseModulePresenterHandler> presenterHandlerProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<v> reachabilityMonitorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private ReviewAndPurchasePresenter_Factory(j<Bus> jVar, j<CommerceCheckoutDataManager> jVar2, j<ProfileManager> jVar3, j<AuthenticationManager> jVar4, j<BookingErrorMessageHandler> jVar5, j<ReviewAndPurchasePresenterFactory> jVar6, j<n> jVar7, j<DirtyWordCheckManager> jVar8, j<FastPassCheckoutManager> jVar9, j<ReviewAndPurchaseModulePresenterHandler> jVar10, j<ProfileEnvironment> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.commons.utils.a> jVar13, j<CheckoutResourceManager> jVar14, j<v> jVar15) {
        this.busProvider = jVar;
        this.commerceCheckoutDataManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.bookingErrorMessageHandlerProvider = jVar5;
        this.presenterFactoryProvider = jVar6;
        this.parkAppConfigurationProvider = jVar7;
        this.dirtyWordCheckManagerProvider = jVar8;
        this.fastPassCheckoutManagerProvider = jVar9;
        this.presenterHandlerProvider = jVar10;
        this.profileEnvironmentProvider = jVar11;
        this.remoteConfigurationProvider = jVar12;
        this.appVersionUtilsProvider = jVar13;
        this.checkoutResourceManagerProvider = jVar14;
        this.reachabilityMonitorProvider = jVar15;
    }

    public static ReviewAndPurchasePresenter_Factory create(j<Bus> jVar, j<CommerceCheckoutDataManager> jVar2, j<ProfileManager> jVar3, j<AuthenticationManager> jVar4, j<BookingErrorMessageHandler> jVar5, j<ReviewAndPurchasePresenterFactory> jVar6, j<n> jVar7, j<DirtyWordCheckManager> jVar8, j<FastPassCheckoutManager> jVar9, j<ReviewAndPurchaseModulePresenterHandler> jVar10, j<ProfileEnvironment> jVar11, j<RemoteConfiguration> jVar12, j<com.disney.wdpro.commons.utils.a> jVar13, j<CheckoutResourceManager> jVar14, j<v> jVar15) {
        return new ReviewAndPurchasePresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static ReviewAndPurchasePresenter newInstance(Bus bus, CommerceCheckoutDataManager commerceCheckoutDataManager, ProfileManager profileManager, AuthenticationManager authenticationManager, BookingErrorMessageHandler bookingErrorMessageHandler, ReviewAndPurchasePresenterFactory reviewAndPurchasePresenterFactory, n nVar, DirtyWordCheckManager dirtyWordCheckManager, FastPassCheckoutManager fastPassCheckoutManager, ReviewAndPurchaseModulePresenterHandler reviewAndPurchaseModulePresenterHandler, ProfileEnvironment profileEnvironment, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, CheckoutResourceManager checkoutResourceManager, v vVar) {
        return new ReviewAndPurchasePresenter(bus, commerceCheckoutDataManager, profileManager, authenticationManager, bookingErrorMessageHandler, reviewAndPurchasePresenterFactory, nVar, dirtyWordCheckManager, fastPassCheckoutManager, reviewAndPurchaseModulePresenterHandler, profileEnvironment, remoteConfiguration, aVar, checkoutResourceManager, vVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchasePresenter m87get() {
        return newInstance((Bus) this.busProvider.get(), (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (BookingErrorMessageHandler) this.bookingErrorMessageHandlerProvider.get(), (ReviewAndPurchasePresenterFactory) this.presenterFactoryProvider.get(), (n) this.parkAppConfigurationProvider.get(), (DirtyWordCheckManager) this.dirtyWordCheckManagerProvider.get(), (FastPassCheckoutManager) this.fastPassCheckoutManagerProvider.get(), (ReviewAndPurchaseModulePresenterHandler) this.presenterHandlerProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (CheckoutResourceManager) this.checkoutResourceManagerProvider.get(), (v) this.reachabilityMonitorProvider.get());
    }
}
