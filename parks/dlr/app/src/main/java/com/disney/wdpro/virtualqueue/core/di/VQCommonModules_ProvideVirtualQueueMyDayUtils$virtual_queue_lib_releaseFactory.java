package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import tk0.i;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQCommonModules_ProvideVirtualQueueMyDayUtils$virtual_queue_lib_releaseFactory implements tk0.e<FacilityUtils> {
    private final j<Context> contextProvider;
    private final j<l> facilityRepositoryProvider;
    private final VQCommonModules module;
    private final j<n> parkAppConfigurationProvider;

    private VQCommonModules_ProvideVirtualQueueMyDayUtils$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<Context> jVar, j<n> jVar2, j<l> jVar3) {
        this.module = vQCommonModules;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static VQCommonModules_ProvideVirtualQueueMyDayUtils$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<Context> jVar, j<n> jVar2, j<l> jVar3) {
        return new VQCommonModules_ProvideVirtualQueueMyDayUtils$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2, jVar3);
    }

    public static FacilityUtils provideVirtualQueueMyDayUtils$virtual_queue_lib_release(VQCommonModules vQCommonModules, Context context, n nVar, l lVar) {
        return (FacilityUtils) i.e(vQCommonModules.provideVirtualQueueMyDayUtils$virtual_queue_lib_release(context, nVar, lVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityUtils m108get() {
        return provideVirtualQueueMyDayUtils$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get(), (n) this.parkAppConfigurationProvider.get(), (l) this.facilityRepositoryProvider.get());
    }
}
