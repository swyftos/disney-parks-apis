package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ba implements tk0.e<RoomDetailsApiClient> {
    private final t9 module;
    private final tk0.j<ProxyFactory> proxyFactoryProvider;
    private final tk0.j<RoomDetailsApiClientImpl> roomDetailsApiClientProvider;

    private ba(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<RoomDetailsApiClientImpl> jVar2) {
        this.module = t9Var;
        this.proxyFactoryProvider = jVar;
        this.roomDetailsApiClientProvider = jVar2;
    }

    public static ba a(t9 t9Var, tk0.j<ProxyFactory> jVar, tk0.j<RoomDetailsApiClientImpl> jVar2) {
        return new ba(t9Var, jVar, jVar2);
    }

    public static RoomDetailsApiClient c(t9 t9Var, ProxyFactory proxyFactory, RoomDetailsApiClientImpl roomDetailsApiClientImpl) {
        return (RoomDetailsApiClient) tk0.i.e(t9Var.h(proxyFactory, roomDetailsApiClientImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoomDetailsApiClient get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RoomDetailsApiClientImpl) this.roomDetailsApiClientProvider.get());
    }
}
