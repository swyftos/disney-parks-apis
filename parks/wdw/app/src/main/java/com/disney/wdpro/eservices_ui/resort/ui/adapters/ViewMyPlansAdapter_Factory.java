package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ViewMyPlansAdapterPresenter;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewMyPlansAdapter_Factory implements jm0.e<ViewMyPlansAdapter> {
    private final jm0.j<ViewMyPlansAdapterPresenter> presenterProvider;

    private ViewMyPlansAdapter_Factory(jm0.j<ViewMyPlansAdapterPresenter> jVar) {
        this.presenterProvider = jVar;
    }

    public static ViewMyPlansAdapter_Factory create(jm0.j<ViewMyPlansAdapterPresenter> jVar) {
        return new ViewMyPlansAdapter_Factory(jVar);
    }

    public static ViewMyPlansAdapter newInstance(ViewMyPlansAdapterPresenter viewMyPlansAdapterPresenter) {
        return new ViewMyPlansAdapter(viewMyPlansAdapterPresenter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewMyPlansAdapter m387get() {
        return newInstance((ViewMyPlansAdapterPresenter) this.presenterProvider.get());
    }
}
