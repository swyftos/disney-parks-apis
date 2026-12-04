package D7;

import kotlin.Metadata;

/* JADX INFO: renamed from: D7.s, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinUnlockFormV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u0017R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"LD7/s;", "", "", "status", "dateTime", "reservationNumber", "roomNumber", "hotelCodeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "b", "getDateTime", "setDateTime", "c", "getReservationNumber", "setReservationNumber", "d", "getRoomNumber", "setRoomNumber", "e", "getHotelCodeValue", "setHotelCodeValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinUnlockFormV3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("status")
    private String status;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("dateTime")
    private String dateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("roomNumber")
    private String roomNumber;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    public OnlineCheckinUnlockFormV3() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinUnlockFormV3)) {
            return false;
        }
        OnlineCheckinUnlockFormV3 onlineCheckinUnlockFormV3 = (OnlineCheckinUnlockFormV3) other;
        return kotlin.jvm.internal.t.a(this.status, onlineCheckinUnlockFormV3.status) && kotlin.jvm.internal.t.a(this.dateTime, onlineCheckinUnlockFormV3.dateTime) && kotlin.jvm.internal.t.a(this.reservationNumber, onlineCheckinUnlockFormV3.reservationNumber) && kotlin.jvm.internal.t.a(this.roomNumber, onlineCheckinUnlockFormV3.roomNumber) && kotlin.jvm.internal.t.a(this.hotelCodeValue, onlineCheckinUnlockFormV3.hotelCodeValue);
    }

    public int hashCode() {
        return (((((((this.status.hashCode() * 31) + this.dateTime.hashCode()) * 31) + this.reservationNumber.hashCode()) * 31) + this.roomNumber.hashCode()) * 31) + this.hotelCodeValue.hashCode();
    }

    public String toString() {
        return "OnlineCheckinUnlockFormV3(status=" + this.status + ", dateTime=" + this.dateTime + ", reservationNumber=" + this.reservationNumber + ", roomNumber=" + this.roomNumber + ", hotelCodeValue=" + this.hotelCodeValue + ")";
    }

    public OnlineCheckinUnlockFormV3(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.t.f(str, "status");
        kotlin.jvm.internal.t.f(str2, "dateTime");
        kotlin.jvm.internal.t.f(str3, "reservationNumber");
        kotlin.jvm.internal.t.f(str4, "roomNumber");
        kotlin.jvm.internal.t.f(str5, "hotelCodeValue");
        this.status = str;
        this.dateTime = str2;
        this.reservationNumber = str3;
        this.roomNumber = str4;
        this.hotelCodeValue = str5;
    }

    public /* synthetic */ OnlineCheckinUnlockFormV3(String str, String str2, String str3, String str4, String str5, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "DAH" : str5);
    }
}
