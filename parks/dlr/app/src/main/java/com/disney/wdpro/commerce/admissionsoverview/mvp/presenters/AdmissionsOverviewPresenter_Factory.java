package com.disney.wdpro.commerce.admissionsoverview.mvp.presenters;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor;
import com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewPresenter_Factory implements e<AdmissionsOverviewPresenter> {
    private final j<AdmissionOverviewConfiguration> admissionOverviewConfigurationProvider;
    private final j<AdmissionsOverviewInteractor> admissionsOverviewInteractorProvider;
    private final j<AffiliationAuthenticationResourceProvider> affiliationAuthenticationResourceProvider;
    private final j<k> analyticsHelperProvider;
    private final j<Bus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private AdmissionsOverviewPresenter_Factory(j<Bus> jVar, j<AdmissionsOverviewInteractor> jVar2, j<AdmissionOverviewConfiguration> jVar3, j<AffiliationAuthenticationResourceProvider> jVar4, j<k> jVar5, j<RemoteConfiguration> jVar6, j<o> jVar7) {
        this.busProvider = jVar;
        this.admissionsOverviewInteractorProvider = jVar2;
        this.admissionOverviewConfigurationProvider = jVar3;
        this.affiliationAuthenticationResourceProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.remoteConfigurationProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static AdmissionsOverviewPresenter_Factory create(j<Bus> jVar, j<AdmissionsOverviewInteractor> jVar2, j<AdmissionOverviewConfiguration> jVar3, j<AffiliationAuthenticationResourceProvider> jVar4, j<k> jVar5, j<RemoteConfiguration> jVar6, j<o> jVar7) {
        return new AdmissionsOverviewPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static AdmissionsOverviewPresenter newInstance(Bus bus, AdmissionsOverviewInteractor admissionsOverviewInteractor, AdmissionOverviewConfiguration admissionOverviewConfiguration, AffiliationAuthenticationResourceProvider affiliationAuthenticationResourceProvider, k kVar, RemoteConfiguration remoteConfiguration, o oVar) {
        return new AdmissionsOverviewPresenter(bus, admissionsOverviewInteractor, admissionOverviewConfiguration, affiliationAuthenticationResourceProvider, kVar, remoteConfiguration, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdmissionsOverviewPresenter m14get() {
        return newInstance((Bus) this.busProvider.get(), (AdmissionsOverviewInteractor) this.admissionsOverviewInteractorProvider.get(), (AdmissionOverviewConfiguration) this.admissionOverviewConfigurationProvider.get(), (AffiliationAuthenticationResourceProvider) this.affiliationAuthenticationResourceProvider.get(), (k) this.analyticsHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
