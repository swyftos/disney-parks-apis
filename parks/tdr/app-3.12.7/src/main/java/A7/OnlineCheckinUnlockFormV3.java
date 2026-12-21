package A7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.s, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinUnlockFormV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u0017R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\u0017¨\u0006$"}, d2 = {"LA7/s;", "", "", "status", "dateTime", "reservationNumber", "roomNumber", "hotelCodeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStatus", "setStatus", "(Ljava/lang/String;)V", "b", "getDateTime", "setDateTime", "c", "getReservationNumber", "setReservationNumber", "d", "getRoomNumber", "setRoomNumber", "e", "getHotelCodeValue", "setHotelCodeValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinUnlockFormV3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("status")
    private String status;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("dateTime")
    private String dateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("roomNumber")
    private String roomNumber;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("hotelCode")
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
        return C4448t.a(this.status, onlineCheckinUnlockFormV3.status) && C4448t.a(this.dateTime, onlineCheckinUnlockFormV3.dateTime) && C4448t.a(this.reservationNumber, onlineCheckinUnlockFormV3.reservationNumber) && C4448t.a(this.roomNumber, onlineCheckinUnlockFormV3.roomNumber) && C4448t.a(this.hotelCodeValue, onlineCheckinUnlockFormV3.hotelCodeValue);
    }

    public int hashCode() {
        return (((((((this.status.hashCode() * 31) + this.dateTime.hashCode()) * 31) + this.reservationNumber.hashCode()) * 31) + this.roomNumber.hashCode()) * 31) + this.hotelCodeValue.hashCode();
    }

    public String toString() {
        return "OnlineCheckinUnlockFormV3(status=" + this.status + ", dateTime=" + this.dateTime + ", reservationNumber=" + this.reservationNumber + ", roomNumber=" + this.roomNumber + ", hotelCodeValue=" + this.hotelCodeValue + ")";
    }

    public OnlineCheckinUnlockFormV3(String status, String dateTime, String reservationNumber, String roomNumber, String hotelCodeValue) {
        C4448t.f(status, "status");
        C4448t.f(dateTime, "dateTime");
        C4448t.f(reservationNumber, "reservationNumber");
        C4448t.f(roomNumber, "roomNumber");
        C4448t.f(hotelCodeValue, "hotelCodeValue");
        this.status = status;
        this.dateTime = dateTime;
        this.reservationNumber = reservationNumber;
        this.roomNumber = roomNumber;
        this.hotelCodeValue = hotelCodeValue;
    }

    public /* synthetic */ OnlineCheckinUnlockFormV3(String str, String str2, String str3, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "DAH" : str5);
    }
}
