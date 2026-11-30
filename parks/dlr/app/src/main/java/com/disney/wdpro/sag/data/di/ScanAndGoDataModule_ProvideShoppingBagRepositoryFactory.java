package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideShoppingBagRepositoryFactory implements e<ShoppingBagRepository> {
    private final ScanAndGoDataModule module;
    private final j<ShoppingBagRepositoryImpl> shoppingBagRepositoryImplProvider;

    private ScanAndGoDataModule_ProvideShoppingBagRepositoryFactory(ScanAndGoDataModule scanAndGoDataModule, j<ShoppingBagRepositoryImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.shoppingBagRepositoryImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideShoppingBagRepositoryFactory create(ScanAndGoDataModule scanAndGoDataModule, j<ShoppingBagRepositoryImpl> jVar) {
        return new ScanAndGoDataModule_ProvideShoppingBagRepositoryFactory(scanAndGoDataModule, jVar);
    }

    public static ShoppingBagRepository provideShoppingBagRepository(ScanAndGoDataModule scanAndGoDataModule, ShoppingBagRepositoryImpl shoppingBagRepositoryImpl) {
        return (ShoppingBagRepository) i.e(scanAndGoDataModule.provideShoppingBagRepository(shoppingBagRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShoppingBagRepository m180get() {
        return provideShoppingBagRepository(this.module, (ShoppingBagRepositoryImpl) this.shoppingBagRepositoryImplProvider.get());
    }
}
