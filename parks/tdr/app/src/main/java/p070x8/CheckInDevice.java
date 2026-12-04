package p070x8;

import O7.v;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: x8.q, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OnlineCheckInScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lx8/q;", "", "", "uuid", "", "major", "minor", "LO7/v;", "hotelCode", "<init>", "(Ljava/lang/String;IILO7/v;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "I", "c", "LO7/v;", "()LO7/v;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class CheckInDevice {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String uuid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int major;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int minor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final v hotelCode;

    public CheckInDevice(String uuid, int i, int i2, v hotelCode) {
        C1346t.f(uuid, "uuid");
        C1346t.f(hotelCode, "hotelCode");
        this.uuid = uuid;
        this.major = i;
        this.minor = i2;
        this.hotelCode = hotelCode;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final v getHotelCode() {
        return this.hotelCode;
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
    public final String getUuid() {
        return this.uuid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInDevice)) {
            return false;
        }
        CheckInDevice checkInDevice = (CheckInDevice) other;
        return C1346t.a(this.uuid, checkInDevice.uuid) && this.major == checkInDevice.major && this.minor == checkInDevice.minor && this.hotelCode == checkInDevice.hotelCode;
    }

    public int hashCode() {
        return (((((this.uuid.hashCode() * 31) + Integer.hashCode(this.major)) * 31) + Integer.hashCode(this.minor)) * 31) + this.hotelCode.hashCode();
    }

    public String toString() {
        return "CheckInDevice(uuid=" + this.uuid + ", major=" + this.major + ", minor=" + this.minor + ", hotelCode=" + this.hotelCode + ")";
    }
}
