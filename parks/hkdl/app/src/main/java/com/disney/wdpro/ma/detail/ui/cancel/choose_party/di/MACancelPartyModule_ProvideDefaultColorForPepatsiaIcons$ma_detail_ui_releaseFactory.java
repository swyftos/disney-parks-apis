package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(MACancelPartyModule mACancelPartyModule, j<Context> jVar) {
        this.module = mACancelPartyModule;
        this.contextProvider = jVar;
    }

    public static MACancelPartyModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory create(MACancelPartyModule mACancelPartyModule, j<Context> jVar) {
        return new MACancelPartyModule_ProvideDefaultColorForPepatsiaIcons$ma_detail_ui_releaseFactory(mACancelPartyModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m43get() {
        return Integer.valueOf(this.module.provideDefaultColorForPepatsiaIcons$ma_detail_ui_release((Context) this.contextProvider.get()));
    }
}
