package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.BasketRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.CheckOutRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.PricesCalculateRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductBasketRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CheckOutUseCase_Factory implements dl0.e<CheckOutUseCase> {
    private final j<ProductAvailabilityUseCase> availabilityUseCaseProvider;
    private final j<BasketRepository> basketRepositoryProvider;
    private final j<CheckOutRepository> checkOutRepositoryProvider;
    private final j<ConfigProductListUseCase> configProductListUseCaseProvider;
    private final j<PricesCalculateRepository> pricesCalculateRepositoryProvider;
    private final j<ProductBasketRepository> productBasketRepositoryProvider;
    private final j<ProductBasketUseCase> productBasketUseCaseProvider;
    private final j<ProductDiscountPriceUseCase> productDiscountPriceUseCaseProvider;
    private final j<ProfileSessionUseCase> profileSessionUseCaseProvider;

    private CheckOutUseCase_Factory(j<PricesCalculateRepository> jVar, j<ProfileSessionUseCase> jVar2, j<CheckOutRepository> jVar3, j<ConfigProductListUseCase> jVar4, j<ProductBasketRepository> jVar5, j<ProductBasketUseCase> jVar6, j<ProductDiscountPriceUseCase> jVar7, j<ProductAvailabilityUseCase> jVar8, j<BasketRepository> jVar9) {
        this.pricesCalculateRepositoryProvider = jVar;
        this.profileSessionUseCaseProvider = jVar2;
        this.checkOutRepositoryProvider = jVar3;
        this.configProductListUseCaseProvider = jVar4;
        this.productBasketRepositoryProvider = jVar5;
        this.productBasketUseCaseProvider = jVar6;
        this.productDiscountPriceUseCaseProvider = jVar7;
        this.availabilityUseCaseProvider = jVar8;
        this.basketRepositoryProvider = jVar9;
    }

    public static CheckOutUseCase_Factory create(j<PricesCalculateRepository> jVar, j<ProfileSessionUseCase> jVar2, j<CheckOutRepository> jVar3, j<ConfigProductListUseCase> jVar4, j<ProductBasketRepository> jVar5, j<ProductBasketUseCase> jVar6, j<ProductDiscountPriceUseCase> jVar7, j<ProductAvailabilityUseCase> jVar8, j<BasketRepository> jVar9) {
        return new CheckOutUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static CheckOutUseCase newInstance(PricesCalculateRepository pricesCalculateRepository, ProfileSessionUseCase profileSessionUseCase, CheckOutRepository checkOutRepository, ConfigProductListUseCase configProductListUseCase, ProductBasketRepository productBasketRepository, ProductBasketUseCase productBasketUseCase, ProductDiscountPriceUseCase productDiscountPriceUseCase, ProductAvailabilityUseCase productAvailabilityUseCase, BasketRepository basketRepository) {
        return new CheckOutUseCase(pricesCalculateRepository, profileSessionUseCase, checkOutRepository, configProductListUseCase, productBasketRepository, productBasketUseCase, productDiscountPriceUseCase, productAvailabilityUseCase, basketRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckOutUseCase m105get() {
        return newInstance((PricesCalculateRepository) this.pricesCalculateRepositoryProvider.get(), (ProfileSessionUseCase) this.profileSessionUseCaseProvider.get(), (CheckOutRepository) this.checkOutRepositoryProvider.get(), (ConfigProductListUseCase) this.configProductListUseCaseProvider.get(), (ProductBasketRepository) this.productBasketRepositoryProvider.get(), (ProductBasketUseCase) this.productBasketUseCaseProvider.get(), (ProductDiscountPriceUseCase) this.productDiscountPriceUseCaseProvider.get(), (ProductAvailabilityUseCase) this.availabilityUseCaseProvider.get(), (BasketRepository) this.basketRepositoryProvider.get());
    }
}
