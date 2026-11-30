package com.disney.wdpro.opp.dine.common;

import android.content.Context;
import android.text.format.DateFormat;
import com.disney.wdpro.commons.x;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppTimeUtils {
    private static final String CAMPAIGN_STATE_DATE_FORMAT = "dd-MM-yyyy";
    private static final String ORDER_PLACED_DATE_FORMAT = "MMMM d, yyyy";
    private static final String ORDER_RECYCLER_DATE_FORMAT = "MMMM dd";
    public static final String TWENTY_FOUR_HOURS_FORMAT = "HH:mm";

    @Deprecated
    public static SimpleDateFormat getCampaignStateDateFormat(x xVar) {
        return xVar.b(CAMPAIGN_STATE_DATE_FORMAT);
    }

    public static SimpleDateFormat getEnglishFullDateFormatterForDestination(x xVar) {
        return new x(xVar.i().getTimeZone(), Locale.US).b(ORDER_PLACED_DATE_FORMAT);
    }

    @Deprecated
    public static SimpleDateFormat getOrderRecyclerDateFormat(x xVar) {
        return xVar.b(ORDER_RECYCLER_DATE_FORMAT);
    }

    public static SimpleDateFormat getShortTimeFormatterBasedOnSystemSettingsDestination(Context context, x xVar) {
        if (xVar == null) {
            return new SimpleDateFormat(TWENTY_FOUR_HOURS_FORMAT, Locale.US);
        }
        return DateFormat.is24HourFormat(context) ? getShortTwentyFourHoursTimeFormatterForDestination(xVar) : xVar.C();
    }

    @Deprecated
    public static SimpleDateFormat getShortTwentyFourHoursTimeFormatterForDestination(x xVar) {
        return xVar.b(TWENTY_FOUR_HOURS_FORMAT);
    }

    public static SimpleDateFormat getUsShortTimeFormatterBasedOnSystemSettingsDestination(Context context, x xVar) {
        if (xVar == null) {
            return new SimpleDateFormat(TWENTY_FOUR_HOURS_FORMAT, Locale.US);
        }
        return DateFormat.is24HourFormat(context) ? getUsShortTwentyFourHoursTimeFormatterForDestination(xVar) : xVar.c("h:mm a", Locale.US);
    }

    public static SimpleDateFormat getUsShortTwentyFourHoursTimeFormatterForDestination(x xVar) {
        return xVar.c(TWENTY_FOUR_HOURS_FORMAT, Locale.US);
    }
}
