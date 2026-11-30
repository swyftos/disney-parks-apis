package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionDefaultPartyExperienceInfoFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyExperienceInfoFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionExperienceInfoFactory$orion_ui_releaseFactory implements e<OrionPartyExperienceInfoFactory> {
    private final j<OrionDefaultPartyExperienceInfoFactory> experienceInfoFactoryProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionExperienceInfoFactory$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultPartyExperienceInfoFactory> jVar) {
        this.module = orionPartyFragmentCommonsModule;
        this.experienceInfoFactoryProvider = jVar;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionExperienceInfoFactory$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<OrionDefaultPartyExperienceInfoFactory> jVar) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionExperienceInfoFactory$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar);
    }

    public static OrionPartyExperienceInfoFactory provideOrionExperienceInfoFactory$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, OrionDefaultPartyExperienceInfoFactory orionDefaultPartyExperienceInfoFactory) {
        return (OrionPartyExperienceInfoFactory) i.e(orionPartyFragmentCommonsModule.provideOrionExperienceInfoFactory$orion_ui_release(orionDefaultPartyExperienceInfoFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyExperienceInfoFactory m660get() {
        return provideOrionExperienceInfoFactory$orion_ui_release(this.module, (OrionDefaultPartyExperienceInfoFactory) this.experienceInfoFactoryProvider.get());
    }
}
