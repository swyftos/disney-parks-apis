package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQCommonModules_ProvideVirtualQueueLinkedGuestUtils$virtual_queue_lib_releaseFactory implements tk0.e<LinkedGuestUtils> {
    private final j<Context> contextProvider;
    private final VQCommonModules module;
    private final j<n> parkAppConfigurationProvider;

    private VQCommonModules_ProvideVirtualQueueLinkedGuestUtils$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<Context> jVar, j<n> jVar2) {
        this.module = vQCommonModules;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static VQCommonModules_ProvideVirtualQueueLinkedGuestUtils$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<Context> jVar, j<n> jVar2) {
        return new VQCommonModules_ProvideVirtualQueueLinkedGuestUtils$virtual_queue_lib_releaseFactory(vQCommonModules, jVar, jVar2);
    }

    public static LinkedGuestUtils provideVirtualQueueLinkedGuestUtils$virtual_queue_lib_release(VQCommonModules vQCommonModules, Context context, n nVar) {
        return (LinkedGuestUtils) i.e(vQCommonModules.provideVirtualQueueLinkedGuestUtils$virtual_queue_lib_release(context, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkedGuestUtils m106get() {
        return provideVirtualQueueLinkedGuestUtils$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
