package com.disney.wdpro.park.tangram.widget.mycenter;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyCenterHeaderCell_MembersInjector implements MembersInjector {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<LoginAccountManager> loginAccountManagerProvider;

    public MyCenterHeaderCell_MembersInjector(Provider<AuthenticationManager> provider, Provider<LoginAccountManager> provider2) {
        this.authenticationManagerProvider = provider;
        this.loginAccountManagerProvider = provider2;
    }

    public static MembersInjector create(Provider<AuthenticationManager> provider, Provider<LoginAccountManager> provider2) {
        return new MyCenterHeaderCell_MembersInjector(provider, provider2);
    }

    public static void injectAuthenticationManager(MyCenterHeaderCell myCenterHeaderCell, AuthenticationManager authenticationManager) {
        myCenterHeaderCell.authenticationManager = authenticationManager;
    }

    public static void injectLoginAccountManager(MyCenterHeaderCell myCenterHeaderCell, LoginAccountManager loginAccountManager) {
        myCenterHeaderCell.loginAccountManager = loginAccountManager;
    }

    public void injectMembers(MyCenterHeaderCell myCenterHeaderCell) {
        injectAuthenticationManager(myCenterHeaderCell, this.authenticationManagerProvider.get());
        injectLoginAccountManager(myCenterHeaderCell, this.loginAccountManagerProvider.get());
    }
}
