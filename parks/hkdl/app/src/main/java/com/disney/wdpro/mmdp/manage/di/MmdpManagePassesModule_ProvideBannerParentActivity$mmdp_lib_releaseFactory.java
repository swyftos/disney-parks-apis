package com.disney.wdpro.mmdp.manage.di;

import androidx.fragment.app.r;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory implements e<r> {
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule) {
        this.module = mmdpManagePassesModule;
    }

    public static MmdpManagePassesModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule) {
        return new MmdpManagePassesModule_ProvideBannerParentActivity$mmdp_lib_releaseFactory(mmdpManagePassesModule);
    }

    public static r provideBannerParentActivity$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule) {
        return (r) i.e(mmdpManagePassesModule.provideBannerParentActivity$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m233get() {
        return provideBannerParentActivity$mmdp_lib_release(this.module);
    }
}
