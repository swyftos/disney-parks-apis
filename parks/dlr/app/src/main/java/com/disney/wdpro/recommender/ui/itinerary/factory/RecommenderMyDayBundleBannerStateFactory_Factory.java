package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetItineraryDateFromGenieDayUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderGetFacilityParkIDFromProductContentIdUseCase;
import com.disney.wdpro.recommender.domain.usecases.RecommenderFilterGuestsFromGuestIdsUseCase;
import com.disney.wdpro.recommender.domain.usecases.RecommenderMapGuestsToAvatarListUseCase;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderReplaceTemplateInTextWithAccessibilityUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderMyDayBundleBannerStateFactory_Factory implements e<RecommenderMyDayBundleBannerStateFactory> {
    private final j<o> crashHelperProvider;
    private final j<IDateTimeUtils> dateTimeUtilsProvider;
    private final j<RecommenderFilterGuestsFromGuestIdsUseCase> filterGuestsFromGuestIdsUseCaseProvider;
    private final j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> getFacilityParkIDFromProductContentIdUseCaseProvider;
    private final j<RecommenderGetItineraryDateFromGenieDayUseCase> getItineraryDateFromGenieDayUseCaseProvider;
    private final j<RecommenderGuestIdToJamModifiableGuestsUseCase> guestIdToJamModifiableGuestsUseCaseProvider;
    private final j<MAFacilityRepository> maFacilityRepositoryProvider;
    private final j<RecommenderMapGuestsToAvatarListUseCase> mapGuestsToAvatarListUseCaseProvider;
    private final j<MAPeptasiaHexToPeptasiaIconMapper> peptasiaIconMapperProvider;
    private final j<RecommenderThemer> recommenderThemerProvider;
    private final j<RecommenderReplaceTemplateInTextWithAccessibilityUseCase> replaceTemplateTextWithAccessibilityUseCaseProvider;
    private final j<x> timeProvider;

    private RecommenderMyDayBundleBannerStateFactory_Factory(j<MAFacilityRepository> jVar, j<RecommenderThemer> jVar2, j<x> jVar3, j<RecommenderGetItineraryDateFromGenieDayUseCase> jVar4, j<RecommenderMapGuestsToAvatarListUseCase> jVar5, j<MAPeptasiaHexToPeptasiaIconMapper> jVar6, j<IDateTimeUtils> jVar7, j<RecommenderReplaceTemplateInTextWithAccessibilityUseCase> jVar8, j<o> jVar9, j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> jVar10, j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar11, j<RecommenderGuestIdToJamModifiableGuestsUseCase> jVar12) {
        this.maFacilityRepositoryProvider = jVar;
        this.recommenderThemerProvider = jVar2;
        this.timeProvider = jVar3;
        this.getItineraryDateFromGenieDayUseCaseProvider = jVar4;
        this.mapGuestsToAvatarListUseCaseProvider = jVar5;
        this.peptasiaIconMapperProvider = jVar6;
        this.dateTimeUtilsProvider = jVar7;
        this.replaceTemplateTextWithAccessibilityUseCaseProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.getFacilityParkIDFromProductContentIdUseCaseProvider = jVar10;
        this.filterGuestsFromGuestIdsUseCaseProvider = jVar11;
        this.guestIdToJamModifiableGuestsUseCaseProvider = jVar12;
    }

    public static RecommenderMyDayBundleBannerStateFactory_Factory create(j<MAFacilityRepository> jVar, j<RecommenderThemer> jVar2, j<x> jVar3, j<RecommenderGetItineraryDateFromGenieDayUseCase> jVar4, j<RecommenderMapGuestsToAvatarListUseCase> jVar5, j<MAPeptasiaHexToPeptasiaIconMapper> jVar6, j<IDateTimeUtils> jVar7, j<RecommenderReplaceTemplateInTextWithAccessibilityUseCase> jVar8, j<o> jVar9, j<RecommenderGetFacilityParkIDFromProductContentIdUseCase> jVar10, j<RecommenderFilterGuestsFromGuestIdsUseCase> jVar11, j<RecommenderGuestIdToJamModifiableGuestsUseCase> jVar12) {
        return new RecommenderMyDayBundleBannerStateFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static RecommenderMyDayBundleBannerStateFactory newInstance(MAFacilityRepository mAFacilityRepository, RecommenderThemer recommenderThemer, x xVar, RecommenderGetItineraryDateFromGenieDayUseCase recommenderGetItineraryDateFromGenieDayUseCase, RecommenderMapGuestsToAvatarListUseCase recommenderMapGuestsToAvatarListUseCase, MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper, IDateTimeUtils iDateTimeUtils, RecommenderReplaceTemplateInTextWithAccessibilityUseCase recommenderReplaceTemplateInTextWithAccessibilityUseCase, o oVar, RecommenderGetFacilityParkIDFromProductContentIdUseCase recommenderGetFacilityParkIDFromProductContentIdUseCase, RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase, RecommenderGuestIdToJamModifiableGuestsUseCase recommenderGuestIdToJamModifiableGuestsUseCase) {
        return new RecommenderMyDayBundleBannerStateFactory(mAFacilityRepository, recommenderThemer, xVar, recommenderGetItineraryDateFromGenieDayUseCase, recommenderMapGuestsToAvatarListUseCase, mAPeptasiaHexToPeptasiaIconMapper, iDateTimeUtils, recommenderReplaceTemplateInTextWithAccessibilityUseCase, oVar, recommenderGetFacilityParkIDFromProductContentIdUseCase, recommenderFilterGuestsFromGuestIdsUseCase, recommenderGuestIdToJamModifiableGuestsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderMyDayBundleBannerStateFactory m57get() {
        return newInstance((MAFacilityRepository) this.maFacilityRepositoryProvider.get(), (RecommenderThemer) this.recommenderThemerProvider.get(), (x) this.timeProvider.get(), (RecommenderGetItineraryDateFromGenieDayUseCase) this.getItineraryDateFromGenieDayUseCaseProvider.get(), (RecommenderMapGuestsToAvatarListUseCase) this.mapGuestsToAvatarListUseCaseProvider.get(), (MAPeptasiaHexToPeptasiaIconMapper) this.peptasiaIconMapperProvider.get(), (IDateTimeUtils) this.dateTimeUtilsProvider.get(), (RecommenderReplaceTemplateInTextWithAccessibilityUseCase) this.replaceTemplateTextWithAccessibilityUseCaseProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderGetFacilityParkIDFromProductContentIdUseCase) this.getFacilityParkIDFromProductContentIdUseCaseProvider.get(), (RecommenderFilterGuestsFromGuestIdsUseCase) this.filterGuestsFromGuestIdsUseCaseProvider.get(), (RecommenderGuestIdToJamModifiableGuestsUseCase) this.guestIdToJamModifiableGuestsUseCaseProvider.get());
    }
}
