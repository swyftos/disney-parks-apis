package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderItemMapperImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoModule_ProvideOrderItemMapperImplFactory implements tk0.e<OrderItemMapper> {
    private final ScanAndGoModule module;
    private final j<OrderItemMapperImpl> orderItemMapperImplProvider;

    private ScanAndGoModule_ProvideOrderItemMapperImplFactory(ScanAndGoModule scanAndGoModule, j<OrderItemMapperImpl> jVar) {
        this.module = scanAndGoModule;
        this.orderItemMapperImplProvider = jVar;
    }

    public static ScanAndGoModule_ProvideOrderItemMapperImplFactory create(ScanAndGoModule scanAndGoModule, j<OrderItemMapperImpl> jVar) {
        return new ScanAndGoModule_ProvideOrderItemMapperImplFactory(scanAndGoModule, jVar);
    }

    public static OrderItemMapper provideOrderItemMapperImpl(ScanAndGoModule scanAndGoModule, OrderItemMapperImpl orderItemMapperImpl) {
        return (OrderItemMapper) i.e(scanAndGoModule.provideOrderItemMapperImpl(orderItemMapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderItemMapper m236get() {
        return provideOrderItemMapperImpl(this.module, (OrderItemMapperImpl) this.orderItemMapperImplProvider.get());
    }
}
