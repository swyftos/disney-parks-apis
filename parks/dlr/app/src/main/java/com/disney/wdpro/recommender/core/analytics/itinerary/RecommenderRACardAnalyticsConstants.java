package com.disney.wdpro.recommender.core.analytics.itinerary;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsConstants;", "", "<init>", "()V", "RECOMMENDED_ACTIVITY", "", "RA_SECTION", "RA_TYPE", "GENIE_PLUS", "INDIVIDUAL_LIGHTNING_LANE", "VIRTUAL_QUEUE", "REMINDER", "CONTENT_ID_GENIE_REMINDER", "RACardTypes", "RACardValues", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderRACardAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String CONTENT_ID_GENIE_REMINDER = "com.disney.itinerary.geniereminder";

    @NotNull
    public static final String GENIE_PLUS = "GPLUS";

    @NotNull
    public static final String INDIVIDUAL_LIGHTNING_LANE = "ILL";

    @NotNull
    public static final RecommenderRACardAnalyticsConstants INSTANCE = new RecommenderRACardAnalyticsConstants();

    @NotNull
    public static final String RA_SECTION = "Genie Recommendations for Your Day";

    @NotNull
    public static final String RA_TYPE = "RA|";

    @NotNull
    public static final String RECOMMENDED_ACTIVITY = "Recommended Activity";

    @NotNull
    public static final String REMINDER = "Reminder";

    @NotNull
    public static final String VIRTUAL_QUEUE = "VQ";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsConstants$RACardTypes;", "", "<init>", "()V", "RA_TYPE_BOOK_DINE_EEC_PREARRIVAL", "", "RA_TYPE_NEEDS_ONBOARDING_CHANGED_PARK_PASS", "RA_TYPE_NEEDS_ONBOARDING_DAY_OF", "NEEDS_ONBOARDING_PREARRIVAL", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RACardTypes {
        public static final int $stable = 0;

        @NotNull
        public static final RACardTypes INSTANCE = new RACardTypes();

        @NotNull
        public static final String NEEDS_ONBOARDING_PREARRIVAL = "NEEDS_ONBOARDING.PREARRIVAL";

        @NotNull
        public static final String RA_TYPE_BOOK_DINE_EEC_PREARRIVAL = "BOOK_DINE_EEC_PREARRIVAL";

        @NotNull
        public static final String RA_TYPE_NEEDS_ONBOARDING_CHANGED_PARK_PASS = "NEEDS_ONBOARDING.CHANGED_PARK_PASS";

        @NotNull
        public static final String RA_TYPE_NEEDS_ONBOARDING_DAY_OF = "NEEDS_ONBOARDING.DAY_OF";

        private RACardTypes() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsConstants$RACardValues;", "", "<init>", "()V", "RA_VALUE_ONBOARD_CHANGED_PARK_PASS", "", "RA_VALUE_NEEDS_ONBOARDING_DAY_OF", "RA_VALUE_NEEDS_ONBOARDING_PREARRIVAL", "RA_JOIN_VQ_ALL", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RACardValues {
        public static final int $stable = 0;

        @NotNull
        public static final RACardValues INSTANCE = new RACardValues();

        @NotNull
        public static final String RA_JOIN_VQ_ALL = "JOIN_VQ_ALL";

        @NotNull
        public static final String RA_VALUE_NEEDS_ONBOARDING_DAY_OF = "ONBOARD_DAY_OF";

        @NotNull
        public static final String RA_VALUE_NEEDS_ONBOARDING_PREARRIVAL = "ONBOARD_PREARRIVAL";

        @NotNull
        public static final String RA_VALUE_ONBOARD_CHANGED_PARK_PASS = "ONBOARD_CHANGED_PARK_PASS";

        private RACardValues() {
        }
    }

    private RecommenderRACardAnalyticsConstants() {
    }
}
