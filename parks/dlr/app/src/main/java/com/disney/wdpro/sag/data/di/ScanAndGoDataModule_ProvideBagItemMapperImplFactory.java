package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideBagItemMapperImplFactory implements e<BagItemMapper> {
    private final j<BagItemMapperImpl> bagItemMapperProvider;
    private final ScanAndGoDataModule module;

    private ScanAndGoDataModule_ProvideBagItemMapperImplFactory(ScanAndGoDataModule scanAndGoDataModule, j<BagItemMapperImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.bagItemMapperProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideBagItemMapperImplFactory create(ScanAndGoDataModule scanAndGoDataModule, j<BagItemMapperImpl> jVar) {
        return new ScanAndGoDataModule_ProvideBagItemMapperImplFactory(scanAndGoDataModule, jVar);
    }

    public static BagItemMapper provideBagItemMapperImpl(ScanAndGoDataModule scanAndGoDataModule, BagItemMapperImpl bagItemMapperImpl) {
        return (BagItemMapper) i.e(scanAndGoDataModule.provideBagItemMapperImpl(bagItemMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BagItemMapper m170get() {
        return provideBagItemMapperImpl(this.module, (BagItemMapperImpl) this.bagItemMapperProvider.get());
    }
}
