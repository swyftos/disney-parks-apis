package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideOrdersRepositoryFactory implements e<OrdersRepository> {
    private final ScanAndGoDataModule module;
    private final j<OrdersRepositoryImpl> ordersRepositoryImplProvider;

    private ScanAndGoDataModule_ProvideOrdersRepositoryFactory(ScanAndGoDataModule scanAndGoDataModule, j<OrdersRepositoryImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.ordersRepositoryImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideOrdersRepositoryFactory create(ScanAndGoDataModule scanAndGoDataModule, j<OrdersRepositoryImpl> jVar) {
        return new ScanAndGoDataModule_ProvideOrdersRepositoryFactory(scanAndGoDataModule, jVar);
    }

    public static OrdersRepository provideOrdersRepository(ScanAndGoDataModule scanAndGoDataModule, OrdersRepositoryImpl ordersRepositoryImpl) {
        return (OrdersRepository) i.e(scanAndGoDataModule.provideOrdersRepository(ordersRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrdersRepository m174get() {
        return provideOrdersRepository(this.module, (OrdersRepositoryImpl) this.ordersRepositoryImplProvider.get());
    }
}
