package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory implements e<OrionGuestViewTypeConfigProvider> {
    private final OrionReviewSelectionModule module;
    private final j<DefaultOrionGuestViewTypeConfigProvider> viewTypeConfigProvider;

    private OrionReviewSelectionModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        this.module = orionReviewSelectionModule;
        this.viewTypeConfigProvider = jVar;
    }

    public static OrionReviewSelectionModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        return new OrionReviewSelectionModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(orionReviewSelectionModule, jVar);
    }

    public static OrionGuestViewTypeConfigProvider provideOrionViewTypeConfigProvider$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, DefaultOrionGuestViewTypeConfigProvider defaultOrionGuestViewTypeConfigProvider) {
        return (OrionGuestViewTypeConfigProvider) i.e(orionReviewSelectionModule.provideOrionViewTypeConfigProvider$orion_ui_release(defaultOrionGuestViewTypeConfigProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestViewTypeConfigProvider m912get() {
        return provideOrionViewTypeConfigProvider$orion_ui_release(this.module, (DefaultOrionGuestViewTypeConfigProvider) this.viewTypeConfigProvider.get());
    }
}
