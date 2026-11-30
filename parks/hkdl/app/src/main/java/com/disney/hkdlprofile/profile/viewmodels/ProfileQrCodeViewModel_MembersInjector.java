package com.disney.hkdlprofile.profile.viewmodels;

import bl0.b;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ProfileQrCodeViewModel_MembersInjector implements b<ProfileQrCodeViewModel> {
    private final j<HKDLProfileConfiguration> hkdlProfileConfigurationProvider;

    private ProfileQrCodeViewModel_MembersInjector(j<HKDLProfileConfiguration> jVar) {
        this.hkdlProfileConfigurationProvider = jVar;
    }

    public static b<ProfileQrCodeViewModel> create(j<HKDLProfileConfiguration> jVar) {
        return new ProfileQrCodeViewModel_MembersInjector(jVar);
    }

    public static void injectHkdlProfileConfiguration(ProfileQrCodeViewModel profileQrCodeViewModel, HKDLProfileConfiguration hKDLProfileConfiguration) {
        profileQrCodeViewModel.hkdlProfileConfiguration = hKDLProfileConfiguration;
    }

    public void injectMembers(ProfileQrCodeViewModel profileQrCodeViewModel) {
        injectHkdlProfileConfiguration(profileQrCodeViewModel, (HKDLProfileConfiguration) this.hkdlProfileConfigurationProvider.get());
    }
}
