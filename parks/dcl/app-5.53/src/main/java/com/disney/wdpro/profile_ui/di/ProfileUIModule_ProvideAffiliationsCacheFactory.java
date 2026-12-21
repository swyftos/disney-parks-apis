package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideAffiliationsCacheFactory implements Factory<AffiliationsCache> {
    private final Provider<Context> contextProvider;
    private final ProfileUIModule module;

    public ProfileUIModule_ProvideAffiliationsCacheFactory(ProfileUIModule profileUIModule, Provider<Context> provider) {
        this.module = profileUIModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public AffiliationsCache get() {
        return provideAffiliationsCache(this.module, this.contextProvider.get());
    }

    public static ProfileUIModule_ProvideAffiliationsCacheFactory create(ProfileUIModule profileUIModule, Provider<Context> provider) {
        return new ProfileUIModule_ProvideAffiliationsCacheFactory(profileUIModule, provider);
    }

    public static AffiliationsCache provideAffiliationsCache(ProfileUIModule profileUIModule, Context context) {
        return (AffiliationsCache) Preconditions.checkNotNullFromProvides(profileUIModule.provideAffiliationsCache(context));
    }
}
