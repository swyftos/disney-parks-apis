package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowFacility;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderSpecialEventHour;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.restaurant.utils.FinderItemUtils;
import com.disney.wdpro.opp.dine.review.util.OppArrivalWindowTimeInfo;
import com.disney.wdpro.opp.dine.ui.model.ArrivalWindowsViewRecyclerModel;
import com.google.common.base.k;
import com.google.common.base.y;
import com.google.common.collect.e0;
import com.google.common.collect.g2;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jo.i;
import jo.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppDineArrivalWindowOrderUtils {
    private static final String NOW_TEXT = "Now";

    private OppDineArrivalWindowOrderUtils() {
    }

    public static /* synthetic */ MobileOrderArrivalWindowTimeBrickModel a(j jVar) {
        if (!(jVar instanceof MobileOrderArrivalWindowTimeBrickModel)) {
            return null;
        }
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = (MobileOrderArrivalWindowTimeBrickModel) jVar;
        String analyticsStartTimestamp = mobileOrderArrivalWindowTimeBrickModel.getAnalyticsStartTimestamp();
        String offerId = OppStringUtils.EMPTY_STRING;
        String analyticsStartTimestamp2 = analyticsStartTimestamp != null ? mobileOrderArrivalWindowTimeBrickModel.getAnalyticsStartTimestamp() : OppStringUtils.EMPTY_STRING;
        String requestId = jVar.getRequestId() != null ? jVar.getRequestId() : OppStringUtils.EMPTY_STRING;
        if (jVar.getOfferId() != null) {
            offerId = jVar.getOfferId();
        }
        return new MobileOrderArrivalWindowTimeBrickModel(jVar.getStartTime(), jVar.getEndTime(), (Date) null, (Date) null, analyticsStartTimestamp2, requestId, offerId, mobileOrderArrivalWindowTimeBrickModel.getStartTimeTimestamp(), mobileOrderArrivalWindowTimeBrickModel.getEndTimeTimestamp());
    }

    public static boolean arrivalWindowTimesEqual(String str, String str2, OppTimeFormatter oppTimeFormatter) {
        if (Objects.equals(str, str2)) {
            return true;
        }
        if (!y.b(str) && !y.b(str2)) {
            Date arrivalWindowTimestampToDate = parseArrivalWindowTimestampToDate(str, oppTimeFormatter);
            Date arrivalWindowTimestampToDate2 = parseArrivalWindowTimestampToDate(str2, oppTimeFormatter);
            if (arrivalWindowTimestampToDate != null && arrivalWindowTimestampToDate2 != null && arrivalWindowTimestampToDate.getTime() == arrivalWindowTimestampToDate2.getTime()) {
                return true;
            }
        }
        return false;
    }

    public static int calculateArrivalWindowState(OppArrivalWindowTimeInfo oppArrivalWindowTimeInfo, OppTimeFormatter oppTimeFormatter) {
        return calculateArrivalWindowState(parseArrivalWindowTimestampToDate(oppArrivalWindowTimeInfo.getStartDate(), oppTimeFormatter), parseArrivalWindowTimestampToDate(oppArrivalWindowTimeInfo.getEndDate(), oppTimeFormatter), oppArrivalWindowTimeInfo.getEarlyGracePeriod(), oppArrivalWindowTimeInfo.getLateGracePeriod(), oppTimeFormatter);
    }

    public static String formatAnalyticsServiceDate(String str, OppTimeFormatter oppTimeFormatter) {
        return formatDateWithOutFormat(str, oppTimeFormatter.getFullDateTimeFormatterForDestination(), oppTimeFormatter.getUsShortTimeFormatterBasedOnSystemSettingsDestination());
    }

    public static String formatDateWithOutFormat(String str, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2) {
        if (str == null || str.isEmpty() || simpleDateFormat == null || simpleDateFormat2 == null) {
            return null;
        }
        return x.g(str, simpleDateFormat, simpleDateFormat2);
    }

    public static String formatServiceDate(String str, OppTimeFormatter oppTimeFormatter) {
        return formatDateWithOutFormat(str, oppTimeFormatter.getFullDateTimeFormatterForDestination(), oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination());
    }

    public static g2<Long> getArrivalWindowTimeRange(Date date, Date date2, int i, int i2) {
        if (date == null || date2 == null) {
            return null;
        }
        return g2.c(Long.valueOf(date.getTime() - x.N(i)), Long.valueOf(date2.getTime() + x.N(i2)));
    }

    public static boolean isArrivalWindowAboutToExpire(long j, long j2, long j3) {
        return g2.c(Long.valueOf(j2 - j3), Long.valueOf(j2)).e(Long.valueOf(j));
    }

    public static boolean isArrivalWindowInSpecialEventRange(x xVar, String str, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, OrderSpecialEventHour orderSpecialEventHour) {
        if (xVar == null || mobileOrderArrivalWindowTimeBrickModel == null || orderSpecialEventHour == null || y.b(orderSpecialEventHour.getStartTime()) || y.b(orderSpecialEventHour.getEndTime())) {
            return false;
        }
        return KOppTimeUtilsKt.isProvidedTimeInMealPeriodBetweenRange(xVar, mobileOrderArrivalWindowTimeBrickModel.getStartTimeDate(), str, orderSpecialEventHour.getStartTime(), orderSpecialEventHour.getEndTime()) || KOppTimeUtilsKt.isProvidedTimeInMealPeriodBetweenRange(xVar, mobileOrderArrivalWindowTimeBrickModel.getEndTimeDate(), str, orderSpecialEventHour.getStartTime(), orderSpecialEventHour.getEndTime());
    }

    public static boolean isNowBrickSelected(String str) {
        if (y.b(str)) {
            return false;
        }
        return NOW_TEXT.equalsIgnoreCase(str);
    }

    public static MobileOrderArrivalWindowTimeBrickModel mapArrivalWindowOfferToRecyclerModel(OppTimeFormatter oppTimeFormatter, ArrivalWindowOffer arrivalWindowOffer, boolean z) {
        return mapArrivalWindowOfferToRecyclerModel(oppTimeFormatter, OppStringUtils.EMPTY_STRING, arrivalWindowOffer, z);
    }

    public static List<MobileOrderArrivalWindowTimeBrickModel> mapArrivalWindowResponseToRecyclerModels(OppTimeFormatter oppTimeFormatter, ArrivalWindowResponseModel arrivalWindowResponseModel) {
        ArrivalWindowFacility arrivalWindowFacility;
        List facilities = arrivalWindowResponseModel.getFacilities();
        if (!CollectionUtils.isNullOrEmpty(facilities) && (arrivalWindowFacility = (ArrivalWindowFacility) facilities.get(0)) != null) {
            List availableWindows = arrivalWindowFacility.getAvailableWindows();
            if (CollectionUtils.isNullOrEmpty(availableWindows)) {
                return new ArrayList(0);
            }
            ArrayList arrayList = new ArrayList(availableWindows.size());
            String requestId = arrivalWindowFacility.getRequestId();
            Iterator it = availableWindows.iterator();
            boolean z = true;
            while (it.hasNext()) {
                arrayList.add(mapArrivalWindowOfferToRecyclerModel(oppTimeFormatter, requestId, (ArrivalWindowOffer) it.next(), z));
                if (z) {
                    z = false;
                }
            }
            return arrayList;
        }
        return new ArrayList(0);
    }

    public static ArrivalWindowsViewRecyclerModel mapToArrivalWindowsViewRecyclerModel(i iVar, String str, String str2, String str3, String str4, String str5) {
        if (iVar.a()) {
            return new ArrivalWindowsViewRecyclerModel(0L, str, str2, str3, str4, str5);
        }
        if (iVar.b() != 0) {
            return new ArrivalWindowsViewRecyclerModel(iVar.b(), str, str2, str3, str4, str5);
        }
        return !CollectionUtils.isNullOrEmpty(iVar.c()) ? new ArrivalWindowsViewRecyclerModel((List<MobileOrderArrivalWindowTimeBrickModel>) e0.p(iVar.c()).y(transformArrivalWindowModelsFunction()).t(), str, str2, str3, str4, str5) : new ArrivalWindowsViewRecyclerModel(0L, str, str2, str3, str4, str5);
    }

    public static Date parseArrivalWindowTimestampToDate(String str, OppTimeFormatter oppTimeFormatter) {
        if (y.b(str)) {
            return null;
        }
        try {
            return oppTimeFormatter.getFullDateTimeFormatterForDestination().parse(str);
        } catch (ParseException e) {
            e.getMessage();
            return null;
        }
    }

    public static Map<String, ArrivalWindowFacility> toArrivalWindowFacilityMap(List<ArrivalWindowFacility> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return new HashMap(0);
        }
        HashMap map = new HashMap(list.size());
        for (ArrivalWindowFacility arrivalWindowFacility : list) {
            if (!map.containsKey(arrivalWindowFacility.getFacilityId())) {
                map.put(arrivalWindowFacility.getFacilityId(), arrivalWindowFacility);
            }
        }
        return map;
    }

    public static Map<String, ro.x> toFinderItemMap(Collection<ro.x> collection) {
        if (CollectionUtils.isNullOrEmpty(collection)) {
            return new HashMap(0);
        }
        HashMap map = new HashMap(collection.size());
        for (ro.x xVar : collection) {
            if (!map.containsKey(xVar.getId())) {
                map.put(FinderItemUtils.getFacilityIdWithoutEntityType(xVar), xVar);
            }
        }
        return map;
    }

    private static k<j, MobileOrderArrivalWindowTimeBrickModel> transformArrivalWindowModelsFunction() {
        return new k() { // from class: com.disney.wdpro.opp.dine.util.k
            public final Object apply(Object obj) {
                return OppDineArrivalWindowOrderUtils.a((j) obj);
            }
        };
    }

    public static MobileOrderArrivalWindowTimeBrickModel mapArrivalWindowOfferToRecyclerModel(OppTimeFormatter oppTimeFormatter, String str, ArrivalWindowOffer arrivalWindowOffer, boolean z) {
        if (oppTimeFormatter == null || arrivalWindowOffer == null) {
            return new MobileOrderArrivalWindowTimeBrickModel();
        }
        Date arrivalWindowTimestampToDate = parseArrivalWindowTimestampToDate(arrivalWindowOffer.getStartDateTime(), oppTimeFormatter);
        return new MobileOrderArrivalWindowTimeBrickModel((!z || arrivalWindowTimestampToDate == null || oppTimeFormatter.getDestinationTimeInMillis() < arrivalWindowTimestampToDate.getTime() - x.N(arrivalWindowOffer.getEarlyGracePeriod())) ? formatServiceDate(arrivalWindowOffer.getStartDateTime(), oppTimeFormatter) : oppTimeFormatter.getTextNow(), formatServiceDate(arrivalWindowOffer.getEndDateTime(), oppTimeFormatter), arrivalWindowTimestampToDate, parseArrivalWindowTimestampToDate(arrivalWindowOffer.getEndDateTime(), oppTimeFormatter), arrivalWindowOffer.getStartDateTime() != null ? arrivalWindowOffer.getStartDateTime() : OppStringUtils.EMPTY_STRING, str != null ? str : OppStringUtils.EMPTY_STRING, arrivalWindowOffer.getId(), arrivalWindowOffer.getStatus(), arrivalWindowOffer.getStartDateTime(), arrivalWindowOffer.getEndDateTime());
    }

    public static int calculateArrivalWindowState(Date date, Date date2, int i, int i2, OppTimeFormatter oppTimeFormatter) {
        g2<Long> arrivalWindowTimeRange = getArrivalWindowTimeRange(date, date2, i, i2);
        if (arrivalWindowTimeRange == null || oppTimeFormatter == null) {
            return 0;
        }
        long destinationTimeInMillis = oppTimeFormatter.getDestinationTimeInMillis();
        if (arrivalWindowTimeRange.e(Long.valueOf(destinationTimeInMillis))) {
            return 1;
        }
        return destinationTimeInMillis < ((Long) arrivalWindowTimeRange.g()).longValue() ? 0 : 2;
    }
}
