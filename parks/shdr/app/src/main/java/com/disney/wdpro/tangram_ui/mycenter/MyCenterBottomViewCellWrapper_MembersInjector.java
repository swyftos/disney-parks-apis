package com.disney.wdpro.tangram_ui.mycenter;

import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class MyCenterBottomViewCellWrapper_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AppConfiguration> appConfigProvider;

    public MyCenterBottomViewCellWrapper_MembersInjector(Provider<ACPUtils> provider, Provider<AppConfiguration> provider2) {
        this.acpUtilsProvider = provider;
        this.appConfigProvider = provider2;
    }

    public static MembersInjector create(Provider<ACPUtils> provider, Provider<AppConfiguration> provider2) {
        return new MyCenterBottomViewCellWrapper_MembersInjector(provider, provider2);
    }

    public static void injectAcpUtils(MyCenterBottomViewCellWrapper myCenterBottomViewCellWrapper, ACPUtils aCPUtils) {
        myCenterBottomViewCellWrapper.acpUtils = aCPUtils;
    }

    public static void injectAppConfig(MyCenterBottomViewCellWrapper myCenterBottomViewCellWrapper, AppConfiguration appConfiguration) {
        myCenterBottomViewCellWrapper.appConfig = appConfiguration;
    }

    public void injectMembers(MyCenterBottomViewCellWrapper myCenterBottomViewCellWrapper) {
        injectAcpUtils(myCenterBottomViewCellWrapper, this.acpUtilsProvider.get());
        injectAppConfig(myCenterBottomViewCellWrapper, this.appConfigProvider.get());
    }
}
