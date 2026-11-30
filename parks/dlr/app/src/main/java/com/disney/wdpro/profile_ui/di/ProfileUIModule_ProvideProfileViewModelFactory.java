package com.disney.wdpro.profile_ui.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideProfileViewModelFactory implements e<r1> {
    private final j<IdentityManager> identityManagerProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideProfileViewModelFactory(ProfileUIModule profileUIModule, j<IdentityManager> jVar) {
        this.module = profileUIModule;
        this.identityManagerProvider = jVar;
    }

    public static ProfileUIModule_ProvideProfileViewModelFactory create(ProfileUIModule profileUIModule, j<IdentityManager> jVar) {
        return new ProfileUIModule_ProvideProfileViewModelFactory(profileUIModule, jVar);
    }

    public static r1 provideProfileViewModel(ProfileUIModule profileUIModule, IdentityManager identityManager) {
        return (r1) i.e(profileUIModule.provideProfileViewModel(identityManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m518get() {
        return provideProfileViewModel(this.module, (IdentityManager) this.identityManagerProvider.get());
    }
}
