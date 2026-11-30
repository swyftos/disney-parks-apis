package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import dl0.e;
import dl0.i;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideDeviceInfoFactory implements e<DeviceInfo> {
    private final j<WeakReference<Context>> appContextProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideDeviceInfoFactory(LocationRegionsModule locationRegionsModule, j<WeakReference<Context>> jVar) {
        this.module = locationRegionsModule;
        this.appContextProvider = jVar;
    }

    public static LocationRegionsModule_ProvideDeviceInfoFactory create(LocationRegionsModule locationRegionsModule, j<WeakReference<Context>> jVar) {
        return new LocationRegionsModule_ProvideDeviceInfoFactory(locationRegionsModule, jVar);
    }

    public static DeviceInfo provideDeviceInfo(LocationRegionsModule locationRegionsModule, WeakReference<Context> weakReference) {
        return (DeviceInfo) i.e(locationRegionsModule.provideDeviceInfo(weakReference));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceInfo m396get() {
        return provideDeviceInfo(this.module, (WeakReference) this.appContextProvider.get());
    }
}
