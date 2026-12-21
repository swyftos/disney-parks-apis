package com.go.disney.disneycruise.athome.data;

import com.disney.wdpro.service.model.Affiliations;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AnalyticsModel {
    private static final String COMMA_SEPARATOR = ",";
    private static final String EMPTY_STRING = "";
    private static List<Affiliations.Affiliation> affiliationList;
    private AtHomeAnalytics atHomeAnalytics;
    private PastVoyageItem pastSelectedItem;
    private ReservationDataClass reservations;
    private Item selectedItem;

    public AnalyticsModel(Item item, AtHomeAnalytics atHomeAnalytics) {
        this.selectedItem = item;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public AnalyticsModel(PastVoyageItem item, AtHomeAnalytics atHomeAnalytics) {
        this.pastSelectedItem = item;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public AnalyticsModel(ReservationDataClass reservations, AtHomeAnalytics atHomeAnalytics) {
        this.reservations = reservations;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public String getConfirmationNumber() {
        Item item = this.selectedItem;
        if (item != null) {
            return item.getConfirmationNumber();
        }
        return "";
    }

    public String getPastVoyageConfirmationNumber() {
        PastVoyageItem pastVoyageItem = this.pastSelectedItem;
        if (pastVoyageItem != null) {
            return pastVoyageItem.getConfirmationNumber();
        }
        return "";
    }

    public String getStartDate() {
        Item item = this.selectedItem;
        if (item == null) {
            return "";
        }
        try {
            return AtHomeDateUtils.getAnalyticsFormattedDate(item.getStartDate());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            return "";
        }
    }

    public String getPastVoyageStartDate() {
        try {
            PastVoyageItem pastVoyageItem = this.pastSelectedItem;
            if (pastVoyageItem == null) {
                return "";
            }
            return AtHomeDateUtils.getAnalyticsFormattedDate(pastVoyageItem.getStartDate());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            return "";
        }
    }

    public long getArrivalWindow() {
        Date dateFormatted;
        try {
            dateFormatted = AtHomeDateUtils.getDateFormatted(getStartDate());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            dateFormatted = null;
        }
        Date time = Calendar.getInstance().getTime();
        if (dateFormatted == null) {
            return 0L;
        }
        return TimeUnit.DAYS.convert(dateFormatted.getTime() - time.getTime(), TimeUnit.MILLISECONDS);
    }

    public String getVoyageNumber() {
        Item item = this.selectedItem;
        if (item == null) {
            return "";
        }
        return item.getSailingId().split(Constants.SEMICOLON)[0];
    }

    public int getItemsSize() {
        return this.reservations.getItems().size();
    }

    public String getConfirmationNo(int i) {
        return this.reservations.getItems().get(i).getConfirmationNumber();
    }

    public String getStartDate(int i) {
        try {
            return AtHomeDateUtils.getAnalyticsFormattedDate(this.reservations.getItems().get(i).getStartDate());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            return "";
        }
    }

    public long getArrivalWindow(int i) {
        Date[] dateArr = new Date[getItemsSize()];
        long[] jArr = new long[getItemsSize()];
        try {
            dateArr[i] = AtHomeDateUtils.getDateFormatted(getStartDate(i));
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
        }
        Date date = new Date();
        Date date2 = dateArr[i];
        if (date2 != null) {
            jArr[i] = TimeUnit.DAYS.convert(date2.getTime() - date.getTime(), TimeUnit.MILLISECONDS);
        }
        return jArr[i];
    }

    public String getVoyageNumber(int i) {
        if (this.reservations.getItems().get(i).getSailingId() != null) {
            return this.reservations.getItems().get(i).getSailingId().split(Constants.SEMICOLON)[0];
        }
        return null;
    }

    public static String getCastAwayLevel(String castawayLevel) {
        return AnalyticsConstants.CASTAWAY + castawayLevel.toLowerCase();
    }

    public static String getEntityType(int cardType) {
        if (cardType != 40) {
            switch (cardType) {
                case 13:
                    return AnalyticsConstants.CRUISE_OPTION;
                case 14:
                    return "dining";
                case 15:
                    return AnalyticsConstants.VACATION_PROTECTION_PLAN;
                case 16:
                    return AnalyticsConstants.GROUND_TRANSPORTATION;
                case 17:
                    return AnalyticsConstants.AIR_TRANSPORTATION;
                case 18:
                    return AnalyticsConstants.SPECIAL_REQUESTS;
                default:
                    return null;
            }
        }
        return AnalyticsConstants.PREPAID_GRATUITIES;
    }

    public static String filterAlphaNumericLowercase(String text) {
        return text != null ? text.replaceAll("[^A-Za-z0-9]", "").toLowerCase() : text;
    }

    public static String getAffiliationList() {
        List<Affiliations.Affiliation> list = affiliationList;
        if (list != null) {
            return (String) list.stream().map(new Function() { // from class: com.go.disney.disneycruise.athome.data.AnalyticsModel$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((Affiliations.Affiliation) obj).getAffiliationType();
                }
            }).collect(Collectors.joining(","));
        }
        return "";
    }

    public static void setAffiliationList(List<Affiliations.Affiliation> affiliationList2) {
        affiliationList = affiliationList2;
    }

    public String getShipName() {
        Item item = this.selectedItem;
        if (item != null) {
            return item.getSailingAsset().getResShip().getName().split(" ")[1];
        }
        return "";
    }
}
