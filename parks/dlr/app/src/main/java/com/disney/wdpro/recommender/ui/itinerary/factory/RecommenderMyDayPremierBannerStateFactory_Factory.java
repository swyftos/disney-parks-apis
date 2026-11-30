package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.domain.usecases.RecommenderFilterGuestsFromGuestIdsUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderMyDayPremierBannerStateFactory_Factory implements e<RecommenderMyDayPremierBannerStateFactory> {
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderFilterGuestsFromGuestIdsUseCase> filterGuestsFromGuestIdsUseCaseProvider;
    private final j<RecommenderGuestIdToJamModifiableGuestsUseCase> guestIdToJamModifiableGuestsUseCaseProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<x> timeProvider;

    private RecommenderMyDayPremierBannerStateFactory_Factory(j<x> jVar, j<RecommenderThemer> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAParkAppConfiguration> jVar4, j<DateTimeUtils> jVar5, j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar6, j<o> jVar7, j<RecommenderGuestIdToJamModifiableGuestsUseCase> jVar8) {
        this.timeProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.peptasiaIconMapperProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.dateTimeUtilsProvider = jVar5;
        this.filterGuestsFromGuestIdsUseCaseProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.guestIdToJamModifiableGuestsUseCaseProvider = jVar8;
    }

    public static RecommenderMyDayPremierBannerStateFactory_Factory create(j<x> jVar, j<RecommenderThemer> jVar2, j<MAPeptasiaHexToPeptasiaIconMapper> jVar3, j<MAParkAppConfiguration> jVar4, j<DateTimeUtils> jVar5, j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar6, j<o> jVar7, j<RecommenderGuestIdToJamModifiableGuestsUseCase> jVar8) {
        return new RecommenderMyDayPremierBannerStateFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static RecommenderMyDayPremierBannerStateFactory newInstance(x xVar, RecommenderThemer recommenderThemer, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper, MAParkAppConfiguration mAParkAppConfiguration, DateTimeUtils dateTimeUtils, RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase, o oVar, RecommenderGuestIdToJamModifiableGuestsUseCase recommenderGuestIdToJamModifiableGuestsUseCase) {
        return new RecommenderMyDayPremierBannerStateFactory(xVar, recommenderThemer, mAPeptasiaHexToPeptasiaIconMapper, mAParkAppConfiguration, dateTimeUtils, recommenderFilterGuestsFromGuestIdsUseCase, oVar, recommenderGuestIdToJamModifiableGuestsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayPremierBannerStateFactory m58get() {
        return newInstance((x) this.timeProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (RecommenderFilterGuestsFromGuestIdsUseCase) this.filterGuestsFromGuestIdsUseCaseProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderGuestIdToJamModifiableGuestsUseCase) this.guestIdToJamModifiableGuestsUseCaseProvider.get());
    }
}
