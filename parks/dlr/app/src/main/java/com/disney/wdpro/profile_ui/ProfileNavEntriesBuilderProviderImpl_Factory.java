package com.disney.wdpro.profile_ui;

import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileNavEntriesBuilderProviderImpl_Factory implements e<ProfileNavEntriesBuilderProviderImpl> {
    private final j<ProfilePluginProvider> profilePluginProvider;

    private ProfileNavEntriesBuilderProviderImpl_Factory(j<ProfilePluginProvider> jVar) {
        this.profilePluginProvider = jVar;
    }

    public static ProfileNavEntriesBuilderProviderImpl_Factory create(j<ProfilePluginProvider> jVar) {
        return new ProfileNavEntriesBuilderProviderImpl_Factory(jVar);
    }

    public static ProfileNavEntriesBuilderProviderImpl newInstance(ProfilePluginProvider profilePluginProvider) {
        return new ProfileNavEntriesBuilderProviderImpl(profilePluginProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileNavEntriesBuilderProviderImpl m486get() {
        return newInstance((ProfilePluginProvider) this.profilePluginProvider.get());
    }
}
