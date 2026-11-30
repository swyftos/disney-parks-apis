package com.disney.wdpro.recommender.domain;

import co.a;
import co.h;
import co.i;
import co.j;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapData;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProviderImpl;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProviderListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/domain/OrionRecommenderMapProviderImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "recommenderMapProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper;", "mapDataResultMapper", "<init>", "(Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;", "mapData", "", "updateRecommenderMapFromOrion", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper;", "Lco/i;", "_mapDetailContract", "Lco/i;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionRecommenderMapProviderImpl implements OrionRecommenderMapProvider {
    public static final int $stable = 8;

    @NotNull
    private i _mapDetailContract;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionMapDataToMapDataResultMapper mapDataResultMapper;

    @NotNull
    private final RecommenderMapDetailsProvider recommenderMapProvider;

    public OrionRecommenderMapProviderImpl(@NotNull RecommenderMapDetailsProvider recommenderMapDetailsProvider, @NotNull o oVar, @NotNull OrionMapDataToMapDataResultMapper orionMapDataToMapDataResultMapper) {
        Intrinsics.checkNotNullParameter(recommenderMapDetailsProvider, "recommenderMapProvider");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionMapDataToMapDataResultMapper, "mapDataResultMapper");
        this.recommenderMapProvider = recommenderMapDetailsProvider;
        this.crashHelper = oVar;
        this.mapDataResultMapper = orionMapDataToMapDataResultMapper;
        this._mapDetailContract = new i((List) null, (j) null, (h) null, (a) null, 8, (DefaultConstructorMarker) null);
    }

    public void updateRecommenderMapFromOrion(@NotNull OrionMapData mapData) {
        Intrinsics.checkNotNullParameter(mapData, "mapData");
        i iVarInvoke = this.mapDataResultMapper.invoke(mapData);
        RecommenderMapDetailsProvider recommenderMapDetailsProvider = this.recommenderMapProvider;
        if (recommenderMapDetailsProvider instanceof RecommenderMapDetailsProviderImpl) {
            ((RecommenderMapDetailsProviderImpl) recommenderMapDetailsProvider).updateMapContract(iVarInvoke);
        }
        this.recommenderMapProvider.getMapDetailsContract(new RecommenderMapDetailsProviderListener() { // from class: com.disney.wdpro.recommender.domain.OrionRecommenderMapProviderImpl.updateRecommenderMapFromOrion.1
            @Override // com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProviderListener
            public void onChange(i detailMapContract) {
                Intrinsics.checkNotNullParameter(detailMapContract, "detailMapContract");
                OrionRecommenderMapProviderImpl.this._mapDetailContract = detailMapContract;
            }
        });
    }
}
