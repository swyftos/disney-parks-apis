package p018ga;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ga.o, reason: from toString */
/* JADX INFO: compiled from: PhotoMapTdrClusterItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lga/o;", "", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "tdrClusterItems", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "hotelSpots", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "stations", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PhotoMapTdrClusterItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List<TdrClusterItem> tdrClusterItems;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List<HotelSpot> hotelSpots;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final List<Station> stations;

    public PhotoMapTdrClusterItem(List<TdrClusterItem> tdrClusterItems, List<? extends HotelSpot> hotelSpots, List<? extends Station> stations) {
        C1346t.f(tdrClusterItems, "tdrClusterItems");
        C1346t.f(hotelSpots, "hotelSpots");
        C1346t.f(stations, "stations");
        this.tdrClusterItems = tdrClusterItems;
        this.hotelSpots = hotelSpots;
        this.stations = stations;
    }

    public final List<HotelSpot> a() {
        return this.hotelSpots;
    }

    public final List<Station> b() {
        return this.stations;
    }

    public final List<TdrClusterItem> c() {
        return this.tdrClusterItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoMapTdrClusterItem)) {
            return false;
        }
        PhotoMapTdrClusterItem photoMapTdrClusterItem = (PhotoMapTdrClusterItem) other;
        return C1346t.a(this.tdrClusterItems, photoMapTdrClusterItem.tdrClusterItems) && C1346t.a(this.hotelSpots, photoMapTdrClusterItem.hotelSpots) && C1346t.a(this.stations, photoMapTdrClusterItem.stations);
    }

    public int hashCode() {
        return (((this.tdrClusterItems.hashCode() * 31) + this.hotelSpots.hashCode()) * 31) + this.stations.hashCode();
    }

    public String toString() {
        return "PhotoMapTdrClusterItem(tdrClusterItems=" + this.tdrClusterItems + ", hotelSpots=" + this.hotelSpots + ", stations=" + this.stations + ")";
    }
}
