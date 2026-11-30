package co;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.i, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lco/i;", "", "", "Lco/o;", "mapData", "Lco/j;", "mapListData", "Lco/h;", "mapConfiguration", "Lco/a;", "versionError", "<init>", "(Ljava/util/List;Lco/j;Lco/h;Lco/a;)V", "a", "(Ljava/util/List;Lco/j;Lco/h;Lco/a;)Lco/i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lco/j;", "e", "()Lco/j;", "Lco/h;", "c", "()Lco/h;", "Lco/a;", "f", "()Lco/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapDataResult {

    @Nullable
    private final MapConfiguration mapConfiguration;

    @Nullable
    private final List<MapPinModel> mapData;

    @Nullable
    private final MapListData mapListData;

    @Nullable
    private final a versionError;

    public MapDataResult() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MapDataResult b(MapDataResult mapDataResult, List list, MapListData mapListData, MapConfiguration mapConfiguration, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mapDataResult.mapData;
        }
        if ((i & 2) != 0) {
            mapListData = mapDataResult.mapListData;
        }
        if ((i & 4) != 0) {
            mapConfiguration = mapDataResult.mapConfiguration;
        }
        if ((i & 8) != 0) {
            aVar = mapDataResult.versionError;
        }
        return mapDataResult.a(list, mapListData, mapConfiguration, aVar);
    }

    @NotNull
    public final MapDataResult a(@Nullable List<MapPinModel> mapData, @Nullable MapListData mapListData, @Nullable MapConfiguration mapConfiguration, @Nullable a versionError) {
        return new MapDataResult(mapData, mapListData, mapConfiguration, versionError);
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MapConfiguration getMapConfiguration() {
        return this.mapConfiguration;
    }

    @Nullable
    public final List<MapPinModel> d() {
        return this.mapData;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final MapListData getMapListData() {
        return this.mapListData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapDataResult)) {
            return false;
        }
        MapDataResult mapDataResult = (MapDataResult) other;
        return Intrinsics.areEqual(this.mapData, mapDataResult.mapData) && Intrinsics.areEqual(this.mapListData, mapDataResult.mapListData) && Intrinsics.areEqual(this.mapConfiguration, mapDataResult.mapConfiguration) && Intrinsics.areEqual(this.versionError, mapDataResult.versionError);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final a getVersionError() {
        return this.versionError;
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

    @NotNull
    public String toString() {
        return "MapDataResult(mapData=" + this.mapData + ", mapListData=" + this.mapListData + ", mapConfiguration=" + this.mapConfiguration + ", versionError=" + this.versionError + ")";
    }

    public MapDataResult(@Nullable List<MapPinModel> list, @Nullable MapListData mapListData, @Nullable MapConfiguration mapConfiguration, @Nullable a aVar) {
        this.mapData = list;
        this.mapListData = mapListData;
        this.mapConfiguration = mapConfiguration;
        this.versionError = aVar;
    }

    public /* synthetic */ MapDataResult(List list, MapListData mapListData, MapConfiguration mapConfiguration, a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : mapListData, (i & 4) != 0 ? null : mapConfiguration, (i & 8) != 0 ? null : aVar);
    }
}
