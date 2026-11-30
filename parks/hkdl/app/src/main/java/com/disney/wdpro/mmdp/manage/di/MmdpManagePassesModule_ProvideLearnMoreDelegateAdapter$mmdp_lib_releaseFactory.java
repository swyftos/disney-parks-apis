package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.manage.adapter.ManagePassesLearnMoreDelegateAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesModule_ProvideLearnMoreDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<ManagePassesLearnMoreDelegateAdapter> implProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideLearnMoreDelegateAdapter$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<ManagePassesLearnMoreDelegateAdapter> jVar) {
        this.module = mmdpManagePassesModule;
        this.implProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideLearnMoreDelegateAdapter$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<ManagePassesLearnMoreDelegateAdapter> jVar) {
        return new MmdpManagePassesModule_ProvideLearnMoreDelegateAdapter$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static c<?, ?> provideLearnMoreDelegateAdapter$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, ManagePassesLearnMoreDelegateAdapter managePassesLearnMoreDelegateAdapter) {
        return (c) i.e(mmdpManagePassesModule.provideLearnMoreDelegateAdapter$mmdp_lib_release(managePassesLearnMoreDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m239get() {
        return provideLearnMoreDelegateAdapter$mmdp_lib_release(this.module, (ManagePassesLearnMoreDelegateAdapter) this.implProvider.get());
    }
}
