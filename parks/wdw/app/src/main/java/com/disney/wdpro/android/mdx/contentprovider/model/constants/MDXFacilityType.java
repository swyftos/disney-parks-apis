package com.disney.wdpro.android.mdx.contentprovider.model.constants;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.wdpro.facility.model.Facility;
import gp.w;
import vk.k;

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
/* JADX INFO: loaded from: classes32.dex */
public final class MDXFacilityType implements w {
    private static final /* synthetic */ MDXFacilityType[] $VALUES;
    public static final MDXFacilityType AED;
    public static final MDXFacilityType AIRLINE_CHECKIN;
    public static final MDXFacilityType ATM;
    public static final MDXFacilityType AUDIO_TOURS;
    public static final MDXFacilityType BABY_CARE;
    public static final MDXFacilityType BUILDINGS;
    public static final MDXFacilityType BUS_STOP;
    public static final MDXFacilityType BY_BUS;
    public static final MDXFacilityType CAKES;
    public static final MDXFacilityType CAR_CARE_SERVICE;
    public static final MDXFacilityType CAR_RENTALS;
    public static final MDXFacilityType CELEBRATIONS;
    public static final MDXFacilityType CHECKOUT;
    public static final MDXFacilityType CHILD_CARE_SERVICES;
    public static final MDXFacilityType CLUB_33;
    public static final MDXFacilityType COGNITIVE_DISABILITIES;
    public static final MDXFacilityType COIN_PRESS_MACHINES;
    public static final MDXFacilityType CRIBS_PLAYPENS;
    public static final MDXFacilityType DELUXE_DINING_PLAN;
    public static final MDXFacilityType DINING;
    public static final MDXFacilityType DINING_EVENT;
    public static final MDXFacilityType DINING_EVENT_MOBILE_ORDER;
    public static final MDXFacilityType DINING_MOBILE_ORDER;
    public static final MDXFacilityType DINING_PLAN;
    public static final MDXFacilityType DISABILITIES_HOTELS;
    public static final MDXFacilityType DISABILITY_ACCESS_SERVICE;
    public static final MDXFacilityType DISNEY_SHOW_TRANSLATOR;
    public static final MDXFacilityType ECV;
    public static final MDXFacilityType ENTERTAINMENT;
    public static final MDXFacilityType EPI_PEN;
    public static final MDXFacilityType EVENTS;
    public static final MDXFacilityType EVENTS_TOURS;
    public static final MDXFacilityType EXPRESS_TRANSPORTATION;
    public static final MDXFacilityType EXTRA_MAGIC_HOUR;
    public static final MDXFacilityType FASTPASS;
    public static final MDXFacilityType FIRST_AID;
    public static final MDXFacilityType FLORAL_GIFTS;
    public static final MDXFacilityType FRONT_DESK_SERVICE;
    public static final MDXFacilityType FUEL_ROD_CHARGING;
    public static final MDXFacilityType GUESTS_DISABILITIES;
    public static final MDXFacilityType GUESTS_LIGHT_SENSITIVITY;
    public static final MDXFacilityType GUESTS_MOBILITY_DISABILITY;
    public static final MDXFacilityType GUEST_EXPERIENCE;
    public static final MDXFacilityType GUEST_RELATIONS;
    public static final MDXFacilityType GUEST_SERVICES;
    public static final MDXFacilityType HEARING_DISABLED;
    public static final MDXFacilityType HOTELS;
    public static final MDXFacilityType IN_ROOM_CELEBRATIONS;
    public static final MDXFacilityType IN_ROOM_REFRIGERATOR;
    public static final MDXFacilityType KENNEL;
    public static final MDXFacilityType LAUNDRY_SERVICES;
    public static final MDXFacilityType LOBBY_CONCIERGE;
    public static final MDXFacilityType LOCKERS;
    public static final MDXFacilityType LOST_AND_FOUND;
    public static final MDXFacilityType MAGICAL_EXPRESS;
    public static final MDXFacilityType MAGICAL_EXTRAS;
    public static final MDXFacilityType MAGNETIC_FIELDS;
    public static final MDXFacilityType MAIL_DROP;
    public static final MDXFacilityType MINNIE_VAN;
    public static final MDXFacilityType MOBILE_CHARGE_STATION;
    public static final MDXFacilityType MOBILE_ORDER;
    public static final MDXFacilityType MONORAIL_TRANSPORTATION;
    public static final MDXFacilityType MOSQUITO_PREVENTION;
    public static final MDXFacilityType NIKON_PICTURE_SPOT;
    public static final MDXFacilityType NOTARY_PUBLIC;
    public static final MDXFacilityType ONLINE_CHECKIN;
    public static final MDXFacilityType PACKAGE_PICKUP;
    public static final MDXFacilityType PARKING;
    public static final MDXFacilityType PHOTO_PASS;
    public static final MDXFacilityType PHOTO_PASS_AR_ENTITY;
    public static final MDXFacilityType PHOTO_PASS_ENTITY;
    public static final MDXFacilityType PICNIC;
    public static final MDXFacilityType PICTURE_SPOT;
    public static final MDXFacilityType QUICK_SERVICE;
    public static final MDXFacilityType QUICK_SERVICE_SPOT;
    public static final MDXFacilityType RECREATION;
    public static final MDXFacilityType RECREATION_ACTIVITY;
    public static final MDXFacilityType RESTROOMS;
    public static final MDXFacilityType RICO_BUSINESS_CENTER;
    public static final MDXFacilityType RIDER_SWAP;
    public static final MDXFacilityType SEARCH;
    public static final MDXFacilityType SERVICE_ANIMALS;
    public static final MDXFacilityType SHOPPING;
    public static final MDXFacilityType SIMPLE_STEPS;
    public static final MDXFacilityType SMOKING;
    public static final MDXFacilityType SPAS;
    public static final MDXFacilityType SPECIAL_DIETARY;
    public static final MDXFacilityType SPECIAL_EFFECTS;
    public static final MDXFacilityType STROLLERS;
    public static final MDXFacilityType TICKET_CENTER;
    public static final MDXFacilityType TOURS;
    public static final MDXFacilityType TRANSPORTATION_AND_PARKING;
    public static final MDXFacilityType TRANSPORTATION_BY_BUS;
    public static final MDXFacilityType TRANSPORTATION_MONORAIL_TRANSPORTATION;
    public static final MDXFacilityType TRANSPORTATION_PARKING;
    public static final MDXFacilityType TRANSPORTATION_SKYLINER;
    public static final MDXFacilityType TRANSPORTATION_WATER_TRANSPORTATION;
    public static final MDXFacilityType TRAVEL_INSURANCE;
    public static final MDXFacilityType UMBRELLA_RENTALS;
    public static final MDXFacilityType UNLOCK_ROOM;
    public static final MDXFacilityType VACATION_CLUB_INFO;
    public static final MDXFacilityType VISUAL_DISABLED;
    public static final MDXFacilityType WAIT_TIMES;
    public static final MDXFacilityType WATER_TRANSPORTATION;
    public static final MDXFacilityType WHEELCHAIR;
    public static final MDXFacilityType WIFI;
    private final String analyticsName;
    private String ancestorId;
    private Facility.FacilityDataType databaseType;
    private int finderIcon;
    private int title;
    private w.a type;
    public static final MDXFacilityType UNKNOWN = new MDXFacilityType(InternalSDKError.ErrorCodeNames.UNKNOWN, 0, w.a.UNKNOWN, k.cb_facility_type_unknown, k.icon_mdx, null, null, "Unknown");
    public static final MDXFacilityType LAND = new MDXFacilityType("LAND", 1, w.a.LAND, k.cb_facility_type_land, k.icon_mdx, Facility.FacilityDataType.LAND, null, "Land");
    public static final MDXFacilityType ATTRACTIONS = new MDXFacilityType("ATTRACTIONS", 2, w.a.ATTRACTIONS, k.cb_facility_type_attractions, k.icon_attractions, Facility.FacilityDataType.ATTRACTIONS, null, "Attractions");
    public static final MDXFacilityType CHARACTERS = new MDXFacilityType("CHARACTERS", 3, w.a.CHARACTERS, k.cb_facility_type_characters, k.icon_characters, null, null, "Characters");

    private static /* synthetic */ MDXFacilityType[] $values() {
        return new MDXFacilityType[]{UNKNOWN, LAND, ATTRACTIONS, CHARACTERS, DINING, DINING_MOBILE_ORDER, DINING_EVENT, DINING_EVENT_MOBILE_ORDER, ENTERTAINMENT, EVENTS, TOURS, EVENTS_TOURS, SHOPPING, HOTELS, SPAS, RECREATION, RECREATION_ACTIVITY, GUEST_SERVICES, WAIT_TIMES, TRANSPORTATION_AND_PARKING, PHOTO_PASS, PHOTO_PASS_ENTITY, PHOTO_PASS_AR_ENTITY, AUDIO_TOURS, RESTROOMS, SEARCH, TRANSPORTATION_WATER_TRANSPORTATION, TRANSPORTATION_PARKING, TRANSPORTATION_MONORAIL_TRANSPORTATION, TRANSPORTATION_BY_BUS, TRANSPORTATION_SKYLINER, KENNEL, LOST_AND_FOUND, EXTRA_MAGIC_HOUR, CELEBRATIONS, SMOKING, PICTURE_SPOT, ATM, HEARING_DISABLED, FIRST_AID, ECV, FASTPASS, PARKING, EPI_PEN, WHEELCHAIR, BABY_CARE, PICNIC, SPECIAL_DIETARY, GUEST_RELATIONS, AED, VISUAL_DISABLED, LOCKERS, STROLLERS, SERVICE_ANIMALS, BY_BUS, WATER_TRANSPORTATION, BUS_STOP, CAR_CARE_SERVICE, VACATION_CLUB_INFO, MONORAIL_TRANSPORTATION, PACKAGE_PICKUP, RIDER_SWAP, NIKON_PICTURE_SPOT, MOBILE_CHARGE_STATION, DISNEY_SHOW_TRANSLATOR, LAUNDRY_SERVICES, RICO_BUSINESS_CENTER, MAGICAL_EXPRESS, AIRLINE_CHECKIN, FRONT_DESK_SERVICE, CHILD_CARE_SERVICES, MAIL_DROP, NOTARY_PUBLIC, CRIBS_PLAYPENS, BUILDINGS, CAR_RENTALS, COIN_PRESS_MACHINES, EXPRESS_TRANSPORTATION, FUEL_ROD_CHARGING, IN_ROOM_REFRIGERATOR, LOBBY_CONCIERGE, MOSQUITO_PREVENTION, ONLINE_CHECKIN, UMBRELLA_RENTALS, FLORAL_GIFTS, SIMPLE_STEPS, CAKES, CHECKOUT, CLUB_33, DISABILITY_ACCESS_SERVICE, DELUXE_DINING_PLAN, DINING_PLAN, QUICK_SERVICE, TICKET_CENTER, GUEST_EXPERIENCE, GUESTS_DISABILITIES, IN_ROOM_CELEBRATIONS, MAGICAL_EXTRAS, MAGNETIC_FIELDS, MINNIE_VAN, MOBILE_ORDER, QUICK_SERVICE_SPOT, COGNITIVE_DISABILITIES, DISABILITIES_HOTELS, GUESTS_LIGHT_SENSITIVITY, GUESTS_MOBILITY_DISABILITY, SPECIAL_EFFECTS, TRAVEL_INSURANCE, UNLOCK_ROOM, WIFI};
    }

    static {
        w.a aVar = w.a.DINING;
        int i = k.cb_facility_type_dining;
        int i2 = k.icon_dining;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.DINING;
        DINING = new MDXFacilityType("DINING", 4, aVar, i, i2, facilityDataType, null, "Dining");
        DINING_MOBILE_ORDER = new MDXFacilityType("DINING_MOBILE_ORDER", 5, aVar, k.cb_finder_facility_dining_mobile_order, k.icon_mobile_order_food, facilityDataType, null, "Dining Mobile Order");
        w.a aVar2 = w.a.DINING_EVENT;
        int i3 = k.cb_facility_type_dining;
        int i4 = k.icon_dining;
        Facility.FacilityDataType facilityDataType2 = Facility.FacilityDataType.DINING_EVENT;
        DINING_EVENT = new MDXFacilityType("DINING_EVENT", 6, aVar2, i3, i4, facilityDataType2, null, "Dining Event");
        DINING_EVENT_MOBILE_ORDER = new MDXFacilityType("DINING_EVENT_MOBILE_ORDER", 7, aVar2, k.cb_finder_facility_dining_mobile_order, k.icon_mobile_order_food, facilityDataType2, null, "Dining Event Mobile Order");
        ENTERTAINMENT = new MDXFacilityType("ENTERTAINMENT", 8, w.a.ENTERTAINMENT, k.cb_facility_type_entertainment, k.icon_entertainment, Facility.FacilityDataType.ENTERTAINMENT, null, "Entertainment");
        w.a aVar3 = w.a.EVENTS;
        int i5 = k.cb_facility_type_events;
        int i6 = k.icon_tours_events;
        Facility.FacilityDataType facilityDataType3 = Facility.FacilityDataType.EVENTS;
        EVENTS = new MDXFacilityType("EVENTS", 9, aVar3, i5, i6, facilityDataType3, null, "Events");
        TOURS = new MDXFacilityType("TOURS", 10, w.a.TOURS, k.cb_facility_type_tours, k.icon_tour, Facility.FacilityDataType.TOURS, null, "Tours");
        EVENTS_TOURS = new MDXFacilityType("EVENTS_TOURS", 11, w.a.EVENTS_TOURS, k.cb_facility_type_events_and_tours, k.icon_tours_events, facilityDataType3, null, "Events Tours");
        SHOPPING = new MDXFacilityType("SHOPPING", 12, w.a.SHOPPING, k.cb_facility_type_shopping, k.icon_in_park_shopping, Facility.FacilityDataType.SHOPPING, null, "Shopping");
        HOTELS = new MDXFacilityType("HOTELS", 13, w.a.HOTELS, k.cb_facility_type_hotels, k.icon_resorts, Facility.FacilityDataType.HOTELS, null, "Hotels");
        SPAS = new MDXFacilityType("SPAS", 14, w.a.SPAS, k.cb_facility_type_spas, k.icon_spas, Facility.FacilityDataType.SPAS, null, "Spas");
        RECREATION = new MDXFacilityType("RECREATION", 15, w.a.RECREATION, k.cb_facility_type_recreation, k.icon_disneyland_recreation, Facility.FacilityDataType.RECREATION, null, "Recreation");
        RECREATION_ACTIVITY = new MDXFacilityType("RECREATION_ACTIVITY", 16, w.a.RECREATION_ACTIVITY, k.cb_facility_type_recreation, k.icon_disneyland_recreation, Facility.FacilityDataType.RECREATION_ACTIVITY, null, "Recreation Activity");
        GUEST_SERVICES = new MDXFacilityType("GUEST_SERVICES", 17, w.a.GUEST_SERVICES, k.cb_facility_type_guest_services, k.icon_guest_services, Facility.FacilityDataType.GUEST_SERVICES, null, "Guest Services");
        WAIT_TIMES = new MDXFacilityType("WAIT_TIMES", 18, w.a.WAIT_TIMES, k.cb_facility_type_wait_times, k.icon_time, null, null, "Wait Times");
        TRANSPORTATION_AND_PARKING = new MDXFacilityType("TRANSPORTATION_AND_PARKING", 19, w.a.TRANSPORTATION_AND_PARKING, k.cb_facility_type_transportation_and_parking, k.icon_transportation_and_parking, Facility.FacilityDataType.TRANSPORTATION, null, "Transportation And Parking");
        PHOTO_PASS = new MDXFacilityType("PHOTO_PASS", 20, w.a.PHOTO_PASS, k.cb_facility_type_photopass, k.icon_photo_pass_plus, null, "16664372;entityType=guest-service", "Photo Pass");
        w.a aVar4 = w.a.PHOTO_PASS_ENTITY;
        int i7 = k.cb_facility_type_photopass;
        int i8 = k.icon_photo_pass_plus;
        Facility.FacilityDataType facilityDataType4 = Facility.FacilityDataType.PHOTOPASS;
        PHOTO_PASS_ENTITY = new MDXFacilityType("PHOTO_PASS_ENTITY", 21, aVar4, i7, i8, facilityDataType4, null, "Photo Pass Entity");
        PHOTO_PASS_AR_ENTITY = new MDXFacilityType("PHOTO_PASS_AR_ENTITY", 22, aVar4, k.cb_facility_type_photopass, k.icon_photo_pass_ar, facilityDataType4, null, "Photo Pass AR Entity");
        AUDIO_TOURS = new MDXFacilityType("AUDIO_TOURS", 23, w.a.AUDIO_TOURS, k.cb_facility_type_audio_tours, k.icon_translation_devices, Facility.FacilityDataType.AUDIO_TOUR, null, "Audio Tours");
        RESTROOMS = new MDXFacilityType("RESTROOMS", 24, w.a.RESTROOMS, k.cb_facility_type_restrooms, k.icon_restrooms, null, "345225;entityType=guest-service", "Restrooms");
        SEARCH = new MDXFacilityType("SEARCH", 25, w.a.SEARCH, -1, 0, null, null, "Search");
        w.a aVar5 = w.a.WATER_TRANSPORTATION;
        TRANSPORTATION_WATER_TRANSPORTATION = new MDXFacilityType("TRANSPORTATION_WATER_TRANSPORTATION", 26, aVar5, k.icon_transportation_and_parking, k.icon_boat, null, "86076;entityType=transportation", "Transportation Water Transportation");
        w.a aVar6 = w.a.PARKING;
        TRANSPORTATION_PARKING = new MDXFacilityType("TRANSPORTATION_PARKING", 27, aVar6, k.icon_transportation_and_parking, k.icon_parking_lot, null, "51009;entityType=transportation", "Transportation Parking");
        w.a aVar7 = w.a.MONORAIL_TRANSPORTATION;
        TRANSPORTATION_MONORAIL_TRANSPORTATION = new MDXFacilityType("TRANSPORTATION_MONORAIL_TRANSPORTATION", 28, aVar7, k.icon_transportation_and_parking, k.icon_monorail, null, "87014;entityType=transportation", "Transportation Monorail Transportation");
        w.a aVar8 = w.a.BY_BUS;
        TRANSPORTATION_BY_BUS = new MDXFacilityType("TRANSPORTATION_BY_BUS", 29, aVar8, k.icon_transportation_and_parking, k.icon_free_shuttle, null, "87622;entityType=transportation", "Transportation By Bus");
        TRANSPORTATION_SKYLINER = new MDXFacilityType("TRANSPORTATION_SKYLINER", 30, w.a.SKYLINER_TRANSPORTATION, k.icon_transportation_and_parking, k.icon_skyliner, null, "19256186;entityType=transportation", "Skyliner Transportation");
        KENNEL = new MDXFacilityType("KENNEL", 31, w.a.KENNEL, k.cb_facility_type_guest_services, k.icon_kennel, null, "31464;entityType=guest-service", "Kennel");
        LOST_AND_FOUND = new MDXFacilityType("LOST_AND_FOUND", 32, w.a.LOST_AND_FOUND, k.cb_facility_type_guest_services, k.icon_lost_found, null, "31757;entityType=guest-service", "Lost and Found");
        EXTRA_MAGIC_HOUR = new MDXFacilityType("EXTRA_MAGIC_HOUR", 33, w.a.EXTRA_MAGIC_HOUR, k.cb_facility_type_guest_services, k.icon_magic_morning, null, "17052887;entityType=guest-service", "Extra Magic Hour");
        CELEBRATIONS = new MDXFacilityType("CELEBRATIONS", 34, w.a.CELEBRATIONS, k.cb_facility_type_guest_services, k.icon_celebration, null, "16214620;entityType=guest-service", "Celebrations");
        SMOKING = new MDXFacilityType("SMOKING", 35, w.a.SMOKING, k.cb_facility_type_guest_services, k.icon_smoking_area, null, "345229;entityType=guest-service", "Smoking");
        PICTURE_SPOT = new MDXFacilityType("PICTURE_SPOT", 36, w.a.PICTURE_SPOT, k.cb_facility_type_guest_services, k.icon_kodak_picture_spot, null, "424169;entityType=guest-service", "Picture Spot");
        ATM = new MDXFacilityType("ATM", 37, w.a.ATM, k.cb_facility_type_guest_services, k.icon_atm_2, null, "363674;entityType=guest-service", "ATM");
        HEARING_DISABLED = new MDXFacilityType("HEARING_DISABLED", 38, w.a.HEARING_DISABLED, k.cb_facility_type_guest_services, k.icon_guest_services, null, "16892676;entityType=guest-service", "Hearing Disabled");
        FIRST_AID = new MDXFacilityType("FIRST_AID", 39, w.a.FIRST_AID, k.cb_facility_type_guest_services, k.icon_first_aid, null, "43476;entityType=guest-service", "First Aid");
        ECV = new MDXFacilityType("ECV", 40, w.a.ECV, k.cb_facility_type_guest_services, k.icon_ecv, null, "42198;entityType=guest-service", "ECV");
        FASTPASS = new MDXFacilityType("FASTPASS", 41, w.a.FASTPASS, k.cb_facility_type_guest_services, k.icon_fastpass_plus, null, "17624717;entityType=guest-service", "Fastpass");
        PARKING = new MDXFacilityType("PARKING", 42, aVar6, k.cb_facility_type_guest_services, k.icon_parking_lot, null, "51009;entityType=guest-service", "Parking");
        EPI_PEN = new MDXFacilityType("EPI_PEN", 43, w.a.EPI_PEN, k.cb_facility_type_guest_services, k.icon_epi_pen, null, "18090196;entityType=guest-service", "Epi Pen");
        WHEELCHAIR = new MDXFacilityType("WHEELCHAIR", 44, w.a.WHEELCHAIR, k.cb_facility_type_guest_services, k.icon_wheelchari_rental, null, "34065;entityType=guest-service", "Wheelchair");
        BABY_CARE = new MDXFacilityType("BABY_CARE", 45, w.a.BABY_CARE, k.cb_facility_type_guest_services, k.icon_baby_care_center2, null, "15111;entityType=guest-service", "Baby Care");
        PICNIC = new MDXFacilityType("PICNIC", 46, w.a.PICNIC, k.cb_facility_type_guest_services, k.icon_picnic_area, null, "424159;entityType=guest-service", "Picnic");
        SPECIAL_DIETARY = new MDXFacilityType("SPECIAL_DIETARY", 47, w.a.SPECIAL_DIETARY, k.cb_facility_type_guest_services, k.icon_special_dietary_needs, null, "16892678;entityType=guest-service", "Special Dietary");
        GUEST_RELATIONS = new MDXFacilityType("GUEST_RELATIONS", 48, w.a.GUEST_RELATIONS, k.cb_facility_type_guest_services, k.icon_concierge, null, "424118;entityType=guest-service", "Guest Relations");
        AED = new MDXFacilityType("AED", 49, w.a.AED, k.cb_facility_type_guest_services, k.icon_aeds, null, "70157;entityType=guest-service", "Guest Services");
        VISUAL_DISABLED = new MDXFacilityType("VISUAL_DISABLED", 50, w.a.VISUAL_DISABLED, k.cb_facility_type_guest_services, k.icon_dlp_visual_disabilities, null, "16892679;entityType=guest-service", "Visual Disabled");
        LOCKERS = new MDXFacilityType("LOCKERS", 51, w.a.LOCKERS, k.cb_facility_type_guest_services, k.icon_locker_rentals, null, "16892677;entityType=guest-service", "Lockers");
        STROLLERS = new MDXFacilityType("STROLLERS", 52, w.a.STROLLERS, k.cb_facility_type_guest_services, k.icon_strollers, null, "31628;entityType=guest-service", "Strollers");
        SERVICE_ANIMALS = new MDXFacilityType("SERVICE_ANIMALS", 53, w.a.SERVICE_ANIMALS, k.cb_facility_type_guest_services, k.icon_service_dog, null, "345298;entityType=guest-service", "Service Animals");
        BY_BUS = new MDXFacilityType("BY_BUS", 54, aVar8, k.cb_facility_type_guest_services, k.icon_free_shuttle, null, "87622;entityType=guest-service", "By Bus");
        WATER_TRANSPORTATION = new MDXFacilityType("WATER_TRANSPORTATION", 55, aVar5, k.cb_facility_type_guest_services, k.icon_boat, null, "86076;entityType=guest-service", "Water Transportation");
        BUS_STOP = new MDXFacilityType("BUS_STOP", 56, aVar8, k.cb_facility_type_guest_services, k.icon_bus, null, "18359626;entityType=guest-service", "Bus Stop");
        CAR_CARE_SERVICE = new MDXFacilityType("CAR_CARE_SERVICE", 57, w.a.CAR_CARE_SERVICE, k.cb_facility_type_guest_services, k.icon_dlp_travel_by_car, null, "16996363;entityType=guest-service", "Car Care Service");
        VACATION_CLUB_INFO = new MDXFacilityType("VACATION_CLUB_INFO", 58, w.a.VACATION_CLUB_INFO, k.cb_facility_type_guest_services, k.icon_disney_vacation_club_info, null, "345416;entityType=guest-service", "Vacation Club Info");
        MONORAIL_TRANSPORTATION = new MDXFacilityType("MONORAIL_TRANSPORTATION", 59, aVar7, k.cb_facility_type_guest_services, k.icon_monorail, null, "87014;entityType=guest-service", "Monorail Transportation");
        PACKAGE_PICKUP = new MDXFacilityType("PACKAGE_PICKUP", 60, w.a.PACKAGE_PICKUP, k.cb_facility_type_guest_services, k.icon_package_express, null, "53464;entityType=guest-service", "Package Pickup");
        RIDER_SWAP = new MDXFacilityType("RIDER_SWAP", 61, w.a.RIDER_SWAP, k.cb_facility_type_guest_services, k.icon_rider_swap, null, "80012298;entityType=guest-service", "Rider Swap");
        NIKON_PICTURE_SPOT = new MDXFacilityType("NIKON_PICTURE_SPOT", 62, w.a.NIKON_PICTURE_SPOT, k.cb_facility_type_guest_services, k.icon_nikon_picture_spot, null, "345232;entityType=guest-service", "Nikon Picture Spot");
        MOBILE_CHARGE_STATION = new MDXFacilityType("MOBILE_CHARGE_STATION", 63, w.a.CHARGE_STATION, k.cb_facility_type_guest_services, k.icon_mobile_charging_station, null, "17359461;entityType=guest-service", "Mobile Charge Station");
        DISNEY_SHOW_TRANSLATOR = new MDXFacilityType("DISNEY_SHOW_TRANSLATOR", 64, w.a.TRANSLATORS, k.cb_facility_type_guest_services, k.icon_translation_devices, null, "80012296;entityType=guest-service", "Disney Show Translator");
        LAUNDRY_SERVICES = new MDXFacilityType("LAUNDRY_SERVICES", 65, w.a.LAUNDRY_SERVICES, k.cb_facility_type_guest_services, k.icon_laundry, null, "34229;entityType=guest-service", "Laundry Services");
        RICO_BUSINESS_CENTER = new MDXFacilityType("RICO_BUSINESS_CENTER", 66, w.a.BUSINESS_CENTER, k.cb_facility_type_guest_services, k.icon_business_center, null, "53217;entityType=guest-service", "Rico Business Center");
        MAGICAL_EXPRESS = new MDXFacilityType("MAGICAL_EXPRESS", 67, w.a.MAGICAL_COIN_PRESS, k.cb_facility_type_guest_services, k.icon_disney_express_luggage, null, "16892674;entityType=guest-service", "Magical Express");
        AIRLINE_CHECKIN = new MDXFacilityType("AIRLINE_CHECKIN", 68, w.a.AIRLINE_CHECKIN, k.cb_facility_type_guest_services, k.icon_flight, null, "25917;entityType=guest-service", "Airline Checkin");
        FRONT_DESK_SERVICE = new MDXFacilityType("FRONT_DESK_SERVICE", 69, w.a.FRONT_DESK_SERVICE, k.cb_facility_type_guest_services, k.icon_front_desk, null, "16908;entityType=guest-service", "Front Desk Service");
        CHILD_CARE_SERVICES = new MDXFacilityType("CHILD_CARE_SERVICES", 70, w.a.CHILDCARE, k.cb_facility_type_guest_services, k.icon_visiting_with_children, null, "16955710;entityType=guest-service", "Child Care Services");
        MAIL_DROP = new MDXFacilityType("MAIL_DROP", 71, w.a.MAIL_DROP, k.cb_facility_type_guest_services, k.icon_package_pick_up, null, "127303;entityType=guest-service", "Mail Drop");
        NOTARY_PUBLIC = new MDXFacilityType("NOTARY_PUBLIC", 72, w.a.NOTARY_PUBLIC, k.cb_facility_type_guest_services, k.icon_written_aids, null, "16615;entityType=guest-service", "Notary Public");
        CRIBS_PLAYPENS = new MDXFacilityType("CRIBS_PLAYPENS", 73, w.a.CRIBS_PLAYPENS, k.cb_facility_type_guest_services, k.icon_cribs_and_playpens, null, "18373473;entityType=guest-service", "Cribs Playpens");
        BUILDINGS = new MDXFacilityType("BUILDINGS", 74, w.a.BUILDINGS, k.cb_facility_type_hotels, k.icon_booking_rooms_packages, null, "16687637;entityType=building", "Buildings");
        CAR_RENTALS = new MDXFacilityType("CAR_RENTALS", 75, w.a.CAR_RENTALS, k.cb_facility_type_guest_services, k.icon_valet, null, "24302;entityType=guest-service", "Car Rentals");
        COIN_PRESS_MACHINES = new MDXFacilityType("COIN_PRESS_MACHINES", 76, w.a.COIN_PRESS_MACHINES, k.cb_facility_type_guest_services, k.icon_magical_coin_press_machine, null, "18527470;entityType=guest-service", "Coin Press Machines");
        EXPRESS_TRANSPORTATION = new MDXFacilityType("EXPRESS_TRANSPORTATION", 77, w.a.EXPRESS_TRANSPORTATION, k.cb_facility_type_guest_services, k.icon_bus, null, "18573543;entityType=guest-service", "Express Transportation");
        FUEL_ROD_CHARGING = new MDXFacilityType("FUEL_ROD_CHARGING", 78, w.a.FUEL_ROD_CHARGING, k.cb_facility_type_guest_services, k.icon_mobile_charging_station, null, "18579731;entityType=guest-service", "Fuel Rod Charging");
        IN_ROOM_REFRIGERATOR = new MDXFacilityType("IN_ROOM_REFRIGERATOR", 79, w.a.IN_ROOM_REFRIGERATOR, k.cb_facility_type_guest_services, k.icon_refrigerator_available, null, "18390323;entityType=guest-service", "In Room Refrigerator");
        LOBBY_CONCIERGE = new MDXFacilityType("LOBBY_CONCIERGE", 80, w.a.CONCIERGE, k.cb_facility_type_guest_services, k.icon_concierge, null, "33936;entityType=guest-service", "Lobby Concierge");
        MOSQUITO_PREVENTION = new MDXFacilityType("MOSQUITO_PREVENTION", 81, w.a.MOSQUITO_PREVENTION, k.cb_facility_type_guest_services, k.icon_repellant, null, "18476122;entityType=guest-service", "Mosquito Prevention");
        ONLINE_CHECKIN = new MDXFacilityType("ONLINE_CHECKIN", 82, w.a.ONLINE_CHECKIN, k.cb_facility_type_guest_services, k.icon_resort_checkin, null, "307243;entityType=guest-service", "Online Checkin");
        UMBRELLA_RENTALS = new MDXFacilityType("UMBRELLA_RENTALS", 83, w.a.UMBRELLA_RENTAL, k.cb_facility_type_guest_services, k.icon_pack_for_weather, null, "18387650;entityType=guest-service", "Umbrella Rentals");
        FLORAL_GIFTS = new MDXFacilityType("FLORAL_GIFTS", 84, w.a.FLORAL_GIFTS, k.cb_facility_type_guest_services, k.icon_gifts, null, "52425;entityType=guest-service", "Floral Gifts");
        SIMPLE_STEPS = new MDXFacilityType("SIMPLE_STEPS", 85, w.a.SIMPLE_STEPS, k.cb_facility_type_guest_services, k.icon_mobile_app, null, "19304098;entityType=guest-service", "Simple Steps");
        CAKES = new MDXFacilityType("CAKES", 86, w.a.CAKES, k.cb_facility_type_guest_services, k.icon_celebration_cakes, null, "18706014;entityType=guest-service", "Cakes");
        CHECKOUT = new MDXFacilityType("CHECKOUT", 87, w.a.CHECKOUT, k.cb_facility_type_guest_services, k.icon_resort_automatic_checkout, null, "21886;entityType=guest-service", "Checkout");
        CLUB_33 = new MDXFacilityType("CLUB_33", 88, w.a.CLUB_33, k.cb_facility_type_guest_services, k.icon_club_33_membership, null, "19089160;entityType=guest-service", "Club 33");
        DISABILITY_ACCESS_SERVICE = new MDXFacilityType("DISABILITY_ACCESS_SERVICE", 89, w.a.DISABILITY_ACCESS_SERVICE, k.cb_facility_type_guest_services, k.icon_disabilities_designated_viewing, null, "19033970;entityType=guest-service", "Disability Access Service");
        DELUXE_DINING_PLAN = new MDXFacilityType("DELUXE_DINING_PLAN", 90, w.a.DELUXE_DINING_PLAN, k.cb_facility_type_guest_services, k.icon_disney_deluxe_dining_plan, null, "18722155;entityType=guest-service", "Deluxe Dining Plan");
        DINING_PLAN = new MDXFacilityType("DINING_PLAN", 91, w.a.DINING_PLAN, k.cb_facility_type_guest_services, k.icon_disney_dining_plan, null, "18722154;entityType=guest-service", "Dining Plan");
        QUICK_SERVICE = new MDXFacilityType("QUICK_SERVICE", 92, w.a.QUICK_SERVICE, k.cb_facility_type_guest_services, k.icon_prix_fixe_qsr, null, "18722156;entityType=guest-service", "Quick Service");
        TICKET_CENTER = new MDXFacilityType("TICKET_CENTER", 93, w.a.TICKET_CENTER, k.cb_facility_type_guest_services, k.icon_tickets, null, "19300543;entityType=guest-service", "Ticket Center");
        GUEST_EXPERIENCE = new MDXFacilityType("GUEST_EXPERIENCE", 94, w.a.GUEST_EXPERIENCE, k.cb_facility_type_guest_services, k.icon_magic_kingdom, null, "19204795;entityType=guest-service", "Guest Experience");
        GUESTS_DISABILITIES = new MDXFacilityType("GUESTS_DISABILITIES", 95, w.a.GUESTS_DISABILITIES, k.cb_facility_type_guest_services, k.icon_disabilities_guide_book, null, "19033973;entityType=guest-service", "Guests Disabilities");
        IN_ROOM_CELEBRATIONS = new MDXFacilityType("IN_ROOM_CELEBRATIONS", 96, w.a.IN_ROOM_CELEBRATIONS, k.cb_facility_type_guest_services, k.icon_gifts, null, "18682519;entityType=guest-service", "In Room Celebrations");
        MAGICAL_EXTRAS = new MDXFacilityType("MAGICAL_EXTRAS", 97, w.a.MAGICAL_EXTRAS, k.cb_facility_type_guest_services, k.icon_vacation_packages, null, "18775137;entityType=guest-service", "Magical Extras");
        MAGNETIC_FIELDS = new MDXFacilityType("MAGNETIC_FIELDS", 98, w.a.MAGNETIC_FIELDS, k.cb_facility_type_guest_services, k.icon_magnetic_fields, null, "19033968;entityType=guest-service", "Magnetic Fields");
        MINNIE_VAN = new MDXFacilityType("MINNIE_VAN", 99, w.a.MINNIE_VAN, k.cb_facility_type_guest_services, k.icon_minnie_van, null, "18922911;entityType=guest-service", "Minnie Van");
        MOBILE_ORDER = new MDXFacilityType("MOBILE_ORDER", 100, w.a.MOBILE_ORDER, k.cb_facility_type_guest_services, k.icon_mobile_order_food, null, "18698487;entityType=guest-service", "Mobile Order");
        QUICK_SERVICE_SPOT = new MDXFacilityType("QUICK_SERVICE_SPOT", C4Constants.HttpError.SWITCH_PROTOCOL, w.a.QUICK_SERVICE_SPOT, k.cb_facility_type_guest_services, k.icon_qs_dining_card, null, "18998905;entityType=guest-service", "Quick Service Spot");
        COGNITIVE_DISABILITIES = new MDXFacilityType("COGNITIVE_DISABILITIES", 102, w.a.COGNITIVE_DISABILITIES, k.cb_facility_type_guest_services, k.icon_dlp_mental_cognitive_disabilities, null, "17561123;entityType=guest-service", "Cognitive Disabilities");
        DISABILITIES_HOTELS = new MDXFacilityType("DISABILITIES_HOTELS", 103, w.a.DISABILITIES_HOTELS, k.cb_facility_type_guest_services, k.icon_disabilities_services, null, "17561269;entityType=guest-service", "Disabilities Hotels");
        GUESTS_LIGHT_SENSITIVITY = new MDXFacilityType("GUESTS_LIGHT_SENSITIVITY", 104, w.a.GUESTS_LIGHT_SENSITIVITY, k.cb_facility_type_guest_services, k.icon_photosensitive_epilepsey, null, "19033967;entityType=guest-service", "Guests Light Sensitivity");
        GUESTS_MOBILITY_DISABILITY = new MDXFacilityType("GUESTS_MOBILITY_DISABILITY", 105, w.a.GUESTS_MOBILITY_DISABILITY, k.cb_facility_type_guest_services, k.icon_transfer_from_wheelchair, null, "17561272;entityType=guest-service", "Guests Mobility Disability");
        SPECIAL_EFFECTS = new MDXFacilityType("SPECIAL_EFFECTS", 106, w.a.SPECIAL_EFFECTS, k.cb_facility_type_guest_services, k.icon_show_contains_bubble, null, "19033971;entityType=guest-service", "Special Effects");
        TRAVEL_INSURANCE = new MDXFacilityType("TRAVEL_INSURANCE", 107, w.a.TRAVEL_INSURANCE, k.cb_facility_type_guest_services, k.icon_travel_insurance, null, "18993914;entityType=guest-service", "Travel Insurance");
        UNLOCK_ROOM = new MDXFacilityType("UNLOCK_ROOM", 108, w.a.UNLOCK_ROOM, k.cb_facility_type_guest_services, k.icon_digital_key, null, "18876113;entityType=guest-service", "Unlock Room");
        WIFI = new MDXFacilityType("WIFI", 109, w.a.COMPLIMENTARY_WIFI, k.cb_facility_type_guest_services, k.icon_free_disney_wifi, null, "368620;entityType=guest-service", "Wifi");
        $VALUES = $values();
    }

    private MDXFacilityType(String str, int i, w.a aVar, int i2, int i3, Facility.FacilityDataType facilityDataType, String str2, String str3) {
        super(str, i);
        this.type = aVar;
        this.title = i2;
        this.finderIcon = i3;
        this.databaseType = facilityDataType;
        this.ancestorId = str2;
        this.analyticsName = str3;
    }

    public static MDXFacilityType valueOf(String str) {
        return (MDXFacilityType) Enum.valueOf(MDXFacilityType.class, str);
    }

    public static MDXFacilityType[] values() {
        return (MDXFacilityType[]) $VALUES.clone();
    }

    public String analyticsName() {
        return this.analyticsName;
    }

    public String getAncestorId() {
        return this.ancestorId;
    }

    public Facility.FacilityDataType getDatabaseType() {
        Facility.FacilityDataType facilityDataType = this.databaseType;
        return facilityDataType != null ? facilityDataType : Facility.FacilityDataType.UNKNOWN;
    }

    public int getFinderIcon() {
        return this.finderIcon;
    }

    public int getTitle() {
        return this.title;
    }

    public w.a getType() {
        return this.type;
    }

    public boolean isGuestService() {
        return k.cb_facility_type_guest_services == getTitle() || this == RESTROOMS || this == PHOTO_PASS || this == TRANSPORTATION_AND_PARKING;
    }
}
