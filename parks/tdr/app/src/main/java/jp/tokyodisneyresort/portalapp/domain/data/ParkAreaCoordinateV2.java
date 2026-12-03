package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.P2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ParkAreaCoordinateV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010!R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010!R\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010!R\"\u0010\t\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010\u000e\"\u0004\b-\u0010!R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001e\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010!¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;", "Lio/realm/c0;", "", "id", "", "parkAreaCoordinateTypeValue", "name", "northeastLatitude", "northeastLongitude", "southwestLatitude", "southwestLongitude", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "bn", "setParkAreaCoordinateTypeValue", "(Ljava/lang/String;)V", "c", "getName", "setName", "d", "Zm", "setNortheastLatitude", "e", "an", "setNortheastLongitude", "f", "cn", "setSouthwestLatitude", "g", "dn", "setSouthwestLongitude", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkAreaCoordinateV2 extends AbstractC1490c0 implements P2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("type")
    private String parkAreaCoordinateTypeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("northeastLatitude")
    private String northeastLatitude;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("northeastLongitude")
    private String northeastLongitude;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("southwestLatitude")
    private String southwestLatitude;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("southwestLongitude")
    private String southwestLongitude;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkAreaCoordinateV2() {
        this(0L, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Bc, reason: from getter */
    public String getParkAreaCoordinateTypeValue() {
        return this.parkAreaCoordinateTypeValue;
    }

    /* JADX INFO: renamed from: Ck, reason: from getter */
    public String getSouthwestLatitude() {
        return this.southwestLatitude;
    }

    public void Dm(String str) {
        this.southwestLongitude = str;
    }

    public void Ge(String str) {
        this.northeastLongitude = str;
    }

    /* JADX INFO: renamed from: Kd, reason: from getter */
    public String getNortheastLatitude() {
        return this.northeastLatitude;
    }

    public void Lk(String str) {
        this.parkAreaCoordinateTypeValue = str;
    }

    public String Zm() {
        return getNortheastLatitude();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: ag, reason: from getter */
    public String getSouthwestLongitude() {
        return this.southwestLongitude;
    }

    public String an() {
        return getNortheastLongitude();
    }

    public void b(String str) {
        this.name = str;
    }

    public String bn() {
        return getParkAreaCoordinateTypeValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public String cn() {
        return getSouthwestLatitude();
    }

    public void d(long j) {
        this.id = j;
    }

    public String dn() {
        return getSouthwestLongitude();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkAreaCoordinateV2)) {
            return false;
        }
        ParkAreaCoordinateV2 parkAreaCoordinateV2 = (ParkAreaCoordinateV2) other;
        return getId() == parkAreaCoordinateV2.getId() && t.a(bn(), parkAreaCoordinateV2.bn()) && t.a(getName(), parkAreaCoordinateV2.getName()) && t.a(Zm(), parkAreaCoordinateV2.Zm()) && t.a(an(), parkAreaCoordinateV2.an()) && t.a(cn(), parkAreaCoordinateV2.cn()) && t.a(dn(), parkAreaCoordinateV2.dn());
    }

    public long getId() {
        return getId();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(getId()) * 31) + bn().hashCode()) * 31) + getName().hashCode()) * 31) + Zm().hashCode()) * 31) + an().hashCode()) * 31) + cn().hashCode()) * 31) + dn().hashCode();
    }

    public void k9(String str) {
        this.southwestLatitude = str;
    }

    public void sa(String str) {
        this.northeastLatitude = str;
    }

    public String toString() {
        return "ParkAreaCoordinateV2(id=" + getId() + ", parkAreaCoordinateTypeValue=" + bn() + ", name=" + getName() + ", northeastLatitude=" + Zm() + ", northeastLongitude=" + an() + ", southwestLatitude=" + cn() + ", southwestLongitude=" + dn() + ")";
    }

    /* JADX INFO: renamed from: zh, reason: from getter */
    public String getNortheastLongitude() {
        return this.northeastLongitude;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkAreaCoordinateV2(long j, String str, String str2, String str3, String str4, String str5, String str6, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "PARK" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkAreaCoordinateV2(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        t.f(str, "parkAreaCoordinateTypeValue");
        t.f(str2, "name");
        t.f(str3, "northeastLatitude");
        t.f(str4, "northeastLongitude");
        t.f(str5, "southwestLatitude");
        t.f(str6, "southwestLongitude");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        Lk(str);
        b(str2);
        sa(str3);
        Ge(str4);
        k9(str5);
        Dm(str6);
    }
}
