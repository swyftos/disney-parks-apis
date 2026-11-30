package com.disney.wdpro.ma.das.ui.di;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasAssetViewModule_ProvideDefaultPeptasiaIconColorFactory implements e<Integer> {
    private final j<Context> contextProvider;
    private final DasAssetViewModule module;

    private DasAssetViewModule_ProvideDefaultPeptasiaIconColorFactory(DasAssetViewModule dasAssetViewModule, j<Context> jVar) {
        this.module = dasAssetViewModule;
        this.contextProvider = jVar;
    }

    public static DasAssetViewModule_ProvideDefaultPeptasiaIconColorFactory create(DasAssetViewModule dasAssetViewModule, j<Context> jVar) {
        return new DasAssetViewModule_ProvideDefaultPeptasiaIconColorFactory(dasAssetViewModule, jVar);
    }

    public static int provideDefaultPeptasiaIconColor(DasAssetViewModule dasAssetViewModule, Context context) {
        return dasAssetViewModule.provideDefaultPeptasiaIconColor(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Integer m196get() {
        return Integer.valueOf(provideDefaultPeptasiaIconColor(this.module, (Context) this.contextProvider.get()));
    }
}
