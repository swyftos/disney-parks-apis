package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.TermsModel;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class TermsPresenter_Factory implements jm0.e<TermsPresenter> {
    private final j<TermsModel> modelProvider;

    private TermsPresenter_Factory(j<TermsModel> jVar) {
        this.modelProvider = jVar;
    }

    public static TermsPresenter_Factory create(j<TermsModel> jVar) {
        return new TermsPresenter_Factory(jVar);
    }

    public static TermsPresenter newInstance(TermsModel termsModel) {
        return new TermsPresenter(termsModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TermsPresenter m170get() {
        return newInstance((TermsModel) this.modelProvider.get());
    }
}
