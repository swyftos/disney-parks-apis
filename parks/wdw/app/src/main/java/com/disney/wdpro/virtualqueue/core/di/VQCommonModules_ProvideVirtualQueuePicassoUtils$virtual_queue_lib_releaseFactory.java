package com.disney.wdpro.virtualqueue.core.di;

import android.content.Context;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class VQCommonModules_ProvideVirtualQueuePicassoUtils$virtual_queue_lib_releaseFactory implements jm0.e<PicassoUtils> {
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
    public PicassoUtils m12get() {
        return provideVirtualQueuePicassoUtils$virtual_queue_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
