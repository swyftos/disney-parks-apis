package com.disney.wdpro.mmdp.learnmore.di;

import android.content.Context;
import com.disney.wdpro.mmdp.common.model.Size;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLearnMoreModule_ProvideSpacerWidthAndHeight$mmdp_lib_releaseFactory implements e<Size> {
    private final j<Context> contextProvider;
    private final MmdpLearnMoreModule module;

    private MmdpLearnMoreModule_ProvideSpacerWidthAndHeight$mmdp_lib_releaseFactory(MmdpLearnMoreModule mmdpLearnMoreModule, j<Context> jVar) {
        this.module = mmdpLearnMoreModule;
        this.contextProvider = jVar;
    }

    public static MmdpLearnMoreModule_ProvideSpacerWidthAndHeight$mmdp_lib_releaseFactory create(MmdpLearnMoreModule mmdpLearnMoreModule, j<Context> jVar) {
        return new MmdpLearnMoreModule_ProvideSpacerWidthAndHeight$mmdp_lib_releaseFactory(mmdpLearnMoreModule, jVar);
    }

    public static Size provideSpacerWidthAndHeight$mmdp_lib_release(MmdpLearnMoreModule mmdpLearnMoreModule, Context context) {
        return (Size) i.e(mmdpLearnMoreModule.provideSpacerWidthAndHeight$mmdp_lib_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Size m218get() {
        return provideSpacerWidthAndHeight$mmdp_lib_release(this.module, (Context) this.contextProvider.get());
    }
}
