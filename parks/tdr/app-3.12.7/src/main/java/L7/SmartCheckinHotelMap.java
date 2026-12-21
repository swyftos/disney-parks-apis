package L7;

import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.z0, reason: from toString */
/* JADX INFO: compiled from: SmartCheckinHotelMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 \"\u0004\b!\u0010\"R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010#\u001a\u0004\b\u001e\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"LL7/z0;", "", "", "url", "", "floor", "LL7/x;", "coordinate", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "guideRouteList", "<init>", "(Ljava/lang/String;ILL7/x;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "setUrl", "(Ljava/lang/String;)V", "b", "I", "setFloor", "(I)V", "c", "LL7/x;", "()LL7/x;", "setCoordinate", "(LL7/x;)V", "Lio/realm/W;", "()Lio/realm/W;", "setGuideRouteList", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmartCheckinHotelMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("url")
    private String url;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("floor")
    private int floor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("coordinate")
    private HotelMapCoordinate coordinate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("guideRouteList")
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
        return C4448t.a(this.url, smartCheckinHotelMap.url) && this.floor == smartCheckinHotelMap.floor && C4448t.a(this.coordinate, smartCheckinHotelMap.coordinate) && C4448t.a(this.guideRouteList, smartCheckinHotelMap.guideRouteList);
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + Integer.hashCode(this.floor)) * 31;
        HotelMapCoordinate hotelMapCoordinate = this.coordinate;
        return ((iHashCode + (hotelMapCoordinate == null ? 0 : hotelMapCoordinate.hashCode())) * 31) + this.guideRouteList.hashCode();
    }

    public String toString() {
        return "SmartCheckinHotelMap(url=" + this.url + ", floor=" + this.floor + ", coordinate=" + this.coordinate + ", guideRouteList=" + this.guideRouteList + ")";
    }

    public SmartCheckinHotelMap(String url, int i10, HotelMapCoordinate hotelMapCoordinate, io.realm.W<HotelRoomGuideRoute> guideRouteList) {
        C4448t.f(url, "url");
        C4448t.f(guideRouteList, "guideRouteList");
        this.url = url;
        this.floor = i10;
        this.coordinate = hotelMapCoordinate;
        this.guideRouteList = guideRouteList;
    }

    public /* synthetic */ SmartCheckinHotelMap(String str, int i10, HotelMapCoordinate hotelMapCoordinate, io.realm.W w10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : hotelMapCoordinate, (i11 & 8) != 0 ? new io.realm.W() : w10);
    }
}
