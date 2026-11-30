package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.utilities.DeviceClock;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.storage.LocalStorage;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideServerTimeHolderFactory implements e<ServerTimeHolder> {
    private final j<DeviceClock> deviceClockProvider;
    private final DIModule module;
    private final j<LocalStorage> unsecureStorageProvider;

    private DIModule_ProvideServerTimeHolderFactory(DIModule dIModule, j<DeviceClock> jVar, j<LocalStorage> jVar2) {
        this.module = dIModule;
        this.deviceClockProvider = jVar;
        this.unsecureStorageProvider = jVar2;
    }

    public static DIModule_ProvideServerTimeHolderFactory create(DIModule dIModule, j<DeviceClock> jVar, j<LocalStorage> jVar2) {
        return new DIModule_ProvideServerTimeHolderFactory(dIModule, jVar, jVar2);
    }

    public static ServerTimeHolder provideServerTimeHolder(DIModule dIModule, DeviceClock deviceClock, LocalStorage localStorage) {
        return (ServerTimeHolder) i.e(dIModule.provideServerTimeHolder(deviceClock, localStorage));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ServerTimeHolder m93get() {
        return provideServerTimeHolder(this.module, (DeviceClock) this.deviceClockProvider.get(), (LocalStorage) this.unsecureStorageProvider.get());
    }
}
