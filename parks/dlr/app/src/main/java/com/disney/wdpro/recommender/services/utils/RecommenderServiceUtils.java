package com.disney.wdpro.recommender.services.utils;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/services/utils/RecommenderServiceUtils;", "", "<init>", "()V", "getParkIdNumber", "", RecommenderServiceConstants.PARK_ID, "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderServiceUtils {

    @NotNull
    public static final RecommenderServiceUtils INSTANCE = new RecommenderServiceUtils();

    private RecommenderServiceUtils() {
    }

    @Nullable
    public final String getParkIdNumber(@Nullable String parkId) {
        if (parkId != null) {
            return StringsKt.substringBefore$default(parkId, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null);
        }
        return null;
    }
}
