package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.manage.adapter.NoPassesDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideGenericDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<NoPassesDelegateAdapter> implProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideGenericDelegateAdapter$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<NoPassesDelegateAdapter> jVar) {
        this.module = mmdpManagePassesModule;
        this.implProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideGenericDelegateAdapter$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<NoPassesDelegateAdapter> jVar) {
        return new MmdpManagePassesModule_ProvideGenericDelegateAdapter$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static c<?, ?> provideGenericDelegateAdapter$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, NoPassesDelegateAdapter noPassesDelegateAdapter) {
        return (c) i.e(mmdpManagePassesModule.provideGenericDelegateAdapter$mmdp_lib_release(noPassesDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m235get() {
        return provideGenericDelegateAdapter$mmdp_lib_release(this.module, (NoPassesDelegateAdapter) this.implProvider.get());
    }
}
