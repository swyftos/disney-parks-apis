package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.manager.LegalRulesService;
import com.disney.wdpro.profile_ui.model.MarketingRules;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideMarketingRulesFactory implements e<MarketingRules> {
    private final j<LegalRulesService> legalRulesServiceProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideMarketingRulesFactory(ProfileUIModule profileUIModule, j<LegalRulesService> jVar) {
        this.module = profileUIModule;
        this.legalRulesServiceProvider = jVar;
    }

    public static ProfileUIModule_ProvideMarketingRulesFactory create(ProfileUIModule profileUIModule, j<LegalRulesService> jVar) {
        return new ProfileUIModule_ProvideMarketingRulesFactory(profileUIModule, jVar);
    }

    public static MarketingRules provideMarketingRules(ProfileUIModule profileUIModule, LegalRulesService legalRulesService) {
        return (MarketingRules) i.e(profileUIModule.provideMarketingRules(legalRulesService));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MarketingRules m512get() {
        return provideMarketingRules(this.module, (LegalRulesService) this.legalRulesServiceProvider.get());
    }
}
