package com.go.disney.disneycruise.athome.data;

import android.text.TextUtils;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.model.myplans.Day;
import com.go.disney.disneycruise.athome.model.myplans.Dine;
import com.go.disney.disneycruise.athome.model.myplans.Event;
import com.go.disney.disneycruise.athome.model.myplans.MyPlansProfile;
import com.go.disney.disneycruise.athome.model.myplans.Port;
import com.go.disney.disneycruise.athome.model.myplans.PricePerGuest;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.Utils;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ItineraryDetailsModel implements RecyclerViewType {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String ALL_DAY = "All Day";
    private static final String AT_SEA_SPACE = " - At Sea";
    private static final String CHECK_ONBOARD_NAVIGATOR = "Check OnBoard Navigator";
    private static final String CHECK_ONBOARD_TIME = "Check Onboard Time";
    private static final String DAY = "Day ";
    private static final String DISNEY_ADVENTURE = "Disney Adventure";
    private static final String DISNEY_DESTINY = "Disney Destiny";
    private static final String DISNEY_FANTASY = "Disney Fantasy";
    private static final String DISNEY_MAGIC = "Disney Magic";
    private static final String DISNEY_TREASURE = "Disney Treasure";
    private static final String DISNEY_WISH = "Disney Wish";
    private static final String DISNEY_WONDER = "Disney Wonder";
    private static final String DIS_EMBARKATION = "disembarkation";
    private static final String DIS_EMBARKATION_DAY = "Debarkation Day";
    private static final String EMBARKATION = "embarkation";
    private static final String GANGWAY = "gangway";
    private static final String GUEST_ABOARD = "Guests Aboard";
    private static final String GUEST_ASHORE = "Guests Ashore";
    private static final String GUEST_ONBOARD = "guest-onboard";
    private static final String GUEST_ONSHORE = "guest-onshore";
    private static final String SHIP_DEPARTURE = "Ship Departure";
    private static final String TIME_SUBJECT_TO_CHANGE = "Time subject to change";
    private AtHomeAnalytics atHomeAnalytics;
    private int baseHeaderViewType;
    private boolean canViewActivities;
    private final NumberFormat currencyFormatter;
    private Day dayData;
    private int dayNumber;
    private Event eventData;
    private int eventIndex;
    private boolean isAdult;
    private boolean isClosed;
    private final Locale locale;
    private Map<String, MyPlansProfile> profiles;
    private String reason;
    private String shipName;
    private int totalNoOfEvents;

    public static int activitiesBtnVisibility(int visibility, int size) {
        return (visibility != 0 || size == 0) ? 8 : 0;
    }

    public int getViewType() {
        return 24;
    }

    public ItineraryDetailsModel(Event eventData, Map<String, MyPlansProfile> profiles, int dayNumber, int totalNoOfEvents, int eventIndex, AtHomeAnalytics atHomeAnalytics) {
        Locale locale = new Locale("en", "US");
        this.locale = locale;
        this.currencyFormatter = NumberFormat.getCurrencyInstance(locale);
        this.eventData = eventData;
        this.profiles = profiles;
        this.dayNumber = dayNumber;
        this.totalNoOfEvents = totalNoOfEvents;
        this.eventIndex = eventIndex;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public ItineraryDetailsModel(Day dayData, int dayNumber, int baseHeaderViewType, String reason, String shipName, boolean canViewActivities, boolean isAdult, boolean isClosed, AtHomeAnalytics atHomeAnalytics) {
        Locale locale = new Locale("en", "US");
        this.locale = locale;
        this.currencyFormatter = NumberFormat.getCurrencyInstance(locale);
        this.dayData = dayData;
        this.dayNumber = dayNumber;
        this.baseHeaderViewType = baseHeaderViewType;
        this.reason = reason;
        this.shipName = shipName;
        this.canViewActivities = canViewActivities;
        this.isAdult = isAdult;
        this.isClosed = isClosed;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public Port getPortData(Port port) {
        if (port != null) {
            int i = this.baseHeaderViewType;
            this.baseHeaderViewType = i + 1;
            port.setViewType(i);
            if (!port.getName().startsWith(DAY)) {
                port.setName(DAY + this.dayNumber + " - " + port.getName());
            }
            port.setPortCode(getPortCode(port.getEvents()));
        } else {
            port = new Port();
            int i2 = this.baseHeaderViewType;
            this.baseHeaderViewType = i2 + 1;
            port.setViewType(i2);
            port.setName(DAY + this.dayNumber + AT_SEA_SPACE);
        }
        int bookingCta = getBookingCta();
        if (bookingCta == 0) {
            port.setGetAddPlanVisibility(8);
            return port;
        }
        port.setGetAddPlanVisibility(0);
        port.setTextMyPlans(bookingCta);
        return port;
    }

    public Day getDay() {
        String strReplace = null;
        if (this.dayData.getDayPortMedia() != null && this.dayData.getDayPortMedia().getFinderStandardThumb() != null) {
            String transcodeTemplate = TextUtils.isEmpty(this.dayData.getDayPortMedia().getFinderStandardThumb().getTranscodeTemplate()) ? null : this.dayData.getDayPortMedia().getFinderStandardThumb().getTranscodeTemplate();
            int deviceWidth = Utils.getDeviceWidth();
            if (transcodeTemplate != null) {
                strReplace = transcodeTemplate.replace("{width}/{height}", deviceWidth + "/" + Utils.dpToPx(Constants.TWO_ONE_ONE_VALUE));
            }
        }
        if (strReplace != null && strReplace.length() > 0) {
            this.dayData.setUrl(strReplace);
        }
        this.dayData.setDefaultImage(getDefaultImage());
        return this.dayData;
    }

    public int getDefaultImage() {
        String str = this.shipName;
        str.getClass();
        switch (str) {
            case "Disney Wish":
                return R$drawable.wish_placeholder;
            case "Disney Magic":
                return R$drawable.magic_placeholder;
            case "Disney Fantasy":
                return R$drawable.fantasy_placeholder;
            case "Disney Adventure":
                return R$drawable.adventure_placeholder;
            case "Disney Treasure":
                return R$drawable.treasure_placeholder;
            case "Disney Wonder":
                return R$drawable.wonder_placeholder;
            case "Disney Destiny":
                return R$drawable.destiny_placeholder;
            default:
                return R$drawable.dream_placeholder;
        }
    }

    public List<Event> getEventList(Port port) {
        if (port != null) {
            return port.getEvents();
        }
        if (this.dayData.getAtSea() != null) {
            return this.dayData.getAtSea().getEvents();
        }
        return null;
    }

    public String getType() {
        return isViewVisible() == 0 ? this.eventData.getType() : "";
    }

    public String getName() {
        return isViewVisible() == 0 ? this.eventData.getName() : getSubtypeText();
    }

    public int getInstructionTextSize() {
        return isViewVisible() == 0 ? 16 : 12;
    }

    public int getMainContainerBottomPadding() {
        return isViewVisible() == 0 ? 16 : 0;
    }

    public int getNameBottomPadding() {
        return isViewVisible() == 0 ? 8 : 0;
    }

    public int isCancelButtonVisible() {
        return (isViewVisible() != 0 || this.eventData.getCancelable() == null) ? 8 : 0;
    }

    public boolean isCancelButtonEnabled() {
        return isViewVisible() == 0 && this.eventData.getCancelable() != null && this.eventData.getCancelable().booleanValue();
    }

    public int isDurationVisible() {
        return (isViewVisible() != 0 || this.eventData.getEndDateTime() == null || this.eventData.getEndDateTime().length() <= 0 || this.eventData.getAllDay() == null || this.eventData.getAllDay().booleanValue()) ? 8 : 0;
    }

    public int isGuestVisible() {
        return (isViewVisible() != 0 || getGuest() == null || getGuest().length() <= 0) ? 8 : 0;
    }

    public String durationTime() {
        return (isViewVisible() == 0 && isDurationVisible() == 0) ? AtHomeDateUtils.getItineraryFormattedHourTime(this.eventData.getStartDateTime(), this.eventData.getEndDateTime()) : "";
    }

    public int isHourCellVisibility() {
        if (isViewVisible() == 0) {
            return (largeCellTime() == null || largeCellTime().length <= 1) ? 8 : 0;
        }
        return (this.eventData.getStartDateTime() == null || this.eventData.getStartDateTime().length() <= 0) ? 8 : 0;
    }

    public int timePeriodTextSize() {
        return (isViewVisible() == 0 && this.eventData.getAllDay() != null && this.eventData.getAllDay().booleanValue()) ? 20 : 12;
    }

    public String getCellHour() {
        if (isViewVisible() == 0) {
            return isHourCellVisibility() == 0 ? largeCellTime()[0] : "";
        }
        return isHourCellVisibility() == 0 ? getHourWithAmPm()[0] : "";
    }

    public String getCellAMPM() {
        if (isViewVisible() != 0) {
            return isHourCellVisibility() == 0 ? getHourWithAmPm()[1] : CHECK_ONBOARD_TIME;
        }
        int iIsHourCellVisibility = isHourCellVisibility();
        String[] strArrLargeCellTime = largeCellTime();
        return iIsHourCellVisibility == 0 ? strArrLargeCellTime[1] : strArrLargeCellTime[0];
    }

    public String[] getHourWithAmPm() {
        try {
            return AtHomeDateUtils.getItineraryFormattedTime(this.eventData.getStartDateTime());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            return new String[2];
        }
    }

    public int isViewVisible() {
        return (this.eventData.getType() == null || !this.eventData.getType().equalsIgnoreCase(GANGWAY)) ? 0 : 8;
    }

    public String getLocation() {
        if (isViewVisible() == 0) {
            return this.eventData.getLocations() != null ? this.eventData.getLocations().get(0).getName() : CHECK_ONBOARD_NAVIGATOR;
        }
        return TIME_SUBJECT_TO_CHANGE;
    }

    public String getLargeCellDateRow() {
        String itineraryDayFormattedDate;
        StringBuilder sb;
        try {
            itineraryDayFormattedDate = AtHomeDateUtils.getItineraryDayFormattedDate(this.eventData.getStartDateTime());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            itineraryDayFormattedDate = "";
        }
        if (isViewVisible() != 0) {
            return "";
        }
        if (this.eventData.getStartDateTime() == null || this.eventData.getStartDateTime().length() <= 0) {
            sb = new StringBuilder();
            sb.append(DAY);
            sb.append(this.dayNumber);
            sb.append(" - ");
            sb.append(CHECK_ONBOARD_TIME);
        } else {
            sb = new StringBuilder();
            sb.append(DAY);
            sb.append(this.dayNumber);
            sb.append(" - ");
            sb.append(itineraryDayFormattedDate);
        }
        return sb.toString();
    }

    public String getSubtypeText() {
        String subType = this.eventData.getSubType();
        if (subType != null && subType.length() > 0) {
            switch (subType) {
                case "disembarkation":
                    return DIS_EMBARKATION_DAY;
                case "guest-onboard":
                    return GUEST_ABOARD;
                case "guest-onshore":
                    return GUEST_ASHORE;
                case "embarkation":
                    return SHIP_DEPARTURE;
                default:
                    return "";
            }
        }
        return "";
    }

    public String[] largeCellTime() {
        if (this.eventData.getAllDay() != null && this.eventData.getAllDay().booleanValue()) {
            return new String[]{ALL_DAY};
        }
        if (this.eventData.getStartDateTime() == null || this.eventData.isCheckNavigatorForTime()) {
            return new String[]{CHECK_ONBOARD_TIME};
        }
        try {
            return AtHomeDateUtils.getItineraryFormattedTime(this.eventData.getStartDateTime());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            return new String[2];
        }
    }

    public String getGuest() {
        List<String> guests = this.eventData.getGuests();
        List<PricePerGuest> pricePerGuest = this.eventData.getPricePerGuest();
        if (guests == null || guests.isEmpty() || pricePerGuest == null || pricePerGuest.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < guests.size(); i++) {
            if (this.profiles.containsKey(guests.get(i)) && this.profiles.get(guests.get(i)) != null) {
                BigDecimal price = pricePerGuest.get(i).getPrice();
                String str = (price == null || price.compareTo(BigDecimal.ZERO) <= 0) ? "" : String.format(" (%s)", this.currencyFormatter.format(price));
                if (sb.length() > 0) {
                    sb.append(",\n");
                }
                MyPlansProfile myPlansProfile = this.profiles.get(guests.get(i));
                sb.append(myPlansProfile.getFirstName());
                sb.append(" ");
                sb.append(myPlansProfile.getLastName());
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public String getEventId() {
        return this.eventData.getId();
    }

    public int getTotalNoOfEvents() {
        return this.totalNoOfEvents;
    }

    public int getEventIndex() {
        return this.eventIndex;
    }

    public String getAccessibilityContent() {
        String itineraryDayFormattedDate;
        try {
            itineraryDayFormattedDate = AtHomeDateUtils.getItineraryDayFormattedDate(this.eventData.getStartDateTime());
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            itineraryDayFormattedDate = null;
        }
        StringBuilder sb = new StringBuilder();
        if (isViewVisible() == 8) {
            sb.append(getCellHour());
            sb.append(" ");
            sb.append(getCellAMPM());
            sb.append(", ");
            sb.append(getName());
            sb.append(", ");
            sb.append(getLocation());
        } else {
            sb.append("My Plan for ");
            sb.append(itineraryDayFormattedDate);
            if (getGuest() != null && getGuest().length() > 0) {
                String strReplace = getGuest().replace("(", "for ").replace(")", "");
                sb.append(" at ");
                sb.append(getCellHour());
                sb.append(" ");
                sb.append(getCellAMPM());
                sb.append(", ");
                sb.append(getName());
                sb.append(", at ");
                sb.append(getLocation());
                sb.append(". Guests attending, ");
                sb.append(strReplace);
                sb.append(", ");
                sb.append(durationTime());
            } else if (isHourCellVisibility() == 8 && this.eventData.getLocations() == null) {
                sb.append(", ");
                sb.append(getName());
                sb.append(", Check Onboard for time and Location");
            } else if (isHourCellVisibility() == 8 && timePeriodTextSize() == 20) {
                sb.append(", ");
                sb.append(getCellAMPM());
                sb.append(", ");
                sb.append(getName());
                sb.append(", at ");
                sb.append(getLocation());
            } else if (isHourCellVisibility() == 8 && this.eventData.getLocations() != null) {
                sb.append(", ");
                sb.append(getName());
                sb.append(", at ");
                sb.append(getLocation());
                sb.append(", ");
                sb.append(getCellAMPM());
            } else if (isHourCellVisibility() == 0 && this.eventData.getLocations() == null) {
                sb.append(" at ");
                sb.append(getCellHour());
                sb.append(" ");
                sb.append(getCellAMPM());
                sb.append(", ");
                sb.append(getName());
                sb.append(", Check Onboard for Location");
            } else if (isDurationVisible() == 8) {
                sb.append(" at ");
                sb.append(getCellHour());
                sb.append(" ");
                sb.append(getCellAMPM());
                sb.append(", ");
                sb.append(getName());
                sb.append(", at ");
                sb.append(getLocation());
            } else {
                sb.append(" at ");
                sb.append(getCellHour());
                sb.append(" ");
                sb.append(getCellAMPM());
                sb.append(", ");
                sb.append(getName());
                sb.append(", at ");
                sb.append(getLocation());
                sb.append(", ");
                sb.append(durationTime());
            }
        }
        return sb.toString();
    }

    public String getPortCode(List<Event> eventList) {
        if (eventList != null && eventList.size() > 0) {
            for (int i = 0; i < eventList.size(); i++) {
                if (eventList.get(i).getPortCode() != null) {
                    return eventList.get(i).getPortCode();
                }
            }
            return "";
        }
        return "";
    }

    public int getBookingCta() {
        if (this.isAdult && this.reason == null) {
            return R$string.add_activities;
        }
        if (this.isClosed || !this.canViewActivities) {
            return 0;
        }
        return R$string.explore_activities;
    }

    public static boolean checkConditions(Dine actionSheetItem, int label) {
        if (label == R$string.add_activities) {
            return actionSheetItem != null && actionSheetItem.getEnabled();
        }
        return label == R$string.explore_activities && actionSheetItem != null && actionSheetItem.getEnabled() && actionSheetItem.getCanViewActivities();
    }
}
