package ts;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ts.i, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lts/i;", "", "", "Lts/o;", "mapData", "Lts/j;", "mapListData", "Lts/h;", "mapConfiguration", "Lts/a;", "versionError", "<init>", "(Ljava/util/List;Lts/j;Lts/h;Lts/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lts/j;", "c", "()Lts/j;", "Lts/h;", "a", "()Lts/h;", "Lts/a;", "d", "()Lts/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapDataResult {
    private final MapConfiguration mapConfiguration;
    private final List<MapPinModel> mapData;
    private final MapListData mapListData;
    private final a versionError;

    public MapDataResult() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final MapConfiguration getMapConfiguration() {
        return this.mapConfiguration;
    }

    public final List<MapPinModel> b() {
        return this.mapData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final MapListData getMapListData() {
        return this.mapListData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getVersionError() {
        return this.versionError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapDataResult)) {
            return false;
        }
        MapDataResult mapDataResult = (MapDataResult) other;
        return Intrinsics.areEqual(this.mapData, mapDataResult.mapData) && Intrinsics.areEqual(this.mapListData, mapDataResult.mapListData) && Intrinsics.areEqual(this.mapConfiguration, mapDataResult.mapConfiguration) && Intrinsics.areEqual(this.versionError, mapDataResult.versionError);
    }

    public int hashCode() {
        List<MapPinModel> list = this.mapData;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        MapListData mapListData = this.mapListData;
        int iHashCode2 = (iHashCode + (mapListData == null ? 0 : mapListData.hashCode())) * 31;
        MapConfiguration mapConfiguration = this.mapConfiguration;
        int iHashCode3 = (iHashCode2 + (mapConfiguration == null ? 0 : mapConfiguration.hashCode())) * 31;
        a aVar = this.versionError;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "MapDataResult(mapData=" + this.mapData + ", mapListData=" + this.mapListData + ", mapConfiguration=" + this.mapConfiguration + ", versionError=" + this.versionError + ")";
    }

    public MapDataResult(List<MapPinModel> list, MapListData mapListData, MapConfiguration mapConfiguration, a aVar) {
        this.mapData = list;
        this.mapListData = mapListData;
        this.mapConfiguration = mapConfiguration;
        this.versionError = aVar;
    }

    public /* synthetic */ MapDataResult(List list, MapListData mapListData, MapConfiguration mapConfiguration, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : mapListData, (i & 4) != 0 ? null : mapConfiguration, (i & 8) != 0 ? null : aVar);
    }
}
