package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class ScanAndGoDataModule_ProvideShoppingBagMapperImplFactory implements e<SignedShoppingBagMapper> {
    private final ScanAndGoDataModule module;
    private final j<SignedShoppingBagMapperImpl> signedShoppingBagMapperImplProvider;

    private ScanAndGoDataModule_ProvideShoppingBagMapperImplFactory(ScanAndGoDataModule scanAndGoDataModule, j<SignedShoppingBagMapperImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.signedShoppingBagMapperImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideShoppingBagMapperImplFactory create(ScanAndGoDataModule scanAndGoDataModule, j<SignedShoppingBagMapperImpl> jVar) {
        return new ScanAndGoDataModule_ProvideShoppingBagMapperImplFactory(scanAndGoDataModule, jVar);
    }

    public static SignedShoppingBagMapper provideShoppingBagMapperImpl(ScanAndGoDataModule scanAndGoDataModule, SignedShoppingBagMapperImpl signedShoppingBagMapperImpl) {
        return (SignedShoppingBagMapper) i.e(scanAndGoDataModule.provideShoppingBagMapperImpl(signedShoppingBagMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SignedShoppingBagMapper m80get() {
        return provideShoppingBagMapperImpl(this.module, (SignedShoppingBagMapperImpl) this.signedShoppingBagMapperImplProvider.get());
    }
}
