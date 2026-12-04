package A8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DetailMapScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"LA8/g;", "Lw8/a;", "<init>", "()V", "a", "d", "b", "c", "LA8/g$a;", "LA8/g$b;", "LA8/g$c;", "LA8/g$d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0272g implements p066w8.a {

    /* JADX INFO: renamed from: A8.g$a, reason: from toString */
    /* JADX INFO: compiled from: DetailMapScreenAction.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"LA8/g$a;", "LA8/g;", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "", "title", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FacilityLoaded extends AbstractC0272g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<TdrClusterItem> clusterItem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityLoaded(List<TdrClusterItem> clusterItem, String title) {
            super(null);
            C1346t.f(clusterItem, "clusterItem");
            C1346t.f(title, "title");
            this.clusterItem = clusterItem;
            this.title = title;
        }

        public final List<TdrClusterItem> a() {
            return this.clusterItem;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilityLoaded)) {
                return false;
            }
            FacilityLoaded facilityLoaded = (FacilityLoaded) other;
            return C1346t.a(this.clusterItem, facilityLoaded.clusterItem) && C1346t.a(this.title, facilityLoaded.title);
        }

        public int hashCode() {
            return (this.clusterItem.hashCode() * 31) + this.title.hashCode();
        }

        public String toString() {
            return "FacilityLoaded(clusterItem=" + this.clusterItem + ", title=" + this.title + ")";
        }
    }

    /* JADX INFO: renamed from: A8.g$b, reason: from toString */
    /* JADX INFO: compiled from: DetailMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/g$b;", "LA8/g;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "selectedItem", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ItemSelected extends AbstractC0272g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TdrClusterItem selectedItem;

        public ItemSelected(TdrClusterItem tdrClusterItem) {
            super(null);
            this.selectedItem = tdrClusterItem;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TdrClusterItem getSelectedItem() {
            return this.selectedItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItemSelected) && C1346t.a(this.selectedItem, ((ItemSelected) other).selectedItem);
        }

        public int hashCode() {
            TdrClusterItem tdrClusterItem = this.selectedItem;
            if (tdrClusterItem == null) {
                return 0;
            }
            return tdrClusterItem.hashCode();
        }

        public String toString() {
            return "ItemSelected(selectedItem=" + this.selectedItem + ")";
        }
    }

    /* JADX INFO: renamed from: A8.g$c, reason: from toString */
    /* JADX INFO: compiled from: DetailMapScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/g$c;", "LA8/g;", "", "isMapReadied", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MapReadied extends AbstractC0272g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isMapReadied;

        public MapReadied(boolean z) {
            super(null);
            this.isMapReadied = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsMapReadied() {
            return this.isMapReadied;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapReadied) && this.isMapReadied == ((MapReadied) other).isMapReadied;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isMapReadied);
        }

        public String toString() {
            return "MapReadied(isMapReadied=" + this.isMapReadied + ")";
        }
    }

    /* JADX INFO: renamed from: A8.g$d, reason: from toString */
    /* JADX INFO: compiled from: DetailMapScreenAction.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"LA8/g$d;", "LA8/g;", "", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "", "title", "selectedItem", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "c", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TpsRecommendFoodsFacilitiesLoaded extends AbstractC0272g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<TdrClusterItem> clusterItem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final TdrClusterItem selectedItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TpsRecommendFoodsFacilitiesLoaded(List<TdrClusterItem> clusterItem, String title, TdrClusterItem tdrClusterItem) {
            super(null);
            C1346t.f(clusterItem, "clusterItem");
            C1346t.f(title, "title");
            this.clusterItem = clusterItem;
            this.title = title;
            this.selectedItem = tdrClusterItem;
        }

        public final List<TdrClusterItem> a() {
            return this.clusterItem;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TdrClusterItem getSelectedItem() {
            return this.selectedItem;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TpsRecommendFoodsFacilitiesLoaded)) {
                return false;
            }
            TpsRecommendFoodsFacilitiesLoaded tpsRecommendFoodsFacilitiesLoaded = (TpsRecommendFoodsFacilitiesLoaded) other;
            return C1346t.a(this.clusterItem, tpsRecommendFoodsFacilitiesLoaded.clusterItem) && C1346t.a(this.title, tpsRecommendFoodsFacilitiesLoaded.title) && C1346t.a(this.selectedItem, tpsRecommendFoodsFacilitiesLoaded.selectedItem);
        }

        public int hashCode() {
            int iHashCode = ((this.clusterItem.hashCode() * 31) + this.title.hashCode()) * 31;
            TdrClusterItem tdrClusterItem = this.selectedItem;
            return iHashCode + (tdrClusterItem == null ? 0 : tdrClusterItem.hashCode());
        }

        public String toString() {
            return "TpsRecommendFoodsFacilitiesLoaded(clusterItem=" + this.clusterItem + ", title=" + this.title + ", selectedItem=" + this.selectedItem + ")";
        }
    }

    public /* synthetic */ AbstractC0272g(C1338k c1338k) {
        this();
    }

    private AbstractC0272g() {
    }
}
