package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MapSettingEntity;", "Ljava/io/Serializable;", "backgroundScanSpan", "", "allowsBackgroundLocationUpdates", "androidMapTileURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundScanSpan", "()Ljava/lang/String;", "setBackgroundScanSpan", "(Ljava/lang/String;)V", "getAllowsBackgroundLocationUpdates", "setAllowsBackgroundLocationUpdates", "getAndroidMapTileURL", "setAndroidMapTileURL", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MapSettingEntity implements Serializable {
    private String allowsBackgroundLocationUpdates;
    private String androidMapTileURL;

    @SerializedName("backgroundscanspan")
    private String backgroundScanSpan;

    public MapSettingEntity(String backgroundScanSpan, String allowsBackgroundLocationUpdates, String androidMapTileURL) {
        Intrinsics.checkNotNullParameter(backgroundScanSpan, "backgroundScanSpan");
        Intrinsics.checkNotNullParameter(allowsBackgroundLocationUpdates, "allowsBackgroundLocationUpdates");
        Intrinsics.checkNotNullParameter(androidMapTileURL, "androidMapTileURL");
        this.backgroundScanSpan = backgroundScanSpan;
        this.allowsBackgroundLocationUpdates = allowsBackgroundLocationUpdates;
        this.androidMapTileURL = androidMapTileURL;
    }

    public static /* synthetic */ MapSettingEntity copy$default(MapSettingEntity mapSettingEntity, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mapSettingEntity.backgroundScanSpan;
        }
        if ((i & 2) != 0) {
            str2 = mapSettingEntity.allowsBackgroundLocationUpdates;
        }
        if ((i & 4) != 0) {
            str3 = mapSettingEntity.androidMapTileURL;
        }
        return mapSettingEntity.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundScanSpan() {
        return this.backgroundScanSpan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAllowsBackgroundLocationUpdates() {
        return this.allowsBackgroundLocationUpdates;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAndroidMapTileURL() {
        return this.androidMapTileURL;
    }

    public final MapSettingEntity copy(String backgroundScanSpan, String allowsBackgroundLocationUpdates, String androidMapTileURL) {
        Intrinsics.checkNotNullParameter(backgroundScanSpan, "backgroundScanSpan");
        Intrinsics.checkNotNullParameter(allowsBackgroundLocationUpdates, "allowsBackgroundLocationUpdates");
        Intrinsics.checkNotNullParameter(androidMapTileURL, "androidMapTileURL");
        return new MapSettingEntity(backgroundScanSpan, allowsBackgroundLocationUpdates, androidMapTileURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapSettingEntity)) {
            return false;
        }
        MapSettingEntity mapSettingEntity = (MapSettingEntity) other;
        return Intrinsics.areEqual(this.backgroundScanSpan, mapSettingEntity.backgroundScanSpan) && Intrinsics.areEqual(this.allowsBackgroundLocationUpdates, mapSettingEntity.allowsBackgroundLocationUpdates) && Intrinsics.areEqual(this.androidMapTileURL, mapSettingEntity.androidMapTileURL);
    }

    public final String getAllowsBackgroundLocationUpdates() {
        return this.allowsBackgroundLocationUpdates;
    }

    public final String getAndroidMapTileURL() {
        return this.androidMapTileURL;
    }

    public final String getBackgroundScanSpan() {
        return this.backgroundScanSpan;
    }

    public int hashCode() {
        return (((this.backgroundScanSpan.hashCode() * 31) + this.allowsBackgroundLocationUpdates.hashCode()) * 31) + this.androidMapTileURL.hashCode();
    }

    public final void setAllowsBackgroundLocationUpdates(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.allowsBackgroundLocationUpdates = str;
    }

    public final void setAndroidMapTileURL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.androidMapTileURL = str;
    }

    public final void setBackgroundScanSpan(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundScanSpan = str;
    }

    public String toString() {
        return "MapSettingEntity(backgroundScanSpan=" + this.backgroundScanSpan + ", allowsBackgroundLocationUpdates=" + this.allowsBackgroundLocationUpdates + ", androidMapTileURL=" + this.androidMapTileURL + ")";
    }
}
