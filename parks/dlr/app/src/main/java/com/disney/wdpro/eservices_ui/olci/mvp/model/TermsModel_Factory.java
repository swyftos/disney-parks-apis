package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.eservices_ui.olci.utils.ParsingUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class TermsModel_Factory implements e<TermsModel> {
    private final j<ParsingUtils> parsingUtilsProvider;

    private TermsModel_Factory(j<ParsingUtils> jVar) {
        this.parsingUtilsProvider = jVar;
    }

    public static TermsModel_Factory create(j<ParsingUtils> jVar) {
        return new TermsModel_Factory(jVar);
    }

    public static TermsModel newInstance(ParsingUtils parsingUtils) {
        return new TermsModel(parsingUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TermsModel m258get() {
        return newInstance((ParsingUtils) this.parsingUtilsProvider.get());
    }
}
