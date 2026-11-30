package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideRoomCheckInApiClientFactory implements e<RoomCheckInApiClient> {
    private final ResortCheckInModule module;
    private final j<ProxyFactory> proxyFactoryProvider;
    private final j<RoomCheckInApiClientImpl> roomCheckInApiClientProvider;

    private ResortCheckInModule_ProvideRoomCheckInApiClientFactory(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<RoomCheckInApiClientImpl> jVar2) {
        this.module = resortCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.roomCheckInApiClientProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideRoomCheckInApiClientFactory create(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<RoomCheckInApiClientImpl> jVar2) {
        return new ResortCheckInModule_ProvideRoomCheckInApiClientFactory(resortCheckInModule, jVar, jVar2);
    }

    public static RoomCheckInApiClient provideRoomCheckInApiClient(ResortCheckInModule resortCheckInModule, ProxyFactory proxyFactory, RoomCheckInApiClientImpl roomCheckInApiClientImpl) {
        return (RoomCheckInApiClient) i.e(resortCheckInModule.provideRoomCheckInApiClient(proxyFactory, roomCheckInApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomCheckInApiClient m128get() {
        return provideRoomCheckInApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (RoomCheckInApiClientImpl) this.roomCheckInApiClientProvider.get());
    }
}
