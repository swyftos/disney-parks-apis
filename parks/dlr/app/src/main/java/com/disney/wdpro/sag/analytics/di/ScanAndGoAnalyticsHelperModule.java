package com.disney.wdpro.sag.analytics.di;

import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper;
import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapperImpl;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/analytics/di/ScanAndGoAnalyticsHelperModule;", "", "<init>", "()V", "provideProductAnalyticMapper", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapper;", "productAnalyticMapperImpl", "Lcom/disney/wdpro/sag/analytics/mapper/ProductAnalyticMapperImpl;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoAnalyticsHelperModule {
    public static final int $stable = 0;

    @NotNull
    public final ProductAnalyticMapper provideProductAnalyticMapper(@NotNull ProductAnalyticMapperImpl productAnalyticMapperImpl) {
        Intrinsics.checkNotNullParameter(productAnalyticMapperImpl, "productAnalyticMapperImpl");
        return productAnalyticMapperImpl;
    }
}
