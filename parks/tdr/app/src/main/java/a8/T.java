package A8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p018ga.PhotoMapTdrClusterItem;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.N1;

/* JADX INFO: compiled from: PhotoMapScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"LA8/T;", "Lw8/a;", "<init>", "()V", "g", "c", "b", "a", "f", "d", "h", "e", "LA8/T$a;", "LA8/T$b;", "LA8/T$c;", "LA8/T$d;", "LA8/T$e;", "LA8/T$f;", "LA8/T$g;", "LA8/T$h;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class T implements p066w8.a {

    /* JADX INFO: renamed from: A8.T$a, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/T$a;", "LA8/T;", "", "LP7/a;", "allSnapPhotoFacilities", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AllSnapPhotoFacilitiesGot extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<P7.a> allSnapPhotoFacilities;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AllSnapPhotoFacilitiesGot(List<? extends P7.a> allSnapPhotoFacilities) {
            super(null);
            C1346t.f(allSnapPhotoFacilities, "allSnapPhotoFacilities");
            this.allSnapPhotoFacilities = allSnapPhotoFacilities;
        }

        public final List<P7.a> a() {
            return this.allSnapPhotoFacilities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllSnapPhotoFacilitiesGot) && C1346t.a(this.allSnapPhotoFacilities, ((AllSnapPhotoFacilitiesGot) other).allSnapPhotoFacilities);
        }

        public int hashCode() {
            return this.allSnapPhotoFacilities.hashCode();
        }

        public String toString() {
            return "AllSnapPhotoFacilitiesGot(allSnapPhotoFacilities=" + this.allSnapPhotoFacilities + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$b, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/T$b;", "LA8/T;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ClusterItemSelected extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TdrClusterItem clusterItem;

        public ClusterItemSelected(TdrClusterItem tdrClusterItem) {
            super(null);
            this.clusterItem = tdrClusterItem;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TdrClusterItem getClusterItem() {
            return this.clusterItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClusterItemSelected) && C1346t.a(this.clusterItem, ((ClusterItemSelected) other).clusterItem);
        }

        public int hashCode() {
            TdrClusterItem tdrClusterItem = this.clusterItem;
            if (tdrClusterItem == null) {
                return 0;
            }
            return tdrClusterItem.hashCode();
        }

        public String toString() {
            return "ClusterItemSelected(clusterItem=" + this.clusterItem + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$c, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/T$c;", "LA8/T;", "Lo9/N1;", "displayMode", "<init>", "(Lo9/N1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo9/N1;", "()Lo9/N1;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class MapModeChanged extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final N1 displayMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapModeChanged(N1 displayMode) {
            super(null);
            C1346t.f(displayMode, "displayMode");
            this.displayMode = displayMode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N1 getDisplayMode() {
            return this.displayMode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapModeChanged) && this.displayMode == ((MapModeChanged) other).displayMode;
        }

        public int hashCode() {
            return this.displayMode.hashCode();
        }

        public String toString() {
            return "MapModeChanged(displayMode=" + this.displayMode + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$d, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/T$d;", "LA8/T;", "LO7/N;", "parkType", "<init>", "(LO7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/N;", "()LO7/N;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ParkTypeSelected extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.N parkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParkTypeSelected(O7.N parkType) {
            super(null);
            C1346t.f(parkType, "parkType");
            this.parkType = parkType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.N getParkType() {
            return this.parkType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkTypeSelected) && this.parkType == ((ParkTypeSelected) other).parkType;
        }

        public int hashCode() {
            return this.parkType.hashCode();
        }

        public String toString() {
            return "ParkTypeSelected(parkType=" + this.parkType + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$e, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/T$e;", "LA8/T;", "Lza/q;", "", "", "restoreData", "<init>", "(Lza/q;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lza/q;", "()Lza/q;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ScrollRestoreSet extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final p079za.q<Integer, Boolean> restoreData;

        public ScrollRestoreSet(p079za.q<Integer, Boolean> qVar) {
            super(null);
            this.restoreData = qVar;
        }

        public final p079za.q<Integer, Boolean> a() {
            return this.restoreData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScrollRestoreSet) && C1346t.a(this.restoreData, ((ScrollRestoreSet) other).restoreData);
        }

        public int hashCode() {
            p079za.q<Integer, Boolean> qVar = this.restoreData;
            if (qVar == null) {
                return 0;
            }
            return qVar.hashCode();
        }

        public String toString() {
            return "ScrollRestoreSet(restoreData=" + this.restoreData + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$f, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/T$f;", "LA8/T;", "", "LP7/a;", "snapPhotoListData", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SnapPhotoListDataGot extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<P7.a> snapPhotoListData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SnapPhotoListDataGot(List<? extends P7.a> snapPhotoListData) {
            super(null);
            C1346t.f(snapPhotoListData, "snapPhotoListData");
            this.snapPhotoListData = snapPhotoListData;
        }

        public final List<P7.a> a() {
            return this.snapPhotoListData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SnapPhotoListDataGot) && C1346t.a(this.snapPhotoListData, ((SnapPhotoListDataGot) other).snapPhotoListData);
        }

        public int hashCode() {
            return this.snapPhotoListData.hashCode();
        }

        public String toString() {
            return "SnapPhotoListDataGot(snapPhotoListData=" + this.snapPhotoListData + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$g, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/T$g;", "LA8/T;", "Lga/o;", "photoMapTdrClusterItem", "<init>", "(Lga/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lga/o;", "()Lga/o;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SnapPhotoTdrClusterItemsGot extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoMapTdrClusterItem photoMapTdrClusterItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SnapPhotoTdrClusterItemsGot(PhotoMapTdrClusterItem photoMapTdrClusterItem) {
            super(null);
            C1346t.f(photoMapTdrClusterItem, "photoMapTdrClusterItem");
            this.photoMapTdrClusterItem = photoMapTdrClusterItem;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoMapTdrClusterItem getPhotoMapTdrClusterItem() {
            return this.photoMapTdrClusterItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SnapPhotoTdrClusterItemsGot) && C1346t.a(this.photoMapTdrClusterItem, ((SnapPhotoTdrClusterItemsGot) other).photoMapTdrClusterItem);
        }

        public int hashCode() {
            return this.photoMapTdrClusterItem.hashCode();
        }

        public String toString() {
            return "SnapPhotoTdrClusterItemsGot(photoMapTdrClusterItem=" + this.photoMapTdrClusterItem + ")";
        }
    }

    /* JADX INFO: renamed from: A8.T$h, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/T$h;", "LA8/T;", "Lta/g;", "sortType", "<init>", "(Lta/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lta/g;", "()Lta/g;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SortTypeSelected extends T {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final p058ta.g sortType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SortTypeSelected(p058ta.g sortType) {
            super(null);
            C1346t.f(sortType, "sortType");
            this.sortType = sortType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final p058ta.g getSortType() {
            return this.sortType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SortTypeSelected) && this.sortType == ((SortTypeSelected) other).sortType;
        }

        public int hashCode() {
            return this.sortType.hashCode();
        }

        public String toString() {
            return "SortTypeSelected(sortType=" + this.sortType + ")";
        }
    }

    public /* synthetic */ T(C1338k c1338k) {
        this();
    }

    private T() {
    }
}
