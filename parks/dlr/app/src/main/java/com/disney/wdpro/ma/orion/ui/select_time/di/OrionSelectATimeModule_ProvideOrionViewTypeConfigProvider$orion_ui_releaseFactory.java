package com.disney.wdpro.ma.orion.ui.select_time.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory implements e<OrionGuestViewTypeConfigProvider> {
    private final OrionSelectATimeModule module;
    private final j<DefaultOrionGuestViewTypeConfigProvider> viewTypeConfigProvider;

    private OrionSelectATimeModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        this.module = orionSelectATimeModule;
        this.viewTypeConfigProvider = jVar;
    }

    public static OrionSelectATimeModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        return new OrionSelectATimeModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(orionSelectATimeModule, jVar);
    }

    public static OrionGuestViewTypeConfigProvider provideOrionViewTypeConfigProvider$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule, DefaultOrionGuestViewTypeConfigProvider defaultOrionGuestViewTypeConfigProvider) {
        return (OrionGuestViewTypeConfigProvider) i.e(orionSelectATimeModule.provideOrionViewTypeConfigProvider$orion_ui_release(defaultOrionGuestViewTypeConfigProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestViewTypeConfigProvider m950get() {
        return provideOrionViewTypeConfigProvider$orion_ui_release(this.module, (DefaultOrionGuestViewTypeConfigProvider) this.viewTypeConfigProvider.get());
    }
}
