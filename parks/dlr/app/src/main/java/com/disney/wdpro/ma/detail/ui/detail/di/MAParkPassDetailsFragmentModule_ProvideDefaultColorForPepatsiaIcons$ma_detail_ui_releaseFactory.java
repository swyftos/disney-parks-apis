package com.disney.wdpro.ma.detail.ui.detail.di;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAParkPassDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<Context> jVar) {
        this.module = mAParkPassDetailsFragmentModule;
        this.contextProvider = jVar;
    }

    public static MAParkPassDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule, j<Context> jVar) {
        return new MAParkPassDetailsFragmentModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(mAParkPassDetailsFragmentModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m98get() {
        return Integer.valueOf(this.module.provideDefaultColorForPepatsiaIcons$ma_detail_ui_release((Context) this.contextProvider.get()));
    }
}
