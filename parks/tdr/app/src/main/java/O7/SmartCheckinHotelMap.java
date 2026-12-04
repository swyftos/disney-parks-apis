package O7;

import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import kotlin.Metadata;

/* JADX INFO: renamed from: O7.z0, reason: from toString */
/* JADX INFO: compiled from: SmartCheckinHotelMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 \"\u0004\b!\u0010\"R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010#\u001a\u0004\b\u001e\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"LO7/z0;", "", "", "url", "", "floor", "LO7/x;", "coordinate", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "guideRouteList", "<init>", "(Ljava/lang/String;ILO7/x;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setUrl", "(Ljava/lang/String;)V", "b", "I", "setFloor", "(I)V", "c", "LO7/x;", "()LO7/x;", "setCoordinate", "(LO7/x;)V", "Lio/realm/W;", "()Lio/realm/W;", "setGuideRouteList", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmartCheckinHotelMap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("url")
    private String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("floor")
    private int floor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("coordinate")
    private HotelMapCoordinate coordinate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("guideRouteList")
    private io.realm.W<HotelRoomGuideRoute> guideRouteList;

    public SmartCheckinHotelMap() {
        this(null, 0, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HotelMapCoordinate getCoordinate() {
        return this.coordinate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getFloor() {
        return this.floor;
    }

    public final io.realm.W<HotelRoomGuideRoute> c() {
        return this.guideRouteList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartCheckinHotelMap)) {
            return false;
        }
        SmartCheckinHotelMap smartCheckinHotelMap = (SmartCheckinHotelMap) other;
        return kotlin.jvm.internal.t.a(this.url, smartCheckinHotelMap.url) && this.floor == smartCheckinHotelMap.floor && kotlin.jvm.internal.t.a(this.coordinate, smartCheckinHotelMap.coordinate) && kotlin.jvm.internal.t.a(this.guideRouteList, smartCheckinHotelMap.guideRouteList);
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + Integer.hashCode(this.floor)) * 31;
        HotelMapCoordinate hotelMapCoordinate = this.coordinate;
        return ((iHashCode + (hotelMapCoordinate == null ? 0 : hotelMapCoordinate.hashCode())) * 31) + this.guideRouteList.hashCode();
    }

    public String toString() {
        return "SmartCheckinHotelMap(url=" + this.url + ", floor=" + this.floor + ", coordinate=" + this.coordinate + ", guideRouteList=" + this.guideRouteList + ")";
    }

    public SmartCheckinHotelMap(String str, int i, HotelMapCoordinate hotelMapCoordinate, io.realm.W<HotelRoomGuideRoute> w) {
        kotlin.jvm.internal.t.f(str, "url");
        kotlin.jvm.internal.t.f(w, "guideRouteList");
        this.url = str;
        this.floor = i;
        this.coordinate = hotelMapCoordinate;
        this.guideRouteList = w;
    }

    public /* synthetic */ SmartCheckinHotelMap(String str, int i, HotelMapCoordinate hotelMapCoordinate, io.realm.W w, int i2, kotlin.jvm.internal.k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : hotelMapCoordinate, (i2 & 8) != 0 ? new io.realm.W() : w);
    }
}
