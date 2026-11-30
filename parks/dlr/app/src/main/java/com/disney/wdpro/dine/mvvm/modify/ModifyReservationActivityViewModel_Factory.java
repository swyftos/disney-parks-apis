package com.disney.wdpro.dine.mvvm.modify;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.facilityui.manager.n;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityViewModel_Factory implements e<ModifyReservationActivityViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<n> syncFacilityManagerProvider;

    private ModifyReservationActivityViewModel_Factory(j<n> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.syncFacilityManagerProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static ModifyReservationActivityViewModel_Factory create(j<n> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new ModifyReservationActivityViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ModifyReservationActivityViewModel newInstance(n nVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new ModifyReservationActivityViewModel(nVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyReservationActivityViewModel m289get() {
        return newInstance((n) this.syncFacilityManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
