package com.disney.wdpro.sag.checkout;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.payments.DPayAnalyticsServiceImpl;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: classes27.dex */
public final class CheckoutFragment_MembersInjector implements im0.b<CheckoutFragment> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<DPayAnalyticsServiceImpl> dPayAnalyticsServiceImplProvider;
    private final jm0.j<IdentityManager> identityManagerProvider;
    private final jm0.j<PaymentWidgetHandler> paymentWidgetHandlerProvider;
    private final jm0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final jm0.j<ScanAndGoSession> sessionProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<CheckoutViewModel>> viewModelFactoryProvider;

    private CheckoutFragment_MembersInjector(jm0.j<IdentityManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileEnvironment> jVar3, jm0.j<ScanAndGoSession> jVar4, jm0.j<com.disney.wdpro.fnb.commons.k<CheckoutViewModel>> jVar5, jm0.j<PaymentWidgetHandler> jVar6, jm0.j<DPayAnalyticsServiceImpl> jVar7) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.viewModelFactoryProvider = jVar5;
        this.paymentWidgetHandlerProvider = jVar6;
        this.dPayAnalyticsServiceImplProvider = jVar7;
    }

    public static im0.b<CheckoutFragment> create(jm0.j<IdentityManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<ProfileEnvironment> jVar3, jm0.j<ScanAndGoSession> jVar4, jm0.j<com.disney.wdpro.fnb.commons.k<CheckoutViewModel>> jVar5, jm0.j<PaymentWidgetHandler> jVar6, jm0.j<DPayAnalyticsServiceImpl> jVar7) {
        return new CheckoutFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectDPayAnalyticsServiceImpl(CheckoutFragment checkoutFragment, DPayAnalyticsServiceImpl dPayAnalyticsServiceImpl) {
        checkoutFragment.dPayAnalyticsServiceImpl = dPayAnalyticsServiceImpl;
    }

    public static void injectPaymentWidgetHandler(CheckoutFragment checkoutFragment, PaymentWidgetHandler paymentWidgetHandler) {
        checkoutFragment.paymentWidgetHandler = paymentWidgetHandler;
    }

    public static void injectViewModelFactory(CheckoutFragment checkoutFragment, com.disney.wdpro.fnb.commons.k<CheckoutViewModel> kVar) {
        checkoutFragment.viewModelFactory = kVar;
    }

    public void injectMembers(CheckoutFragment checkoutFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(checkoutFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(checkoutFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(checkoutFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(checkoutFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectViewModelFactory(checkoutFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        injectPaymentWidgetHandler(checkoutFragment, (PaymentWidgetHandler) this.paymentWidgetHandlerProvider.get());
        injectDPayAnalyticsServiceImpl(checkoutFragment, (DPayAnalyticsServiceImpl) this.dPayAnalyticsServiceImplProvider.get());
    }
}
