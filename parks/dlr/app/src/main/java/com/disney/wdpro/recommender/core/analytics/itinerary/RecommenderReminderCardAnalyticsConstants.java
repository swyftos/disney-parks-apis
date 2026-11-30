package com.disney.wdpro.recommender.core.analytics.itinerary;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderReminderCardAnalyticsConstants;", "", "<init>", "()V", "REMINDER", "", "CONTENT_ID_GENIE_REMINDER", "REMINDER_CARD_PURCHASE_AVAILABLE", "REMINDER_CARD_PURCHASE_PREARRIVAL", "REMINDER_CARD_PURCHASE_PRE_AVAIL", "REMINDER_CARD_PURCHASE_PARTIAL_AVAIL", "REMINDER_CARD_PURCHASE_SOLDOUT", "SLIST_SECTION_IN_COUNTDOWN_DAYS", "SLIST_SECTION_TODAY", "SLIST_SECTION_YOU_CAN_DO_THIS_NOW", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderReminderCardAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String CONTENT_ID_GENIE_REMINDER = "com.disney.itinerary.geniereminder";

    @NotNull
    public static final RecommenderReminderCardAnalyticsConstants INSTANCE = new RecommenderReminderCardAnalyticsConstants();

    @NotNull
    public static final String REMINDER = "Reminder";

    @NotNull
    public static final String REMINDER_CARD_PURCHASE_AVAILABLE = "RC|GENIEPLUS_PURCH_AVAIL";

    @NotNull
    public static final String REMINDER_CARD_PURCHASE_PARTIAL_AVAIL = "RC|GENIEPLUS_PURCH_PARTIAL_AVAIL";

    @NotNull
    public static final String REMINDER_CARD_PURCHASE_PREARRIVAL = "RC|GENIEPLUS_PURCH_PREARRIVAL";

    @NotNull
    public static final String REMINDER_CARD_PURCHASE_PRE_AVAIL = "RC|GENIEPLUS_PURCH_PRE_AVAIL";

    @NotNull
    public static final String REMINDER_CARD_PURCHASE_SOLDOUT = "RC|GENIEPLUS_PURCH_SOLDOUT";

    @NotNull
    public static final String SLIST_SECTION_IN_COUNTDOWN_DAYS = "In Countdown Days";

    @NotNull
    public static final String SLIST_SECTION_TODAY = "Today";

    @NotNull
    public static final String SLIST_SECTION_YOU_CAN_DO_THIS_NOW = "You Can Do This Now!";

    private RecommenderReminderCardAnalyticsConstants() {
    }
}
