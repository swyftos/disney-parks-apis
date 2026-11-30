package com.disney.hkdlprofile.login.viewmodels;

import com.disney.hkdlprofile.HKDLProfileConfiguration;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class AuthLoginViewModel_MembersInjector implements bl0.b<AuthLoginViewModel> {
    private final j<HKDLProfileConfiguration> hkdlProfileConfigurationProvider;

    private AuthLoginViewModel_MembersInjector(j<HKDLProfileConfiguration> jVar) {
        this.hkdlProfileConfigurationProvider = jVar;
    }

    public static bl0.b<AuthLoginViewModel> create(j<HKDLProfileConfiguration> jVar) {
        return new AuthLoginViewModel_MembersInjector(jVar);
    }

    public static void injectHkdlProfileConfiguration(AuthLoginViewModel authLoginViewModel, HKDLProfileConfiguration hKDLProfileConfiguration) {
        authLoginViewModel.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }

    public void injectMembers(AuthLoginViewModel authLoginViewModel) {
        injectHkdlProfileConfiguration(authLoginViewModel, (HKDLProfileConfiguration) this.hkdlProfileConfigurationProvider.get());
    }
}
