package com.disney.wdpro.eservices_ui.resort.config;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.resort.domain.PdfController;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvidePdfMapViewModelFactory implements e<r1> {
    private final j<CommonsManager> commonsManagerProvider;
    private final ResortDetailModule module;
    private final j<PdfController> pdfControllerProvider;

    private ResortDetailModule_ProvidePdfMapViewModelFactory(ResortDetailModule resortDetailModule, j<PdfController> jVar, j<CommonsManager> jVar2) {
        this.module = resortDetailModule;
        this.pdfControllerProvider = jVar;
        this.commonsManagerProvider = jVar2;
    }

    public static ResortDetailModule_ProvidePdfMapViewModelFactory create(ResortDetailModule resortDetailModule, j<PdfController> jVar, j<CommonsManager> jVar2) {
        return new ResortDetailModule_ProvidePdfMapViewModelFactory(resortDetailModule, jVar, jVar2);
    }

    public static r1 providePdfMapViewModel(ResortDetailModule resortDetailModule, PdfController pdfController, CommonsManager commonsManager) {
        return (r1) i.e(resortDetailModule.providePdfMapViewModel(pdfController, commonsManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m296get() {
        return providePdfMapViewModel(this.module, (PdfController) this.pdfControllerProvider.get(), (CommonsManager) this.commonsManagerProvider.get());
    }
}
