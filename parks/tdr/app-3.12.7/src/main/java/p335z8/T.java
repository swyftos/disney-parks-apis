package p335z8;

import L7.N;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p077fa.PhotoMapTdrClusterItem;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p180n9.O1;
import p246sa.g;
import p283v8.a;
import p337za.q;

/* JADX INFO: compiled from: PhotoMapScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lz8/T;", "Lv8/a;", "<init>", "()V", "g", "c", "b", "a", "f", "d", "h", "e", "Lz8/T$a;", "Lz8/T$b;", "Lz8/T$c;", "Lz8/T$d;", "Lz8/T$e;", "Lz8/T$f;", "Lz8/T$g;", "Lz8/T$h;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class T implements a {

    /* JADX INFO: renamed from: z8.T$a, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/T$a;", "Lz8/T;", "", "LM7/a;", "allSnapPhotoFacilities", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AllSnapPhotoFacilitiesGot extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<M7.a> allSnapPhotoFacilities;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AllSnapPhotoFacilitiesGot(List<? extends M7.a> allSnapPhotoFacilities) {
            super(null);
            C4448t.f(allSnapPhotoFacilities, "allSnapPhotoFacilities");
            this.allSnapPhotoFacilities = allSnapPhotoFacilities;
        }

        public final List<M7.a> a() {
            return this.allSnapPhotoFacilities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllSnapPhotoFacilitiesGot) && C4448t.a(this.allSnapPhotoFacilities, ((AllSnapPhotoFacilitiesGot) other).allSnapPhotoFacilities);
        }

        public int hashCode() {
            return this.allSnapPhotoFacilities.hashCode();
        }

        public String toString() {
            return "AllSnapPhotoFacilitiesGot(allSnapPhotoFacilities=" + this.allSnapPhotoFacilities + ")";
        }
    }

    /* JADX INFO: renamed from: z8.T$b, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/T$b;", "Lz8/T;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ClusterItemSelected extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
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
            return (other instanceof ClusterItemSelected) && C4448t.a(this.clusterItem, ((ClusterItemSelected) other).clusterItem);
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

    /* JADX INFO: renamed from: z8.T$c, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/T$c;", "Lz8/T;", "Ln9/O1;", "displayMode", "<init>", "(Ln9/O1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ln9/O1;", "()Ln9/O1;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MapModeChanged extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final O1 displayMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapModeChanged(O1 displayMode) {
            super(null);
            C4448t.f(displayMode, "displayMode");
            this.displayMode = displayMode;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O1 getDisplayMode() {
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

    /* JADX INFO: renamed from: z8.T$d, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/T$d;", "Lz8/T;", "LL7/N;", "parkType", "<init>", "(LL7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/N;", "()LL7/N;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParkTypeSelected extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final N parkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParkTypeSelected(N parkType) {
            super(null);
            C4448t.f(parkType, "parkType");
            this.parkType = parkType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N getParkType() {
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

    /* JADX INFO: renamed from: z8.T$e, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/T$e;", "Lz8/T;", "Lza/q;", "", "", "restoreData", "<init>", "(Lza/q;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lza/q;", "()Lza/q;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ScrollRestoreSet extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final q<Integer, Boolean> restoreData;

        public ScrollRestoreSet(q<Integer, Boolean> qVar) {
            super(null);
            this.restoreData = qVar;
        }

        public final q<Integer, Boolean> a() {
            return this.restoreData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScrollRestoreSet) && C4448t.a(this.restoreData, ((ScrollRestoreSet) other).restoreData);
        }

        public int hashCode() {
            q<Integer, Boolean> qVar = this.restoreData;
            if (qVar == null) {
                return 0;
            }
            return qVar.hashCode();
        }

        public String toString() {
            return "ScrollRestoreSet(restoreData=" + this.restoreData + ")";
        }
    }

    /* JADX INFO: renamed from: z8.T$f, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/T$f;", "Lz8/T;", "", "LM7/a;", "snapPhotoListData", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SnapPhotoListDataGot extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<M7.a> snapPhotoListData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SnapPhotoListDataGot(List<? extends M7.a> snapPhotoListData) {
            super(null);
            C4448t.f(snapPhotoListData, "snapPhotoListData");
            this.snapPhotoListData = snapPhotoListData;
        }

        public final List<M7.a> a() {
            return this.snapPhotoListData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SnapPhotoListDataGot) && C4448t.a(this.snapPhotoListData, ((SnapPhotoListDataGot) other).snapPhotoListData);
        }

        public int hashCode() {
            return this.snapPhotoListData.hashCode();
        }

        public String toString() {
            return "SnapPhotoListDataGot(snapPhotoListData=" + this.snapPhotoListData + ")";
        }
    }

    /* JADX INFO: renamed from: z8.T$g, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/T$g;", "Lz8/T;", "Lfa/o;", "photoMapTdrClusterItem", "<init>", "(Lfa/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lfa/o;", "()Lfa/o;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SnapPhotoTdrClusterItemsGot extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PhotoMapTdrClusterItem photoMapTdrClusterItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SnapPhotoTdrClusterItemsGot(PhotoMapTdrClusterItem photoMapTdrClusterItem) {
            super(null);
            C4448t.f(photoMapTdrClusterItem, "photoMapTdrClusterItem");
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
            return (other instanceof SnapPhotoTdrClusterItemsGot) && C4448t.a(this.photoMapTdrClusterItem, ((SnapPhotoTdrClusterItemsGot) other).photoMapTdrClusterItem);
        }

        public int hashCode() {
            return this.photoMapTdrClusterItem.hashCode();
        }

        public String toString() {
            return "SnapPhotoTdrClusterItemsGot(photoMapTdrClusterItem=" + this.photoMapTdrClusterItem + ")";
        }
    }

    /* JADX INFO: renamed from: z8.T$h, reason: from toString */
    /* JADX INFO: compiled from: PhotoMapScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/T$h;", "Lz8/T;", "Lsa/g;", "sortType", "<init>", "(Lsa/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lsa/g;", "()Lsa/g;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SortTypeSelected extends T {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final g sortType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SortTypeSelected(g sortType) {
            super(null);
            C4448t.f(sortType, "sortType");
            this.sortType = sortType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final g getSortType() {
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

    public /* synthetic */ T(C4440k c4440k) {
        this();
    }

    private T() {
    }
}
