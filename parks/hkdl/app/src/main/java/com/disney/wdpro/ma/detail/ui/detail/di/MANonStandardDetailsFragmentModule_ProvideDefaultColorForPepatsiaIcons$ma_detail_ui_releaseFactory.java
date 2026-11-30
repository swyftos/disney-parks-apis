package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<Context> jVar) {
        this.module = mANonStandardDetailsFragmentModule;
        this.contextProvider = jVar;
    }

    public static MANonStandardDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<Context> jVar) {
        return new MANonStandardDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(mANonStandardDetailsFragmentModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m88get() {
        return Integer.valueOf(this.module.provideDefaultColorForPepatsiaIcons$ma_detail_ui_release((Context) this.contextProvider.get()));
    }
}
