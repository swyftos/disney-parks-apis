package A7;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.q, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckinFormV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0013\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001eR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u0016¨\u0006%"}, d2 = {"LA7/q;", "", "", "reservationNumber", "touchSignal", "", "major", "minor", "hotelCodeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getReservationNumber", "(Ljava/lang/String;)V", "b", "getTouchSignal", "setTouchSignal", "c", "I", "getMajor", "setMajor", "(I)V", "d", "getMinor", "setMinor", "e", "getHotelCodeValue", "setHotelCodeValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinFormV4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("touchSignal")
    private String touchSignal;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("major")
    private int major;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("minor")
    private int minor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("hotelCode")
    private String hotelCodeValue;

    public OnlineCheckinFormV4() {
        this(null, null, 0, 0, null, 31, null);
    }

    public final void a(String str) {
        C4448t.f(str, "<set-?>");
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
        return C4448t.a(this.reservationNumber, onlineCheckinFormV4.reservationNumber) && C4448t.a(this.touchSignal, onlineCheckinFormV4.touchSignal) && this.major == onlineCheckinFormV4.major && this.minor == onlineCheckinFormV4.minor && C4448t.a(this.hotelCodeValue, onlineCheckinFormV4.hotelCodeValue);
    }

    public int hashCode() {
        return (((((((this.reservationNumber.hashCode() * 31) + this.touchSignal.hashCode()) * 31) + Integer.hashCode(this.major)) * 31) + Integer.hashCode(this.minor)) * 31) + this.hotelCodeValue.hashCode();
    }

    public String toString() {
        return "OnlineCheckinFormV4(reservationNumber=" + this.reservationNumber + ", touchSignal=" + this.touchSignal + ", major=" + this.major + ", minor=" + this.minor + ", hotelCodeValue=" + this.hotelCodeValue + ")";
    }

    public OnlineCheckinFormV4(String reservationNumber, String touchSignal, int i10, int i11, String hotelCodeValue) {
        C4448t.f(reservationNumber, "reservationNumber");
        C4448t.f(touchSignal, "touchSignal");
        C4448t.f(hotelCodeValue, "hotelCodeValue");
        this.reservationNumber = reservationNumber;
        this.touchSignal = touchSignal;
        this.major = i10;
        this.minor = i11;
        this.hotelCodeValue = hotelCodeValue;
    }

    public /* synthetic */ OnlineCheckinFormV4(String str, String str2, int i10, int i11, String str3, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? "DAH" : str3);
    }
}
