package D7;

import kotlin.Metadata;

/* JADX INFO: renamed from: D7.q, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinFormV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0013\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001eR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u0016¨\u0006%"}, d2 = {"LD7/q;", "", "", "reservationNumber", "touchSignal", "", "major", "minor", "hotelCodeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getReservationNumber", "(Ljava/lang/String;)V", "b", "getTouchSignal", "setTouchSignal", "c", "I", "getMajor", "setMajor", "(I)V", "d", "getMinor", "setMinor", "e", "getHotelCodeValue", "setHotelCodeValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinFormV4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("touchSignal")
    private String touchSignal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("major")
    private int major;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("minor")
    private int minor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    public OnlineCheckinFormV4() {
        this(null, null, 0, 0, null, 31, null);
    }

    public final void a(String str) {
        kotlin.jvm.internal.t.f(str, "<set-?>");
        this.reservationNumber = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinFormV4)) {
            return false;
        }
        OnlineCheckinFormV4 onlineCheckinFormV4 = (OnlineCheckinFormV4) other;
        return kotlin.jvm.internal.t.a(this.reservationNumber, onlineCheckinFormV4.reservationNumber) && kotlin.jvm.internal.t.a(this.touchSignal, onlineCheckinFormV4.touchSignal) && this.major == onlineCheckinFormV4.major && this.minor == onlineCheckinFormV4.minor && kotlin.jvm.internal.t.a(this.hotelCodeValue, onlineCheckinFormV4.hotelCodeValue);
    }

    public int hashCode() {
        return (((((((this.reservationNumber.hashCode() * 31) + this.touchSignal.hashCode()) * 31) + Integer.hashCode(this.major)) * 31) + Integer.hashCode(this.minor)) * 31) + this.hotelCodeValue.hashCode();
    }

    public String toString() {
        return "OnlineCheckinFormV4(reservationNumber=" + this.reservationNumber + ", touchSignal=" + this.touchSignal + ", major=" + this.major + ", minor=" + this.minor + ", hotelCodeValue=" + this.hotelCodeValue + ")";
    }

    public OnlineCheckinFormV4(String str, String str2, int i, int i2, String str3) {
        kotlin.jvm.internal.t.f(str, "reservationNumber");
        kotlin.jvm.internal.t.f(str2, "touchSignal");
        kotlin.jvm.internal.t.f(str3, "hotelCodeValue");
        this.reservationNumber = str;
        this.touchSignal = str2;
        this.major = i;
        this.minor = i2;
        this.hotelCodeValue = str3;
    }

    public /* synthetic */ OnlineCheckinFormV4(String str, String str2, int i, int i2, String str3, int i3, kotlin.jvm.internal.k kVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "DAH" : str3);
    }
}
