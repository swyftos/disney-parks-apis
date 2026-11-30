package com.disney.wdpro.mmdp.manage.di;

import androidx.lifecycle.u;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory implements e<u> {
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule) {
        this.module = mmdpManagePassesModule;
    }

    public static MmdpManagePassesModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule) {
        return new MmdpManagePassesModule_ProvideBannerLifecycleOwner$mmdp_lib_releaseFactory(mmdpManagePassesModule);
    }

    public static u provideBannerLifecycleOwner$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule) {
        return (u) i.e(mmdpManagePassesModule.provideBannerLifecycleOwner$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m232get() {
        return provideBannerLifecycleOwner$mmdp_lib_release(this.module);
    }
}
