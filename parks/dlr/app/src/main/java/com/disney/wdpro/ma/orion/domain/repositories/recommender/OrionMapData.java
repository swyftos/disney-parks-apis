package com.disney.wdpro.ma.orion.domain.repositories.recommender;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;", "", "mapHeader", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapHeader;", "mapData", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;", "parkId", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapHeader;Ljava/util/List;Ljava/lang/String;)V", "getMapHeader", "()Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapHeader;", "getMapData", "()Ljava/util/List;", "getParkId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionMapData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final List<OrionMapPinModel> mapData;

    @Nullable
    private final OrionMapHeader mapHeader;

    @Nullable
    private final String parkId;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData$Companion;", "", "<init>", "()V", "fromMap", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData;", "map", "", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionMapData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionMapData.kt\ncom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1563#2:141\n1634#2,3:142\n1#3:145\n*S KotlinDebug\n*F\n+ 1 OrionMapData.kt\ncom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapData$Companion\n*L\n16#1:141\n16#1:142,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionMapData fromMap(@NotNull Map<String, ? extends Object> map) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(map, "map");
            Object obj = map.get("mapHeader");
            Map<String, ? extends Object> map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map.get("mapPinItems");
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                List list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(OrionMapPinModel.INSTANCE.fromMap((Map) it.next()));
                }
            } else {
                arrayList = null;
            }
            OrionMapHeader orionMapHeaderFromMap = map2 != null ? OrionMapHeader.INSTANCE.fromMap(map2) : null;
            Object obj3 = map.get("parkId");
            return new OrionMapData(orionMapHeaderFromMap, arrayList, obj3 instanceof String ? (String) obj3 : null);
        }

        private Companion() {
        }
    }

    public OrionMapData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionMapData copy$default(OrionMapData orionMapData, OrionMapHeader orionMapHeader, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            orionMapHeader = orionMapData.mapHeader;
        }
        if ((i & 2) != 0) {
            list = orionMapData.mapData;
        }
        if ((i & 4) != 0) {
            str = orionMapData.parkId;
        }
        return orionMapData.copy(orionMapHeader, list, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionMapHeader getMapHeader() {
        return this.mapHeader;
    }

    @Nullable
    public final List<OrionMapPinModel> component2() {
        return this.mapData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final OrionMapData copy(@Nullable OrionMapHeader mapHeader, @Nullable List<OrionMapPinModel> mapData, @Nullable String parkId) {
        return new OrionMapData(mapHeader, mapData, parkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionMapData)) {
            return false;
        }
        OrionMapData orionMapData = (OrionMapData) other;
        return Intrinsics.areEqual(this.mapHeader, orionMapData.mapHeader) && Intrinsics.areEqual(this.mapData, orionMapData.mapData) && Intrinsics.areEqual(this.parkId, orionMapData.parkId);
    }

    @Nullable
    public final List<OrionMapPinModel> getMapData() {
        return this.mapData;
    }

    @Nullable
    public final OrionMapHeader getMapHeader() {
        return this.mapHeader;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        OrionMapHeader orionMapHeader = this.mapHeader;
        int iHashCode = (orionMapHeader == null ? 0 : orionMapHeader.hashCode()) * 31;
        List<OrionMapPinModel> list = this.mapData;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.parkId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionMapData(mapHeader=" + this.mapHeader + ", mapData=" + this.mapData + ", parkId=" + this.parkId + ")";
    }

    public OrionMapData(@Nullable OrionMapHeader orionMapHeader, @Nullable List<OrionMapPinModel> list, @Nullable String str) {
        this.mapHeader = orionMapHeader;
        this.mapData = list;
        this.parkId = str;
    }

    public /* synthetic */ OrionMapData(OrionMapHeader orionMapHeader, List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : orionMapHeader, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str);
    }
}
