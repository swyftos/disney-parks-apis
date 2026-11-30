package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQCommonModules_ProvideVirtualQueuePicassoUtils$virtual_queue_lib_releaseFactory implements tk0.e<PicassoUtils> {
    private final j<Context> contextProvider;
    private final VQCommonModules module;

    private VQCommonModules_ProvideVirtualQueuePicassoUtils$virtual_queue_lib_releaseFactory(VQCommonModules vQCommonModules, j<Context> jVar) {
        this.module = vQCommonModules;
        this.contextProvider = jVar;
    }

    public static VQCommonModules_ProvideVirtualQueuePicassoUtils$virtual_queue_lib_releaseFactory create(VQCommonModules vQCommonModules, j<Context> jVar) {
        return new VQCommonModules_ProvideVirtualQueuePicassoUtils$virtual_queue_lib_releaseFactory(vQCommonModules, jVar);
    }

    public static PicassoUtils provideVirtualQueuePicassoUtils$virtual_queue_lib_release(VQCommonModules vQCommonModules, Context context) {
        return (PicassoUtils) i.e(vQCommonModules.provideVirtualQueuePicassoUtils$virtual_queue_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PicassoUtils m109get() {
        return provideVirtualQueuePicassoUtils$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
