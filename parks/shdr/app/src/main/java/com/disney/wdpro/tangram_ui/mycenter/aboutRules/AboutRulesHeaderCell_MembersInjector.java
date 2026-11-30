package com.disney.wdpro.tangram_ui.mycenter.aboutRules;

import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.tangram.SettingsPageProvider;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class AboutRulesHeaderCell_MembersInjector implements MembersInjector {
    private final Provider<AppConfiguration> appConfigProvider;
    private final Provider<SettingsPageProvider> settingsPageProvider;

    public AboutRulesHeaderCell_MembersInjector(Provider<AppConfiguration> provider, Provider<SettingsPageProvider> provider2) {
        this.appConfigProvider = provider;
        this.settingsPageProvider = provider2;
    }

    public static MembersInjector create(Provider<AppConfiguration> provider, Provider<SettingsPageProvider> provider2) {
        return new AboutRulesHeaderCell_MembersInjector(provider, provider2);
    }

    public static void injectAppConfig(AboutRulesHeaderCell aboutRulesHeaderCell, AppConfiguration appConfiguration) {
        aboutRulesHeaderCell.appConfig = appConfiguration;
    }

    public static void injectSettingsPageProvider(AboutRulesHeaderCell aboutRulesHeaderCell, SettingsPageProvider settingsPageProvider) {
        aboutRulesHeaderCell.settingsPageProvider = settingsPageProvider;
    }

    public void injectMembers(AboutRulesHeaderCell aboutRulesHeaderCell) {
        injectAppConfig(aboutRulesHeaderCell, this.appConfigProvider.get());
        injectSettingsPageProvider(aboutRulesHeaderCell, this.settingsPageProvider.get());
    }
}
