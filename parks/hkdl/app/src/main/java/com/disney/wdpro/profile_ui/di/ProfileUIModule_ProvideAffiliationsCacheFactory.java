package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileUIModule_ProvideAffiliationsCacheFactory implements e<AffiliationsCache> {
    private final j<Context> contextProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideAffiliationsCacheFactory(ProfileUIModule profileUIModule, j<Context> jVar) {
        this.module = profileUIModule;
        this.contextProvider = jVar;
    }

    public static ProfileUIModule_ProvideAffiliationsCacheFactory create(ProfileUIModule profileUIModule, j<Context> jVar) {
        return new ProfileUIModule_ProvideAffiliationsCacheFactory(profileUIModule, jVar);
    }

    public static AffiliationsCache provideAffiliationsCache(ProfileUIModule profileUIModule, Context context) {
        return (AffiliationsCache) i.e(profileUIModule.provideAffiliationsCache(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationsCache m18get() {
        return provideAffiliationsCache(this.module, (Context) this.contextProvider.get());
    }
}
