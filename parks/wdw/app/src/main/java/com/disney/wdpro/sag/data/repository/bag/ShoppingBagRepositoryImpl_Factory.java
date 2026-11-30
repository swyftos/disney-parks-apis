package com.disney.wdpro.sag.data.repository.bag;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ShoppingBagRepositoryImpl_Factory implements e<ShoppingBagRepositoryImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<BagItemMapper> bagItemMapperProvider;
    private final j<CartSessionDao> cartSessionDaoProvider;
    private final j<ScanAndGoApiClient> scanAndGoApiClientProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<SignedShoppingBagMapper> signedShoppingBagMapperProvider;
    private final j<x> timeProvider;

    private ShoppingBagRepositoryImpl_Factory(j<ScanAndGoSession> jVar, j<ScanAndGoApiClient> jVar2, j<CartSessionDao> jVar3, j<BagItemMapper> jVar4, j<SignedShoppingBagMapper> jVar5, j<AuthenticationManager> jVar6, j<x> jVar7) {
        this.sessionProvider = jVar;
        this.scanAndGoApiClientProvider = jVar2;
        this.cartSessionDaoProvider = jVar3;
        this.bagItemMapperProvider = jVar4;
        this.signedShoppingBagMapperProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.timeProvider = jVar7;
    }

    public static ShoppingBagRepositoryImpl_Factory create(j<ScanAndGoSession> jVar, j<ScanAndGoApiClient> jVar2, j<CartSessionDao> jVar3, j<BagItemMapper> jVar4, j<SignedShoppingBagMapper> jVar5, j<AuthenticationManager> jVar6, j<x> jVar7) {
        return new ShoppingBagRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static ShoppingBagRepositoryImpl newInstance(ScanAndGoSession scanAndGoSession, ScanAndGoApiClient scanAndGoApiClient, CartSessionDao cartSessionDao, BagItemMapper bagItemMapper, SignedShoppingBagMapper signedShoppingBagMapper, AuthenticationManager authenticationManager, x xVar) {
        return new ShoppingBagRepositoryImpl(scanAndGoSession, scanAndGoApiClient, cartSessionDao, bagItemMapper, signedShoppingBagMapper, authenticationManager, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShoppingBagRepositoryImpl m84get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (ScanAndGoApiClient) this.scanAndGoApiClientProvider.get(), (CartSessionDao) this.cartSessionDaoProvider.get(), (BagItemMapper) this.bagItemMapperProvider.get(), (SignedShoppingBagMapper) this.signedShoppingBagMapperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
