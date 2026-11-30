package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionUiModule_ProvideOrionParkPreselectionChannel$orion_ui_releaseFactory implements tk0.e<OrionParkPreselectionChannel> {
    private final tk0.j<OrionInMemoryParkSelectionChannel> inMemoryParkSelectionChannelProvider;
    private final OrionUiModule module;

    private OrionUiModule_ProvideOrionParkPreselectionChannel$orion_ui_releaseFactory(OrionUiModule orionUiModule, tk0.j<OrionInMemoryParkSelectionChannel> jVar) {
        this.module = orionUiModule;
        this.inMemoryParkSelectionChannelProvider = jVar;
    }

    public static OrionUiModule_ProvideOrionParkPreselectionChannel$orion_ui_releaseFactory create(OrionUiModule orionUiModule, tk0.j<OrionInMemoryParkSelectionChannel> jVar) {
        return new OrionUiModule_ProvideOrionParkPreselectionChannel$orion_ui_releaseFactory(orionUiModule, jVar);
    }

    public static OrionParkPreselectionChannel provideOrionParkPreselectionChannel$orion_ui_release(OrionUiModule orionUiModule, OrionInMemoryParkSelectionChannel orionInMemoryParkSelectionChannel) {
        return (OrionParkPreselectionChannel) tk0.i.e(orionUiModule.provideOrionParkPreselectionChannel$orion_ui_release(orionInMemoryParkSelectionChannel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionParkPreselectionChannel m215get() {
        return provideOrionParkPreselectionChannel$orion_ui_release(this.module, (OrionInMemoryParkSelectionChannel) this.inMemoryParkSelectionChannelProvider.get());
    }
}
