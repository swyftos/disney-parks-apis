package com.disney.wdpro.ma.orion.ui.experiences.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardLocalTimeProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipBoardLocalTimeProviderModule_ProvideTipBoardLocalTimeProvider$orion_ui_releaseFactory implements e<OrionTipBoardLocalTimeProvider> {
    private final OrionTipBoardLocalTimeProviderModule module;
    private final j<x> timeProvider;

    private OrionTipBoardLocalTimeProviderModule_ProvideTipBoardLocalTimeProvider$orion_ui_releaseFactory(OrionTipBoardLocalTimeProviderModule orionTipBoardLocalTimeProviderModule, j<x> jVar) {
        this.module = orionTipBoardLocalTimeProviderModule;
        this.timeProvider = jVar;
    }

    public static OrionTipBoardLocalTimeProviderModule_ProvideTipBoardLocalTimeProvider$orion_ui_releaseFactory create(OrionTipBoardLocalTimeProviderModule orionTipBoardLocalTimeProviderModule, j<x> jVar) {
        return new OrionTipBoardLocalTimeProviderModule_ProvideTipBoardLocalTimeProvider$orion_ui_releaseFactory(orionTipBoardLocalTimeProviderModule, jVar);
    }

    public static OrionTipBoardLocalTimeProvider provideTipBoardLocalTimeProvider$orion_ui_release(OrionTipBoardLocalTimeProviderModule orionTipBoardLocalTimeProviderModule, x xVar) {
        return (OrionTipBoardLocalTimeProvider) i.e(orionTipBoardLocalTimeProviderModule.provideTipBoardLocalTimeProvider$orion_ui_release(xVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardLocalTimeProvider m284get() {
        return provideTipBoardLocalTimeProvider$orion_ui_release(this.module, (x) this.timeProvider.get());
    }
}
