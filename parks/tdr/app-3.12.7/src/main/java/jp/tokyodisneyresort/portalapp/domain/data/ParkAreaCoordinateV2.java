package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.T2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ParkAreaCoordinateV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010!R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010!R\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010!R\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010!R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010!¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;", "Lio/realm/c0;", "", "id", "", "parkAreaCoordinateTypeValue", "name", "northeastLatitude", "northeastLongitude", "southwestLatitude", "southwestLongitude", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Hn", "setParkAreaCoordinateTypeValue", "(Ljava/lang/String;)V", "c", "getName", "setName", "d", "Fn", "setNortheastLatitude", "e", "Gn", "setNortheastLongitude", "f", "In", "setSouthwestLatitude", "g", "Jn", "setSouthwestLongitude", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkAreaCoordinateV2 extends AbstractC3465c0 implements T2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private String parkAreaCoordinateTypeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("northeastLatitude")
    private String northeastLatitude;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("northeastLongitude")
    private String northeastLongitude;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("southwestLatitude")
    private String southwestLatitude;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("southwestLongitude")
    private String southwestLongitude;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkAreaCoordinateV2() {
        this(0L, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Aa(String str) {
        this.northeastLatitude = str;
    }

    public String Fn() {
        return getNortheastLatitude();
    }

    public String Gn() {
        return getNortheastLongitude();
    }

    public String Hn() {
        return getParkAreaCoordinateTypeValue();
    }

    public String In() {
        return getSouthwestLatitude();
    }

    public String Jn() {
        return getSouthwestLongitude();
    }

    /* JADX INFO: renamed from: Oc, reason: from getter */
    public String getParkAreaCoordinateTypeValue() {
        return this.parkAreaCoordinateTypeValue;
    }

    /* JADX INFO: renamed from: Vh, reason: from getter */
    public String getNortheastLongitude() {
        return this.northeastLongitude;
    }

    public void We(String str) {
        this.northeastLongitude = str;
    }

    /* JADX INFO: renamed from: Yd, reason: from getter */
    public String getNortheastLatitude() {
        return this.northeastLatitude;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public void d(long j10) {
        this.id = j10;
    }

    /* JADX INFO: renamed from: dl, reason: from getter */
    public String getSouthwestLatitude() {
        return this.southwestLatitude;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkAreaCoordinateV2)) {
            return false;
        }
        ParkAreaCoordinateV2 parkAreaCoordinateV2 = (ParkAreaCoordinateV2) other;
        return getId() == parkAreaCoordinateV2.getId() && C4448t.a(Hn(), parkAreaCoordinateV2.Hn()) && C4448t.a(getName(), parkAreaCoordinateV2.getName()) && C4448t.a(Fn(), parkAreaCoordinateV2.Fn()) && C4448t.a(Gn(), parkAreaCoordinateV2.Gn()) && C4448t.a(In(), parkAreaCoordinateV2.In()) && C4448t.a(Jn(), parkAreaCoordinateV2.Jn());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(getId()) * 31) + Hn().hashCode()) * 31) + getName().hashCode()) * 31) + Fn().hashCode()) * 31) + Gn().hashCode()) * 31) + In().hashCode()) * 31) + Jn().hashCode();
    }

    public void hn(String str) {
        this.southwestLongitude = str;
    }

    public void ml(String str) {
        this.parkAreaCoordinateTypeValue = str;
    }

    public void o9(String str) {
        this.southwestLatitude = str;
    }

    /* JADX INFO: renamed from: sg, reason: from getter */
    public String getSouthwestLongitude() {
        return this.southwestLongitude;
    }

    public String toString() {
        return "ParkAreaCoordinateV2(id=" + getId() + ", parkAreaCoordinateTypeValue=" + Hn() + ", name=" + getName() + ", northeastLatitude=" + Fn() + ", northeastLongitude=" + Gn() + ", southwestLatitude=" + In() + ", southwestLongitude=" + Jn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkAreaCoordinateV2(long j10, String str, String str2, String str3, String str4, String str5, String str6, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "PARK" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? "" : str6);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkAreaCoordinateV2(long j10, String parkAreaCoordinateTypeValue, String name, String northeastLatitude, String northeastLongitude, String southwestLatitude, String southwestLongitude) {
        C4448t.f(parkAreaCoordinateTypeValue, "parkAreaCoordinateTypeValue");
        C4448t.f(name, "name");
        C4448t.f(northeastLatitude, "northeastLatitude");
        C4448t.f(northeastLongitude, "northeastLongitude");
        C4448t.f(southwestLatitude, "southwestLatitude");
        C4448t.f(southwestLongitude, "southwestLongitude");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        ml(parkAreaCoordinateTypeValue);
        b(name);
        Aa(northeastLatitude);
        We(northeastLongitude);
        o9(southwestLatitude);
        hn(southwestLongitude);
    }
}
