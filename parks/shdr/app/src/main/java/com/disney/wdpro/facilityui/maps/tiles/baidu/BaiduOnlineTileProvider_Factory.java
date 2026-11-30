package com.disney.wdpro.facilityui.maps.tiles.baidu;

import com.disney.wdpro.facilityui.maps.MapConfiguration;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaiduOnlineTileProvider_Factory implements Factory {
    private final Provider<MapConfiguration> mapConfigurationProvider;

    public BaiduOnlineTileProvider_Factory(Provider<MapConfiguration> provider) {
        this.mapConfigurationProvider = provider;
    }

    public static BaiduOnlineTileProvider_Factory create(Provider<MapConfiguration> provider) {
        return new BaiduOnlineTileProvider_Factory(provider);
    }

    public static BaiduOnlineTileProvider newBaiduOnlineTileProvider(MapConfiguration mapConfiguration) {
        return new BaiduOnlineTileProvider(mapConfiguration);
    }

    public static BaiduOnlineTileProvider provideInstance(Provider<MapConfiguration> provider) {
        return new BaiduOnlineTileProvider(provider.get());
    }

    @Override // javax.inject.Provider
    public BaiduOnlineTileProvider get() {
        return provideInstance(this.mapConfigurationProvider);
    }
}
