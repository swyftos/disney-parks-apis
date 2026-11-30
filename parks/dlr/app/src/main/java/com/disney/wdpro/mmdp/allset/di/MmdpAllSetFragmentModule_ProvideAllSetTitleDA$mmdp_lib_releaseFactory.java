package com.disney.wdpro.mmdp.allset.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.TitleDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAllSetFragmentModule_ProvideAllSetTitleDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<TitleDelegateAdapter> mmdpTitleDelegateAdapterProvider;
    private final MmdpAllSetFragmentModule module;

    private MmdpAllSetFragmentModule_ProvideAllSetTitleDA$mmdp_lib_releaseFactory(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<TitleDelegateAdapter> jVar) {
        this.module = mmdpAllSetFragmentModule;
        this.mmdpTitleDelegateAdapterProvider = jVar;
    }

    public static MmdpAllSetFragmentModule_ProvideAllSetTitleDA$mmdp_lib_releaseFactory create(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, j<TitleDelegateAdapter> jVar) {
        return new MmdpAllSetFragmentModule_ProvideAllSetTitleDA$mmdp_lib_releaseFactory(mmdpAllSetFragmentModule, jVar);
    }

    public static c<?, ?> provideAllSetTitleDA$mmdp_lib_release(MmdpAllSetFragmentModule mmdpAllSetFragmentModule, TitleDelegateAdapter titleDelegateAdapter) {
        return (c) i.e(mmdpAllSetFragmentModule.provideAllSetTitleDA$mmdp_lib_release(titleDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m4get() {
        return provideAllSetTitleDA$mmdp_lib_release(this.module, (TitleDelegateAdapter) this.mmdpTitleDelegateAdapterProvider.get());
    }
}
