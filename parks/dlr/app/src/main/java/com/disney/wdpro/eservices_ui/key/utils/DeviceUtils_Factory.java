package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class DeviceUtils_Factory implements e<DeviceUtils> {
    private final j<Context> contextProvider;

    private DeviceUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static DeviceUtils_Factory create(j<Context> jVar) {
        return new DeviceUtils_Factory(jVar);
    }

    public static DeviceUtils newInstance(Context context) {
        return new DeviceUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceUtils m89get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
