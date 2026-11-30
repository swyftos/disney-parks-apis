package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpActivityModule_ProvidesNavigationProvider$mmdp_lib_releaseFactory implements e<ScreenNavigationHelper> {
    private final MmdpActivityModule module;

    private MmdpActivityModule_ProvidesNavigationProvider$mmdp_lib_releaseFactory(MmdpActivityModule mmdpActivityModule) {
        this.module = mmdpActivityModule;
    }

    public static MmdpActivityModule_ProvidesNavigationProvider$mmdp_lib_releaseFactory create(MmdpActivityModule mmdpActivityModule) {
        return new MmdpActivityModule_ProvidesNavigationProvider$mmdp_lib_releaseFactory(mmdpActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$mmdp_lib_release(MmdpActivityModule mmdpActivityModule) {
        return (ScreenNavigationHelper) i.e(mmdpActivityModule.providesNavigationProvider$mmdp_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m183get() {
        return providesNavigationProvider$mmdp_lib_release(this.module);
    }
}
