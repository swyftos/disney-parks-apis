package L7;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: ServiceSpotTypeValue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b+\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u0006-"}, d2 = {"LL7/u0;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum u0 {
    RESTROOM("RESTROOM"),
    HAND_WASHING_AREA("HAND_WASHING_AREA"),
    GUEST_RELATION("GUEST_RELATION"),
    BABY_CENTER("BABY_CENTER"),
    MAILBOX("MAILBOX"),
    COIN_LOCKER("COIN_LOCKER"),
    FIRST_AID("FIRST_AID"),
    PET_CLUB("PET_CLUB"),
    DRINK_VENDING_MACHINE("DRINK_VENDING_MACHINE"),
    STROLLER_AND_WHEELCHAIR_RENTAL("STROLLER_AND_WHEELCHAIR_RENTAL"),
    LOST_CHILDREN_CENTER("LOST_CHILDREN_CENTER"),
    BANKING("BANKING"),
    HOME_DELIVERY_CENTER("HOME_DELIVERY_CENTER"),
    AED("AED"),
    ENTRANCE_AND_TICKET_BOOTH("ENTRANCE_AND_TICKET_BOOTH"),
    SMOKING_AREA("SMOKING_AREA"),
    GROUP_SALES_WINDOW("GROUP_SALES_WINDOW"),
    PHOTO_SPOT("PHOTO_SPOT"),
    PHOTO_POINT_OF_DUFFY("PHOTO_POINT_OF_DUFFY"),
    PARKING_LOT("PARKING_LOT"),
    GROUP_PHOTO_SPOT("GROUP_PHOTO_SPOT"),
    VIDEO_SPOT("VIDEO_SPOT"),
    PICNIC_AREA("PICNIC_AREA"),
    PUBLIC_PHONE("PUBLIC_PHONE"),
    INFORMATION("INFORMATION"),
    INFORMATION_BOARD("INFORMATION_BOARD"),
    EAST_GATE_RECEPTION("EAST_GATE_RECEPTION"),
    ENTRY_REQUEST_VENUE("ENTRY_REQUEST_VENUE"),
    BUS_TERMINAL("BUS_TERMINAL"),
    HAPPIEST_MICKEY_SPOT("HAPPIEST_MICKEY_SPOT"),
    BABY_CARE_ROOM("BABY_CARE_ROOM"),
    NURSING_ROOM("NURSING_ROOM"),
    DRESSING_ROOM("DRESSING_ROOM"),
    WI_FI("WI_FI"),
    MOBILE_BATTERY_RENTAL_SERVICE("MOBILE_BATTERY_RENTAL_SERVICE");


    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f7162W = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    u0(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
