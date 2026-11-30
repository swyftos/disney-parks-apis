package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.legal;

import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditionsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickLegalViewModel_Factory implements e<OrionPamOneClickLegalViewModel> {
    private final j<OrionPamOneClickTermsAndConditionsRepository> legalContentRepositoryProvider;
    private final j<OrionPamOneClickLegalViewItemsCreator> legalViewItemCreatorProvider;

    private OrionPamOneClickLegalViewModel_Factory(j<OrionPamOneClickLegalViewItemsCreator> jVar, j<OrionPamOneClickTermsAndConditionsRepository> jVar2) {
        this.legalViewItemCreatorProvider = jVar;
        this.legalContentRepositoryProvider = jVar2;
    }

    public static OrionPamOneClickLegalViewModel_Factory create(j<OrionPamOneClickLegalViewItemsCreator> jVar, j<OrionPamOneClickTermsAndConditionsRepository> jVar2) {
        return new OrionPamOneClickLegalViewModel_Factory(jVar, jVar2);
    }

    public static OrionPamOneClickLegalViewModel newInstance(OrionPamOneClickLegalViewItemsCreator orionPamOneClickLegalViewItemsCreator, OrionPamOneClickTermsAndConditionsRepository orionPamOneClickTermsAndConditionsRepository) {
        return new OrionPamOneClickLegalViewModel(orionPamOneClickLegalViewItemsCreator, orionPamOneClickTermsAndConditionsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickLegalViewModel m173get() {
        return newInstance((OrionPamOneClickLegalViewItemsCreator) this.legalViewItemCreatorProvider.get(), (OrionPamOneClickTermsAndConditionsRepository) this.legalContentRepositoryProvider.get());
    }
}
