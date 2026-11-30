package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAReplacementOptionsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final MAReplacementOptionsFragmentModule module;

    private MAReplacementOptionsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<Context> jVar) {
        this.module = mAReplacementOptionsFragmentModule;
        this.contextProvider = jVar;
    }

    public static MAReplacementOptionsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory create(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<Context> jVar) {
        return new MAReplacementOptionsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(mAReplacementOptionsFragmentModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m127get() {
        return Integer.valueOf(this.module.provideDefaultColorForPepatsiaIcons$ma_detail_ui_release((Context) this.contextProvider.get()));
    }
}
