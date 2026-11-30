package com.disney.shdr.geo_location;

import com.disney.shdr.geo_location.service.POIApiClient;
import com.disney.shdr.geo_location.service.POIApiClientImp;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GeoLocationModule {
    @Singleton
    protected POIApiClient providePOIApiClient(ProxyFactory proxyFactory, POIApiClientImp pOIApiClientImp) {
        return (POIApiClient) proxyFactory.createProxy(pOIApiClientImp);
    }
}
