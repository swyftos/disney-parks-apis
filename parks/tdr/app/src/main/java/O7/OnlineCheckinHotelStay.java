package O7;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: renamed from: O7.D, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckinHotelStay.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001cR(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010!\"\u0004\b\"\u0010#R(\u0010)\u001a\u0004\u0018\u00010%2\b\u0010 \u001a\u0004\u0018\u00010%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"LO7/D;", "", "Ljava/util/Date;", "stayDate", "", "hotelCodeValue", "buildingCodeValue", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "c", "()Ljava/util/Date;", "setStayDate", "(Ljava/util/Date;)V", "b", "Ljava/lang/String;", "getHotelCodeValue", "setHotelCodeValue", "(Ljava/lang/String;)V", "getBuildingCodeValue", "setBuildingCodeValue", "LO7/v;", "value", "()LO7/v;", "setHotelCode", "(LO7/v;)V", "hotelCode", "LO7/f;", "()LO7/f;", "setBuildingCode", "(LO7/f;)V", "buildingCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinHotelStay {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("stayDate")
    private Date stayDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("buildingCode")
    private String buildingCodeValue;

    public OnlineCheckinHotelStay() {
        this(null, null, null, 7, null);
    }

    public final EnumC0707f a() {
        for (EnumC0707f enumC0707f : EnumC0707f.values()) {
            if (kotlin.jvm.internal.t.a(enumC0707f.getValue(), this.buildingCodeValue)) {
                return enumC0707f;
            }
        }
        return null;
    }

    public final EnumC0729v b() {
        for (EnumC0729v enumC0729v : EnumC0729v.values()) {
            if (kotlin.jvm.internal.t.a(enumC0729v.getValue(), this.hotelCodeValue)) {
                return enumC0729v;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Date getStayDate() {
        return this.stayDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinHotelStay)) {
            return false;
        }
        OnlineCheckinHotelStay onlineCheckinHotelStay = (OnlineCheckinHotelStay) other;
        return kotlin.jvm.internal.t.a(this.stayDate, onlineCheckinHotelStay.stayDate) && kotlin.jvm.internal.t.a(this.hotelCodeValue, onlineCheckinHotelStay.hotelCodeValue) && kotlin.jvm.internal.t.a(this.buildingCodeValue, onlineCheckinHotelStay.buildingCodeValue);
    }

    public int hashCode() {
        int iHashCode = ((this.stayDate.hashCode() * 31) + this.hotelCodeValue.hashCode()) * 31;
        String str = this.buildingCodeValue;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OnlineCheckinHotelStay(stayDate=" + this.stayDate + ", hotelCodeValue=" + this.hotelCodeValue + ", buildingCodeValue=" + this.buildingCodeValue + ")";
    }

    public OnlineCheckinHotelStay(Date date, String str, String str2) {
        kotlin.jvm.internal.t.f(date, "stayDate");
        kotlin.jvm.internal.t.f(str, "hotelCodeValue");
        this.stayDate = date;
        this.hotelCodeValue = str;
        this.buildingCodeValue = str2;
    }

    public /* synthetic */ OnlineCheckinHotelStay(Date date, String str, String str2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? "DAH" : str, (i & 4) != 0 ? null : str2);
    }
}
