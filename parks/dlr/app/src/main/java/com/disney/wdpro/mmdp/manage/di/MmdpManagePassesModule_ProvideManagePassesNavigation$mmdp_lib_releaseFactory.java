package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesAligatorNavigationHelper;
import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesNavigationHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideManagePassesNavigation$mmdp_lib_releaseFactory implements e<MmdpManagePassesNavigationHelper> {
    private final j<MmdpManagePassesAligatorNavigationHelper> aligatorNavigationHelperProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideManagePassesNavigation$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpManagePassesAligatorNavigationHelper> jVar) {
        this.module = mmdpManagePassesModule;
        this.aligatorNavigationHelperProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideManagePassesNavigation$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpManagePassesAligatorNavigationHelper> jVar) {
        return new MmdpManagePassesModule_ProvideManagePassesNavigation$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static MmdpManagePassesNavigationHelper provideManagePassesNavigation$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, MmdpManagePassesAligatorNavigationHelper mmdpManagePassesAligatorNavigationHelper) {
        return (MmdpManagePassesNavigationHelper) i.e(mmdpManagePassesModule.provideManagePassesNavigation$mmdp_lib_release(mmdpManagePassesAligatorNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesNavigationHelper m241get() {
        return provideManagePassesNavigation$mmdp_lib_release(this.module, (MmdpManagePassesAligatorNavigationHelper) this.aligatorNavigationHelperProvider.get());
    }
}
