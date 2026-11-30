package com.disney.wdpro.facialpass.di;

import com.disney.wdpro.facialpass.service.business.FacialPassApiClient;
import com.disney.wdpro.facialpass.service.business.FacialPassApiClientImpl;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.manager.FacialPassManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacialPassModule {
    @Singleton
    protected FacialPassApiClient provideFacialPassApiClient(ProxyFactory proxyFactory, FacialPassApiClientImpl facialPassApiClientImpl) {
        return (FacialPassApiClient) proxyFactory.createProxy(facialPassApiClientImpl);
    }

    @Singleton
    protected FacialPassManager provideFacialPassManager(ProxyFactory proxyFactory, FacialPassManagerImpl facialPassManagerImpl) {
        return (FacialPassManager) proxyFactory.createProxy(facialPassManagerImpl);
    }
}
