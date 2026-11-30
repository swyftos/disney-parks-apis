package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.genie_day.mapper.RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import java.util.List;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGenieDayMapperModule_ParkHoppingHoursResponseToRecommenderParkHoppingMapperBindingFactory implements e<ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>>> {
    private final j<RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper> mapperProvider;
    private final RecommenderGenieDayMapperModule module;

    private RecommenderGenieDayMapperModule_ParkHoppingHoursResponseToRecommenderParkHoppingMapperBindingFactory(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper> jVar) {
        this.module = recommenderGenieDayMapperModule;
        this.mapperProvider = jVar;
    }

    public static RecommenderGenieDayMapperModule_ParkHoppingHoursResponseToRecommenderParkHoppingMapperBindingFactory create(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, j<RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper> jVar) {
        return new RecommenderGenieDayMapperModule_ParkHoppingHoursResponseToRecommenderParkHoppingMapperBindingFactory(recommenderGenieDayMapperModule, jVar);
    }

    public static ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>> parkHoppingHoursResponseToRecommenderParkHoppingMapperBinding(RecommenderGenieDayMapperModule recommenderGenieDayMapperModule, RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper recommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper) {
        return (ModelMapper) i.e(recommenderGenieDayMapperModule.parkHoppingHoursResponseToRecommenderParkHoppingMapperBinding(recommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>> m108get() {
        return parkHoppingHoursResponseToRecommenderParkHoppingMapperBinding(this.module, (RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper) this.mapperProvider.get());
    }
}
