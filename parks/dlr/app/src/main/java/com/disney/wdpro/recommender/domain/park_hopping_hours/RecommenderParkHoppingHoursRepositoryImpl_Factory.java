package com.disney.wdpro.recommender.domain.park_hopping_hours;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderParkHoppingHoursRepositoryImpl_Factory implements e<RecommenderParkHoppingHoursRepositoryImpl> {
    private final j<RecommenderGenieVASServiceApi> apiProvider;
    private final j<CoroutineContext> ioContextProvider;
    private final j<ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>>> mapperProvider;

    private RecommenderParkHoppingHoursRepositoryImpl_Factory(j<RecommenderGenieVASServiceApi> jVar, j<ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>>> jVar2, j<CoroutineContext> jVar3) {
        this.apiProvider = jVar;
        this.mapperProvider = jVar2;
        this.ioContextProvider = jVar3;
    }

    public static RecommenderParkHoppingHoursRepositoryImpl_Factory create(j<RecommenderGenieVASServiceApi> jVar, j<ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>>> jVar2, j<CoroutineContext> jVar3) {
        return new RecommenderParkHoppingHoursRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderParkHoppingHoursRepositoryImpl newInstance(RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, ModelMapper<V4ParkHoppingHoursResponse, List<ParkHoppingHours>> modelMapper, CoroutineContext coroutineContext) {
        return new RecommenderParkHoppingHoursRepositoryImpl(recommenderGenieVASServiceApi, modelMapper, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderParkHoppingHoursRepositoryImpl m301get() {
        return newInstance((RecommenderGenieVASServiceApi) this.apiProvider.get(), (ModelMapper) this.mapperProvider.get(), (CoroutineContext) this.ioContextProvider.get());
    }
}
