package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapperImpl;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapperImpl;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoFinderStoresWrapperRepository;
import com.disney.wdpro.sag.data.repository.facilities.ScanAndGoStoresRepository;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.ScanAndGoScanAndGoApiClientImpl;
import com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper;
import com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapperImpl;
import com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapper;
import com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapperImpl;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapperImpl;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManagerImpl;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClientImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.GsonBuilder;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0007¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/disney/wdpro/sag/data/di/ScanAndGoDataModule;", "", "<init>", "()V", "Lcom/disney/wdpro/sag/data/service/ScanAndGoScanAndGoApiClientImpl;", "scanAndGoApiClientImpl", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "provideScanAndGoApiClient", "(Lcom/disney/wdpro/sag/data/service/ScanAndGoScanAndGoApiClientImpl;)Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClientImpl;", "fakePriceCheckerApiClientImpl", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "providesPriceCheckerApiClient", "(Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClientImpl;)Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoFinderStoresWrapperRepository;", "scanAndGoStoresRepository", "Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "provideScanAndGoStoresRepository", "(Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoFinderStoresWrapperRepository;)Lcom/disney/wdpro/sag/data/repository/facilities/ScanAndGoStoresRepository;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapperImpl;", "bagItemMapper", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "provideBagItemMapperImpl", "(Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapperImpl;)Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapperImpl;", "signedShoppingBagMapperImpl", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "provideShoppingBagMapperImpl", "(Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapperImpl;)Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapperImpl;", "checkoutItemMapperImpl", "Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "provideCheckoutItemMapperImpl", "(Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapperImpl;)Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapperImpl;", "orderMapperImpl", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;", "provideOrderMapperImpl", "(Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapperImpl;)Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;", "Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapperImpl;", "shoppingBagMapperImpl", "Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;", "provideShoppingBagImpl", "(Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapperImpl;)Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl;", "ordersRepositoryImpl", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "provideOrdersRepository", "(Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl;)Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepositoryImpl;", "shoppingBagRepositoryImpl", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "provideShoppingBagRepository", "(Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepositoryImpl;)Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;", "provideTrustDefenderMobile", "()Lcom/threatmetrix/TrustDefenderMobile/TrustDefenderMobile;", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManagerImpl;", "trustDefenderManager", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "provideScanAndGoTrustDefenderManager", "(Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManagerImpl;)Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "Lcom/disney/wdpro/httpclient/h$a;", "provideCustomGsonDecoder", "()Lcom/disney/wdpro/httpclient/h$a;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoDataModule {
    public static final int $stable = 0;

    @NotNull
    public static final String SCAN_AND_GO_GSON_DECODER = "SNGCustomDecoderInjectName";

    @NotNull
    public static final String SCAN_AND_GO_TRUST_DEFENDER = "ScanAndGoTrustDefender";

    @NotNull
    public final BagItemMapper provideBagItemMapperImpl(@NotNull BagItemMapperImpl bagItemMapper) {
        Intrinsics.checkNotNullParameter(bagItemMapper, "bagItemMapper");
        return bagItemMapper;
    }

    @NotNull
    public final CheckoutItemMapper provideCheckoutItemMapperImpl(@NotNull CheckoutItemMapperImpl checkoutItemMapperImpl) {
        Intrinsics.checkNotNullParameter(checkoutItemMapperImpl, "checkoutItemMapperImpl");
        return checkoutItemMapperImpl;
    }

    @Singleton
    @Named(SCAN_AND_GO_GSON_DECODER)
    @NotNull
    public final h.a provideCustomGsonDecoder() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        return new h.a(gsonBuilder);
    }

    @NotNull
    public final OrderMapper provideOrderMapperImpl(@NotNull OrderMapperImpl orderMapperImpl) {
        Intrinsics.checkNotNullParameter(orderMapperImpl, "orderMapperImpl");
        return orderMapperImpl;
    }

    @NotNull
    public final OrdersRepository provideOrdersRepository(@NotNull OrdersRepositoryImpl ordersRepositoryImpl) {
        Intrinsics.checkNotNullParameter(ordersRepositoryImpl, "ordersRepositoryImpl");
        return ordersRepositoryImpl;
    }

    @NotNull
    public final ScanAndGoApiClient provideScanAndGoApiClient(@NotNull ScanAndGoScanAndGoApiClientImpl scanAndGoApiClientImpl) {
        Intrinsics.checkNotNullParameter(scanAndGoApiClientImpl, "scanAndGoApiClientImpl");
        return scanAndGoApiClientImpl;
    }

    @NotNull
    public final ScanAndGoStoresRepository provideScanAndGoStoresRepository(@NotNull ScanAndGoFinderStoresWrapperRepository scanAndGoStoresRepository) {
        Intrinsics.checkNotNullParameter(scanAndGoStoresRepository, "scanAndGoStoresRepository");
        return scanAndGoStoresRepository;
    }

    @NotNull
    public final ScanAndGoTrustDefenderManager provideScanAndGoTrustDefenderManager(@NotNull ScanAndGoTrustDefenderManagerImpl trustDefenderManager) {
        Intrinsics.checkNotNullParameter(trustDefenderManager, "trustDefenderManager");
        return trustDefenderManager;
    }

    @NotNull
    public final ShoppingBagMapper provideShoppingBagImpl(@NotNull ShoppingBagMapperImpl shoppingBagMapperImpl) {
        Intrinsics.checkNotNullParameter(shoppingBagMapperImpl, "shoppingBagMapperImpl");
        return shoppingBagMapperImpl;
    }

    @NotNull
    public final SignedShoppingBagMapper provideShoppingBagMapperImpl(@NotNull SignedShoppingBagMapperImpl signedShoppingBagMapperImpl) {
        Intrinsics.checkNotNullParameter(signedShoppingBagMapperImpl, "signedShoppingBagMapperImpl");
        return signedShoppingBagMapperImpl;
    }

    @NotNull
    public final ShoppingBagRepository provideShoppingBagRepository(@NotNull ShoppingBagRepositoryImpl shoppingBagRepositoryImpl) {
        Intrinsics.checkNotNullParameter(shoppingBagRepositoryImpl, "shoppingBagRepositoryImpl");
        return shoppingBagRepositoryImpl;
    }

    @Named(SCAN_AND_GO_TRUST_DEFENDER)
    @NotNull
    public final TrustDefenderMobile provideTrustDefenderMobile() {
        return new TrustDefenderMobile();
    }

    @NotNull
    public final PriceCheckerApiClient providesPriceCheckerApiClient(@NotNull PriceCheckerApiClientImpl fakePriceCheckerApiClientImpl) {
        Intrinsics.checkNotNullParameter(fakePriceCheckerApiClientImpl, "fakePriceCheckerApiClientImpl");
        return fakePriceCheckerApiClientImpl;
    }
}
