package com.disney.wdpro.park.map;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import co.o;
import com.disney.wdpro.facilityui.datasources.d0;
import com.disney.wdpro.facilityui.datasources.z;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProviderListener;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.q;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/map/i;", "Lcom/disney/wdpro/facilityui/datasources/z;", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "recommenderMapDetailsProvider", "<init>", "(Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;)V", "Lco/b;", "categoryItem", "Lro/q;", "facilityFilter", "Landroidx/lifecycle/m0;", "Lco/i;", "fetchData", "(Lco/b;Lro/q;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements z {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderMapDetailsProvider recommenderMapDetailsProvider;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/map/i$a", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProviderListener;", "Lco/i;", "detailMapContract", "", "onChange", "(Lco/i;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RecommenderMapDetailsProviderListener {
        final /* synthetic */ r0<co.i> $result;

        a(r0<co.i> r0Var) {
            this.$result = r0Var;
        }

        public void onChange(co.i detailMapContract) {
            Intrinsics.checkNotNullParameter(detailMapContract, "detailMapContract");
            this.$result.postValue(detailMapContract);
        }
    }

    @Inject
    public i(@NotNull RecommenderMapDetailsProvider recommenderMapDetailsProvider) {
        Intrinsics.checkNotNullParameter(recommenderMapDetailsProvider, "recommenderMapDetailsProvider");
        this.recommenderMapDetailsProvider = recommenderMapDetailsProvider;
    }

    public /* bridge */ boolean cleanMapPinCacheBeforeUpdate() {
        return super.cleanMapPinCacheBeforeUpdate();
    }

    @NotNull
    public /* bridge */ m0<List<co.b>> fetchCategories() {
        return super.fetchCategories();
    }

    @NotNull
    public m0<co.i> fetchData(@Nullable co.b categoryItem, @Nullable q facilityFilter) {
        r0 r0Var = new r0();
        this.recommenderMapDetailsProvider.getMapDetailsContract(new a(r0Var));
        return r0Var;
    }

    @NotNull
    public /* bridge */ m0<com.disney.wdpro.facilityui.model.finderfilter.f> fetchPersistentFilters(@NotNull co.b bVar) {
        return super.fetchPersistentFilters(bVar);
    }

    @NotNull
    public /* bridge */ m0<List<com.disney.wdpro.commons.utils.q>> fetchSelectedFilterLocationsBounds(@NotNull List<String> list) {
        return super.fetchSelectedFilterLocationsBounds(list);
    }

    @NotNull
    public /* bridge */ mo.a mapBubbleCTAStyle() {
        return super.mapBubbleCTAStyle();
    }

    public /* bridge */ void saveFilters(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        super.saveFilters(list, list2, list3);
    }

    public /* bridge */ boolean shouldDisplayShowListButton() {
        return super.shouldDisplayShowListButton();
    }

    public /* bridge */ boolean shouldTrackAnalyticsState() {
        return super.shouldTrackAnalyticsState();
    }

    @NotNull
    public /* bridge */ m0<d0> updateTravelTimeInfo(@NotNull o oVar) {
        return super.updateTravelTimeInfo(oVar);
    }
}
