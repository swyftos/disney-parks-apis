package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelper;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.helper.OrionBeforeWeGetStartedHelperImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamDeepLinkingModule_ProvidesOrionBeforeWeGetStartedHelper$orion_ui_releaseFactory implements jm0.e<OrionBeforeWeGetStartedHelper> {
    private final jm0.j<OrionBeforeWeGetStartedHelperImpl> implProvider;
    private final OrionPamDeepLinkingModule module;

    private OrionPamDeepLinkingModule_ProvidesOrionBeforeWeGetStartedHelper$orion_ui_releaseFactory(OrionPamDeepLinkingModule orionPamDeepLinkingModule, jm0.j<OrionBeforeWeGetStartedHelperImpl> jVar) {
        this.module = orionPamDeepLinkingModule;
        this.implProvider = jVar;
    }

    public static OrionPamDeepLinkingModule_ProvidesOrionBeforeWeGetStartedHelper$orion_ui_releaseFactory create(OrionPamDeepLinkingModule orionPamDeepLinkingModule, jm0.j<OrionBeforeWeGetStartedHelperImpl> jVar) {
        return new OrionPamDeepLinkingModule_ProvidesOrionBeforeWeGetStartedHelper$orion_ui_releaseFactory(orionPamDeepLinkingModule, jVar);
    }

    public static OrionBeforeWeGetStartedHelper providesOrionBeforeWeGetStartedHelper$orion_ui_release(OrionPamDeepLinkingModule orionPamDeepLinkingModule, OrionBeforeWeGetStartedHelperImpl orionBeforeWeGetStartedHelperImpl) {
        return (OrionBeforeWeGetStartedHelper) jm0.i.e(orionPamDeepLinkingModule.providesOrionBeforeWeGetStartedHelper$orion_ui_release(orionBeforeWeGetStartedHelperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBeforeWeGetStartedHelper m206get() {
        return providesOrionBeforeWeGetStartedHelper$orion_ui_release(this.module, (OrionBeforeWeGetStartedHelperImpl) this.implProvider.get());
    }
}
