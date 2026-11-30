package com.disney.wdpro.recommender.ui.common.reporting;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/reporting/RecommenderNewRelicAttributeNameConstants;", "", "<init>", "()V", "ATTRIBUTE_EVENT_TYPE", "", "ATTRIBUTE_EVENT_VALUE", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderNewRelicAttributeNameConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ATTRIBUTE_EVENT_TYPE = "EventType";

    @NotNull
    public static final String ATTRIBUTE_EVENT_VALUE = "EventValue";

    @NotNull
    public static final RecommenderNewRelicAttributeNameConstants INSTANCE = new RecommenderNewRelicAttributeNameConstants();

    private RecommenderNewRelicAttributeNameConstants() {
    }
}
