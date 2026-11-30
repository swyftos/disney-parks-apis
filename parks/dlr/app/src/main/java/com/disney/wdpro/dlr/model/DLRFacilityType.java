package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.t;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.n2;
import ro.w;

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
/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DLRFacilityType implements w {
    private static final /* synthetic */ DLRFacilityType[] $VALUES;
    public static final DLRFacilityType AED;
    public static final DLRFacilityType ATM;
    public static final DLRFacilityType AUDIO_TOURS;
    public static final DLRFacilityType BABY_CARE;
    public static final DLRFacilityType CAKES;
    public static final DLRFacilityType CELEBRATIONS;
    public static final DLRFacilityType DINING;
    public static final DLRFacilityType DINING_EVENT;
    public static final DLRFacilityType DINING_EVENT_MOBILE_ORDER;
    public static final DLRFacilityType DINING_MOBILE_ORDER;
    public static final DLRFacilityType DRINKING_FOUNTAINS;
    public static final DLRFacilityType ECV;
    public static final DLRFacilityType ENTERTAINMENT;
    public static final DLRFacilityType EPI_PEN;
    public static final DLRFacilityType EVENTS;
    public static final DLRFacilityType EVENTS_TOURS;
    public static final DLRFacilityType EXTRA_MAGIC_HOUR;
    public static final DLRFacilityType FASTPASS;
    public static final DLRFacilityType FIRST_AID;
    public static final DLRFacilityType FLEX_PASSPORT;
    public static final DLRFacilityType FLORAL_GIFTS;
    public static final DLRFacilityType FUEL_ROD;
    public static final DLRFacilityType GUEST_RELATIONS;
    public static final DLRFacilityType GUEST_SERVICES;
    public static final DLRFacilityType HEARING_DISABLED;
    public static final DLRFacilityType HOTELS;
    public static final DLRFacilityType KENNEL;
    public static final DLRFacilityType LOCKERS;
    public static final DLRFacilityType LOST_AND_FOUND;
    public static final DLRFacilityType MAIL_SERVICES;
    public static final DLRFacilityType MAX_PASS;
    public static final DLRFacilityType MOBILE_ORDER;
    public static final DLRFacilityType PARKING;
    public static final DLRFacilityType PHOTO_PASS;
    public static final DLRFacilityType PHOTO_PASS_AR_ENTITY;
    public static final DLRFacilityType PHOTO_PASS_ENTITY;
    public static final DLRFacilityType PICNIC;
    public static final DLRFacilityType PICTURE_SPOT;
    public static final DLRFacilityType RECREATION;
    public static final DLRFacilityType RESERVATION_ACCESS;
    public static final DLRFacilityType RESTROOMS;
    public static final DLRFacilityType RIDER_SWITCH;
    public static final DLRFacilityType SERVICES_DISABILITIES;
    public static final DLRFacilityType SERVICE_ANIMALS;
    public static final DLRFacilityType SERVICE_DESK;
    public static final DLRFacilityType SHOPPING;
    public static final DLRFacilityType SINGLE_RIDER;
    public static final DLRFacilityType SMOKING;
    public static final DLRFacilityType SPAS;
    public static final DLRFacilityType SPAS_RECREATION;
    public static final DLRFacilityType SPECIAL_DIETARY;
    public static final DLRFacilityType STROLLERS;
    public static final DLRFacilityType TOURS;
    public static final DLRFacilityType TRAVEL_INSURANCE;
    public static final DLRFacilityType VISUAL_DISABLED;
    public static final DLRFacilityType WHEELCHAIR;
    public static final DLRFacilityType WIFI;
    private String analyticsName;
    private String ancestorId;
    private Facility.FacilityDataType databaseType;
    private int finderIcon;
    private int title;
    private w.a type;
    public static final DLRFacilityType UNKNOWN = new DLRFacilityType("UNKNOWN", 0, w.a.UNKNOWN, t.cb_facility_type_unknown, t.icon_disney_resort, null, null, "Unknown");
    public static final DLRFacilityType LAND = new DLRFacilityType("LAND", 1, w.a.LAND, t.cb_facility_type_land, t.icon_disney_resort, Facility.FacilityDataType.LAND, null, "Land");
    public static final DLRFacilityType ATTRACTIONS = new DLRFacilityType("ATTRACTIONS", 2, w.a.ATTRACTIONS, n2.cb_facility_type_attractions, t.icon_attractions, Facility.FacilityDataType.ATTRACTIONS, null, "Attractions");
    public static final DLRFacilityType SPECIAL_EVENTS = new DLRFacilityType("SPECIAL_EVENTS", 3, w.a.SPECIAL_EVENTS, n2.cb_facility_type_special_events, t.icon_special_events, Facility.FacilityDataType.POINT_OF_INTEREST, null, "Special Events");
    public static final DLRFacilityType CHARACTERS = new DLRFacilityType("CHARACTERS", 4, w.a.CHARACTERS, n2.cb_facility_type_characters, t.icon_characters, null, null, "Characters");

    private static /* synthetic */ DLRFacilityType[] $values() {
        return new DLRFacilityType[]{UNKNOWN, LAND, ATTRACTIONS, SPECIAL_EVENTS, CHARACTERS, DINING, DINING_MOBILE_ORDER, DINING_EVENT, DINING_EVENT_MOBILE_ORDER, ENTERTAINMENT, EVENTS, TOURS, EVENTS_TOURS, SHOPPING, HOTELS, SPAS, RECREATION, SPAS_RECREATION, GUEST_SERVICES, PHOTO_PASS, PHOTO_PASS_ENTITY, PHOTO_PASS_AR_ENTITY, RESTROOMS, AUDIO_TOURS, KENNEL, LOST_AND_FOUND, EXTRA_MAGIC_HOUR, CELEBRATIONS, SMOKING, PICTURE_SPOT, ATM, HEARING_DISABLED, FIRST_AID, ECV, FASTPASS, PARKING, EPI_PEN, WHEELCHAIR, BABY_CARE, PICNIC, SPECIAL_DIETARY, GUEST_RELATIONS, AED, VISUAL_DISABLED, LOCKERS, STROLLERS, SERVICE_ANIMALS, WIFI, DRINKING_FOUNTAINS, MAIL_SERVICES, RIDER_SWITCH, SERVICES_DISABILITIES, SINGLE_RIDER, FUEL_ROD, FLORAL_GIFTS, CAKES, MAX_PASS, MOBILE_ORDER, SERVICE_DESK, FLEX_PASSPORT, RESERVATION_ACCESS, TRAVEL_INSURANCE};
    }

    static {
        w.a aVar = w.a.DINING;
        int i = t.cb_facility_type_dining;
        int i2 = t.icon_dining;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.DINING;
        DINING = new DLRFacilityType("DINING", 5, aVar, i, i2, facilityDataType, null, "Dining");
        DINING_MOBILE_ORDER = new DLRFacilityType("DINING_MOBILE_ORDER", 6, aVar, t.cb_finder_facility_dining_mobile_order, t.icon_mobile_order_food, facilityDataType, null, "Dining Mobile Order");
        w.a aVar2 = w.a.DINING_EVENT;
        int i3 = t.cb_facility_type_dining;
        int i4 = t.icon_dining;
        Facility.FacilityDataType facilityDataType2 = Facility.FacilityDataType.DINING_EVENT;
        DINING_EVENT = new DLRFacilityType("DINING_EVENT", 7, aVar2, i3, i4, facilityDataType2, null, "Dining Event");
        DINING_EVENT_MOBILE_ORDER = new DLRFacilityType("DINING_EVENT_MOBILE_ORDER", 8, aVar2, t.cb_finder_facility_dining_mobile_order, t.icon_mobile_order_food, facilityDataType2, null, "Dining Event Mobile Order");
        ENTERTAINMENT = new DLRFacilityType("ENTERTAINMENT", 9, w.a.ENTERTAINMENT, n2.cb_facility_type_entertainment, t.icon_entertainment, Facility.FacilityDataType.ENTERTAINMENT, null, "Entertainment");
        w.a aVar3 = w.a.EVENTS;
        int i5 = n2.cb_facility_type_events;
        int i6 = t.icon_tours_events;
        Facility.FacilityDataType facilityDataType3 = Facility.FacilityDataType.EVENTS;
        EVENTS = new DLRFacilityType("EVENTS", 10, aVar3, i5, i6, facilityDataType3, null, "Events");
        TOURS = new DLRFacilityType("TOURS", 11, w.a.TOURS, n2.cb_facility_type_tours, t.icon_tour, Facility.FacilityDataType.TOURS, null, "Tours");
        EVENTS_TOURS = new DLRFacilityType("EVENTS_TOURS", 12, w.a.EVENTS_TOURS, n2.cb_facility_type_events_and_tours, t.icon_tours_events, facilityDataType3, null, "Events Tours");
        SHOPPING = new DLRFacilityType("SHOPPING", 13, w.a.SHOPPING, n2.cb_facility_type_shopping, t.icon_in_park_shopping, Facility.FacilityDataType.SHOPPING, null, "Shopping");
        HOTELS = new DLRFacilityType("HOTELS", 14, w.a.HOTELS, n2.cb_facility_type_hotels, t.icon_resorts, Facility.FacilityDataType.HOTELS, null, "Hotels");
        SPAS = new DLRFacilityType("SPAS", 15, w.a.SPAS, n2.cb_facility_type_spas, t.icon_spas, Facility.FacilityDataType.SPAS, null, "Spas");
        w.a aVar4 = w.a.RECREATION;
        int i7 = n2.cb_facility_type_recreation;
        int i8 = t.icon_disneyland_recreation;
        Facility.FacilityDataType facilityDataType4 = Facility.FacilityDataType.RECREATION;
        RECREATION = new DLRFacilityType("RECREATION", 16, aVar4, i7, i8, facilityDataType4, null, "Recreation");
        SPAS_RECREATION = new DLRFacilityType("SPAS_RECREATION", 17, w.a.SPAS_RECREATION, n2.cb_facility_type_spas_and_recreation, t.icon_spas, facilityDataType4, null, "Spas Recreation");
        GUEST_SERVICES = new DLRFacilityType("GUEST_SERVICES", 18, w.a.GUEST_SERVICES, n2.cb_facility_type_guest_services, t.icon_guest_services, Facility.FacilityDataType.GUEST_SERVICES, null, "Guest Services");
        PHOTO_PASS = new DLRFacilityType("PHOTO_PASS", 19, w.a.PHOTO_PASS, n2.cb_facility_type_photopass, t.icon_photo_pass_plus, null, "15961115;entityType=guest-service", "Photo Pass");
        w.a aVar5 = w.a.PHOTO_PASS_ENTITY;
        int i9 = t.cb_facility_type_photopass;
        int i10 = t.icon_photo_pass_plus;
        Facility.FacilityDataType facilityDataType5 = Facility.FacilityDataType.PHOTOPASS;
        PHOTO_PASS_ENTITY = new DLRFacilityType("PHOTO_PASS_ENTITY", 20, aVar5, i9, i10, facilityDataType5, null, "Photo Pass Entity");
        PHOTO_PASS_AR_ENTITY = new DLRFacilityType("PHOTO_PASS_AR_ENTITY", 21, aVar5, t.cb_facility_type_photopass, t.icon_photo_pass_ar, facilityDataType5, null, "Photo Pass AR Entity");
        RESTROOMS = new DLRFacilityType("RESTROOMS", 22, w.a.RESTROOMS, n2.cb_facility_type_restrooms, t.icon_restrooms, null, "373038;entityType=guest-service", "Restrooms");
        AUDIO_TOURS = new DLRFacilityType("AUDIO_TOURS", 23, w.a.AUDIO_TOURS, t.cb_facility_type_audio_tours, t.icon_translation_devices, Facility.FacilityDataType.AUDIO_TOUR, null, "Audio Tours");
        KENNEL = new DLRFacilityType("KENNEL", 24, w.a.KENNEL, n2.cb_facility_type_guest_services, t.icon_kennel, null, "352828;entityType=guest-service", "Kennel");
        LOST_AND_FOUND = new DLRFacilityType("LOST_AND_FOUND", 25, w.a.LOST_AND_FOUND, n2.cb_facility_type_guest_services, t.icon_lost_found, null, "352816;entityType=guest-service", "Lost and Found");
        EXTRA_MAGIC_HOUR = new DLRFacilityType("EXTRA_MAGIC_HOUR", 26, w.a.EXTRA_MAGIC_HOUR, t.cb_facility_type_guest_services, t.icon_guest_services, null, "16581619;entityType=guest-service", "Extra Magic Hour");
        CELEBRATIONS = new DLRFacilityType("CELEBRATIONS", 27, w.a.CELEBRATIONS, n2.cb_facility_type_guest_services, t.icon_celebration, null, "16214620;entityType=guest-service", "Celebrations");
        SMOKING = new DLRFacilityType("SMOKING", 28, w.a.SMOKING, n2.cb_facility_type_guest_services, t.icon_smoking_area, null, "352831;entityType=guest-service", "Smoking");
        PICTURE_SPOT = new DLRFacilityType("PICTURE_SPOT", 29, w.a.PICTURE_SPOT, n2.cb_facility_type_guest_services, t.icon_nikon_picture_spot, null, "424169;entityType=guest-service", "Picture Spot");
        ATM = new DLRFacilityType("ATM", 30, w.a.ATM, n2.cb_facility_type_guest_services, t.icon_atm_2, null, "352771;entityType=guest-service", "ATM");
        HEARING_DISABLED = new DLRFacilityType("HEARING_DISABLED", 31, w.a.HEARING_DISABLED, n2.cb_facility_type_guest_services, t.icon_hearing_impairment, null, "17356983;entityType=guest-service", "Hearing Disabled");
        FIRST_AID = new DLRFacilityType("FIRST_AID", 32, w.a.FIRST_AID, n2.cb_facility_type_guest_services, t.icon_first_aid, null, "373279;entityType=guest-service", "First Aid");
        ECV = new DLRFacilityType("ECV", 33, w.a.ECV, n2.cb_facility_type_guest_services, t.icon_ecv, null, "352804;entityType=guest-service", "ECV");
        FASTPASS = new DLRFacilityType("FASTPASS", 34, w.a.FASTPASS, n2.cb_facility_type_guest_services, t.icon_old_fastpass, null, "424144;entityType=guest-service", "Fastpass");
        PARKING = new DLRFacilityType("PARKING", 35, w.a.PARKING, n2.cb_facility_type_guest_services, t.icon_parking_lot, null, "17356964;entityType=guest-service", "Parking");
        EPI_PEN = new DLRFacilityType("EPI_PEN", 36, w.a.EPI_PEN, n2.cb_facility_type_guest_services, t.icon_epi_pen, null, "18090208;entityType=guest-service", "Epi Pen");
        WHEELCHAIR = new DLRFacilityType("WHEELCHAIR", 37, w.a.WHEELCHAIR, n2.cb_facility_type_guest_services, t.icon_wheelchari_rental, null, "352846;entityType=guest-service", "Wheelchair");
        BABY_CARE = new DLRFacilityType("BABY_CARE", 38, w.a.BABY_CARE, n2.cb_facility_type_guest_services, t.icon_baby_care_center2, null, "352772;entityType=guest-service", "Baby Care");
        PICNIC = new DLRFacilityType("PICNIC", 39, w.a.PICNIC, n2.cb_facility_type_guest_services, t.icon_picnic_area, null, "424159;entityType=guest-service", "Picnic");
        SPECIAL_DIETARY = new DLRFacilityType("SPECIAL_DIETARY", 40, w.a.SPECIAL_DIETARY, n2.cb_facility_type_guest_services, t.icon_guest_services, null, "17356986;entityType=guest-service", "Special Dietary");
        GUEST_RELATIONS = new DLRFacilityType("GUEST_RELATIONS", 41, w.a.GUEST_RELATIONS, n2.cb_facility_type_guest_services, t.icon_guest_services, null, "424118;entityType=guest-service", "Guest Relations");
        AED = new DLRFacilityType("AED", 42, w.a.AED, n2.cb_facility_type_guest_services, t.icon_aeds, null, "363670;entityType=guest-service", "Guest Services");
        VISUAL_DISABLED = new DLRFacilityType("VISUAL_DISABLED", 43, w.a.VISUAL_DISABLED, n2.cb_facility_type_guest_services, t.icon_dlp_visual_disabilities, null, "17356987;entityType=guest-service", "Visual Disabled");
        LOCKERS = new DLRFacilityType("LOCKERS", 44, w.a.LOCKERS, n2.cb_facility_type_guest_services, t.icon_locker_rentals, null, "424150;entityType=guest-service", "Lockers");
        STROLLERS = new DLRFacilityType("STROLLERS", 45, w.a.STROLLERS, n2.cb_facility_type_guest_services, t.icon_strollers, null, "352840;entityType=guest-service", "Strollers");
        SERVICE_ANIMALS = new DLRFacilityType("SERVICE_ANIMALS", 46, w.a.SERVICE_ANIMALS, n2.cb_facility_type_guest_services, t.icon_service_dog, null, "17356985;entityType=guest-service", "Service Animals");
        WIFI = new DLRFacilityType("WIFI", 47, w.a.COMPLIMENTARY_WIFI, n2.cb_facility_type_guest_services, t.icon_free_disney_wifi, null, "17356984;entityType=guest-service", "Wifi");
        DRINKING_FOUNTAINS = new DLRFacilityType("DRINKING_FOUNTAINS", 48, w.a.DRINKING_FOUNTAINS, n2.cb_facility_type_guest_services, t.icon_drinking_fountains, null, "16558167;entityType=guest-service", "Drinking Fountains");
        MAIL_SERVICES = new DLRFacilityType("MAIL_SERVICES", 49, w.a.MAIL_DROP, n2.cb_facility_type_guest_services, t.icon_package_pick_up, null, "18361564;entityType=guest-service", "Mail Services");
        RIDER_SWITCH = new DLRFacilityType("RIDER_SWITCH", 50, w.a.RIDER_SWAP, n2.cb_facility_type_guest_services, t.icon_rider_swap, null, "14979743;entityType=guest-service", "Rider Switch");
        SERVICES_DISABILITIES = new DLRFacilityType("SERVICES_DISABILITIES", 51, w.a.GUESTS_DISABILITIES, n2.cb_facility_type_guest_services, t.icon_disabilities_services, null, "17446445;entityType=guest-service", "Services Disabilities");
        SINGLE_RIDER = new DLRFacilityType("SINGLE_RIDER", 52, w.a.SINGLE_RIDER, n2.cb_facility_type_guest_services, t.icon_single_rider, null, "424146;entityType=guest-service", "Single Rider");
        FUEL_ROD = new DLRFacilityType("FUEL_ROD", 53, w.a.FUEL_ROD_CHARGING, n2.cb_facility_type_guest_services, t.icon_mobile_charging_station, null, "18583410;entityType=guest-service", "Fuel Rod");
        FLORAL_GIFTS = new DLRFacilityType("FLORAL_GIFTS", 54, w.a.FLORAL_GIFTS, n2.cb_facility_type_guest_services, t.icon_gifts, null, "18706215;entityType=guest-service", "Floral Gifts");
        CAKES = new DLRFacilityType("CAKES", 55, w.a.CAKES, n2.cb_facility_type_guest_services, t.icon_celebration_cakes, null, "19315098;entityType=guest-service", "Cakes");
        MAX_PASS = new DLRFacilityType("MAX_PASS", 56, w.a.MAX_PASS, n2.cb_facility_type_guest_services, t.icon_disney_maxpass, null, "18743750;entityType=guest-service", "Max Pass");
        MOBILE_ORDER = new DLRFacilityType("MOBILE_ORDER", 57, w.a.MOBILE_ORDER, n2.cb_facility_type_guest_services, t.icon_mobile_order_food, null, "19010008;entityType=guest-service", "Mobile Order");
        SERVICE_DESK = new DLRFacilityType("SERVICE_DESK", 58, w.a.SERVICE_DESK, n2.cb_facility_type_guest_services, t.icon_good_neighbor_hotel, null, "19139477;entityType=guest-service", "Service Desk");
        FLEX_PASSPORT = new DLRFacilityType("FLEX_PASSPORT", 59, w.a.FLEX_PASSPORT, n2.cb_facility_type_guest_services, t.icon_disneyland_annual_passes, null, "19303042;entityType=guest-service", "Flex Passport");
        RESERVATION_ACCESS = new DLRFacilityType("RESERVATION_ACCESS", 60, w.a.RESERVATION_ACCESS, n2.cb_facility_type_guest_services, t.icon_priority_seating, null, "18486224;entityType=guest-service", "Reservation Access");
        TRAVEL_INSURANCE = new DLRFacilityType("TRAVEL_INSURANCE", 61, w.a.TRAVEL_INSURANCE, n2.cb_facility_type_guest_services, t.icon_travel_insurance, null, "18992277;entityType=guest-service", "Travel Insurance");
        $VALUES = $values();
    }

    private DLRFacilityType(String str, int i, w.a aVar, int i2, int i3, Facility.FacilityDataType facilityDataType, String str2, String str3) {
        super(str, i);
        this.type = aVar;
        this.title = i2;
        this.databaseType = facilityDataType;
        this.ancestorId = str2;
        setFinderIcon(i3);
        this.analyticsName = str3;
    }

    private void setFinderIcon(int i) {
        if (i == 0) {
            this.finderIcon = t.icon_information;
        } else {
            this.finderIcon = i;
        }
    }

    public static DLRFacilityType valueOf(String str) {
        return (DLRFacilityType) Enum.valueOf(DLRFacilityType.class, str);
    }

    public static DLRFacilityType[] values() {
        return (DLRFacilityType[]) $VALUES.clone();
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
        return n2.cb_facility_type_guest_services == getTitle() || this == RESTROOMS || this == PHOTO_PASS;
    }
}
