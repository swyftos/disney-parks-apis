package com.disney.wdpro.commons.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.google.common.base.MoreObjects;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commons/config/model/RemoteConfig;", "Ljava/io/Serializable;", "<init>", "()V", HybridWebViewActivity.SP_TTL, "", "getTtl", "()I", "setTtl", "(I)V", "values", "Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;", "getValues", "()Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;", "setValues", "(Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;)V", "toString", "", "Values", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfig implements Serializable {
    private int ttl;
    private Values values;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010 \u001a\u00020\u0003H\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\\\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;", "Ljava/io/Serializable;", "minAppVersionForceUpgradeAndroid", "", "mapTilesVersion", "locationScanSpan", "enableGuestPhoto", "", "inParkBounds", "hiddenInFinderFacilities", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)V", "getMinAppVersionForceUpgradeAndroid", "()Ljava/lang/String;", "setMinAppVersionForceUpgradeAndroid", "(Ljava/lang/String;)V", "getMapTilesVersion", "setMapTilesVersion", "getLocationScanSpan", "setLocationScanSpan", "getEnableGuestPhoto", "()Ljava/lang/Boolean;", "setEnableGuestPhoto", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getInParkBounds", "setInParkBounds", "getHiddenInFinderFacilities", "()Ljava/util/List;", "setHiddenInFinderFacilities", "(Ljava/util/List;)V", "toString", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/commons/config/model/RemoteConfig$Values;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Values implements Serializable {
        private Boolean enableGuestPhoto;
        private List<String> hiddenInFinderFacilities;
        private String inParkBounds;
        private String locationScanSpan;
        private String mapTilesVersion;
        private String minAppVersionForceUpgradeAndroid;

        public Values() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Values(String str, String str2, String str3, Boolean bool, String str4, List<String> list) {
            this.minAppVersionForceUpgradeAndroid = str;
            this.mapTilesVersion = str2;
            this.locationScanSpan = str3;
            this.enableGuestPhoto = bool;
            this.inParkBounds = str4;
            this.hiddenInFinderFacilities = list;
        }

        public /* synthetic */ Values(String str, String str2, String str3, Boolean bool, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Values copy$default(Values values, String str, String str2, String str3, Boolean bool, String str4, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = values.minAppVersionForceUpgradeAndroid;
            }
            if ((i & 2) != 0) {
                str2 = values.mapTilesVersion;
            }
            if ((i & 4) != 0) {
                str3 = values.locationScanSpan;
            }
            if ((i & 8) != 0) {
                bool = values.enableGuestPhoto;
            }
            if ((i & 16) != 0) {
                str4 = values.inParkBounds;
            }
            if ((i & 32) != 0) {
                list = values.hiddenInFinderFacilities;
            }
            String str5 = str4;
            List list2 = list;
            return values.copy(str, str2, str3, bool, str5, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMinAppVersionForceUpgradeAndroid() {
            return this.minAppVersionForceUpgradeAndroid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMapTilesVersion() {
            return this.mapTilesVersion;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocationScanSpan() {
            return this.locationScanSpan;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getEnableGuestPhoto() {
            return this.enableGuestPhoto;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getInParkBounds() {
            return this.inParkBounds;
        }

        public final List<String> component6() {
            return this.hiddenInFinderFacilities;
        }

        public final Values copy(String minAppVersionForceUpgradeAndroid, String mapTilesVersion, String locationScanSpan, Boolean enableGuestPhoto, String inParkBounds, List<String> hiddenInFinderFacilities) {
            return new Values(minAppVersionForceUpgradeAndroid, mapTilesVersion, locationScanSpan, enableGuestPhoto, inParkBounds, hiddenInFinderFacilities);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Values)) {
                return false;
            }
            Values values = (Values) other;
            return Intrinsics.areEqual(this.minAppVersionForceUpgradeAndroid, values.minAppVersionForceUpgradeAndroid) && Intrinsics.areEqual(this.mapTilesVersion, values.mapTilesVersion) && Intrinsics.areEqual(this.locationScanSpan, values.locationScanSpan) && Intrinsics.areEqual(this.enableGuestPhoto, values.enableGuestPhoto) && Intrinsics.areEqual(this.inParkBounds, values.inParkBounds) && Intrinsics.areEqual(this.hiddenInFinderFacilities, values.hiddenInFinderFacilities);
        }

        public final Boolean getEnableGuestPhoto() {
            return this.enableGuestPhoto;
        }

        public final List<String> getHiddenInFinderFacilities() {
            return this.hiddenInFinderFacilities;
        }

        public final String getInParkBounds() {
            return this.inParkBounds;
        }

        public final String getLocationScanSpan() {
            return this.locationScanSpan;
        }

        public final String getMapTilesVersion() {
            return this.mapTilesVersion;
        }

        public final String getMinAppVersionForceUpgradeAndroid() {
            return this.minAppVersionForceUpgradeAndroid;
        }

        public int hashCode() {
            String str = this.minAppVersionForceUpgradeAndroid;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.mapTilesVersion;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.locationScanSpan;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Boolean bool = this.enableGuestPhoto;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str4 = this.inParkBounds;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<String> list = this.hiddenInFinderFacilities;
            return iHashCode5 + (list != null ? list.hashCode() : 0);
        }

        public final void setEnableGuestPhoto(Boolean bool) {
            this.enableGuestPhoto = bool;
        }

        public final void setHiddenInFinderFacilities(List<String> list) {
            this.hiddenInFinderFacilities = list;
        }

        public final void setInParkBounds(String str) {
            this.inParkBounds = str;
        }

        public final void setLocationScanSpan(String str) {
            this.locationScanSpan = str;
        }

        public final void setMapTilesVersion(String str) {
            this.mapTilesVersion = str;
        }

        public final void setMinAppVersionForceUpgradeAndroid(String str) {
            this.minAppVersionForceUpgradeAndroid = str;
        }

        public String toString() {
            String string = MoreObjects.toStringHelper(this).add("minAppVersionForceUpgradeAndroid", this.minAppVersionForceUpgradeAndroid).add("mapTilesVersion", this.mapTilesVersion).add("locationScanSpan", this.locationScanSpan).add("enableGuestPhoto", this.enableGuestPhoto).add("inParkBounds", this.inParkBounds).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    public final int getTtl() {
        return this.ttl;
    }

    public final Values getValues() {
        return this.values;
    }

    public final void setTtl(int i) {
        this.ttl = i;
    }

    public final void setValues(Values values) {
        this.values = values;
    }

    public String toString() {
        String string = MoreObjects.toStringHelper((Class<?>) RemoteConfig.class).add(HybridWebViewActivity.SP_TTL, this.ttl).add("values", this.values).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
