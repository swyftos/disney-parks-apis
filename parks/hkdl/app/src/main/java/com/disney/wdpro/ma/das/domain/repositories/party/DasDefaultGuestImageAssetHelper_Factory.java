package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.commons.n;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDefaultGuestImageAssetHelper_Factory implements e<DasDefaultGuestImageAssetHelper> {
    private final j<ov.a> avatarApiClientProvider;
    private final j<n> parkAppConfigurationProvider;

    private DasDefaultGuestImageAssetHelper_Factory(j<ov.a> jVar, j<n> jVar2) {
        this.avatarApiClientProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static DasDefaultGuestImageAssetHelper_Factory create(j<ov.a> jVar, j<n> jVar2) {
        return new DasDefaultGuestImageAssetHelper_Factory(jVar, jVar2);
    }

    public static DasDefaultGuestImageAssetHelper newInstance(ov.a aVar, n nVar) {
        return new DasDefaultGuestImageAssetHelper(aVar, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDefaultGuestImageAssetHelper m28get() {
        return newInstance((ov.a) this.avatarApiClientProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
