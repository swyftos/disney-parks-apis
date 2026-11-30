package com.disney.wdpro.sag.data.repository.checkout;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.e;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes27.dex */
public final class OrdersRepositoryImpl_Factory implements e<OrdersRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<BagItemMapper> bagItemMapperProvider;
    private final j<CheckoutItemMapper> checkoutItemMapperProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<OrderMapper> orderMapperProvider;
    private final j<OrdersDao> ordersDaoProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ProfileManager> profileManagerProvider;
    private final j<ScanAndGoApiClient> scanAndGoApiClientProvider;
    private final j<ScanAndGoFeatureToggles> scanAndGoFeatureTogglesProvider;
    private final j<ScanAndGoTrustDefenderManager> scanAndGoTrustDefenderManagerProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<SignedShoppingBagMapper> signedShoppingBagMapperProvider;
    private final j<x> timeProvider;

    private OrdersRepositoryImpl_Factory(j<ScanAndGoSession> jVar, j<ScanAndGoApiClient> jVar2, j<OrdersDao> jVar3, j<BagItemMapper> jVar4, j<CheckoutItemMapper> jVar5, j<OrderMapper> jVar6, j<SignedShoppingBagMapper> jVar7, j<ScanAndGoTrustDefenderManager> jVar8, j<AuthenticationManager> jVar9, j<ProfileManager> jVar10, j<ProfileEnvironment> jVar11, j<x> jVar12, j<l0> jVar13, j<ScanAndGoFeatureToggles> jVar14) {
        this.sessionProvider = jVar;
        this.scanAndGoApiClientProvider = jVar2;
        this.ordersDaoProvider = jVar3;
        this.bagItemMapperProvider = jVar4;
        this.checkoutItemMapperProvider = jVar5;
        this.orderMapperProvider = jVar6;
        this.signedShoppingBagMapperProvider = jVar7;
        this.scanAndGoTrustDefenderManagerProvider = jVar8;
        this.authenticationManagerProvider = jVar9;
        this.profileManagerProvider = jVar10;
        this.profileEnvironmentProvider = jVar11;
        this.timeProvider = jVar12;
        this.coroutineDispatcherProvider = jVar13;
        this.scanAndGoFeatureTogglesProvider = jVar14;
    }

    public static OrdersRepositoryImpl_Factory create(j<ScanAndGoSession> jVar, j<ScanAndGoApiClient> jVar2, j<OrdersDao> jVar3, j<BagItemMapper> jVar4, j<CheckoutItemMapper> jVar5, j<OrderMapper> jVar6, j<SignedShoppingBagMapper> jVar7, j<ScanAndGoTrustDefenderManager> jVar8, j<AuthenticationManager> jVar9, j<ProfileManager> jVar10, j<ProfileEnvironment> jVar11, j<x> jVar12, j<l0> jVar13, j<ScanAndGoFeatureToggles> jVar14) {
        return new OrdersRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static OrdersRepositoryImpl newInstance(ScanAndGoSession scanAndGoSession, ScanAndGoApiClient scanAndGoApiClient, OrdersDao ordersDao, BagItemMapper bagItemMapper, CheckoutItemMapper checkoutItemMapper, OrderMapper orderMapper, SignedShoppingBagMapper signedShoppingBagMapper, ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager, AuthenticationManager authenticationManager, ProfileManager profileManager, ProfileEnvironment profileEnvironment, x xVar, l0 l0Var, ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        return new OrdersRepositoryImpl(scanAndGoSession, scanAndGoApiClient, ordersDao, bagItemMapper, checkoutItemMapper, orderMapper, signedShoppingBagMapper, scanAndGoTrustDefenderManager, authenticationManager, profileManager, profileEnvironment, xVar, l0Var, scanAndGoFeatureToggles);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrdersRepositoryImpl m85get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (ScanAndGoApiClient) this.scanAndGoApiClientProvider.get(), (OrdersDao) this.ordersDaoProvider.get(), (BagItemMapper) this.bagItemMapperProvider.get(), (CheckoutItemMapper) this.checkoutItemMapperProvider.get(), (OrderMapper) this.orderMapperProvider.get(), (SignedShoppingBagMapper) this.signedShoppingBagMapperProvider.get(), (ScanAndGoTrustDefenderManager) this.scanAndGoTrustDefenderManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (x) this.timeProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (ScanAndGoFeatureToggles) this.scanAndGoFeatureTogglesProvider.get());
    }
}
