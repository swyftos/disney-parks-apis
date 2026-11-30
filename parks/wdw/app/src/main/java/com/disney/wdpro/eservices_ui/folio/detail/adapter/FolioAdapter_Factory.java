package com.disney.wdpro.eservices_ui.folio.detail.adapter;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioAdapter_Factory implements e<FolioAdapter> {
    private final j<Context> contextProvider;
    private final j<FolioAdapterPresenter> folioAdapterPresenterProvider;

    private FolioAdapter_Factory(j<Context> jVar, j<FolioAdapterPresenter> jVar2) {
        this.contextProvider = jVar;
        this.folioAdapterPresenterProvider = jVar2;
    }

    public static FolioAdapter_Factory create(j<Context> jVar, j<FolioAdapterPresenter> jVar2) {
        return new FolioAdapter_Factory(jVar, jVar2);
    }

    public static FolioAdapter newInstance(Context context, FolioAdapterPresenter folioAdapterPresenter) {
        return new FolioAdapter(context, folioAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioAdapter m42get() {
        return newInstance((Context) this.contextProvider.get(), (FolioAdapterPresenter) this.folioAdapterPresenterProvider.get());
    }
}
