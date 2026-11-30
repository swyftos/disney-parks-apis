package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.model.DefaultAvatarSorter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvidesAvatarSorterFactory implements e<AvatarSorter> {
    private final ProfileUIModule module;
    private final j<DefaultAvatarSorter> sorterProvider;

    private ProfileUIModule_ProvidesAvatarSorterFactory(ProfileUIModule profileUIModule, j<DefaultAvatarSorter> jVar) {
        this.module = profileUIModule;
        this.sorterProvider = jVar;
    }

    public static ProfileUIModule_ProvidesAvatarSorterFactory create(ProfileUIModule profileUIModule, j<DefaultAvatarSorter> jVar) {
        return new ProfileUIModule_ProvidesAvatarSorterFactory(profileUIModule, jVar);
    }

    public static AvatarSorter providesAvatarSorter(ProfileUIModule profileUIModule, DefaultAvatarSorter defaultAvatarSorter) {
        return (AvatarSorter) i.e(profileUIModule.providesAvatarSorter(defaultAvatarSorter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarSorter m523get() {
        return providesAvatarSorter(this.module, (DefaultAvatarSorter) this.sorterProvider.get());
    }
}
