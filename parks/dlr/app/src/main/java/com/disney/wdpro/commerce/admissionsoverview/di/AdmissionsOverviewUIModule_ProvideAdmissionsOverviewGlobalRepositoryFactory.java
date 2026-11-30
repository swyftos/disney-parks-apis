package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobalRepository;
import com.disney.wdpro.dash.couchbase.w;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewUIModule_ProvideAdmissionsOverviewGlobalRepositoryFactory implements e<AdmissionsOverviewGlobalRepository> {
    private final j<w> databaseProvider;
    private final AdmissionsOverviewUIModule module;

    private AdmissionsOverviewUIModule_ProvideAdmissionsOverviewGlobalRepositoryFactory(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<w> jVar) {
        this.module = admissionsOverviewUIModule;
        this.databaseProvider = jVar;
    }

    public static AdmissionsOverviewUIModule_ProvideAdmissionsOverviewGlobalRepositoryFactory create(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<w> jVar) {
        return new AdmissionsOverviewUIModule_ProvideAdmissionsOverviewGlobalRepositoryFactory(admissionsOverviewUIModule, jVar);
    }

    public static AdmissionsOverviewGlobalRepository provideAdmissionsOverviewGlobalRepository(AdmissionsOverviewUIModule admissionsOverviewUIModule, w wVar) {
        return (AdmissionsOverviewGlobalRepository) i.e(admissionsOverviewUIModule.provideAdmissionsOverviewGlobalRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdmissionsOverviewGlobalRepository m7get() {
        return provideAdmissionsOverviewGlobalRepository(this.module, (w) this.databaseProvider.get());
    }
}
