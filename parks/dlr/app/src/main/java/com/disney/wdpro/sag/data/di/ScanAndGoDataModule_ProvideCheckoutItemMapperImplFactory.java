package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper;
import com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideCheckoutItemMapperImplFactory implements e<CheckoutItemMapper> {
    private final j<CheckoutItemMapperImpl> checkoutItemMapperImplProvider;
    private final ScanAndGoDataModule module;

    private ScanAndGoDataModule_ProvideCheckoutItemMapperImplFactory(ScanAndGoDataModule scanAndGoDataModule, j<CheckoutItemMapperImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.checkoutItemMapperImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideCheckoutItemMapperImplFactory create(ScanAndGoDataModule scanAndGoDataModule, j<CheckoutItemMapperImpl> jVar) {
        return new ScanAndGoDataModule_ProvideCheckoutItemMapperImplFactory(scanAndGoDataModule, jVar);
    }

    public static CheckoutItemMapper provideCheckoutItemMapperImpl(ScanAndGoDataModule scanAndGoDataModule, CheckoutItemMapperImpl checkoutItemMapperImpl) {
        return (CheckoutItemMapper) i.e(scanAndGoDataModule.provideCheckoutItemMapperImpl(checkoutItemMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutItemMapper m171get() {
        return provideCheckoutItemMapperImpl(this.module, (CheckoutItemMapperImpl) this.checkoutItemMapperImplProvider.get());
    }
}
