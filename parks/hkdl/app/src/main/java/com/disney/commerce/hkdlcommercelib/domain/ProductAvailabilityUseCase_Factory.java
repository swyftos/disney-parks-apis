package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.ProductAvailabilityRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductAvailabilityUseCase_Factory implements dl0.e<ProductAvailabilityUseCase> {
    private final j<ProductAvailabilityRepository> availabilityRepositoryProvider;

    private ProductAvailabilityUseCase_Factory(j<ProductAvailabilityRepository> jVar) {
        this.availabilityRepositoryProvider = jVar;
    }

    public static ProductAvailabilityUseCase_Factory create(j<ProductAvailabilityRepository> jVar) {
        return new ProductAvailabilityUseCase_Factory(jVar);
    }

    public static ProductAvailabilityUseCase newInstance(ProductAvailabilityRepository productAvailabilityRepository) {
        return new ProductAvailabilityUseCase(productAvailabilityRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductAvailabilityUseCase m113get() {
        return newInstance((ProductAvailabilityRepository) this.availabilityRepositoryProvider.get());
    }
}
