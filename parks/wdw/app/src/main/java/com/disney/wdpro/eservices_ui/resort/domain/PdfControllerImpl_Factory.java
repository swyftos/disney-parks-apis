package com.disney.wdpro.eservices_ui.resort.domain;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfControllerImpl_Factory implements e<PdfControllerImpl> {
    private final j<Context> contextProvider;
    private final j<Executor> executorProvider;

    private PdfControllerImpl_Factory(j<Context> jVar, j<Executor> jVar2) {
        this.contextProvider = jVar;
        this.executorProvider = jVar2;
    }

    public static PdfControllerImpl_Factory create(j<Context> jVar, j<Executor> jVar2) {
        return new PdfControllerImpl_Factory(jVar, jVar2);
    }

    public static PdfControllerImpl newInstance(Context context, Executor executor) {
        return new PdfControllerImpl(context, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PdfControllerImpl m331get() {
        return newInstance((Context) this.contextProvider.get(), (Executor) this.executorProvider.get());
    }
}
