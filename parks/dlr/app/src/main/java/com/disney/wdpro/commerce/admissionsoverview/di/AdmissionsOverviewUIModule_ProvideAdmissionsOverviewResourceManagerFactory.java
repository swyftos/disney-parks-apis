package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobalRepository;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceManagerFactory implements e<AdmissionsOverviewResourceManager> {
    private final AdmissionsOverviewUIModule module;
    private final j<AdmissionsOverviewGlobalRepository> repositoryProvider;

    private AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceManagerFactory(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<AdmissionsOverviewGlobalRepository> jVar) {
        this.module = admissionsOverviewUIModule;
        this.repositoryProvider = jVar;
    }

    public static AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceManagerFactory create(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<AdmissionsOverviewGlobalRepository> jVar) {
        return new AdmissionsOverviewUIModule_ProvideAdmissionsOverviewResourceManagerFactory(admissionsOverviewUIModule, jVar);
    }

    public static AdmissionsOverviewResourceManager provideAdmissionsOverviewResourceManager(AdmissionsOverviewUIModule admissionsOverviewUIModule, AdmissionsOverviewGlobalRepository admissionsOverviewGlobalRepository) {
        return (AdmissionsOverviewResourceManager) i.e(admissionsOverviewUIModule.provideAdmissionsOverviewResourceManager(admissionsOverviewGlobalRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdmissionsOverviewResourceManager m10get() {
        return provideAdmissionsOverviewResourceManager(this.module, (AdmissionsOverviewGlobalRepository) this.repositoryProvider.get());
    }
}
