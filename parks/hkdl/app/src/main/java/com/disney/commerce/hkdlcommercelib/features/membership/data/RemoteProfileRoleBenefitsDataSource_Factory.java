package com.disney.commerce.hkdlcommercelib.features.membership.data;

import com.disney.hkdlcore.di.managers.NetworkManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteProfileRoleBenefitsDataSource_Factory implements e<RemoteProfileRoleBenefitsDataSource> {
    private final j<NetworkManager> networkManagerProvider;

    private RemoteProfileRoleBenefitsDataSource_Factory(j<NetworkManager> jVar) {
        this.networkManagerProvider = jVar;
    }

    public static RemoteProfileRoleBenefitsDataSource_Factory create(j<NetworkManager> jVar) {
        return new RemoteProfileRoleBenefitsDataSource_Factory(jVar);
    }

    public static RemoteProfileRoleBenefitsDataSource newInstance(NetworkManager networkManager) {
        return new RemoteProfileRoleBenefitsDataSource(networkManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteProfileRoleBenefitsDataSource m172get() {
        return newInstance((NetworkManager) this.networkManagerProvider.get());
    }
}
