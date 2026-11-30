package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionFlexModsModifyExperienceModule module;
    private final j<OrionPartyManager> partyManagerProvider;

    private OrionFlexModsModifyExperienceModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, j<OrionPartyManager> jVar) {
        this.module = orionFlexModsModifyExperienceModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionFlexModsModifyExperienceModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, j<OrionPartyManager> jVar) {
        return new OrionFlexModsModifyExperienceModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionFlexModsModifyExperienceModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionFlexModsModifyExperienceModule orionFlexModsModifyExperienceModule, OrionPartyManager orionPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionFlexModsModifyExperienceModule.providePartyManagerAccessibility$orion_ui_release(orionPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m328get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionPartyManager) this.partyManagerProvider.get());
    }
}
