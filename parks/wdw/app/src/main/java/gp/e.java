package gp;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.o2;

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
/* JADX INFO: loaded from: classes3.dex */
public final class e implements w {
    private static final /* synthetic */ e[] $VALUES;
    public static final e ATM;
    public static final e DINING;
    public static final e DINING_MOBILE_ORDER;
    public static final e ENTERTAINMENT;
    public static final e EVENTS_TOURS;
    public static final e GUEST_SERVICES;
    public static final e HOTELS;
    public static final e PHOTO_PASS;
    public static final e PHOTO_PASS_AR_ENTITY;
    public static final e RESTROOMS;
    public static final e SHOPPING;
    public static final e SPAS_RECREATION;
    public static final e UNKNOWN;
    private final String analyticsName;
    private String ancestorId;
    private Facility.FacilityDataType databaseType;
    private int finderIcon;
    private int title;
    private w.a type;
    public static final e LAND = new e("LAND", 0, w.a.LAND, o2.cb_facility_type_land, o2.icon_disney_resort, Facility.FacilityDataType.LAND, null, "Land");
    public static final e ATTRACTIONS = new e("ATTRACTIONS", 1, w.a.ATTRACTIONS, o2.cb_facility_type_attractions, o2.icon_attractions, Facility.FacilityDataType.ATTRACTIONS, null, "Attractions");
    public static final e CHARACTERS = new e("CHARACTERS", 2, w.a.CHARACTERS, o2.cb_facility_type_characters, o2.icon_characters, null, null, "Characters");

    private static /* synthetic */ e[] $values() {
        return new e[]{LAND, ATTRACTIONS, CHARACTERS, DINING, DINING_MOBILE_ORDER, ENTERTAINMENT, EVENTS_TOURS, SHOPPING, HOTELS, SPAS_RECREATION, GUEST_SERVICES, PHOTO_PASS, PHOTO_PASS_AR_ENTITY, UNKNOWN, RESTROOMS, ATM};
    }

    static {
        w.a aVar = w.a.DINING;
        int i = o2.cb_facility_type_dining;
        int i2 = o2.icon_dining;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.DINING;
        DINING = new e("DINING", 3, aVar, i, i2, facilityDataType, null, "Dining");
        DINING_MOBILE_ORDER = new e("DINING_MOBILE_ORDER", 4, aVar, o2.cb_finder_facility_dining_mobile_order, o2.icon_mobile_order_food, facilityDataType, null, "Dining Mobile Order");
        ENTERTAINMENT = new e("ENTERTAINMENT", 5, w.a.ENTERTAINMENT, o2.cb_facility_type_entertainment, o2.icon_entertainment, Facility.FacilityDataType.ENTERTAINMENT, null, "Entertainment");
        EVENTS_TOURS = new e("EVENTS_TOURS", 6, w.a.EVENTS_TOURS, o2.cb_facility_type_events_and_tours, o2.icon_tours_events, Facility.FacilityDataType.EVENTS, null, "Events Tours");
        SHOPPING = new e("SHOPPING", 7, w.a.SHOPPING, o2.cb_facility_type_shopping, o2.icon_in_park_shopping, Facility.FacilityDataType.SHOPPING, null, "Shopping");
        HOTELS = new e("HOTELS", 8, w.a.HOTELS, o2.cb_facility_type_hotels, o2.icon_disneyland_recreation, Facility.FacilityDataType.HOTELS, null, "Hotels");
        SPAS_RECREATION = new e("SPAS_RECREATION", 9, w.a.SPAS_RECREATION, o2.cb_facility_type_spas_and_recreation, o2.icon_spas, Facility.FacilityDataType.RECREATION, null, "Spas Recreation");
        GUEST_SERVICES = new e("GUEST_SERVICES", 10, w.a.GUEST_SERVICES, o2.cb_facility_type_guest_services, o2.icon_guest_services, Facility.FacilityDataType.GUEST_SERVICES, null, "Guest Services");
        w.a aVar2 = w.a.PHOTO_PASS;
        PHOTO_PASS = new e("PHOTO_PASS", 11, aVar2, o2.cb_facility_type_photopass, o2.icon_photo_pass_plus, null, "15961115;entityType=guest-service", "Photo Pass");
        PHOTO_PASS_AR_ENTITY = new e("PHOTO_PASS_AR_ENTITY", 12, aVar2, o2.cb_facility_type_photopass, o2.icon_photo_pass_plus, Facility.FacilityDataType.PHOTOPASS, null, "Photo Pass AR Entity");
        UNKNOWN = new e("UNKNOWN", 13, w.a.UNKNOWN, o2.cb_facility_type_unknown, o2.icon_mdx, null, null, "Unknown");
        RESTROOMS = new e("RESTROOMS", 14, w.a.RESTROOMS, o2.cb_facility_type_restrooms, o2.icon_restrooms, null, "373038;entityType=guest-service", "Restrooms");
        ATM = new e("ATM", 15, w.a.ATM, o2.cb_facility_type_guest_services, o2.icon_atm_2, null, "352771;entityType=guest-service", "ATM");
        $VALUES = $values();
    }

    private e(String str, int i, w.a aVar, int i2, int i3, Facility.FacilityDataType facilityDataType, String str2, String str3) {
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
            this.finderIcon = o2.icon_information;
        } else {
            this.finderIcon = i;
        }
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    @Override // gp.w
    public String analyticsName() {
        return this.analyticsName;
    }

    @Override // gp.w
    public String getAncestorId() {
        return this.ancestorId;
    }

    @Override // gp.w
    public Facility.FacilityDataType getDatabaseType() {
        Facility.FacilityDataType facilityDataType = this.databaseType;
        return facilityDataType != null ? facilityDataType : Facility.FacilityDataType.UNKNOWN;
    }

    @Override // gp.w
    public int getFinderIcon() {
        return this.finderIcon;
    }

    @Override // gp.w
    public int getTitle() {
        return this.title;
    }

    @Override // gp.w
    public w.a getType() {
        return this.type;
    }

    public boolean isGuestService() {
        return o2.cb_facility_type_guest_services == getTitle() || this == RESTROOMS || this == PHOTO_PASS;
    }
}
