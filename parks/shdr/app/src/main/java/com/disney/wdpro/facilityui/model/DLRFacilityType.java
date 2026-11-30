package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EVENTS' uses external variables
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DLRFacilityType implements FacilityType {
    private static final /* synthetic */ DLRFacilityType[] $VALUES;
    public static final DLRFacilityType AED;
    public static final DLRFacilityType ATM;
    public static final DLRFacilityType ATTRACTION_DLP;
    public static final DLRFacilityType BABY_CARE;
    public static final DLRFacilityType BUILDINGS;
    public static final DLRFacilityType CELEBRATIONS;
    public static final DLRFacilityType ECV;
    public static final DLRFacilityType EPI_PEN;
    public static final DLRFacilityType EVENTS;
    public static final DLRFacilityType EVENTS_TOURS;
    public static final DLRFacilityType EXPIRE;
    public static final DLRFacilityType EXTRA_MAGIC_HOUR;
    public static final DLRFacilityType FASTPASS;
    public static final DLRFacilityType FIRST_AID;
    public static final DLRFacilityType GUEST_RELATIONS;
    public static final DLRFacilityType GUEST_SERVICES;
    public static final DLRFacilityType HEARING_DISABLED;
    public static final DLRFacilityType HOTELS;
    public static final DLRFacilityType KENNEL;
    public static final DLRFacilityType LOCKERS;
    public static final DLRFacilityType LOST_AND_FOUND;
    public static final DLRFacilityType PARKING;
    public static final DLRFacilityType PHOTO_PASS;
    public static final DLRFacilityType PICNIC;
    public static final DLRFacilityType PICTURE_SPOT;
    public static final DLRFacilityType RECREATION;
    public static final DLRFacilityType RESTROOMS;
    public static final DLRFacilityType SERVICE_ANIMALS;
    public static final DLRFacilityType SHOPPING;
    public static final DLRFacilityType SMOKING;
    public static final DLRFacilityType SPAS;
    public static final DLRFacilityType SPAS_RECREATION;
    public static final DLRFacilityType SPECIAL_DIETARY;
    public static final DLRFacilityType STROLLERS;
    public static final DLRFacilityType TOURS;
    public static final DLRFacilityType VISUAL_DISABLED;
    public static final DLRFacilityType WHEELCHAIR;
    private String ancestorId;
    private Facility.FacilityDataType databaseType;
    private int finderIcon;
    private int title;
    private FacilityType.FacilityTypes type;
    public static final DLRFacilityType ATTRACTIONS = new DLRFacilityType("ATTRACTIONS", 0, FacilityType.FacilityTypes.ATTRACTIONS, R.string.facility_type_attractions, com.disney.wdpro.support.R.string.icon_attractions, Facility.FacilityDataType.ATTRACTIONS, null);
    public static final DLRFacilityType CHARACTERS = new DLRFacilityType("CHARACTERS", 1, FacilityType.FacilityTypes.CHARACTERS, R.string.facility_type_characters, com.disney.wdpro.support.R.string.icon_characters, null, null);
    public static final DLRFacilityType DINING = new DLRFacilityType("DINING", 2, FacilityType.FacilityTypes.DINING, R.string.facility_type_dining, com.disney.wdpro.support.R.string.icon_dining, Facility.FacilityDataType.DINING, null);
    public static final DLRFacilityType ENTERTAINMENT = new DLRFacilityType("ENTERTAINMENT", 3, FacilityType.FacilityTypes.ENTERTAINMENT, R.string.facility_type_entertainment, com.disney.wdpro.support.R.string.icon_entertainment, Facility.FacilityDataType.ENTERTAINMENT, null);

    private static /* synthetic */ DLRFacilityType[] $values() {
        return new DLRFacilityType[]{ATTRACTIONS, CHARACTERS, DINING, ENTERTAINMENT, EVENTS, TOURS, EVENTS_TOURS, SHOPPING, HOTELS, SPAS, RECREATION, SPAS_RECREATION, GUEST_SERVICES, PHOTO_PASS, RESTROOMS, KENNEL, LOST_AND_FOUND, EXTRA_MAGIC_HOUR, CELEBRATIONS, SMOKING, PICTURE_SPOT, ATM, HEARING_DISABLED, FIRST_AID, ECV, FASTPASS, PARKING, EPI_PEN, WHEELCHAIR, BABY_CARE, PICNIC, SPECIAL_DIETARY, GUEST_RELATIONS, AED, VISUAL_DISABLED, LOCKERS, STROLLERS, SERVICE_ANIMALS, EXPIRE, ATTRACTION_DLP, BUILDINGS};
    }

    static {
        FacilityType.FacilityTypes facilityTypes = FacilityType.FacilityTypes.EVENTS;
        int i = R.string.facility_type_events;
        int i2 = com.disney.wdpro.support.R.string.icon_tours_events;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.EVENTS;
        EVENTS = new DLRFacilityType("EVENTS", 4, facilityTypes, i, i2, facilityDataType, null);
        TOURS = new DLRFacilityType("TOURS", 5, FacilityType.FacilityTypes.TOURS, R.string.facility_type_tours, com.disney.wdpro.support.R.string.icon_tours_events, Facility.FacilityDataType.TOURS, null);
        EVENTS_TOURS = new DLRFacilityType("EVENTS_TOURS", 6, FacilityType.FacilityTypes.EVENTS_TOURS, R.string.facility_type_events_and_tours, com.disney.wdpro.support.R.string.icon_tours_events, facilityDataType, null);
        SHOPPING = new DLRFacilityType("SHOPPING", 7, FacilityType.FacilityTypes.SHOPPING, R.string.facility_type_shopping, com.disney.wdpro.support.R.string.icon_in_park_shopping, Facility.FacilityDataType.SHOPPING, null);
        HOTELS = new DLRFacilityType("HOTELS", 8, FacilityType.FacilityTypes.HOTELS, R.string.facility_type_hotels, com.disney.wdpro.support.R.string.icon_disneyland_recreation, Facility.FacilityDataType.HOTELS, null);
        SPAS = new DLRFacilityType("SPAS", 9, FacilityType.FacilityTypes.SPAS, R.string.facility_type_spas, com.disney.wdpro.support.R.string.icon_spas, Facility.FacilityDataType.SPAS, null);
        FacilityType.FacilityTypes facilityTypes2 = FacilityType.FacilityTypes.RECREATION;
        int i3 = R.string.facility_type_recreation;
        int i4 = com.disney.wdpro.support.R.string.icon_disneyland_recreation;
        Facility.FacilityDataType facilityDataType2 = Facility.FacilityDataType.RECREATION;
        RECREATION = new DLRFacilityType("RECREATION", 10, facilityTypes2, i3, i4, facilityDataType2, null);
        SPAS_RECREATION = new DLRFacilityType("SPAS_RECREATION", 11, FacilityType.FacilityTypes.SPAS_RECREATION, R.string.facility_type_spas_and_recreation, com.disney.wdpro.support.R.string.icon_spas, facilityDataType2, null);
        GUEST_SERVICES = new DLRFacilityType("GUEST_SERVICES", 12, FacilityType.FacilityTypes.GUEST_SERVICES, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_guest_services, Facility.FacilityDataType.GUEST_SERVICES, null);
        PHOTO_PASS = new DLRFacilityType("PHOTO_PASS", 13, FacilityType.FacilityTypes.PHOTO_PASS, R.string.facility_type_photopass, com.disney.wdpro.support.R.string.icon_photo_pass_plus, null, "15961115;entityType=guest-service");
        RESTROOMS = new DLRFacilityType("RESTROOMS", 14, FacilityType.FacilityTypes.RESTROOMS, R.string.facility_type_restrooms, com.disney.wdpro.support.R.string.icon_restrooms, null, "373038;entityType=guest-service");
        KENNEL = new DLRFacilityType("KENNEL", 15, FacilityType.FacilityTypes.KENNEL, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_kennel, null, "352828;entityType=guest-service");
        LOST_AND_FOUND = new DLRFacilityType("LOST_AND_FOUND", 16, FacilityType.FacilityTypes.LOST_AND_FOUND, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_lost_found, null, "352816;entityType=guest-service");
        EXTRA_MAGIC_HOUR = new DLRFacilityType("EXTRA_MAGIC_HOUR", 17, FacilityType.FacilityTypes.EXTRA_MAGIC_HOUR, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_guest_services, null, "16581619;entityType=guest-service");
        CELEBRATIONS = new DLRFacilityType("CELEBRATIONS", 18, FacilityType.FacilityTypes.CELEBRATIONS, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_celebration, null, "16214620;entityType=guest-service");
        SMOKING = new DLRFacilityType("SMOKING", 19, FacilityType.FacilityTypes.SMOKING, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_smoking_area, null, "352831;entityType=guest-service");
        PICTURE_SPOT = new DLRFacilityType("PICTURE_SPOT", 20, FacilityType.FacilityTypes.PICTURE_SPOT, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_kodak_picture_spot, null, "424169;entityType=guest-service");
        ATM = new DLRFacilityType("ATM", 21, FacilityType.FacilityTypes.ATM, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_atm, null, "352771;entityType=guest-service");
        HEARING_DISABLED = new DLRFacilityType("HEARING_DISABLED", 22, FacilityType.FacilityTypes.HEARING_DISABLED, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_hearing_impairment, null, "17356983;entityType=guest-service");
        FIRST_AID = new DLRFacilityType("FIRST_AID", 23, FacilityType.FacilityTypes.FIRST_AID, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_first_aid, null, "373279;entityType=guest-service");
        ECV = new DLRFacilityType("ECV", 24, FacilityType.FacilityTypes.ECV, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_ecv, null, "352804;entityType=guest-service");
        FASTPASS = new DLRFacilityType("FASTPASS", 25, FacilityType.FacilityTypes.FASTPASS, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_old_fastpass, null, "424144;entityType=guest-service");
        PARKING = new DLRFacilityType("PARKING", 26, FacilityType.FacilityTypes.PARKING, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_parking_lot, null, "17356964;entityType=guest-service");
        EPI_PEN = new DLRFacilityType("EPI_PEN", 27, FacilityType.FacilityTypes.EPI_PEN, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_guest_services, null, "18090208;entityType=guest-service");
        WHEELCHAIR = new DLRFacilityType("WHEELCHAIR", 28, FacilityType.FacilityTypes.WHEELCHAIR, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_wheelchari_rental, null, "352846;entityType=guest-service");
        BABY_CARE = new DLRFacilityType("BABY_CARE", 29, FacilityType.FacilityTypes.BABY_CARE, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_baby_care_center, null, "352772;entityType=guest-service");
        PICNIC = new DLRFacilityType("PICNIC", 30, FacilityType.FacilityTypes.PICNIC, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_picnic_area, null, "424159;entityType=guest-service");
        SPECIAL_DIETARY = new DLRFacilityType("SPECIAL_DIETARY", 31, FacilityType.FacilityTypes.SPECIAL_DIETARY, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_guest_services, null, "17356986;entityType=guest-service");
        GUEST_RELATIONS = new DLRFacilityType("GUEST_RELATIONS", 32, FacilityType.FacilityTypes.GUEST_RELATIONS, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_concierge, null, "424118;entityType=guest-service");
        AED = new DLRFacilityType("AED", 33, FacilityType.FacilityTypes.AED, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_aeds, null, "363670;entityType=guest-service");
        VISUAL_DISABLED = new DLRFacilityType("VISUAL_DISABLED", 34, FacilityType.FacilityTypes.VISUAL_DISABLED, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_visual_impairment, null, "17356987;entityType=guest-service");
        LOCKERS = new DLRFacilityType("LOCKERS", 35, FacilityType.FacilityTypes.LOCKERS, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_locker_rentals, null, "424150;entityType=guest-service");
        STROLLERS = new DLRFacilityType("STROLLERS", 36, FacilityType.FacilityTypes.STROLLERS, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_strollers, null, "352840;entityType=guest-service");
        SERVICE_ANIMALS = new DLRFacilityType("SERVICE_ANIMALS", 37, FacilityType.FacilityTypes.SERVICE_ANIMALS, R.string.facility_type_guest_services, com.disney.wdpro.support.R.string.icon_service_dog, null, "17356985;entityType=guest-service");
        EXPIRE = new DLRFacilityType("EXPIRE", 38, FacilityType.FacilityTypes.EXPIRE, 0, 0, null, "");
        ATTRACTION_DLP = new DLRFacilityType("ATTRACTION_DLP", 39, FacilityType.FacilityTypes.SPECIAL_PRODUCTS, 0, com.disney.wdpro.support.R.string.icon_dlp_attractions, null, "");
        BUILDINGS = new DLRFacilityType("BUILDINGS", 40, FacilityType.FacilityTypes.BUILDINGS, R.string.facility_type_hotels, com.disney.wdpro.support.R.string.icon_booking_rooms_packages, null, "16687637;entityType=building");
        $VALUES = $values();
    }

    private DLRFacilityType(String str, int i, FacilityType.FacilityTypes facilityTypes, int i2, int i3, Facility.FacilityDataType facilityDataType, String str2) {
        super(str, i);
        this.type = facilityTypes;
        this.title = i2;
        this.finderIcon = i3;
        this.databaseType = facilityDataType;
        this.ancestorId = str2;
    }

    public static DLRFacilityType valueOf(String str) {
        return (DLRFacilityType) Enum.valueOf(DLRFacilityType.class, str);
    }

    public static DLRFacilityType[] values() {
        return (DLRFacilityType[]) $VALUES.clone();
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public String getAncestorId() {
        return this.ancestorId;
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public Facility.FacilityDataType getDatabaseType() {
        return this.databaseType;
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public int getFinderIcon() {
        return this.finderIcon;
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public int getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public FacilityType.FacilityTypes getType() {
        return this.type;
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public FacilityType.FacilityTypes getType(String str) {
        return null;
    }

    @Override // com.disney.wdpro.facilityui.model.FacilityType
    public boolean isGuestService() {
        return R.string.facility_type_guest_services == getTitle() || this == RESTROOMS || this == PHOTO_PASS;
    }
}
