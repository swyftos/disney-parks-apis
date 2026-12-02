package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class DclAtHomeModule_ProvideProfileConfigurationFactory implements Factory<ProfileConfiguration> {
    public static ProfileConfiguration provideProfileConfiguration(DclAtHomeModule instance) {
        return (ProfileConfiguration) Preconditions.checkNotNullFromProvides(instance.getProfileConfiguration());
    }
}
