package com.disney.wdpro.eservices_ui.resort.config;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.resort.domain.PdfController;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvidePdfViewerFactory implements e<PdfController> {
    private final j<Context> contextProvider;
    private final j<Executor> executorProvider;
    private final ResortDetailModule module;

    private ResortDetailModule_ProvidePdfViewerFactory(ResortDetailModule resortDetailModule, j<Context> jVar, j<Executor> jVar2) {
        this.module = resortDetailModule;
        this.contextProvider = jVar;
        this.executorProvider = jVar2;
    }

    public static ResortDetailModule_ProvidePdfViewerFactory create(ResortDetailModule resortDetailModule, j<Context> jVar, j<Executor> jVar2) {
        return new ResortDetailModule_ProvidePdfViewerFactory(resortDetailModule, jVar, jVar2);
    }

    public static PdfController providePdfViewer(ResortDetailModule resortDetailModule, Context context, Executor executor) {
        return (PdfController) i.e(resortDetailModule.providePdfViewer(context, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PdfController m297get() {
        return providePdfViewer(this.module, (Context) this.contextProvider.get(), (Executor) this.executorProvider.get());
    }
}
