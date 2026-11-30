package com.disney.wdpro.commerce.admissionsoverview.di;

import android.content.Context;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceProviderFactory implements e<AffiliationAuthenticationResourceProvider> {
    private final j<AdmissionsOverviewResourceManager> admissionsOverviewResourceManagerProvider;
    private final j<Context> contextProvider;
    private final AdmissionsOverviewUIModule module;

    private AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceProviderFactory(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<Context> jVar, j<AdmissionsOverviewResourceManager> jVar2) {
        this.module = admissionsOverviewUIModule;
        this.contextProvider = jVar;
        this.admissionsOverviewResourceManagerProvider = jVar2;
    }

    public static AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceProviderFactory create(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<Context> jVar, j<AdmissionsOverviewResourceManager> jVar2) {
        return new AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceProviderFactory(admissionsOverviewUIModule, jVar, jVar2);
    }

    public static AffiliationAuthenticationResourceProvider provideAdmissionsOverviewResourceProvider(AdmissionsOverviewUIModule admissionsOverviewUIModule, Context context, AdmissionsOverviewResourceManager admissionsOverviewResourceManager) {
        return (AffiliationAuthenticationResourceProvider) i.e(admissionsOverviewUIModule.provideAdmissionsOverviewResourceProvider(context, admissionsOverviewResourceManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AffiliationAuthenticationResourceProvider m11get() {
        return provideAdmissionsOverviewResourceProvider(this.module, (Context) this.contextProvider.get(), (AdmissionsOverviewResourceManager) this.admissionsOverviewResourceManagerProvider.get());
    }
}
