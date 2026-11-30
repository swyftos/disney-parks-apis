package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.MmdpHyperionDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideHyperionButtonDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<MmdpHyperionDelegateAdapter> hyperionDelegateAdapterProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideHyperionButtonDelegateAdapter$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpHyperionDelegateAdapter> jVar) {
        this.module = mmdpManagePassesModule;
        this.hyperionDelegateAdapterProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideHyperionButtonDelegateAdapter$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpHyperionDelegateAdapter> jVar) {
        return new MmdpManagePassesModule_ProvideHyperionButtonDelegateAdapter$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static c<?, ?> provideHyperionButtonDelegateAdapter$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, MmdpHyperionDelegateAdapter mmdpHyperionDelegateAdapter) {
        return (c) i.e(mmdpManagePassesModule.provideHyperionButtonDelegateAdapter$mmdp_lib_release(mmdpHyperionDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m237get() {
        return provideHyperionButtonDelegateAdapter$mmdp_lib_release(this.module, (MmdpHyperionDelegateAdapter) this.hyperionDelegateAdapterProvider.get());
    }
}
