package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClient;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideRoomDetailsApiClientFactory implements e<RoomDetailsApiClient> {
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<RoomDetailsApiClientImpl> roomDetailsApiClientProvider;

    private ResortDetailModule_ProvideRoomDetailsApiClientFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<RoomDetailsApiClientImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.roomDetailsApiClientProvider = jVar2;
    }

    public static ResortDetailModule_ProvideRoomDetailsApiClientFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<RoomDetailsApiClientImpl> jVar2) {
        return new ResortDetailModule_ProvideRoomDetailsApiClientFactory(resortDetailModule, jVar, jVar2);
    }

    public static RoomDetailsApiClient provideRoomDetailsApiClient(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, RoomDetailsApiClientImpl roomDetailsApiClientImpl) {
        return (RoomDetailsApiClient) i.e(resortDetailModule.provideRoomDetailsApiClient(proxyFactory, roomDetailsApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomDetailsApiClient m308get() {
        return provideRoomDetailsApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RoomDetailsApiClientImpl) this.roomDetailsApiClientProvider.get());
    }
}
