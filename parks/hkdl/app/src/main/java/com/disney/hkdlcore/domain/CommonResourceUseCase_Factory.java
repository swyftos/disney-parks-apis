package com.disney.hkdlcore.domain;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommonResourceUseCase_Factory implements e<CommonResourceUseCase> {
    private final j<NetworkManager> networkManagerProvider;

    private CommonResourceUseCase_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static CommonResourceUseCase_Factory create(j<NetworkManager> jVar) {
        return new CommonResourceUseCase_Factory(jVar);
    }

    public static CommonResourceUseCase newInstance(NetworkManager networkManager) {
        return new CommonResourceUseCase(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonResourceUseCase m323get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
