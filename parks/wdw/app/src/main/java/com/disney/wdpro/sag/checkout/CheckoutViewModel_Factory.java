package com.disney.wdpro.sag.checkout;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: classes27.dex */
public final class CheckoutViewModel_Factory implements jm0.e<CheckoutViewModel> {
    private final jm0.j<ScanAndGoAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<ScanAndGoConfiguration> configurationProvider;
    private final jm0.j<ScanAndGoCopyProvider> copyProvider;
    private final jm0.j<ScanAndGoCrashHelper> crashHelperProvider;
    private final jm0.j<DisneyVisaDiscountHelper> disneyVisaDiscountHelperProvider;
    private final jm0.j<oq.b> dispatcherProvider;
    private final jm0.j<MobileCheckoutCheckoutEventRecorder> eventRecorderProvider;
    private final jm0.j<OrdersRepository> ordersRepositoryProvider;
    private final jm0.j<ScanAndGoSession> sessionProvider;
    private final jm0.j<ShoppingBagMapper> shoppingBagMapperProvider;
    private final jm0.j<ShoppingBagRepository> shoppingBagRepositoryProvider;

    private CheckoutViewModel_Factory(jm0.j<ScanAndGoSession> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<OrdersRepository> jVar3, jm0.j<ShoppingBagRepository> jVar4, jm0.j<ShoppingBagMapper> jVar5, jm0.j<ScanAndGoConfiguration> jVar6, jm0.j<ScanAndGoAnalyticsHelper> jVar7, jm0.j<ScanAndGoCrashHelper> jVar8, jm0.j<oq.b> jVar9, jm0.j<DisneyVisaDiscountHelper> jVar10, jm0.j<MobileCheckoutCheckoutEventRecorder> jVar11, jm0.j<ScanAndGoCopyProvider> jVar12) {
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

    public static CheckoutViewModel_Factory create(jm0.j<ScanAndGoSession> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<OrdersRepository> jVar3, jm0.j<ShoppingBagRepository> jVar4, jm0.j<ShoppingBagMapper> jVar5, jm0.j<ScanAndGoConfiguration> jVar6, jm0.j<ScanAndGoAnalyticsHelper> jVar7, jm0.j<ScanAndGoCrashHelper> jVar8, jm0.j<oq.b> jVar9, jm0.j<DisneyVisaDiscountHelper> jVar10, jm0.j<MobileCheckoutCheckoutEventRecorder> jVar11, jm0.j<ScanAndGoCopyProvider> jVar12) {
        return new CheckoutViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static CheckoutViewModel newInstance(ScanAndGoSession scanAndGoSession, AuthenticationManager authenticationManager, OrdersRepository ordersRepository, ShoppingBagRepository shoppingBagRepository, ShoppingBagMapper shoppingBagMapper, ScanAndGoConfiguration scanAndGoConfiguration, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, ScanAndGoCrashHelper scanAndGoCrashHelper, oq.b bVar, DisneyVisaDiscountHelper disneyVisaDiscountHelper, MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new CheckoutViewModel(scanAndGoSession, authenticationManager, ordersRepository, shoppingBagRepository, shoppingBagMapper, scanAndGoConfiguration, scanAndGoAnalyticsHelper, scanAndGoCrashHelper, bVar, disneyVisaDiscountHelper, mobileCheckoutCheckoutEventRecorder, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutViewModel m40get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (OrdersRepository) this.ordersRepositoryProvider.get(), (ShoppingBagRepository) this.shoppingBagRepositoryProvider.get(), (ShoppingBagMapper) this.shoppingBagMapperProvider.get(), (ScanAndGoConfiguration) this.configurationProvider.get(), (ScanAndGoAnalyticsHelper) this.analyticsHelperProvider.get(), (ScanAndGoCrashHelper) this.crashHelperProvider.get(), (oq.b) this.dispatcherProvider.get(), (DisneyVisaDiscountHelper) this.disneyVisaDiscountHelperProvider.get(), (MobileCheckoutCheckoutEventRecorder) this.eventRecorderProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
