package O7;

import kotlin.Metadata;

/* JADX INFO: renamed from: O7.B, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckinDevice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0016R(\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LO7/B;", "", "", "touchSignal", "", "major", "minor", "hotelCodeValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setTouchSignal", "(Ljava/lang/String;)V", "b", "I", "setMajor", "(I)V", "c", "setMinor", "getHotelCodeValue", "setHotelCodeValue", "LO7/v;", "value", "()LO7/v;", "setHotelCode", "(LO7/v;)V", "hotelCode", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinDevice {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("touchSignal")
    private String touchSignal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("major")
    private int major;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("minor")
    private int minor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    public OnlineCheckinDevice() {
        this(null, 0, 0, null, 15, null);
    }

    public final EnumC0729v a() {
        for (EnumC0729v enumC0729v : EnumC0729v.values()) {
            if (kotlin.jvm.internal.t.a(enumC0729v.getValue(), this.hotelCodeValue)) {
                return enumC0729v;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMajor() {
        return this.major;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMinor() {
        return this.minor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTouchSignal() {
        return this.touchSignal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinDevice)) {
            return false;
        }
        OnlineCheckinDevice onlineCheckinDevice = (OnlineCheckinDevice) other;
        return kotlin.jvm.internal.t.a(this.touchSignal, onlineCheckinDevice.touchSignal) && this.major == onlineCheckinDevice.major && this.minor == onlineCheckinDevice.minor && kotlin.jvm.internal.t.a(this.hotelCodeValue, onlineCheckinDevice.hotelCodeValue);
    }

    public int hashCode() {
        return (((((this.touchSignal.hashCode() * 31) + Integer.hashCode(this.major)) * 31) + Integer.hashCode(this.minor)) * 31) + this.hotelCodeValue.hashCode();
    }

    public String toString() {
        return "OnlineCheckinDevice(touchSignal=" + this.touchSignal + ", major=" + this.major + ", minor=" + this.minor + ", hotelCodeValue=" + this.hotelCodeValue + ")";
    }

    public OnlineCheckinDevice(String str, int i, int i2, String str2) {
        kotlin.jvm.internal.t.f(str, "touchSignal");
        kotlin.jvm.internal.t.f(str2, "hotelCodeValue");
        this.touchSignal = str;
        this.major = i;
        this.minor = i2;
        this.hotelCodeValue = str2;
    }

    public /* synthetic */ OnlineCheckinDevice(String str, int i, int i2, String str2, int i3, kotlin.jvm.internal.k kVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "DAH" : str2);
    }
}
