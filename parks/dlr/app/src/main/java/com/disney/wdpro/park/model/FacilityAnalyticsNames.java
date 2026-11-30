package com.disney.wdpro.park.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b\u0091\u0001\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/wdpro/park/model/FacilityAnalyticsNames;", "", "<init>", "()V", "UNKNOWN", "", "ATTRACTIONS", "DINING", "DINING_EVENT", "ENTERTAINMENT", "EVENTS", "TOURS", "SHOPPING", "HOTELS", "SPAS", "RECREATION", "GUEST_SERVICES", "PHOTO_PASS", "RESTROOMS", "AED", "BABY_CARE", "BY_BUS", "FIRST_AID", "GUEST_RELATIONS", "LOST_AND_FOUND", "PARKING", "SERVICE_ANIMALS", "SMOKING", "BUILDINGS", "DRINKING_FOUNTAINS", "LAND", "DINING_MOBILE_ORDER", "EVENTS_TOURS", "SPAS_RECREATION", "TRANSPORTATION_AND_PARKING", "PHOTO_PASS_AR_ENTITY", "KENNEL", "EXTRA_MAGIC_HOUR", "CELEBRATIONS", "PICTURE_SPOT", FacilityAnalyticsNames.ATM, "HEARING_DISABLED", FacilityAnalyticsNames.ECV, "FASTPASS", "EPI_PEN", "WHEELCHAIR", "PICNIC", "SPECIAL_DIETARY", "VISUAL_DISABLED", "LOCKERS", "STROLLERS", "SPECIAL_EVENTS", "CHARACTERS", "MAIL_SERVICES", "RIDER_SWITCH", "SERVICES_DISABILITIES", "SINGLE_RIDER", "FUEL_ROD", "MAX_PASS", "SERVICE_DESK", "FLEX_PASSPORT", "RESERVATION_ACCESS", "DINING_EVENT_MOBILE_ORDER", "RECREATION_ACTIVITY", "WAIT_TIMES", "PHOTO_PASS_ENTITY", "AUDIO_TOURS", "SEARCH", "TRANSPORTATION_WATER_TRANSPORTATION", "TRANSPORTATION_PARKING", "TRANSPORTATION_MONORAIL_TRANSPORTATION", "TRANSPORTATION_BY_BUS", "WATER_TRANSPORTATION", "MONORAIL_TRANSPORTATION", "SKYLINER_TRANSPORTATION", "BUS_STOP", "CAR_CARE_SERVICE", "VACATION_CLUB_INFO", "PACKAGE_PICKUP", "RIDER_SWAP", "NIKON_PICTURE_SPOT", "MOBILE_CHARGE_STATION", "DISNEY_SHOW_TRANSLATOR", "LAUNDRY_SERVICES", "RICO_BUSINESS_CENTER", "MAGICAL_EXPRESS", "AIRLINE_CHECKIN", "FRONT_DESK_SERVICE", "CHILD_CARE_SERVICES", "MAIL_DROP", "NOTARY_PUBLIC", "CRIBS_PLAYPENS", "CAR_RENTALS", "COIN_PRESS_MACHINES", "EXPRESS_TRANSPORTATION", "FUEL_ROD_CHARGING", "IN_ROOM_REFRIGERATOR", "LOBBY_CONCIERGE", "MOSQUITO_PREVENTION", "ONLINE_CHECKIN", "UMBRELLA_RENTALS", "FLORAL_GIFTS", "SIMPLE_STEPS", "CAKES", "CHECKOUT", "CLUB_33", "DISABILITY_ACCESS_SERVICE", "DELUXE_DINING_PLAN", "DINING_PLAN", "QUICK_SERVICE", "TICKET_CENTER", "GUEST_EXPERIENCE", "GUESTS_DISABILITIES", "IN_ROOM_CELEBRATIONS", "MAGICAL_EXTRAS", "MAGNETIC_FIELDS", "MINNIE_VAN", "MOBILE_ORDER", "QUICK_SERVICE_SPOT", "COGNITIVE_DISABILITIES", "DISABILITIES_HOTELS", "GUESTS_LIGHT_SENSITIVITY", "GUESTS_MOBILITY_DISABILITY", "SPECIAL_EFFECTS", "TRAVEL_INSURANCE", "UNLOCK_ROOM", "WIFI", "BANKING", "BY_GUANGDONG_CROSS_BORDER_BUS", "BY_MTR", "BY_TAXI", "CITY_HALL", "GUEST_WIFI", "CURRENCY_EXCHANGE", "LUGGAGE_VALET_STORAGE_LOCKERS", "MAGIC_ACCESS", "MAGICAL_COIN_PRESS", "ONLINE_TICKET_COLLECTION", "PACKAGE_EXPRESS", "RESORT_HOTEL_SHUTTLES", "GUESTS_WITH_DISABILITIES", "FERRY", "STROLLER_PARKING", "STROLLER_RENTAL", "TELEPHONES", "WHEELCHAIR_RENTALS", "EXPRESS_RAIL_LINK", "HOTEL_SERVICE_CENTER", "HAND_SANITIZER_LOCATION", "PORTABLE_PHONE_CHARGING_STATION", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilityAnalyticsNames {
    public static final int $stable = 0;

    @NotNull
    public static final String AED = "Guest Services";

    @NotNull
    public static final String AIRLINE_CHECKIN = "Airline Checkin";

    @NotNull
    public static final String ATM = "ATM";

    @NotNull
    public static final String ATTRACTIONS = "Attractions";

    @NotNull
    public static final String AUDIO_TOURS = "Audio Tours";

    @NotNull
    public static final String BABY_CARE = "Baby Care";

    @NotNull
    public static final String BANKING = "Banking";

    @NotNull
    public static final String BUILDINGS = "Buildings";

    @NotNull
    public static final String BUS_STOP = "Bus Stop";

    @NotNull
    public static final String BY_BUS = "By Bus";

    @NotNull
    public static final String BY_GUANGDONG_CROSS_BORDER_BUS = "By Guangdong Cross Border Bus";

    @NotNull
    public static final String BY_MTR = "By MTR";

    @NotNull
    public static final String BY_TAXI = "By Taxi";

    @NotNull
    public static final String CAKES = "Cakes";

    @NotNull
    public static final String CAR_CARE_SERVICE = "Car Care Service";

    @NotNull
    public static final String CAR_RENTALS = "Car Rentals";

    @NotNull
    public static final String CELEBRATIONS = "Celebrations";

    @NotNull
    public static final String CHARACTERS = "Characters";

    @NotNull
    public static final String CHECKOUT = "Checkout";

    @NotNull
    public static final String CHILD_CARE_SERVICES = "Child Care Services";

    @NotNull
    public static final String CITY_HALL = "City Hall";

    @NotNull
    public static final String CLUB_33 = "Club 33";

    @NotNull
    public static final String COGNITIVE_DISABILITIES = "Cognitive Disabilities";

    @NotNull
    public static final String COIN_PRESS_MACHINES = "Coin Press Machines";

    @NotNull
    public static final String CRIBS_PLAYPENS = "Cribs Playpens";

    @NotNull
    public static final String CURRENCY_EXCHANGE = "Currency Exchange";

    @NotNull
    public static final String DELUXE_DINING_PLAN = "Deluxe Dining Plan";

    @NotNull
    public static final String DINING = "Dining";

    @NotNull
    public static final String DINING_EVENT = "Dining Event";

    @NotNull
    public static final String DINING_EVENT_MOBILE_ORDER = "Dining Event Mobile Order";

    @NotNull
    public static final String DINING_MOBILE_ORDER = "Dining Mobile Order";

    @NotNull
    public static final String DINING_PLAN = "Dining Plan";

    @NotNull
    public static final String DISABILITIES_HOTELS = "Disabilities Hotels";

    @NotNull
    public static final String DISABILITY_ACCESS_SERVICE = "Disability Access Service";

    @NotNull
    public static final String DISNEY_SHOW_TRANSLATOR = "Disney Show Translator";

    @NotNull
    public static final String DRINKING_FOUNTAINS = "Drinking Fountains";

    @NotNull
    public static final String ECV = "ECV";

    @NotNull
    public static final String ENTERTAINMENT = "Entertainment";

    @NotNull
    public static final String EPI_PEN = "Epi Pen";

    @NotNull
    public static final String EVENTS = "Events";

    @NotNull
    public static final String EVENTS_TOURS = "Events Tours";

    @NotNull
    public static final String EXPRESS_RAIL_LINK = "Express Rail Link";

    @NotNull
    public static final String EXPRESS_TRANSPORTATION = "Express Transportation";

    @NotNull
    public static final String EXTRA_MAGIC_HOUR = "Extra Magic Hour";

    @NotNull
    public static final String FASTPASS = "Fastpass";

    @NotNull
    public static final String FERRY = "Ferry";

    @NotNull
    public static final String FIRST_AID = "First Aid";

    @NotNull
    public static final String FLEX_PASSPORT = "Flex Passport";

    @NotNull
    public static final String FLORAL_GIFTS = "Floral Gifts";

    @NotNull
    public static final String FRONT_DESK_SERVICE = "Front Desk Service";

    @NotNull
    public static final String FUEL_ROD = "Fuel Rod";

    @NotNull
    public static final String FUEL_ROD_CHARGING = "Fuel Rod Charging";

    @NotNull
    public static final String GUESTS_DISABILITIES = "Guests Disabilities";

    @NotNull
    public static final String GUESTS_LIGHT_SENSITIVITY = "Guests Light Sensitivity";

    @NotNull
    public static final String GUESTS_MOBILITY_DISABILITY = "Guests Mobility Disability";

    @NotNull
    public static final String GUESTS_WITH_DISABILITIES = "Guests with Disabilities";

    @NotNull
    public static final String GUEST_EXPERIENCE = "Guest Experience";

    @NotNull
    public static final String GUEST_RELATIONS = "Guest Relations";

    @NotNull
    public static final String GUEST_SERVICES = "Guest Services";

    @NotNull
    public static final String GUEST_WIFI = "Guest WiFi";

    @NotNull
    public static final String HAND_SANITIZER_LOCATION = "Hand Sanitizer Location";

    @NotNull
    public static final String HEARING_DISABLED = "Hearing Disabled";

    @NotNull
    public static final String HOTELS = "Hotels";

    @NotNull
    public static final String HOTEL_SERVICE_CENTER = "Hotel Service Center";

    @NotNull
    public static final FacilityAnalyticsNames INSTANCE = new FacilityAnalyticsNames();

    @NotNull
    public static final String IN_ROOM_CELEBRATIONS = "In Room Celebrations";

    @NotNull
    public static final String IN_ROOM_REFRIGERATOR = "In Room Refrigerator";

    @NotNull
    public static final String KENNEL = "Kennel";

    @NotNull
    public static final String LAND = "Land";

    @NotNull
    public static final String LAUNDRY_SERVICES = "Laundry Services";

    @NotNull
    public static final String LOBBY_CONCIERGE = "Lobby Concierge";

    @NotNull
    public static final String LOCKERS = "Lockers";

    @NotNull
    public static final String LOST_AND_FOUND = "Lost and Found";

    @NotNull
    public static final String LUGGAGE_VALET_STORAGE_LOCKERS = "Luggage Valet & Storage Lockers";

    @NotNull
    public static final String MAGICAL_COIN_PRESS = "Magical Coin Press";

    @NotNull
    public static final String MAGICAL_EXPRESS = "Magical Express";

    @NotNull
    public static final String MAGICAL_EXTRAS = "Magical Extras";

    @NotNull
    public static final String MAGIC_ACCESS = "Magic Access";

    @NotNull
    public static final String MAGNETIC_FIELDS = "Magnetic Fields";

    @NotNull
    public static final String MAIL_DROP = "Mail Drop";

    @NotNull
    public static final String MAIL_SERVICES = "Mail Services";

    @NotNull
    public static final String MAX_PASS = "Max Pass";

    @NotNull
    public static final String MINNIE_VAN = "Minnie Van";

    @NotNull
    public static final String MOBILE_CHARGE_STATION = "Mobile Charge Station";

    @NotNull
    public static final String MOBILE_ORDER = "Mobile Order";

    @NotNull
    public static final String MONORAIL_TRANSPORTATION = "Monorail Transportation";

    @NotNull
    public static final String MOSQUITO_PREVENTION = "Mosquito Prevention";

    @NotNull
    public static final String NIKON_PICTURE_SPOT = "Nikon Picture Spot";

    @NotNull
    public static final String NOTARY_PUBLIC = "Notary Public";

    @NotNull
    public static final String ONLINE_CHECKIN = "Online Checkin";

    @NotNull
    public static final String ONLINE_TICKET_COLLECTION = "Online Ticket Collection";

    @NotNull
    public static final String PACKAGE_EXPRESS = "Package Express";

    @NotNull
    public static final String PACKAGE_PICKUP = "Package Pickup";

    @NotNull
    public static final String PARKING = "Parking";

    @NotNull
    public static final String PHOTO_PASS = "Photo Pass";

    @NotNull
    public static final String PHOTO_PASS_AR_ENTITY = "Photo Pass AR Entity";

    @NotNull
    public static final String PHOTO_PASS_ENTITY = "Photo Pass Entity";

    @NotNull
    public static final String PICNIC = "Picnic";

    @NotNull
    public static final String PICTURE_SPOT = "Picture Spot";

    @NotNull
    public static final String PORTABLE_PHONE_CHARGING_STATION = "Portable Phone Charging Station";

    @NotNull
    public static final String QUICK_SERVICE = "Quick Service";

    @NotNull
    public static final String QUICK_SERVICE_SPOT = "Quick Service Spot";

    @NotNull
    public static final String RECREATION = "Recreation";

    @NotNull
    public static final String RECREATION_ACTIVITY = "Recreation Activity";

    @NotNull
    public static final String RESERVATION_ACCESS = "Reservation Access";

    @NotNull
    public static final String RESORT_HOTEL_SHUTTLES = "Resort Hotel Shuttles";

    @NotNull
    public static final String RESTROOMS = "Restrooms";

    @NotNull
    public static final String RICO_BUSINESS_CENTER = "Rico Business Center";

    @NotNull
    public static final String RIDER_SWAP = "Rider Swap";

    @NotNull
    public static final String RIDER_SWITCH = "Rider Switch";

    @NotNull
    public static final String SEARCH = "Search";

    @NotNull
    public static final String SERVICES_DISABILITIES = "Services Disabilities";

    @NotNull
    public static final String SERVICE_ANIMALS = "Service Animals";

    @NotNull
    public static final String SERVICE_DESK = "Service Desk";

    @NotNull
    public static final String SHOPPING = "Shopping";

    @NotNull
    public static final String SIMPLE_STEPS = "Simple Steps";

    @NotNull
    public static final String SINGLE_RIDER = "Single Rider";

    @NotNull
    public static final String SKYLINER_TRANSPORTATION = "Skyliner Transportation";

    @NotNull
    public static final String SMOKING = "Smoking";

    @NotNull
    public static final String SPAS = "Spas";

    @NotNull
    public static final String SPAS_RECREATION = "Spas Recreation";

    @NotNull
    public static final String SPECIAL_DIETARY = "Special Dietary";

    @NotNull
    public static final String SPECIAL_EFFECTS = "Special Effects";

    @NotNull
    public static final String SPECIAL_EVENTS = "Special Events";

    @NotNull
    public static final String STROLLERS = "Strollers";

    @NotNull
    public static final String STROLLER_PARKING = "Stroller Parking";

    @NotNull
    public static final String STROLLER_RENTAL = "Stroller Rental";

    @NotNull
    public static final String TELEPHONES = "Telephones";

    @NotNull
    public static final String TICKET_CENTER = "Ticket Center";

    @NotNull
    public static final String TOURS = "Tours";

    @NotNull
    public static final String TRANSPORTATION_AND_PARKING = "Transportation And Parking";

    @NotNull
    public static final String TRANSPORTATION_BY_BUS = "Transportation By Bus";

    @NotNull
    public static final String TRANSPORTATION_MONORAIL_TRANSPORTATION = "Transportation Monorail Transportation";

    @NotNull
    public static final String TRANSPORTATION_PARKING = "Transportation Parking";

    @NotNull
    public static final String TRANSPORTATION_WATER_TRANSPORTATION = "Transportation Water Transportation";

    @NotNull
    public static final String TRAVEL_INSURANCE = "Travel Insurance";

    @NotNull
    public static final String UMBRELLA_RENTALS = "Umbrella Rentals";

    @NotNull
    public static final String UNKNOWN = "Unknown";

    @NotNull
    public static final String UNLOCK_ROOM = "Unlock Room";

    @NotNull
    public static final String VACATION_CLUB_INFO = "Vacation Club Info";

    @NotNull
    public static final String VISUAL_DISABLED = "Visual Disabled";

    @NotNull
    public static final String WAIT_TIMES = "Wait Times";

    @NotNull
    public static final String WATER_TRANSPORTATION = "Water Transportation";

    @NotNull
    public static final String WHEELCHAIR = "Wheelchair";

    @NotNull
    public static final String WHEELCHAIR_RENTALS = "Wheelchair Rentals";

    @NotNull
    public static final String WIFI = "Wifi";

    private FacilityAnalyticsNames() {
    }
}
