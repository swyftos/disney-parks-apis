package ew;

import au.w;
import com.disney.id.android.error.InternalSDKError;
import com.disney.wdpro.facility.model.Facility;
import ls.n2;
import pv.j0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DINING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a implements w {
    private static final /* synthetic */ a[] $VALUES;
    public static final a AED;
    public static final a BABY_CARE;
    public static final a BANKING;
    public static final a BY_BUS;
    public static final a BY_GUANGDONG_CROSS_BORDER_BUS;
    public static final a BY_MTR;
    public static final a BY_TAXI;
    public static final a CITY_HALL;
    public static final a CURRENCY_EXCHANGE;
    public static final a DINING;
    public static final a DINING_EVENT;
    public static final a DINING_MOBILE_ORDER;
    public static final a DRINKING_FOUNTAINS;
    public static final a ENTERTAINMENT;
    public static final a EVENTS;
    public static final a EXPRESS_RAIL_LINK;
    public static final a FASTPASS;
    public static final a FERRY;
    public static final a FIRST_AID;
    public static final a GUESTS_DISABILITIES;
    public static final a GUEST_RELATIONS;
    public static final a GUEST_SERVICES;
    public static final a GUEST_WIFI;
    public static final a HAND_SANITIZER_LOCATION;
    public static final a HOTELS;
    public static final a HOTEL_SERVICE_CENTER;
    public static final a LOST_AND_FOUND;
    public static final a LUGGAGE_VALET_STORAGE_LOCKERS;
    public static final a MAGICAL_COIN_PRESS;
    public static final a MAGIC_ACCESS;
    public static final a ONLINE_TICKET_COLLECTION;
    public static final a PACKAGE_EXPRESS;
    public static final a PARKING;
    public static final a PHOTO_PASS;
    public static final a PHOTO_PASS_ENTITY;
    public static final a PORTABLE_PHONE_CHARGING_STATION;
    public static final a RECREATION;
    public static final a RESORT_HOTEL_SHUTTLES;
    public static final a RESTROOMS;
    public static final a RIDER_SWAP;
    public static final a SERVICE_ANIMALS;
    public static final a SHOPPING;
    public static final a SMOKING;
    public static final a SPAS;
    public static final a STROLLER_PARKING;
    public static final a STROLLER_RENTAL;
    public static final a TELEPHONES;
    public static final a TOURS;
    public static final a WHEELCHAIR_RENTALS;
    private final String analyticsName;
    private final String ancestorId;
    private final Facility.FacilityDataType databaseType;
    private int finderIcon;
    private final int title;
    private final w.a type;
    public static final a UNKNOWN = new a(InternalSDKError.ErrorCodeNames.UNKNOWN, 0, w.a.UNKNOWN, j0.cb_facility_type_unknown, j0.icon_hong_kong_disney, null, null, "Unknown");
    public static final a ATTRACTIONS = new a("ATTRACTIONS", 1, w.a.ATTRACTIONS, n2.cb_facility_type_attractions, j0.icon_attractions, Facility.FacilityDataType.ATTRACTIONS, null, "Attractions");

    private static /* synthetic */ a[] $values() {
        return new a[]{UNKNOWN, ATTRACTIONS, DINING, DINING_EVENT, DINING_MOBILE_ORDER, ENTERTAINMENT, EVENTS, TOURS, SHOPPING, HOTELS, SPAS, RECREATION, GUEST_SERVICES, PHOTO_PASS, PHOTO_PASS_ENTITY, RESTROOMS, AED, BANKING, BABY_CARE, BY_BUS, BY_GUANGDONG_CROSS_BORDER_BUS, BY_MTR, BY_TAXI, CITY_HALL, GUEST_WIFI, CURRENCY_EXCHANGE, FASTPASS, DRINKING_FOUNTAINS, FIRST_AID, GUEST_RELATIONS, LOST_AND_FOUND, LUGGAGE_VALET_STORAGE_LOCKERS, MAGIC_ACCESS, MAGICAL_COIN_PRESS, ONLINE_TICKET_COLLECTION, PACKAGE_EXPRESS, PARKING, RESORT_HOTEL_SHUTTLES, SERVICE_ANIMALS, GUESTS_DISABILITIES, RIDER_SWAP, FERRY, SMOKING, STROLLER_PARKING, STROLLER_RENTAL, TELEPHONES, WHEELCHAIR_RENTALS, EXPRESS_RAIL_LINK, HOTEL_SERVICE_CENTER, HAND_SANITIZER_LOCATION, PORTABLE_PHONE_CHARGING_STATION};
    }

    static {
        w.a aVar = w.a.DINING;
        int i = n2.cb_facility_type_dining;
        int i2 = j0.icon_dining;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.DINING;
        DINING = new a("DINING", 2, aVar, i, i2, facilityDataType, null, "Dining");
        DINING_EVENT = new a("DINING_EVENT", 3, w.a.DINING_EVENT, n2.cb_facility_type_dining, j0.icon_dining_plan, Facility.FacilityDataType.DINING_EVENT, null, "Dining Event");
        DINING_MOBILE_ORDER = new a("DINING_MOBILE_ORDER", 4, aVar, j0.cb_finder_facility_dining_mobile_order, j0.icon_mobile_order_food, facilityDataType, null, "Dining Mobile Order");
        ENTERTAINMENT = new a("ENTERTAINMENT", 5, w.a.ENTERTAINMENT, n2.cb_facility_type_entertainment, j0.icon_entertainment, Facility.FacilityDataType.ENTERTAINMENT, null, "Entertainment");
        EVENTS = new a("EVENTS", 6, w.a.EVENTS, n2.cb_facility_type_events, j0.icon_tours_events, Facility.FacilityDataType.EVENTS, null, "Events");
        TOURS = new a("TOURS", 7, w.a.TOURS, n2.cb_facility_type_tours, j0.icon_tour, Facility.FacilityDataType.TOURS, null, "Tours");
        SHOPPING = new a("SHOPPING", 8, w.a.SHOPPING, n2.cb_facility_type_shopping, j0.icon_in_park_shopping, Facility.FacilityDataType.SHOPPING, null, "Shopping");
        HOTELS = new a("HOTELS", 9, w.a.HOTELS, n2.cb_facility_type_hotels, j0.icon_resorts, Facility.FacilityDataType.HOTELS, null, "Hotels");
        SPAS = new a("SPAS", 10, w.a.SPAS, n2.cb_facility_type_spas, j0.icon_spas, Facility.FacilityDataType.SPAS, null, "Spas");
        RECREATION = new a("RECREATION", 11, w.a.RECREATION, n2.cb_facility_type_recreation, j0.icon_disneyland_recreation, Facility.FacilityDataType.RECREATION, null, "Recreation");
        GUEST_SERVICES = new a("GUEST_SERVICES", 12, w.a.GUEST_SERVICES, n2.cb_facility_type_guest_services, j0.icon_guest_services, Facility.FacilityDataType.GUEST_SERVICES, null, "Guest Services");
        PHOTO_PASS = new a("PHOTO_PASS", 13, w.a.PHOTO_PASS, n2.cb_facility_type_photopass, j0.icon_photo_pass_plus, null, "gsrvcDisneyPhotoPassService;entityType=guest-service;destination=hkdl", "Photo Pass");
        PHOTO_PASS_ENTITY = new a("PHOTO_PASS_ENTITY", 14, w.a.PHOTO_PASS_ENTITY, j0.cb_facility_type_photopass, j0.icon_photo_pass_plus, Facility.FacilityDataType.PHOTOPASS, null, "Photo Pass Entity");
        RESTROOMS = new a("RESTROOMS", 15, w.a.RESTROOMS, n2.cb_facility_type_restrooms, j0.icon_restrooms, null, "gsrvcRestrooms;entityType=guest-service;destination=hkdl", "Restrooms");
        AED = new a("AED", 16, w.a.AED, n2.cb_facility_type_guest_services, j0.icon_aeds, null, "gsrvcAutomatedExternalDefibrillators;entityType=guest-service;destination=hkdl", "Guest Services");
        BANKING = new a("BANKING", 17, w.a.BANKING, n2.cb_facility_type_guest_services, j0.icon_atm_2, null, "gsrvcATMSandBanking;entityType=guest-service;destination=hkdl", "Banking");
        BABY_CARE = new a("BABY_CARE", 18, w.a.BABY_CARE, n2.cb_facility_type_guest_services, j0.icon_baby_care_center2, null, "gsrvcBabyCareCenter;entityType=guest-service;destination=hkdl", "Baby Care");
        BY_BUS = new a("BY_BUS", 19, w.a.BY_BUS, n2.cb_facility_type_guest_services, j0.icon_bus, null, "gsrvcTravelInformationbyBus;entityType=guest-service;destination=hkdl", "By Bus");
        BY_GUANGDONG_CROSS_BORDER_BUS = new a("BY_GUANGDONG_CROSS_BORDER_BUS", 20, w.a.BY_GUANGDONG_CROSS_BORDER_BUS, n2.cb_facility_type_guest_services, j0.icon_bus, null, "gsrvcCrossBorderBus;entityType=guest-service;destination=hkdl", "By Guangdong Cross Border Bus");
        BY_MTR = new a("BY_MTR", 21, w.a.BY_MTR, n2.cb_facility_type_guest_services, j0.icon_hkdl_mtr_disney_resort_line, null, "gsrvcTravelInformationbyMTR;entityType=guest-service;destination=hkdl", "By MTR");
        BY_TAXI = new a("BY_TAXI", 22, w.a.BY_TAXI, n2.cb_facility_type_guest_services, j0.icon_taxi, null, "gsrvcTravelInformationbyTaxi;entityType=guest-service;destination=hkdl", "By Taxi");
        CITY_HALL = new a("CITY_HALL", 23, w.a.CITY_HALL, n2.cb_facility_type_guest_services, j0.icon_city_hall_services, null, "gsrvcCityHall;entityType=guest-service;destination=hkdl", "City Hall");
        GUEST_WIFI = new a("GUEST_WIFI", 24, w.a.GUEST_WIFI, n2.icon_free_disney_wifi, j0.icon_free_disney_wifi, null, "gsrvcGuestWifi;entityType=guest-service;destination=hkdl", "Guest WiFi");
        CURRENCY_EXCHANGE = new a("CURRENCY_EXCHANGE", 25, w.a.CURRENCY_EXCHANGE, n2.cb_facility_type_guest_services, j0.icon_currency_exchange, null, "gsrvcCurrencyExchange;entityType=guest-service;destination=hkdl", "Currency Exchange");
        FASTPASS = new a("FASTPASS", 26, w.a.FASTPASS, n2.cb_facility_type_guest_services, j0.icon_old_fastpass, null, "gsrvcFASTPASS;entityType=guest-service;destination=hkdl", "Fastpass");
        DRINKING_FOUNTAINS = new a("DRINKING_FOUNTAINS", 27, w.a.DRINKING_FOUNTAINS, n2.cb_facility_type_guest_services, j0.icon_drinking_fountains, null, "gsrvcDrinkingFountains;entityType=guest-service;destination=hkdl", "Drinking Fountains");
        FIRST_AID = new a("FIRST_AID", 28, w.a.FIRST_AID, n2.cb_facility_type_guest_services, j0.icon_first_aid, null, "gsrvcFirstAidStation;entityType=guest-service;destination=hkdl", "First Aid");
        GUEST_RELATIONS = new a("GUEST_RELATIONS", 29, w.a.GUEST_RELATIONS, n2.cb_facility_type_guest_services, j0.icon_guest_services, null, "gsrvcGuestRelations;entityType=guest-service;destination=hkdl", "Guest Relations");
        LOST_AND_FOUND = new a("LOST_AND_FOUND", 30, w.a.LOST_AND_FOUND, n2.cb_facility_type_guest_services, j0.icon_lost_found, null, "gsrvcLostandFound;entityType=guest-service;destination=hkdl", "Lost and Found");
        LUGGAGE_VALET_STORAGE_LOCKERS = new a("LUGGAGE_VALET_STORAGE_LOCKERS", 31, w.a.LUGGAGE_VALET_STORAGE_LOCKERS, n2.cb_facility_type_guest_services, j0.icon_guest_storage, null, "gsrvcLuggageValetServiceandStorageLockers;entityType=guest-service;destination=hkdl", "Luggage Valet & Storage Lockers");
        MAGIC_ACCESS = new a("MAGIC_ACCESS", 32, w.a.MAGIC_ACCESS, n2.cb_facility_type_guest_services, j0.icon_hkdl_magic_access, null, "gsrvcMagicAccessMemberServiceCentre;entityType=guest-service;destination=hkdl", "Magic Access");
        MAGICAL_COIN_PRESS = new a("MAGICAL_COIN_PRESS", 33, w.a.MAGICAL_COIN_PRESS, n2.cb_facility_type_guest_services, j0.icon_magical_coin_press_machine, null, "gsrvcMagicCoinPress;entityType=guest-service;destination=hkdl", "Magical Coin Press");
        ONLINE_TICKET_COLLECTION = new a("ONLINE_TICKET_COLLECTION", 34, w.a.ONLINE_TICKET_COLLECTION, n2.cb_facility_type_guest_services, j0.icon_tickets, null, "gsrvcTicketCollectionLocations;entityType=guest-service;destination=hkdl", "Online Ticket Collection");
        PACKAGE_EXPRESS = new a("PACKAGE_EXPRESS", 35, w.a.PACKAGE_EXPRESS, n2.cb_facility_type_guest_services, j0.icon_package_express, null, "gsrvcPackageExpress;entityType=guest-service;destination=hkdl", "Package Express");
        PARKING = new a("PARKING", 36, w.a.PARKING, n2.cb_facility_type_guest_services, j0.icon_parking_lot, null, "gsrvcParking;entityType=guest-service;destination=hkdl", "Parking");
        RESORT_HOTEL_SHUTTLES = new a("RESORT_HOTEL_SHUTTLES", 37, w.a.RESORT_HOTEL_SHUTTLES, n2.cb_facility_type_guest_services, j0.icon_shuttle_bus, null, "gsrvcGettingAroundHongKongResort;entityType=guest-service;destination=hkdl", "Resort Hotel Shuttles");
        SERVICE_ANIMALS = new a("SERVICE_ANIMALS", 38, w.a.SERVICE_ANIMALS, n2.cb_facility_type_guest_services, j0.icon_service_dog, null, "gsrvcServiceAnimals;entityType=guest-service;destination=hkdl", "Service Animals");
        GUESTS_DISABILITIES = new a("GUESTS_DISABILITIES", 39, w.a.GUESTS_DISABILITIES, n2.cb_facility_type_guest_services, j0.icon_disabilities_services, null, "gsrvcServicesforGuestswithDisabilities;entityType=guest-service;destination=hkdl", "Guests with Disabilities");
        RIDER_SWAP = new a("RIDER_SWAP", 40, w.a.RIDER_SWAP, n2.cb_facility_type_guest_services, j0.icon_rider_swap, null, "gsrvcParentGuardianRideSwitch;entityType=guest-service;destination=hkdl", "Rider Swap");
        w.a aVar2 = w.a.WHEELCHAIR_RENTALS;
        FERRY = new a("FERRY", 41, aVar2, n2.cb_facility_type_guest_services, j0.icon_ferry, null, "gsrvcTravelInformationbyFerry;entityType=guest-service;destination=hkdl", "Ferry");
        SMOKING = new a("SMOKING", 42, w.a.SMOKING, n2.cb_facility_type_guest_services, j0.icon_smoking_area, null, "gsrvcSmokingAreas;entityType=guest-service;destination=hkdl", "Smoking");
        STROLLER_PARKING = new a("STROLLER_PARKING", 43, w.a.STROLLER_PARKING, n2.cb_facility_type_guest_services, j0.icon_stroller_parking, null, "gsrvcStrollerParkingArea;entityType=guest-service;destination=hkdl", "Stroller Parking");
        STROLLER_RENTAL = new a("STROLLER_RENTAL", 44, w.a.STROLLERS, n2.cb_facility_type_guest_services, j0.icon_strollers, null, "gsrvcStrollerRental;entityType=guest-service;destination=hkdl", "Stroller Rental");
        TELEPHONES = new a("TELEPHONES", 45, w.a.TELEPHONES, n2.cb_facility_type_guest_services, j0.icon_call, null, "gsrvcTelephones;entityType=guest-service;destination=hkdl", "Telephones");
        WHEELCHAIR_RENTALS = new a("WHEELCHAIR_RENTALS", 46, aVar2, n2.cb_facility_type_guest_services, j0.icon_wheelchari_rental, null, "gsrvcWheelchairRental;entityType=guest-service;destination=hkdl", "Wheelchair Rentals");
        EXPRESS_RAIL_LINK = new a("EXPRESS_RAIL_LINK", 47, w.a.EXPRESS_RAIL_LINK, n2.cb_facility_type_guest_services, j0.icon_by_train, null, "gsrvcExpressRailLink;entityType=guest-service;destination=hkdl", "Express Rail Link");
        HOTEL_SERVICE_CENTER = new a("HOTEL_SERVICE_CENTER", 48, w.a.HOTEL_SERVICE_CENTER, n2.cb_facility_type_guest_services, j0.icon_front_desk, null, "gsrvcHotelServiceCenter;entityType=guest-service;destination=hkdl", "Hotel Service Center");
        HAND_SANITIZER_LOCATION = new a("HAND_SANITIZER_LOCATION", 49, w.a.HAND_SANITIZER_LOCATION, n2.cb_facility_type_guest_services, j0.icon_hkdl_hand_sanitizer_location, null, "gsrvcHandSanitizerLocations;entityType=guest-service;destination=hkdl", "Hand Sanitizer Location");
        PORTABLE_PHONE_CHARGING_STATION = new a("PORTABLE_PHONE_CHARGING_STATION", 50, w.a.PORTABLE_PHONE_CHARGING_STATION, n2.cb_facility_type_guest_services, j0.icon_hkdl_phone_charger, null, "gsrvcPortablePhoneChargers;entityType=guest-service;destination=hkdl", "Portable Phone Charging Station");
        $VALUES = $values();
    }

    private a(String str, int i, w.a aVar, int i2, int i3, Facility.FacilityDataType facilityDataType, String str2, String str3) {
        super(str, i);
        this.type = aVar;
        this.title = i2;
        setFinderIcon(i3);
        this.databaseType = facilityDataType;
        this.ancestorId = str2;
        this.analyticsName = str3;
    }

    private void setFinderIcon(int i) {
        if (i == 0) {
            this.finderIcon = j0.icon_information;
        } else {
            this.finderIcon = i;
        }
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    @Override // au.w
    public String analyticsName() {
        return this.analyticsName;
    }

    @Override // au.w
    public String getAncestorId() {
        return this.ancestorId;
    }

    @Override // au.w
    public Facility.FacilityDataType getDatabaseType() {
        Facility.FacilityDataType facilityDataType = this.databaseType;
        return facilityDataType != null ? facilityDataType : Facility.FacilityDataType.UNKNOWN;
    }

    public int getFinderIcon() {
        return this.finderIcon;
    }

    @Override // au.w
    public int getTitle() {
        return this.title;
    }

    @Override // au.w
    public w.a getType() {
        return this.type;
    }

    public boolean isGuestService() {
        return n2.cb_facility_type_guest_services == getTitle() || this == RESTROOMS || this == PHOTO_PASS;
    }
}
