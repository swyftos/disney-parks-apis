package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideOrderMapperImplFactory implements e<OrderMapper> {
    private final ScanAndGoDataModule module;
    private final j<OrderMapperImpl> orderMapperImplProvider;

    private ScanAndGoDataModule_ProvideOrderMapperImplFactory(ScanAndGoDataModule scanAndGoDataModule, j<OrderMapperImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.orderMapperImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvideOrderMapperImplFactory create(ScanAndGoDataModule scanAndGoDataModule, j<OrderMapperImpl> jVar) {
        return new ScanAndGoDataModule_ProvideOrderMapperImplFactory(scanAndGoDataModule, jVar);
    }

    public static OrderMapper provideOrderMapperImpl(ScanAndGoDataModule scanAndGoDataModule, OrderMapperImpl orderMapperImpl) {
        return (OrderMapper) i.e(scanAndGoDataModule.provideOrderMapperImpl(orderMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderMapper m173get() {
        return provideOrderMapperImpl(this.module, (OrderMapperImpl) this.orderMapperImplProvider.get());
    }
}
