package com.disney.wdpro.mmdp.learnmore.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.TitleDelegateAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLearnMoreModule_ProvideTitleDelegateAdapter$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final j<TitleDelegateAdapter> delegateProvider;
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideTitleDelegateAdapter$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<TitleDelegateAdapter> jVar) {
        this.module = mmdpLearnMoreModule;
        this.delegateProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideTitleDelegateAdapter$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<TitleDelegateAdapter> jVar) {
        return new MmdpLearnMoreModule_ProvideTitleDelegateAdapter$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static c<?, ?> provideTitleDelegateAdapter$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, TitleDelegateAdapter titleDelegateAdapter) {
        return (c) i.e(mmdpLearnMoreModule.provideTitleDelegateAdapter$mmdp_lib_release(titleDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m219get() {
        return provideTitleDelegateAdapter$mmdp_lib_release(this.module, (TitleDelegateAdapter) this.delegateProvider.get());
    }
}
