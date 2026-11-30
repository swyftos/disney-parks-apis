package com.disney.wdpro.sag.checkout;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.checkout.util.DisneyVisaDiscountHelper;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapper;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class CheckoutViewModel_Factory implements tk0.e<CheckoutViewModel> {
    private final tk0.j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<ScanAndGoConfiguration> configurationProvider;
    private final tk0.j<ScanAndGoCopyProvider> copyProvider;
    private final tk0.j<ScanAndGoCrashHelper> crashHelperProvider;
    private final tk0.j<DisneyVisaDiscountHelper> disneyVisaDiscountHelperProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<MobileCheckoutCheckoutEventRecorder> eventRecorderProvider;
    private final tk0.j<OrdersRepository> ordersRepositoryProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<ShoppingBagMapper> shoppingBagMapperProvider;
    private final tk0.j<ShoppingBagRepository> shoppingBagRepositoryProvider;

    private CheckoutViewModel_Factory(tk0.j<ScanAndGoSession> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<OrdersRepository> jVar3, tk0.j<ShoppingBagRepository> jVar4, tk0.j<ShoppingBagMapper> jVar5, tk0.j<ScanAndGoConfiguration> jVar6, tk0.j<ScanAndGoAnalyticsHelper> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<yp.b> jVar9, tk0.j<DisneyVisaDiscountHelper> jVar10, tk0.j<MobileCheckoutCheckoutEventRecorder> jVar11, tk0.j<ScanAndGoCopyProvider> jVar12) {
        this.sessionProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.ordersRepositoryProvider = jVar3;
        this.shoppingBagRepositoryProvider = jVar4;
        this.shoppingBagMapperProvider = jVar5;
        this.configurationProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.dispatcherProvider = jVar9;
        this.disneyVisaDiscountHelperProvider = jVar10;
        this.eventRecorderProvider = jVar11;
        this.copyProvider = jVar12;
    }

    public static CheckoutViewModel_Factory create(tk0.j<ScanAndGoSession> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<OrdersRepository> jVar3, tk0.j<ShoppingBagRepository> jVar4, tk0.j<ShoppingBagMapper> jVar5, tk0.j<ScanAndGoConfiguration> jVar6, tk0.j<ScanAndGoAnalyticsHelper> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<yp.b> jVar9, tk0.j<DisneyVisaDiscountHelper> jVar10, tk0.j<MobileCheckoutCheckoutEventRecorder> jVar11, tk0.j<ScanAndGoCopyProvider> jVar12) {
        return new CheckoutViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static CheckoutViewModel newInstance(ScanAndGoSession scanAndGoSession, com.disney.wdpro.httpclient.authentication.f fVar, OrdersRepository ordersRepository, ShoppingBagRepository shoppingBagRepository, ShoppingBagMapper shoppingBagMapper, ScanAndGoConfiguration scanAndGoConfiguration, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, ScanAndGoCrashHelper scanAndGoCrashHelper, yp.b bVar, DisneyVisaDiscountHelper disneyVisaDiscountHelper, MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new CheckoutViewModel(scanAndGoSession, fVar, ordersRepository, shoppingBagRepository, shoppingBagMapper, scanAndGoConfiguration, scanAndGoAnalyticsHelper, scanAndGoCrashHelper, bVar, disneyVisaDiscountHelper, mobileCheckoutCheckoutEventRecorder, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutViewModel m139get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (OrdersRepository) this.ordersRepositoryProvider.get(), (ShoppingBagRepository) this.shoppingBagRepositoryProvider.get(), (ShoppingBagMapper) this.shoppingBagMapperProvider.get(), (ScanAndGoConfiguration) this.configurationProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (ScanAndGoCrashHelper) this.crashHelperProvider.get(), (yp.b) this.dispatcherProvider.get(), (DisneyVisaDiscountHelper) this.disneyVisaDiscountHelperProvider.get(), (MobileCheckoutCheckoutEventRecorder) this.eventRecorderProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
