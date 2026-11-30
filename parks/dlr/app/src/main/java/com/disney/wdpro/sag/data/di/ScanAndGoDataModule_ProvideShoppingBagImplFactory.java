package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapper;
import com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideShoppingBagImplFactory implements e<ShoppingBagMapper> {
    private final ScanAndGoDataModule module;
    private final j<ShoppingBagMapperImpl> shoppingBagMapperImplProvider;

    private ScanAndGoDataModule_ProvideShoppingBagImplFactory(ScanAndGoDataModule scanAndGoDataModule, j<ShoppingBagMapperImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.shoppingBagMapperImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideShoppingBagImplFactory create(ScanAndGoDataModule scanAndGoDataModule, j<ShoppingBagMapperImpl> jVar) {
        return new ScanAndGoDataModule_ProvideShoppingBagImplFactory(scanAndGoDataModule, jVar);
    }

    public static ShoppingBagMapper provideShoppingBagImpl(ScanAndGoDataModule scanAndGoDataModule, ShoppingBagMapperImpl shoppingBagMapperImpl) {
        return (ShoppingBagMapper) i.e(scanAndGoDataModule.provideShoppingBagImpl(shoppingBagMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ShoppingBagMapper m178get() {
        return provideShoppingBagImpl(this.module, (ShoppingBagMapperImpl) this.shoppingBagMapperImplProvider.get());
    }
}
