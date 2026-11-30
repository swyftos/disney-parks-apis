package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.utilities.DeviceClock;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideDeviceClockFactory implements e<DeviceClock> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideDeviceClockFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideDeviceClockFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideDeviceClockFactory(dIModule, jVar);
    }

    public static DeviceClock provideDeviceClock(DIModule dIModule, Context context) {
        return (DeviceClock) i.e(dIModule.provideDeviceClock(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeviceClock m68get() {
        return provideDeviceClock(this.module, (Context) this.appContextProvider.get());
    }
}
