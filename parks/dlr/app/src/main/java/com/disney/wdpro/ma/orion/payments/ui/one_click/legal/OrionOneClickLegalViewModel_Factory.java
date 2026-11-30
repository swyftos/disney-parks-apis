package com.disney.wdpro.ma.orion.payments.ui.one_click.legal;

import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditionsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickLegalViewModel_Factory implements e<OrionOneClickLegalViewModel> {
    private final j<OrionOneClickTermsAndConditionsRepository> legalContentRepositoryProvider;
    private final j<OrionOneClickLegalViewItemsCreator> legalViewItemCreatorProvider;

    private OrionOneClickLegalViewModel_Factory(j<OrionOneClickLegalViewItemsCreator> jVar, j<OrionOneClickTermsAndConditionsRepository> jVar2) {
        this.legalViewItemCreatorProvider = jVar;
        this.legalContentRepositoryProvider = jVar2;
    }

    public static OrionOneClickLegalViewModel_Factory create(j<OrionOneClickLegalViewItemsCreator> jVar, j<OrionOneClickTermsAndConditionsRepository> jVar2) {
        return new OrionOneClickLegalViewModel_Factory(jVar, jVar2);
    }

    public static OrionOneClickLegalViewModel newInstance(OrionOneClickLegalViewItemsCreator orionOneClickLegalViewItemsCreator, OrionOneClickTermsAndConditionsRepository orionOneClickTermsAndConditionsRepository) {
        return new OrionOneClickLegalViewModel(orionOneClickLegalViewItemsCreator, orionOneClickTermsAndConditionsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickLegalViewModel m51get() {
        return newInstance((OrionOneClickLegalViewItemsCreator) this.legalViewItemCreatorProvider.get(), (OrionOneClickTermsAndConditionsRepository) this.legalContentRepositoryProvider.get());
    }
}
