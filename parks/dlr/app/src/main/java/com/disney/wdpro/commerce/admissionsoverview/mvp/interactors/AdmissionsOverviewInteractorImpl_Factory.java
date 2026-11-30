package com.disney.wdpro.commerce.admissionsoverview.mvp.interactors;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClient;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class AdmissionsOverviewInteractorImpl_Factory implements e<AdmissionsOverviewInteractorImpl> {
    private final j<AdmissionOverviewConfiguration> admissionOverviewConfigurationProvider;
    private final j<f> authenticationManagerProvider;
    private final j<CMSApiClient> cmsApiClientProvider;
    private final j<x> timeProvider;
    private final j<UserApiClient> userApiClientProvider;

    private AdmissionsOverviewInteractorImpl_Factory(j<CMSApiClient> jVar, j<AdmissionOverviewConfiguration> jVar2, j<UserApiClient> jVar3, j<f> jVar4, j<x> jVar5) {
        this.cmsApiClientProvider = jVar;
        this.admissionOverviewConfigurationProvider = jVar2;
        this.userApiClientProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static AdmissionsOverviewInteractorImpl_Factory create(j<CMSApiClient> jVar, j<AdmissionOverviewConfiguration> jVar2, j<UserApiClient> jVar3, j<f> jVar4, j<x> jVar5) {
        return new AdmissionsOverviewInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static AdmissionsOverviewInteractorImpl newInstance(CMSApiClient cMSApiClient, AdmissionOverviewConfiguration admissionOverviewConfiguration, UserApiClient userApiClient, f fVar, x xVar) {
        return new AdmissionsOverviewInteractorImpl(cMSApiClient, admissionOverviewConfiguration, userApiClient, fVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdmissionsOverviewInteractorImpl m13get() {
        return newInstance((CMSApiClient) this.cmsApiClientProvider.get(), (AdmissionOverviewConfiguration) this.admissionOverviewConfigurationProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
