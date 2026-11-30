package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidator;
import com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvidesIntroNavigationValidator$orion_ui_releaseFactory implements e<OrionIntroScreenNavigationValidator> {
    private final j<OrionIntroScreenNavigationValidatorImpl> implProvider;
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvidesIntroNavigationValidator$orion_ui_releaseFactory(OrionSelectionActivityModule orionSelectionActivityModule, j<OrionIntroScreenNavigationValidatorImpl> jVar) {
        this.module = orionSelectionActivityModule;
        this.implProvider = jVar;
    }

    public static OrionSelectionActivityModule_ProvidesIntroNavigationValidator$orion_ui_releaseFactory create(OrionSelectionActivityModule orionSelectionActivityModule, j<OrionIntroScreenNavigationValidatorImpl> jVar) {
        return new OrionSelectionActivityModule_ProvidesIntroNavigationValidator$orion_ui_releaseFactory(orionSelectionActivityModule, jVar);
    }

    public static OrionIntroScreenNavigationValidator providesIntroNavigationValidator$orion_ui_release(OrionSelectionActivityModule orionSelectionActivityModule, OrionIntroScreenNavigationValidatorImpl orionIntroScreenNavigationValidatorImpl) {
        return (OrionIntroScreenNavigationValidator) i.e(orionSelectionActivityModule.providesIntroNavigationValidator$orion_ui_release(orionIntroScreenNavigationValidatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIntroScreenNavigationValidator m780get() {
        return providesIntroNavigationValidator$orion_ui_release(this.module, (OrionIntroScreenNavigationValidatorImpl) this.implProvider.get());
    }
}
