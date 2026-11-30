package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory implements e<OrionGuestViewTypeConfigProvider> {
    private final OrionGeniePlusV2ReviewDetailModule module;
    private final j<DefaultOrionGuestViewTypeConfigProvider> viewTypeConfigProvider;

    private OrionGeniePlusV2ReviewDetailModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.viewTypeConfigProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static OrionGuestViewTypeConfigProvider provideOrionViewTypeConfigProvider$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, DefaultOrionGuestViewTypeConfigProvider defaultOrionGuestViewTypeConfigProvider) {
        return (OrionGuestViewTypeConfigProvider) i.e(orionGeniePlusV2ReviewDetailModule.provideOrionViewTypeConfigProvider$orion_ui_release(defaultOrionGuestViewTypeConfigProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestViewTypeConfigProvider m867get() {
        return provideOrionViewTypeConfigProvider$orion_ui_release(this.module, (DefaultOrionGuestViewTypeConfigProvider) this.viewTypeConfigProvider.get());
    }
}
