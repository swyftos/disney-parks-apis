package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.DividerDelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class MmdpManagePassesModule_ProvideDividerDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<DividerDelegateAdapter> implProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideDividerDelegateAdapter$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<DividerDelegateAdapter> jVar) {
        this.module = mmdpManagePassesModule;
        this.implProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideDividerDelegateAdapter$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<DividerDelegateAdapter> jVar) {
        return new MmdpManagePassesModule_ProvideDividerDelegateAdapter$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static c<?, ?> provideDividerDelegateAdapter$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, DividerDelegateAdapter dividerDelegateAdapter) {
        return (c) i.e(mmdpManagePassesModule.provideDividerDelegateAdapter$mmdp_lib_release(dividerDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m234get() {
        return provideDividerDelegateAdapter$mmdp_lib_release(this.module, (DividerDelegateAdapter) this.implProvider.get());
    }
}
