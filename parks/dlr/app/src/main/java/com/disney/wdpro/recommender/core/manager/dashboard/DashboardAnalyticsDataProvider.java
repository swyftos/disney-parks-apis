package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardAnalyticsDataProvider;", "", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "cards", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Ljava/util/List;)V", "getVQStatus", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DashboardAnalyticsDataProvider {
    public static final int $stable = 8;

    @NotNull
    private final List<RecommenderGenieCardDataModel> cards;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    /* JADX WARN: Multi-variable type inference failed */
    public DashboardAnalyticsDataProvider(@NotNull RecommenderThemer recommenderThemer, @NotNull List<? extends RecommenderGenieCardDataModel> list) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(list, "cards");
        this.recommenderThemer = recommenderThemer;
        this.cards = list;
    }

    @Nullable
    public final String getVQStatus() {
        Object next;
        UIRecommenderItem uiRecommenderItem;
        ItineraryItem itineraryItem;
        VQTypeEnum vQTypeEnumDetermineVQTypeEnum;
        UIRecommenderItem uiRecommenderItem2;
        Iterator<T> it = this.cards.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            uiRecommenderItem2 = ((RecommenderGenieCardDataModel) next).get_uiRecommenderItem();
        } while (!StringsKt.equals(uiRecommenderItem2 != null ? uiRecommenderItem2.getItemType() : null, "VQ", true));
        RecommenderGenieCardDataModel recommenderGenieCardDataModel = (RecommenderGenieCardDataModel) next;
        if (recommenderGenieCardDataModel == null || (uiRecommenderItem = recommenderGenieCardDataModel.get_uiRecommenderItem()) == null || (itineraryItem = uiRecommenderItem.getItineraryItem()) == null || (vQTypeEnumDetermineVQTypeEnum = RecommenderItineraryUtils.INSTANCE.determineVQTypeEnum(itineraryItem)) == null) {
            return null;
        }
        return this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansVQStatusFormat, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.VQ_STATUS, vQTypeEnumDetermineVQTypeEnum)));
    }
}
