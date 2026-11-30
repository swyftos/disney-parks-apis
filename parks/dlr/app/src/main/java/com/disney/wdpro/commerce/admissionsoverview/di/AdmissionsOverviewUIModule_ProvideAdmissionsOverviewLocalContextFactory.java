package com.disney.wdpro.commerce.admissionsoverview.di;

import android.content.Context;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionsOverviewLocalContext;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewUIModule_ProvideAdmissionsOverviewLocalContextFactory implements e<AdmissionsOverviewLocalContext> {
    private final j<AdmissionOverviewConfiguration> apCommerceConfigurationProvider;
    private final j<Context> contextProvider;
    private final j<Gson> gsonProvider;
    private final AdmissionsOverviewUIModule module;

    private AdmissionsOverviewUIModule_ProvideAdmissionsOverviewLocalContextFactory(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<Context> jVar, j<AdmissionOverviewConfiguration> jVar2, j<Gson> jVar3) {
        this.module = admissionsOverviewUIModule;
        this.contextProvider = jVar;
        this.apCommerceConfigurationProvider = jVar2;
        this.gsonProvider = jVar3;
    }

    public static AdmissionsOverviewUIModule_ProvideAdmissionsOverviewLocalContextFactory create(AdmissionsOverviewUIModule admissionsOverviewUIModule, j<Context> jVar, j<AdmissionOverviewConfiguration> jVar2, j<Gson> jVar3) {
        return new AdmissionsOverviewUIModule_ProvideAdmissionsOverviewLocalContextFactory(admissionsOverviewUIModule, jVar, jVar2, jVar3);
    }

    public static AdmissionsOverviewLocalContext provideAdmissionsOverviewLocalContext(AdmissionsOverviewUIModule admissionsOverviewUIModule, Context context, AdmissionOverviewConfiguration admissionOverviewConfiguration, Gson gson) {
        return (AdmissionsOverviewLocalContext) i.e(admissionsOverviewUIModule.provideAdmissionsOverviewLocalContext(context, admissionOverviewConfiguration, gson));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdmissionsOverviewLocalContext m9get() {
        return provideAdmissionsOverviewLocalContext(this.module, (Context) this.contextProvider.get(), (AdmissionOverviewConfiguration) this.apCommerceConfigurationProvider.get(), (Gson) this.gsonProvider.get());
    }
}
