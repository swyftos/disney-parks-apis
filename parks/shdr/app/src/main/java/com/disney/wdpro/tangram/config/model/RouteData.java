package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.util.data.RouteUtil;
import com.disney.wdpro.tangram.util.gson.Ignore;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b1J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001c\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÀ\u0003¢\u0006\u0002\b7J\u000b\u00108\u001a\u0004\u0018\u00010\u0000HÆ\u0003Jz\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0000HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\b\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R,\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010!\u001a\u0004\u0018\u00010\u00032\b\u0010 \u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R(\u0010$\u001a\u0004\u0018\u00010\u00032\b\u0010 \u001a\u0004\u0018\u00010\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R\u0013\u0010'\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010\u0011R\u0013\u0010)\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010\u0011R\u001f\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b,\u0010\u0019R\u0011\u0010-\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006@"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/RouteData;", "", "_method", "", "_path", "_action", "requiredLogin", "", "isAccessibilitySupport", "privacyPolicyAcceptedRequired", "_customData", "", "Lcom/google/gson/JsonElement;", "parent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/tangram/config/model/RouteData;)V", "get_path$tangram_release", "()Ljava/lang/String;", "set_path$tangram_release", "(Ljava/lang/String;)V", "getRequiredLogin", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPrivacyPolicyAcceptedRequired", "get_customData$tangram_release", "()Ljava/util/Map;", "set_customData$tangram_release", "(Ljava/util/Map;)V", "getParent", "()Lcom/disney/wdpro/tangram/config/model/RouteData;", "setParent", "(Lcom/disney/wdpro/tangram/config/model/RouteData;)V", UIProperty.action_value, "method", "getMethod", "setMethod", "originalPath", "getOriginalPath", "setOriginalPath", "path", "getPath", UIProperty.action, "getAction", "customData", "getCustomData", "isInvalid", "()Z", "component1", "component2", "component2$tangram_release", "component3", "component4", "component5", "component6", "component7", "component7$tangram_release", "component8", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/tangram/config/model/RouteData;)Lcom/disney/wdpro/tangram/config/model/RouteData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RouteData {

    @SerializedName(UIProperty.action)
    private final String _action;

    @Ignore
    private Map<String, ? extends JsonElement> _customData;

    @SerializedName("method")
    private String _method;

    @SerializedName("path")
    private String _path;
    private final Boolean isAccessibilitySupport;

    @Ignore
    private RouteData parent;
    private final String privacyPolicyAcceptedRequired;
    private final Boolean requiredLogin;

    public RouteData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public RouteData(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends JsonElement> map, RouteData routeData) {
        this._method = str;
        this._path = str2;
        this._action = str3;
        this.requiredLogin = bool;
        this.isAccessibilitySupport = bool2;
        this.privacyPolicyAcceptedRequired = str4;
        this._customData = map;
        this.parent = routeData;
    }

    public /* synthetic */ RouteData(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map map, RouteData routeData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? Boolean.FALSE : bool, (i & 16) != 0 ? Boolean.FALSE : bool2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : map, (i & 128) != 0 ? null : routeData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String get_method() {
        return this._method;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String get_action() {
        return this._action;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteData copy$default(RouteData routeData, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map map, RouteData routeData2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = routeData._method;
        }
        if ((i & 2) != 0) {
            str2 = routeData._path;
        }
        if ((i & 4) != 0) {
            str3 = routeData._action;
        }
        if ((i & 8) != 0) {
            bool = routeData.requiredLogin;
        }
        if ((i & 16) != 0) {
            bool2 = routeData.isAccessibilitySupport;
        }
        if ((i & 32) != 0) {
            str4 = routeData.privacyPolicyAcceptedRequired;
        }
        if ((i & 64) != 0) {
            map = routeData._customData;
        }
        if ((i & 128) != 0) {
            routeData2 = routeData.parent;
        }
        Map map2 = map;
        RouteData routeData3 = routeData2;
        Boolean bool3 = bool2;
        String str5 = str4;
        return routeData.copy(str, str2, str3, bool, bool3, str5, map2, routeData3);
    }

    /* JADX INFO: renamed from: component2$tangram_release, reason: from getter */
    public final String get_path() {
        return this._path;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getRequiredLogin() {
        return this.requiredLogin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsAccessibilitySupport() {
        return this.isAccessibilitySupport;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrivacyPolicyAcceptedRequired() {
        return this.privacyPolicyAcceptedRequired;
    }

    public final Map<String, JsonElement> component7$tangram_release() {
        return this._customData;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RouteData getParent() {
        return this.parent;
    }

    public final RouteData copy(String _method, String _path, String _action, Boolean requiredLogin, Boolean isAccessibilitySupport, String privacyPolicyAcceptedRequired, Map<String, ? extends JsonElement> _customData, RouteData parent) {
        return new RouteData(_method, _path, _action, requiredLogin, isAccessibilitySupport, privacyPolicyAcceptedRequired, _customData, parent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteData)) {
            return false;
        }
        RouteData routeData = (RouteData) other;
        return Intrinsics.areEqual(this._method, routeData._method) && Intrinsics.areEqual(this._path, routeData._path) && Intrinsics.areEqual(this._action, routeData._action) && Intrinsics.areEqual(this.requiredLogin, routeData.requiredLogin) && Intrinsics.areEqual(this.isAccessibilitySupport, routeData.isAccessibilitySupport) && Intrinsics.areEqual(this.privacyPolicyAcceptedRequired, routeData.privacyPolicyAcceptedRequired) && Intrinsics.areEqual(this._customData, routeData._customData) && Intrinsics.areEqual(this.parent, routeData.parent);
    }

    public final String getAction() {
        String str = this._action;
        if (str != null) {
            return str;
        }
        RouteData routeData = this.parent;
        if (routeData != null) {
            return routeData.getAction();
        }
        return null;
    }

    public final Map<String, JsonElement> getCustomData() {
        Map map = this._customData;
        if (map != null) {
            return map;
        }
        RouteData routeData = this.parent;
        if (routeData != null) {
            return routeData.getCustomData();
        }
        return null;
    }

    public final String getMethod() {
        String str = this._method;
        if (str != null) {
            return str;
        }
        RouteData routeData = this.parent;
        if (routeData != null) {
            return routeData.getMethod();
        }
        return null;
    }

    public final String getOriginalPath() {
        String str = this._path;
        if (str != null) {
            return str;
        }
        RouteData routeData = this.parent;
        if (routeData != null) {
            return routeData._path;
        }
        return null;
    }

    public final RouteData getParent() {
        return this.parent;
    }

    public final String getPath() {
        return RouteUtil.INSTANCE.fillPathParam(getOriginalPath(), this._customData);
    }

    public final String getPrivacyPolicyAcceptedRequired() {
        return this.privacyPolicyAcceptedRequired;
    }

    public final Boolean getRequiredLogin() {
        return this.requiredLogin;
    }

    public final Map<String, JsonElement> get_customData$tangram_release() {
        return this._customData;
    }

    public final String get_path$tangram_release() {
        return this._path;
    }

    public int hashCode() {
        String str = this._method;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this._path;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this._action;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.requiredLogin;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isAccessibilitySupport;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.privacyPolicyAcceptedRequired;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, ? extends JsonElement> map = this._customData;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        RouteData routeData = this.parent;
        return iHashCode7 + (routeData != null ? routeData.hashCode() : 0);
    }

    public final Boolean isAccessibilitySupport() {
        return this.isAccessibilitySupport;
    }

    public final boolean isInvalid() {
        String path;
        String method = getMethod();
        return method == null || method.length() == 0 || (path = getPath()) == null || path.length() == 0;
    }

    public final void setMethod(String str) {
        this._method = str;
    }

    public final void setOriginalPath(String str) {
        this._path = str;
    }

    public final void setParent(RouteData routeData) {
        this.parent = routeData;
    }

    public final void set_customData$tangram_release(Map<String, ? extends JsonElement> map) {
        this._customData = map;
    }

    public final void set_path$tangram_release(String str) {
        this._path = str;
    }

    public String toString() {
        return "RouteData(_method=" + this._method + ", _path=" + this._path + ", _action=" + this._action + ", requiredLogin=" + this.requiredLogin + ", isAccessibilitySupport=" + this.isAccessibilitySupport + ", privacyPolicyAcceptedRequired=" + this.privacyPolicyAcceptedRequired + ", _customData=" + this._customData + ", parent=" + this.parent + ")";
    }
}
