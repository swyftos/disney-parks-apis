package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.OrionDiningExperienceAvailabilityResponseMapper;
import com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionTipBoardExperiencesAvailabilityRepositoryImpl_Factory implements e<OrionTipBoardExperiencesAvailabilityRepositoryImpl> {
    private final j<OrionVASTipBoardApiClient> apiClientProvider;
    private final j<AuthenticationManager> authManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionDiningExperienceAvailabilityResponseMapper> diningResponseMapperProvider;
    private final j<OrionTipBoardItineraryCacheProvider> orionItineraryCacheProvider;
    private final j<ExperienceAvailabilityResponseToOrionExperienceMapper> responseMapperProvider;

    private OrionTipBoardExperiencesAvailabilityRepositoryImpl_Factory(j<OrionVASTipBoardApiClient> jVar, j<AuthenticationManager> jVar2, j<o> jVar3, j<ExperienceAvailabilityResponseToOrionExperienceMapper> jVar4, j<OrionDiningExperienceAvailabilityResponseMapper> jVar5, j<OrionTipBoardItineraryCacheProvider> jVar6) {
        this.apiClientProvider = jVar;
        this.authManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.responseMapperProvider = jVar4;
        this.diningResponseMapperProvider = jVar5;
        this.orionItineraryCacheProvider = jVar6;
    }

    public static OrionTipBoardExperiencesAvailabilityRepositoryImpl_Factory create(j<OrionVASTipBoardApiClient> jVar, j<AuthenticationManager> jVar2, j<o> jVar3, j<ExperienceAvailabilityResponseToOrionExperienceMapper> jVar4, j<OrionDiningExperienceAvailabilityResponseMapper> jVar5, j<OrionTipBoardItineraryCacheProvider> jVar6) {
        return new OrionTipBoardExperiencesAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionTipBoardExperiencesAvailabilityRepositoryImpl newInstance(OrionVASTipBoardApiClient orionVASTipBoardApiClient, AuthenticationManager authenticationManager, o oVar, ExperienceAvailabilityResponseToOrionExperienceMapper experienceAvailabilityResponseToOrionExperienceMapper, OrionDiningExperienceAvailabilityResponseMapper orionDiningExperienceAvailabilityResponseMapper, OrionTipBoardItineraryCacheProvider orionTipBoardItineraryCacheProvider) {
        return new OrionTipBoardExperiencesAvailabilityRepositoryImpl(orionVASTipBoardApiClient, authenticationManager, oVar, experienceAvailabilityResponseToOrionExperienceMapper, orionDiningExperienceAvailabilityResponseMapper, orionTipBoardItineraryCacheProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardExperiencesAvailabilityRepositoryImpl m98get() {
        return newInstance((OrionVASTipBoardApiClient) this.apiClientProvider.get(), (AuthenticationManager) this.authManagerProvider.get(), (o) this.crashHelperProvider.get(), (ExperienceAvailabilityResponseToOrionExperienceMapper) this.responseMapperProvider.get(), (OrionDiningExperienceAvailabilityResponseMapper) this.diningResponseMapperProvider.get(), (OrionTipBoardItineraryCacheProvider) this.orionItineraryCacheProvider.get());
    }
}
