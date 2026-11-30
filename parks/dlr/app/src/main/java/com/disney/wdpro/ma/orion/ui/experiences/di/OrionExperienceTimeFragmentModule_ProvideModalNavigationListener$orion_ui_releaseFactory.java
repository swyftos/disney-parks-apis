package com.disney.wdpro.ma.orion.ui.experiences.di;

import com.disney.wdpro.ma.orion.ui.hub.OrionHubExperienceModalNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTimeFragmentModule_ProvideModalNavigationListener$orion_ui_releaseFactory implements e<OrionHubExperienceModalNavigationHelper> {
    private final OrionExperienceTimeFragmentModule module;

    private OrionExperienceTimeFragmentModule_ProvideModalNavigationListener$orion_ui_releaseFactory(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        this.module = orionExperienceTimeFragmentModule;
    }

    public static OrionExperienceTimeFragmentModule_ProvideModalNavigationListener$orion_ui_releaseFactory create(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return new OrionExperienceTimeFragmentModule_ProvideModalNavigationListener$orion_ui_releaseFactory(orionExperienceTimeFragmentModule);
    }

    public static OrionHubExperienceModalNavigationHelper provideModalNavigationListener$orion_ui_release(OrionExperienceTimeFragmentModule orionExperienceTimeFragmentModule) {
        return (OrionHubExperienceModalNavigationHelper) i.e(orionExperienceTimeFragmentModule.provideModalNavigationListener$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubExperienceModalNavigationHelper m280get() {
        return provideModalNavigationListener$orion_ui_release(this.module);
    }
}
