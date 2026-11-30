package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGeniePlus;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderGeniePlusStateFactory;", "", "<init>", "()V", "transformGeniePlus", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "geniePlusData", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderGeniePlusStateFactory {
    public static final int $stable = 0;

    @Inject
    public RecommenderGeniePlusStateFactory() {
    }

    @Nullable
    public final RecommenderGeniePlus transformGeniePlus(@Nullable RecommenderGenieDay.GeniePlusData geniePlusData) {
        if (geniePlusData == null || geniePlusData.getGeniePlusBannerState() == null) {
            return null;
        }
        return new RecommenderGeniePlus(geniePlusData.getGeniePlusBannerState(), geniePlusData.getGeniePlusPrice(), geniePlusData.getHasGeniePlus(), geniePlusData.getGeniePlusSalesStartTime());
    }
}
