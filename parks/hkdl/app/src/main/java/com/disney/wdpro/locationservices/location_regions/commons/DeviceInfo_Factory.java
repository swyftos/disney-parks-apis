package com.disney.wdpro.locationservices.location_regions.commons;

import android.content.Context;
import dl0.e;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DeviceInfo_Factory implements e<DeviceInfo> {
    private final j<WeakReference<Context>> appContextProvider;

    private DeviceInfo_Factory(j<WeakReference<Context>> jVar) {
        this.appContextProvider = jVar;
    }

    public static DeviceInfo_Factory create(j<WeakReference<Context>> jVar) {
        return new DeviceInfo_Factory(jVar);
    }

    public static DeviceInfo newInstance(WeakReference<Context> weakReference) {
        return new DeviceInfo(weakReference);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceInfo m352get() {
        return newInstance((WeakReference) this.appContextProvider.get());
    }
}
