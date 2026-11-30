package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasUiModule_ProvideConfigDocumentIdSlug$ma_das_ui_releaseFactory implements e<String> {
    private final j<DasDestination> destinationProvider;
    private final DasUiModule module;

    private DasUiModule_ProvideConfigDocumentIdSlug$ma_das_ui_releaseFactory(DasUiModule dasUiModule, j<DasDestination> jVar) {
        this.module = dasUiModule;
        this.destinationProvider = jVar;
    }

    public static DasUiModule_ProvideConfigDocumentIdSlug$ma_das_ui_releaseFactory create(DasUiModule dasUiModule, j<DasDestination> jVar) {
        return new DasUiModule_ProvideConfigDocumentIdSlug$ma_das_ui_releaseFactory(dasUiModule, jVar);
    }

    public static String provideConfigDocumentIdSlug$ma_das_ui_release(DasUiModule dasUiModule, DasDestination dasDestination) {
        return (String) i.e(dasUiModule.provideConfigDocumentIdSlug$ma_das_ui_release(dasDestination));
    }

    public String get() {
        return provideConfigDocumentIdSlug$ma_das_ui_release(this.module, (DasDestination) this.destinationProvider.get());
    }
}
