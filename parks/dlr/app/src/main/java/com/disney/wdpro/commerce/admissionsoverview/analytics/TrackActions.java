package com.disney.wdpro.commerce.admissionsoverview.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/analytics/TrackActions;", "", "<init>", "()V", "SEE_ADDITIONAL_PRICING_ACTION", "", "SELECT_TICKET_TYPE_ACTION", "SELECT_PROMO_ACTION", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TrackActions {

    @NotNull
    public static final TrackActions INSTANCE = new TrackActions();

    @NotNull
    public static final String SEE_ADDITIONAL_PRICING_ACTION = "SeeAdditionalPricing";

    @NotNull
    public static final String SELECT_PROMO_ACTION = "SelectPromo";

    @NotNull
    public static final String SELECT_TICKET_TYPE_ACTION = "SelectTicket_%1s";

    private TrackActions() {
    }
}
