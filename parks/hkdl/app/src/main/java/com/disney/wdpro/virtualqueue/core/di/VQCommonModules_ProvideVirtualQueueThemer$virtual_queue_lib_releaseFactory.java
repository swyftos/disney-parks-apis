package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCommonModules_ProvideVirtualQueueThemer$virtual_queue_lib_releaseFactory implements dl0.e<VirtualQueueThemer> {
    private final j<ep.j> cbEnvironmentProvider;
    private final j<Context> contextProvider;
    private final j<so.a> disneyLocaleProvider;
    private final VQCommonModules module;
    private final j<n> parkAppConfigurationProvider;
    private final j<VirtualQueueRepository> virtualQueueRepositoryProvider;

    private VQCommonModules_ProvideVirtualQueueThemer$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<n> jVar, j<VirtualQueueRepository> jVar2, j<ep.j> jVar3, j<so.a> jVar4, j<Context> jVar5) {
        this.module = vQCommonModules;
        this.parkAppConfigurationProvider = jVar;
        this.virtualQueueRepositoryProvider = jVar2;
        this.cbEnvironmentProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static VQCommonModules_ProvideVirtualQueueThemer$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<n> jVar, j<VirtualQueueRepository> jVar2, j<ep.j> jVar3, j<so.a> jVar4, j<Context> jVar5) {
        return new VQCommonModules_ProvideVirtualQueueThemer$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static VirtualQueueThemer provideVirtualQueueThemer$virtual_queue_lib_release(VQCommonModules vQCommonModules, n nVar, VirtualQueueRepository virtualQueueRepository, ep.j jVar, so.a aVar, Context context) {
        return (VirtualQueueThemer) i.e(vQCommonModules.provideVirtualQueueThemer$virtual_queue_lib_release(nVar, virtualQueueRepository, jVar, aVar, context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueThemer m128get() {
        return provideVirtualQueueThemer$virtual_queue_lib_release(this.module, (n) this.parkAppConfigurationProvider.get(), (VirtualQueueRepository) this.virtualQueueRepositoryProvider.get(), (ep.j) this.cbEnvironmentProvider.get(), (so.a) this.disneyLocaleProvider.get(), (Context) this.contextProvider.get());
    }
}
