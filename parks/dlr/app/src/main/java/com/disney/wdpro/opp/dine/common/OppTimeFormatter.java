package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.commons.x;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public interface OppTimeFormatter {
    String formatDate(Long l, String str);

    String formatDate(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2);

    long getDestinationTimeInMillis();

    x getDestinationTimeObj();

    SimpleDateFormat getEnglishFullDateFormatterForDestination();

    SimpleDateFormat getFullDateTimeFormatterForDestination();

    SimpleDateFormat getShortTimeFormatterBasedOnSystemSettingsDestination();

    SimpleDateFormat getShortTwentyFourHoursTimeFormatterForDestination();

    String getTextNow();

    SimpleDateFormat getUsShortTimeFormatterBasedOnSystemSettingsDestination();
}
