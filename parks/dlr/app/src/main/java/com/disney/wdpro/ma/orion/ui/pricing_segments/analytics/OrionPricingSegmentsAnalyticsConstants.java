package com.disney.wdpro.ma.orion.ui.pricing_segments.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/OrionPricingSegmentsAnalyticsConstants;", "", "<init>", "()V", "STATE", "", "KEY_PURCH_GROUP_COUNT", "KEY_LINK_DETAILS", "VALUE_LINK_DETAILS_NUMBER", "VALUE_LINK_DETAILS", "ACTION_CLICK_PURCHASE_BTN", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPricingSegmentsAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_CLICK_PURCHASE_BTN = "PartyJAM_PurchaseDisneyGeniePlus";

    @NotNull
    public static final OrionPricingSegmentsAnalyticsConstants INSTANCE = new OrionPricingSegmentsAnalyticsConstants();

    @NotNull
    public static final String KEY_LINK_DETAILS = "link.details";

    @NotNull
    public static final String KEY_PURCH_GROUP_COUNT = "purch.groupcount";

    @NotNull
    public static final String STATE = "tools/experience/geniepluspurchase/partyjam";

    @NotNull
    public static final String VALUE_LINK_DETAILS = "Group_{number}";

    @NotNull
    public static final String VALUE_LINK_DETAILS_NUMBER = "{number}";

    private OrionPricingSegmentsAnalyticsConstants() {
    }
}
