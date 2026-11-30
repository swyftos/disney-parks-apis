package com.disney.wdpro.eservices_ui.resort.pdf;

import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.resort.domain.PdfController;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfMapViewModel_Factory implements e<PdfMapViewModel> {
    private final j<CommonsManager> managerProvider;
    private final j<PdfController> pdfControllerProvider;

    private PdfMapViewModel_Factory(j<PdfController> jVar, j<CommonsManager> jVar2) {
        this.pdfControllerProvider = jVar;
        this.managerProvider = jVar2;
    }

    public static PdfMapViewModel_Factory create(j<PdfController> jVar, j<CommonsManager> jVar2) {
        return new PdfMapViewModel_Factory(jVar, jVar2);
    }

    public static PdfMapViewModel newInstance(PdfController pdfController, CommonsManager commonsManager) {
        return new PdfMapViewModel(pdfController, commonsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PdfMapViewModel m348get() {
        return newInstance((PdfController) this.pdfControllerProvider.get(), (CommonsManager) this.managerProvider.get());
    }
}
