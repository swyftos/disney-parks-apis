package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQCommonModules_ProvideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_releaseFactory implements tk0.e<QueueStateManagement> {
    private final VQCommonModules module;

    private VQCommonModules_ProvideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules) {
        this.module = vQCommonModules;
    }

    public static VQCommonModules_ProvideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules) {
        return new VQCommonModules_ProvideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_releaseFactory(vQCommonModules);
    }

    public static QueueStateManagement provideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_release(VQCommonModules vQCommonModules) {
        return (QueueStateManagement) i.e(vQCommonModules.provideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QueueStateManagement m105get() {
        return provideVirtualQueueEarlyPartyCreationMode$virtual_queue_lib_release(this.module);
    }
}
