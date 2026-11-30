package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.manage.adapter.MmdpYourPassesSectionHeaderAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesModule_ProvideYourPassesSectionHeader$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpManagePassesModule module;
    private final j<MmdpYourPassesSectionHeaderAdapter> yourPassesSectionHeaderAdapterProvider;

    private MmdpManagePassesModule_ProvideYourPassesSectionHeader$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpYourPassesSectionHeaderAdapter> jVar) {
        this.module = mmdpManagePassesModule;
        this.yourPassesSectionHeaderAdapterProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideYourPassesSectionHeader$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpYourPassesSectionHeaderAdapter> jVar) {
        return new MmdpManagePassesModule_ProvideYourPassesSectionHeader$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static c<?, ?> provideYourPassesSectionHeader$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, MmdpYourPassesSectionHeaderAdapter mmdpYourPassesSectionHeaderAdapter) {
        return (c) i.e(mmdpManagePassesModule.provideYourPassesSectionHeader$mmdp_lib_release(mmdpYourPassesSectionHeaderAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m243get() {
        return provideYourPassesSectionHeader$mmdp_lib_release(this.module, (MmdpYourPassesSectionHeaderAdapter) this.yourPassesSectionHeaderAdapterProvider.get());
    }
}
