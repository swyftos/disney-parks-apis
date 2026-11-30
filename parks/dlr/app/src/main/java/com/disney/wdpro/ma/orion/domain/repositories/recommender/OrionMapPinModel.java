package com.disney.wdpro.ma.orion.domain.repositories.recommender;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003Ja\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;", "Ljava/io/Serializable;", "latitude", "", "longitude", "uniqueId", "", "iconId", "pinLabel", "pinType", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionPinType;", OTUXParamsKeys.OT_UX_ICON_COLOR, "mapPinCalloutItem", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem;", "<init>", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionPinType;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem;)V", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "getUniqueId", "()Ljava/lang/String;", "getIconId", "setIconId", "(Ljava/lang/String;)V", "getPinLabel", "setPinLabel", "getPinType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionPinType;", "setPinType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionPinType;)V", "getIconColor", "setIconColor", "getMapPinCalloutItem", "()Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem;", "setMapPinCalloutItem", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/MapCalloutItem;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionMapPinModel implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String iconColor;

    @Nullable
    private String iconId;
    private double latitude;
    private double longitude;

    @Nullable
    private MapCalloutItem mapPinCalloutItem;

    @Nullable
    private String pinLabel;

    @NotNull
    private OrionPinType pinType;

    @NotNull
    private final String uniqueId;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel$Companion;", "", "<init>", "()V", "fromMap", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel;", "map", "", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionMapData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionMapData.kt\ncom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionMapPinModel$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionMapPinModel fromMap(@NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Object obj = map.get("latitude");
            Double d = obj instanceof Double ? (Double) obj : null;
            double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
            Object obj2 = map.get("longitude");
            Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
            double dDoubleValue2 = d2 != null ? d2.doubleValue() : 0.0d;
            Object obj3 = map.get("uniqueId");
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Object obj4 = map.get("iconID");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = map.get("pinLabel");
            String str4 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = map.get(OTUXParamsKeys.OT_UX_ICON_COLOR);
            String str5 = obj6 instanceof String ? (String) obj6 : null;
            OrionPinType orionPinType = OrionPinType.RecommenderPin;
            Object obj7 = map.get("callOutItem");
            Map<String, ? extends Object> map2 = obj7 instanceof Map ? (Map) obj7 : null;
            return new OrionMapPinModel(dDoubleValue, dDoubleValue2, str2, str3, str4, orionPinType, str5, map2 != null ? MapCalloutItem.INSTANCE.fromMap(map2) : null);
        }

        private Companion() {
        }
    }

    public OrionMapPinModel(double d, double d2, @NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull OrionPinType orionPinType, @Nullable String str4, @Nullable MapCalloutItem mapCalloutItem) {
        Intrinsics.checkNotNullParameter(str, "uniqueId");
        Intrinsics.checkNotNullParameter(orionPinType, "pinType");
        this.latitude = d;
        this.longitude = d2;
        this.uniqueId = str;
        this.iconId = str2;
        this.pinLabel = str3;
        this.pinType = orionPinType;
        this.iconColor = str4;
        this.mapPinCalloutItem = mapCalloutItem;
    }

    public static /* synthetic */ OrionMapPinModel copy$default(OrionMapPinModel orionMapPinModel, double d, double d2, String str, String str2, String str3, OrionPinType orionPinType, String str4, MapCalloutItem mapCalloutItem, int i, Object obj) {
        if ((i & 1) != 0) {
            d = orionMapPinModel.latitude;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = orionMapPinModel.longitude;
        }
        return orionMapPinModel.copy(d3, d2, (i & 4) != 0 ? orionMapPinModel.uniqueId : str, (i & 8) != 0 ? orionMapPinModel.iconId : str2, (i & 16) != 0 ? orionMapPinModel.pinLabel : str3, (i & 32) != 0 ? orionMapPinModel.pinType : orionPinType, (i & 64) != 0 ? orionMapPinModel.iconColor : str4, (i & 128) != 0 ? orionMapPinModel.mapPinCalloutItem : mapCalloutItem);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPinLabel() {
        return this.pinLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionPinType getPinType() {
        return this.pinType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MapCalloutItem getMapPinCalloutItem() {
        return this.mapPinCalloutItem;
    }

    @NotNull
    public final OrionMapPinModel copy(double latitude, double longitude, @NotNull String uniqueId, @Nullable String iconId, @Nullable String pinLabel, @NotNull OrionPinType pinType, @Nullable String iconColor, @Nullable MapCalloutItem mapPinCalloutItem) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        return new OrionMapPinModel(latitude, longitude, uniqueId, iconId, pinLabel, pinType, iconColor, mapPinCalloutItem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionMapPinModel)) {
            return false;
        }
        OrionMapPinModel orionMapPinModel = (OrionMapPinModel) other;
        return Double.compare(this.latitude, orionMapPinModel.latitude) == 0 && Double.compare(this.longitude, orionMapPinModel.longitude) == 0 && Intrinsics.areEqual(this.uniqueId, orionMapPinModel.uniqueId) && Intrinsics.areEqual(this.iconId, orionMapPinModel.iconId) && Intrinsics.areEqual(this.pinLabel, orionMapPinModel.pinLabel) && this.pinType == orionMapPinModel.pinType && Intrinsics.areEqual(this.iconColor, orionMapPinModel.iconColor) && Intrinsics.areEqual(this.mapPinCalloutItem, orionMapPinModel.mapPinCalloutItem);
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    public final String getIconId() {
        return this.iconId;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final MapCalloutItem getMapPinCalloutItem() {
        return this.mapPinCalloutItem;
    }

    @Nullable
    public final String getPinLabel() {
        return this.pinLabel;
    }

    @NotNull
    public final OrionPinType getPinType() {
        return this.pinType;
    }

    @NotNull
    public final String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.uniqueId.hashCode()) * 31;
        String str = this.iconId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pinLabel;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.pinType.hashCode()) * 31;
        String str3 = this.iconColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MapCalloutItem mapCalloutItem = this.mapPinCalloutItem;
        return iHashCode4 + (mapCalloutItem != null ? mapCalloutItem.hashCode() : 0);
    }

    public final void setIconColor(@Nullable String str) {
        this.iconColor = str;
    }

    public final void setIconId(@Nullable String str) {
        this.iconId = str;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final void setMapPinCalloutItem(@Nullable MapCalloutItem mapCalloutItem) {
        this.mapPinCalloutItem = mapCalloutItem;
    }

    public final void setPinLabel(@Nullable String str) {
        this.pinLabel = str;
    }

    public final void setPinType(@NotNull OrionPinType orionPinType) {
        Intrinsics.checkNotNullParameter(orionPinType, "<set-?>");
        this.pinType = orionPinType;
    }

    @NotNull
    public String toString() {
        return "OrionMapPinModel(latitude=" + this.latitude + ", longitude=" + this.longitude + ", uniqueId=" + this.uniqueId + ", iconId=" + this.iconId + ", pinLabel=" + this.pinLabel + ", pinType=" + this.pinType + ", iconColor=" + this.iconColor + ", mapPinCalloutItem=" + this.mapPinCalloutItem + ")";
    }

    public /* synthetic */ OrionMapPinModel(double d, double d2, String str, String str2, String str3, OrionPinType orionPinType, String str4, MapCalloutItem mapCalloutItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? OrionPinType.RecommenderPin : orionPinType, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : mapCalloutItem);
    }
}
