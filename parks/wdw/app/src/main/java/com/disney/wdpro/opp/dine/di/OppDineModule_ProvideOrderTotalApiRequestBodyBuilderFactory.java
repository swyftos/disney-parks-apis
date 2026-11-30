package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilder;
import com.disney.wdpro.opp.dine.data.services.util.OrderTotalApiRequestBodyBuilderImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideOrderTotalApiRequestBodyBuilderFactory implements jm0.e<OrderTotalApiRequestBodyBuilder> {
    private final jm0.j<OrderTotalApiRequestBodyBuilderImpl> implProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideOrderTotalApiRequestBodyBuilderFactory(OppDineModule oppDineModule, jm0.j<OrderTotalApiRequestBodyBuilderImpl> jVar) {
        this.module = oppDineModule;
        this.implProvider = jVar;
    }

    public static OppDineModule_ProvideOrderTotalApiRequestBodyBuilderFactory create(OppDineModule oppDineModule, jm0.j<OrderTotalApiRequestBodyBuilderImpl> jVar) {
        return new OppDineModule_ProvideOrderTotalApiRequestBodyBuilderFactory(oppDineModule, jVar);
    }

    public static OrderTotalApiRequestBodyBuilder provideOrderTotalApiRequestBodyBuilder(OppDineModule oppDineModule, OrderTotalApiRequestBodyBuilderImpl orderTotalApiRequestBodyBuilderImpl) {
        return (OrderTotalApiRequestBodyBuilder) jm0.i.e(oppDineModule.provideOrderTotalApiRequestBodyBuilder(orderTotalApiRequestBodyBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrderTotalApiRequestBodyBuilder m1269get() {
        return provideOrderTotalApiRequestBodyBuilder(this.module, (OrderTotalApiRequestBodyBuilderImpl) this.implProvider.get());
    }
}
