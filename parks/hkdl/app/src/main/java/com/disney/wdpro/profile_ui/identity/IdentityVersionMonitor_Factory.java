package com.disney.wdpro.profile_ui.identity;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class IdentityVersionMonitor_Factory implements e<IdentityVersionMonitor> {
    private final j<IdentityClient> identityClientProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;

    private IdentityVersionMonitor_Factory(j<IdentityClient> jVar, j<ProfileConfiguration> jVar2) {
        this.identityClientProvider = jVar;
        this.profileConfigurationProvider = jVar2;
    }

    public static IdentityVersionMonitor_Factory create(j<IdentityClient> jVar, j<ProfileConfiguration> jVar2) {
        return new IdentityVersionMonitor_Factory(jVar, jVar2);
    }

    public static IdentityVersionMonitor newInstance(IdentityClient identityClient, ProfileConfiguration profileConfiguration) {
        return new IdentityVersionMonitor(identityClient, profileConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityVersionMonitor m40get() {
        return newInstance((IdentityClient) this.identityClientProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
