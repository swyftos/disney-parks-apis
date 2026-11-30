package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.util.gson.Ignore;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00010BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u001c\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b(J\u000b\u0010)\u001a\u0004\u0018\u00010\u0000HÆ\u0003JQ\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000HÆ\u0001J\u0013\u0010+\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R,\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\n\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b \u0010\u0018R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b!\u0010#¨\u00061"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/TrackingData;", "", "viewEvent", "", "clickEvent", "properties", "Lcom/disney/wdpro/tangram/config/model/TrackingData$TrackingContext;", "_customData", "", "Lcom/google/gson/JsonElement;", "parent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/tangram/config/model/TrackingData$TrackingContext;Ljava/util/Map;Lcom/disney/wdpro/tangram/config/model/TrackingData;)V", "getViewEvent", "()Ljava/lang/String;", "setViewEvent", "(Ljava/lang/String;)V", "getClickEvent", "setClickEvent", "getProperties", "()Lcom/disney/wdpro/tangram/config/model/TrackingData$TrackingContext;", "setProperties", "(Lcom/disney/wdpro/tangram/config/model/TrackingData$TrackingContext;)V", "get_customData$tangram_release", "()Ljava/util/Map;", "set_customData$tangram_release", "(Ljava/util/Map;)V", "getParent", "()Lcom/disney/wdpro/tangram/config/model/TrackingData;", "setParent", "(Lcom/disney/wdpro/tangram/config/model/TrackingData;)V", "customData", "getCustomData", "isInvalid", "", "()Z", "component1", "component2", "component3", "component4", "component4$tangram_release", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "TrackingContext", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TrackingData {

    @Ignore
    private Map<String, JsonElement> _customData;
    private String clickEvent;

    @Ignore
    private TrackingData parent;
    private TrackingContext properties;
    private String viewEvent;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÂ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÂ\u0003JQ\u0010\u0012\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/TrackingData$TrackingContext;", "", "all", "", "", "_view", "_click", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getAll", "()Ljava/util/Map;", "view", "getView", "click", "getClick", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TrackingContext {

        @SerializedName("click")
        private final Map<String, String> _click;

        @SerializedName("view")
        private final Map<String, String> _view;
        private final Map<String, String> all;

        public TrackingContext() {
            this(null, null, null, 7, null);
        }

        public TrackingContext(Map<String, String> all, Map<String, String> _view, Map<String, String> _click) {
            Intrinsics.checkNotNullParameter(all, "all");
            Intrinsics.checkNotNullParameter(_view, "_view");
            Intrinsics.checkNotNullParameter(_click, "_click");
            this.all = all;
            this._view = _view;
            this._click = _click;
        }

        public /* synthetic */ TrackingContext(Map map, Map map2, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map, (i & 2) != 0 ? new LinkedHashMap() : map2, (i & 4) != 0 ? new LinkedHashMap() : map3);
        }

        private final Map<String, String> component2() {
            return this._view;
        }

        private final Map<String, String> component3() {
            return this._click;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TrackingContext copy$default(TrackingContext trackingContext, Map map, Map map2, Map map3, int i, Object obj) {
            if ((i & 1) != 0) {
                map = trackingContext.all;
            }
            if ((i & 2) != 0) {
                map2 = trackingContext._view;
            }
            if ((i & 4) != 0) {
                map3 = trackingContext._click;
            }
            return trackingContext.copy(map, map2, map3);
        }

        public final Map<String, String> component1() {
            return this.all;
        }

        public final TrackingContext copy(Map<String, String> all, Map<String, String> _view, Map<String, String> _click) {
            Intrinsics.checkNotNullParameter(all, "all");
            Intrinsics.checkNotNullParameter(_view, "_view");
            Intrinsics.checkNotNullParameter(_click, "_click");
            return new TrackingContext(all, _view, _click);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackingContext)) {
                return false;
            }
            TrackingContext trackingContext = (TrackingContext) other;
            return Intrinsics.areEqual(this.all, trackingContext.all) && Intrinsics.areEqual(this._view, trackingContext._view) && Intrinsics.areEqual(this._click, trackingContext._click);
        }

        public final Map<String, String> getAll() {
            return this.all;
        }

        public final Map<String, String> getClick() {
            Map mapPlus = MapsKt.plus(this._click, this.all);
            Intrinsics.checkNotNull(mapPlus, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String?>");
            return TypeIntrinsics.asMutableMap(mapPlus);
        }

        public final Map<String, String> getView() {
            Map mapPlus = MapsKt.plus(this._view, this.all);
            Intrinsics.checkNotNull(mapPlus, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String?>");
            return TypeIntrinsics.asMutableMap(mapPlus);
        }

        public int hashCode() {
            return (((this.all.hashCode() * 31) + this._view.hashCode()) * 31) + this._click.hashCode();
        }

        public String toString() {
            return "TrackingContext(all=" + this.all + ", _view=" + this._view + ", _click=" + this._click + ")";
        }
    }

    public TrackingData() {
        this(null, null, null, null, null, 31, null);
    }

    public TrackingData(String str, String str2, TrackingContext trackingContext, Map<String, JsonElement> map, TrackingData trackingData) {
        this.viewEvent = str;
        this.clickEvent = str2;
        this.properties = trackingContext;
        this._customData = map;
        this.parent = trackingData;
    }

    public /* synthetic */ TrackingData(String str, String str2, TrackingContext trackingContext, Map map, TrackingData trackingData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : trackingContext, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : trackingData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackingData copy$default(TrackingData trackingData, String str, String str2, TrackingContext trackingContext, Map map, TrackingData trackingData2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trackingData.viewEvent;
        }
        if ((i & 2) != 0) {
            str2 = trackingData.clickEvent;
        }
        if ((i & 4) != 0) {
            trackingContext = trackingData.properties;
        }
        if ((i & 8) != 0) {
            map = trackingData._customData;
        }
        if ((i & 16) != 0) {
            trackingData2 = trackingData.parent;
        }
        TrackingData trackingData3 = trackingData2;
        TrackingContext trackingContext2 = trackingContext;
        return trackingData.copy(str, str2, trackingContext2, map, trackingData3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getViewEvent() {
        return this.viewEvent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClickEvent() {
        return this.clickEvent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TrackingContext getProperties() {
        return this.properties;
    }

    public final Map<String, JsonElement> component4$tangram_release() {
        return this._customData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TrackingData getParent() {
        return this.parent;
    }

    public final TrackingData copy(String viewEvent, String clickEvent, TrackingContext properties, Map<String, JsonElement> _customData, TrackingData parent) {
        return new TrackingData(viewEvent, clickEvent, properties, _customData, parent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackingData)) {
            return false;
        }
        TrackingData trackingData = (TrackingData) other;
        return Intrinsics.areEqual(this.viewEvent, trackingData.viewEvent) && Intrinsics.areEqual(this.clickEvent, trackingData.clickEvent) && Intrinsics.areEqual(this.properties, trackingData.properties) && Intrinsics.areEqual(this._customData, trackingData._customData) && Intrinsics.areEqual(this.parent, trackingData.parent);
    }

    public final String getClickEvent() {
        return this.clickEvent;
    }

    public final Map<String, JsonElement> getCustomData() {
        Map<String, JsonElement> map = this._customData;
        if (map != null) {
            return map;
        }
        TrackingData trackingData = this.parent;
        if (trackingData != null) {
            return trackingData.getCustomData();
        }
        return null;
    }

    public final TrackingData getParent() {
        return this.parent;
    }

    public final TrackingContext getProperties() {
        return this.properties;
    }

    public final String getViewEvent() {
        return this.viewEvent;
    }

    public final Map<String, JsonElement> get_customData$tangram_release() {
        return this._customData;
    }

    public int hashCode() {
        String str = this.viewEvent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clickEvent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TrackingContext trackingContext = this.properties;
        int iHashCode3 = (iHashCode2 + (trackingContext == null ? 0 : trackingContext.hashCode())) * 31;
        Map<String, JsonElement> map = this._customData;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        TrackingData trackingData = this.parent;
        return iHashCode4 + (trackingData != null ? trackingData.hashCode() : 0);
    }

    public final boolean isInvalid() {
        String str = this.viewEvent;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = this.clickEvent;
        return str2 == null || str2.length() == 0;
    }

    public final void setClickEvent(String str) {
        this.clickEvent = str;
    }

    public final void setParent(TrackingData trackingData) {
        this.parent = trackingData;
    }

    public final void setProperties(TrackingContext trackingContext) {
        this.properties = trackingContext;
    }

    public final void setViewEvent(String str) {
        this.viewEvent = str;
    }

    public final void set_customData$tangram_release(Map<String, JsonElement> map) {
        this._customData = map;
    }

    public String toString() {
        return "TrackingData(viewEvent=" + this.viewEvent + ", clickEvent=" + this.clickEvent + ", properties=" + this.properties + ", _customData=" + this._customData + ", parent=" + this.parent + ")";
    }
}
