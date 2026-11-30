package so;

import com.disney.wdpro.facility.model.FacilityLocation;
import com.looksery.sdk.touch.Gestures;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: so.o, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010,R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010(\u001a\u0004\b-\u0010\u0018\"\u0004\b.\u0010,R0\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010(\u001a\u0004\bC\u0010\u0018\"\u0004\bD\u0010,R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010(\u001a\u0004\bE\u0010\u0018\"\u0004\bF\u0010,R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010(\u001a\u0004\bG\u0010\u0018\"\u0004\bH\u0010,R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010(\u001a\u0004\bI\u0010\u0018\"\u0004\bJ\u0010,¨\u0006K"}, d2 = {"Lso/o;", "Ljava/io/Serializable;", "", "latitude", "longitude", "", "uniqueId", "iconId", "pinLabel", "", "analyticsMap", "Lso/q;", "pinType", "Lso/k;", "mapPinItemBubble", "Lcom/disney/wdpro/facility/model/FacilityLocation;", "facilityBounds", "iconColor", "pinBackgroundGradientStart", "pinBackgroundGradientEnd", "facilityType", "<init>", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lso/q;Lso/k;Lcom/disney/wdpro/facility/model/FacilityLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getLatitude", "()D", "setLatitude", "(D)V", "getLongitude", "setLongitude", "Ljava/lang/String;", "j", "d", "k", "(Ljava/lang/String;)V", "h", "setPinLabel", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "setAnalyticsMap", "(Ljava/util/Map;)V", "Lso/q;", "i", "()Lso/q;", "setPinType", "(Lso/q;)V", "Lso/k;", "e", "()Lso/k;", "setMapPinItemBubble", "(Lso/k;)V", "Lcom/disney/wdpro/facility/model/FacilityLocation;", "getFacilityBounds", "()Lcom/disney/wdpro/facility/model/FacilityLocation;", "setFacilityBounds", "(Lcom/disney/wdpro/facility/model/FacilityLocation;)V", "c", "setIconColor", "g", "setPinBackgroundGradientStart", "f", "setPinBackgroundGradientEnd", "b", "setFacilityType", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapPinModel implements Serializable {

    @Nullable
    private Map<String, String> analyticsMap;

    @Nullable
    private FacilityLocation facilityBounds;

    @Nullable
    private String facilityType;

    @Nullable
    private String iconColor;

    @Nullable
    private String iconId;
    private double latitude;
    private double longitude;

    @Nullable
    private k mapPinItemBubble;

    @Nullable
    private String pinBackgroundGradientEnd;

    @Nullable
    private String pinBackgroundGradientStart;

    @Nullable
    private String pinLabel;

    @NotNull
    private q pinType;

    @NotNull
    private final String uniqueId;

    public MapPinModel(double d, double d2, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @NotNull q qVar, @Nullable k kVar, @Nullable FacilityLocation facilityLocation, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(str, "uniqueId");
        Intrinsics.checkNotNullParameter(qVar, "pinType");
        this.latitude = d;
        this.longitude = d2;
        this.uniqueId = str;
        this.iconId = str2;
        this.pinLabel = str3;
        this.analyticsMap = map;
        this.pinType = qVar;
        this.mapPinItemBubble = kVar;
        this.facilityBounds = facilityLocation;
        this.iconColor = str4;
        this.pinBackgroundGradientStart = str5;
        this.pinBackgroundGradientEnd = str6;
        this.facilityType = str7;
    }

    @Nullable
    public final Map<String, String> a() {
        return this.analyticsMap;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final k getMapPinItemBubble() {
        return this.mapPinItemBubble;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapPinModel)) {
            return false;
        }
        MapPinModel mapPinModel = (MapPinModel) other;
        return Double.compare(this.latitude, mapPinModel.latitude) == 0 && Double.compare(this.longitude, mapPinModel.longitude) == 0 && Intrinsics.areEqual(this.uniqueId, mapPinModel.uniqueId) && Intrinsics.areEqual(this.iconId, mapPinModel.iconId) && Intrinsics.areEqual(this.pinLabel, mapPinModel.pinLabel) && Intrinsics.areEqual(this.analyticsMap, mapPinModel.analyticsMap) && this.pinType == mapPinModel.pinType && Intrinsics.areEqual(this.mapPinItemBubble, mapPinModel.mapPinItemBubble) && Intrinsics.areEqual(this.facilityBounds, mapPinModel.facilityBounds) && Intrinsics.areEqual(this.iconColor, mapPinModel.iconColor) && Intrinsics.areEqual(this.pinBackgroundGradientStart, mapPinModel.pinBackgroundGradientStart) && Intrinsics.areEqual(this.pinBackgroundGradientEnd, mapPinModel.pinBackgroundGradientEnd) && Intrinsics.areEqual(this.facilityType, mapPinModel.facilityType);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPinBackgroundGradientEnd() {
        return this.pinBackgroundGradientEnd;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPinBackgroundGradientStart() {
        return this.pinBackgroundGradientStart;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPinLabel() {
        return this.pinLabel;
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.uniqueId.hashCode()) * 31;
        String str = this.iconId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pinLabel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.analyticsMap;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + this.pinType.hashCode()) * 31;
        k kVar = this.mapPinItemBubble;
        int iHashCode5 = (iHashCode4 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        FacilityLocation facilityLocation = this.facilityBounds;
        int iHashCode6 = (iHashCode5 + (facilityLocation == null ? 0 : facilityLocation.hashCode())) * 31;
        String str3 = this.iconColor;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pinBackgroundGradientStart;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pinBackgroundGradientEnd;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.facilityType;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final q getPinType() {
        return this.pinType;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final void k(@Nullable String str) {
        this.iconId = str;
    }

    @NotNull
    public String toString() {
        return "MapPinModel(latitude=" + this.latitude + ", longitude=" + this.longitude + ", uniqueId=" + this.uniqueId + ", iconId=" + this.iconId + ", pinLabel=" + this.pinLabel + ", analyticsMap=" + this.analyticsMap + ", pinType=" + this.pinType + ", mapPinItemBubble=" + this.mapPinItemBubble + ", facilityBounds=" + this.facilityBounds + ", iconColor=" + this.iconColor + ", pinBackgroundGradientStart=" + this.pinBackgroundGradientStart + ", pinBackgroundGradientEnd=" + this.pinBackgroundGradientEnd + ", facilityType=" + this.facilityType + ")";
    }

    public /* synthetic */ MapPinModel(double d, double d2, String str, String str2, String str3, Map map, q qVar, k kVar, FacilityLocation facilityLocation, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? q.RecommenderPin : qVar, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : kVar, (i & 256) != 0 ? null : facilityLocation, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7);
    }
}
