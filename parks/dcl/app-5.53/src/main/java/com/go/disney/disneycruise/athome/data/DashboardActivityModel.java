package com.go.disney.disneycruise.athome.data;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.ActivityBook;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.text.ParseException;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardActivityModel {
    private static final String REQUIRES_PAYMENT = "REQUIRES_PAYMENT";
    private static String castAwayID;
    private static String castAwayLevel;
    private AtHomeAnalytics atHomeAnalytics;

    public DashboardActivityModel(AtHomeAnalytics atHomeAnalytics) {
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public int getBookingDescription(String reason, boolean isOlciUKEnabled) {
        if (isOlciUKEnabled) {
            return R.string.cruise_activities_uk_copy;
        }
        if (reason == null) {
            return R.string.in_window_paid_in_full_non_teen;
        }
        if (checkToEarlyBook(reason)) {
            return R.string.in_explore_pre_booking_window;
        }
        if ("REQUIRES_PAYMENT".equalsIgnoreCase(reason)) {
            return R.string.in_booking_window_not_paid_in_full;
        }
        return R.string.empty_string;
    }

    public String getBookingDate(ActivityBook activityBook) {
        String reason = activityBook.getReason();
        try {
            if (reason == null) {
                return AtHomeDateUtils.getFormattedDate(activityBook.getEndDate());
            }
            if (!Constants.RESERVATION_CLOSED.equalsIgnoreCase(reason) && !"REQUIRES_PAYMENT".equalsIgnoreCase(reason)) {
                return AtHomeDateUtils.getFormattedDate(activityBook.getStartDate());
            }
            return "";
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            return "";
        }
    }

    public static int getMyPlansDesc(String reason, boolean canViewActivities) {
        if (Constants.RESERVATION_CLOSED.equalsIgnoreCase(reason)) {
            return R.string.my_plans_reservation_closed_desc;
        }
        if (!canViewActivities && checkToEarlyBook(reason)) {
            return R.string.my_plans_review_desc;
        }
        return R.string.my_plans_review_day_to_day_desc;
    }

    public static boolean getActivitiesVisibility(boolean isClosed, String reason, boolean canViewActivities) {
        return (canViewActivities || !checkToEarlyBook(reason)) && !isClosed;
    }

    public static void setCastawayID(String castAwayID2) {
        castAwayID = castAwayID2;
    }

    public static void setCastawayLevel(String castawayLevel) {
        castAwayLevel = castawayLevel;
    }

    public static String getCastAwayID() {
        return castAwayID;
    }

    public static String getCastawayLevel() {
        return castAwayLevel;
    }

    private static boolean checkToEarlyBook(String reason) {
        return new HashSet(Arrays.asList(Constants.REQUIRES_PAYMENT_AND_TOO_EARLY_TO_BOOK, "IS_TEEN_USER_AND_TOO_EARLY_TO_BOOK", "TOO_EARLY_TO_BOOK")).contains(reason);
    }
}
