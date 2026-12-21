package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.I2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: MeetingPlace.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MeetingPlace;", "Lio/realm/c0;", "", "", "name", "latitude", "longitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "b", "getLatitude", "setLatitude", "c", "getLongitude", "setLongitude", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MeetingPlace extends AbstractC3465c0 implements I2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("latitude")
    private String latitude;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("longitude")
    private String longitude;

    /* JADX WARN: Multi-variable type inference failed */
    public MeetingPlace() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeetingPlace)) {
            return false;
        }
        MeetingPlace meetingPlace = (MeetingPlace) other;
        return C4448t.a(getName(), meetingPlace.getName()) && C4448t.a(getLatitude(), meetingPlace.getLatitude()) && C4448t.a(getLongitude(), meetingPlace.getLongitude());
    }

    public String getLatitude() {
        return getLatitude();
    }

    public String getLongitude() {
        return getLongitude();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return ((((getName() == null ? 0 : getName().hashCode()) * 31) + (getLatitude() == null ? 0 : getLatitude().hashCode())) * 31) + (getLongitude() != null ? getLongitude().hashCode() : 0);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void p(String str) {
        this.latitude = str;
    }

    public String toString() {
        return "MeetingPlace(name=" + getName() + ", latitude=" + getLatitude() + ", longitude=" + getLongitude() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MeetingPlace(String str, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MeetingPlace(String str, String str2, String str3) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        b(str);
        p(str2);
        o(str3);
    }
}
