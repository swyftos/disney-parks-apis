package com.disney.wdpro.recommender.services;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "", "getRecommenderServiceUrl", "", "getRecommenderGenieVasServiceUrl", "getVirtualQueueServiceUrl", "getResortClaimUrl", "getResortSummaryListUrl", "getResortDetailsUrl", "getResortCheckInUrl", "getResortCheckOutUrl", "getResortChargeBarcodeUrl", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderEnvironment {
    @NotNull
    String getRecommenderGenieVasServiceUrl();

    @NotNull
    String getRecommenderServiceUrl();

    @Nullable
    String getResortChargeBarcodeUrl();

    @Nullable
    String getResortCheckInUrl();

    @Nullable
    String getResortCheckOutUrl();

    @Nullable
    String getResortClaimUrl();

    @Nullable
    String getResortDetailsUrl();

    @Nullable
    String getResortSummaryListUrl();

    @NotNull
    String getVirtualQueueServiceUrl();
}
