package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.data.RouteUtil;
import com.disney.wdpro.tangram.util.gson.Ignore;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.meicam.sdk.NvsFxDescription;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010x\u001a\u0004\u0018\u0001Hy\"\u0006\b\u0000\u0010y\u0018\u0001H\u0086\b¢\u0006\u0002\u0010zJ\b\u0010{\u001a\u0004\u0018\u00010HJ\b\u0010|\u001a\u0004\u0018\u00010BJ\u0014\u0010}\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050`J\u0014\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050`J\u0010\u0010\u0085\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001e\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\tR\u001c\u00108\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010\tR\"\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010A\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010M\u001a\u0004\u0018\u00010NX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR \u0010S\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR \u0010Y\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R,\u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020T\u0018\u00010`8F@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR \u0010e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\tR\u001a\u0010h\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001a\u0010k\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR*\u0010p\u001a\u0004\u0018\u00010o2\b\u0010n\u001a\u0004\u0018\u00010o8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR \u0010u\u001a\u0004\u0018\u00010\u00058F@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0007\"\u0004\bw\u0010\tR.\u0010\u007f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050`8F@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010b\"\u0005\b\u0081\u0001\u0010dR/\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050`8F@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010b\"\u0005\b\u0084\u0001\u0010d¨\u0006\u0087\u0001"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/BaseData;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "parent_id", "getParent_id", "setParent_id", "name", "getName", "setName", "componentName", "getComponentName", "setComponentName", "currentPageName", "getCurrentPageName", "setCurrentPageName", "styleId", "getStyleId", "setStyleId", "title", "getTitle", "setTitle", "subTitle", "getSubTitle", "setSubTitle", "text", "getText", "setText", "image", "getImage", "setImage", "background", "getBackground", "setBackground", "order", "", "getOrder", "()Ljava/lang/Integer;", "setOrder", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "needDataSource", "", "getNeedDataSource", "()Z", "setNeedDataSource", "(Z)V", "sourceCode", "getSourceCode", "setSourceCode", "itemSourceCode", "getItemSourceCode", "setItemSourceCode", "subItems", "", "getSubItems", "()Ljava/util/List;", "setSubItems", "(Ljava/util/List;)V", "trackingData", "Lcom/disney/wdpro/tangram/config/model/TrackingData;", "getTrackingData", "()Lcom/disney/wdpro/tangram/config/model/TrackingData;", "setTrackingData", "(Lcom/disney/wdpro/tangram/config/model/TrackingData;)V", "router", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "getRouter", "()Lcom/disney/wdpro/tangram/config/model/RouteData;", "setRouter", "(Lcom/disney/wdpro/tangram/config/model/RouteData;)V", "showStatus", "Lcom/disney/wdpro/tangram/config/model/ShowStatus;", "getShowStatus", "()Lcom/disney/wdpro/tangram/config/model/ShowStatus;", "setShowStatus", "(Lcom/disney/wdpro/tangram/config/model/ShowStatus;)V", "customDataJsonElement", "Lcom/google/gson/JsonElement;", "getCustomDataJsonElement", "()Lcom/google/gson/JsonElement;", "setCustomDataJsonElement", "(Lcom/google/gson/JsonElement;)V", "accessibilityData", "Lcom/disney/wdpro/tangram/config/model/AccessibilityData;", "getAccessibilityData", "()Lcom/disney/wdpro/tangram/config/model/AccessibilityData;", "setAccessibilityData", "(Lcom/disney/wdpro/tangram/config/model/AccessibilityData;)V", "customDataMap", "", "getCustomDataMap", "()Ljava/util/Map;", "setCustomDataMap", "(Ljava/util/Map;)V", NvsFxDescription.ParamInfoObject.PARAM_STRING_TYPE, "getStringType", "setStringType", "rootPageName", "getRootPageName", "setRootPageName", "rootScreenType", "getRootScreenType", "setRootScreenType", UIProperty.action_value, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "simpleStyle", "getSimpleStyle", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "setSimpleStyle", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle;)V", "routerPath", "getRouterPath", "setRouterPath", "getCustomData", "T", "()Ljava/lang/Object;", "getAndFillRoute", "getAndFillTrackData", "getTrackClickDataMap", "getTrackViewDataMap", "baseDataMap", "getBaseDataMap", "setBaseDataMap", "baseAndCustomDataMap", "getBaseAndCustomDataMap", "setBaseAndCustomDataMap", "initByDate", "sourceBean", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseData {

    @SerializedName("accessibility")
    private AccessibilityData accessibilityData;
    private String background;
    private String componentName;
    private String currentPageName;

    @SerializedName("customData")
    private JsonElement customDataJsonElement;

    @Ignore
    private Map<String, JsonElement> customDataMap;
    private String image;
    private String itemSourceCode;
    private String name;
    private boolean needDataSource;
    private RouteData router;

    @Ignore
    private String routerPath;
    private ShowStatus showStatus;

    @Ignore
    private SimpleStyle simpleStyle;
    private String sourceCode;

    @SerializedName("type")
    private String stringType;
    private String styleId;
    private List<BaseData> subItems;
    private String subTitle;
    private String text;
    private String title;

    @SerializedName("tracking")
    private TrackingData trackingData;
    private String id = "";

    @Ignore
    private String parent_id = "";
    private Integer order = 0;
    private String rootPageName = "";
    private String rootScreenType = "";

    @Ignore
    private Map<String, String> baseDataMap = new LinkedHashMap();

    @Ignore
    private Map<String, String> baseAndCustomDataMap = new LinkedHashMap();

    public final AccessibilityData getAccessibilityData() {
        return this.accessibilityData;
    }

    public final RouteData getAndFillRoute() {
        String str;
        RouteData routeData = this.router;
        if (routeData == null) {
            return null;
        }
        if (routeData.isInvalid() && (str = routeData.get_path$tangram_release()) != null) {
            StringsKt.isBlank(str);
        }
        return routeData;
    }

    public final TrackingData getAndFillTrackData() {
        TrackingData trackingData = this.trackingData;
        if (trackingData == null || !trackingData.isInvalid()) {
            return this.trackingData;
        }
        return null;
    }

    public final String getBackground() {
        return this.background;
    }

    public final Map<String, String> getBaseAndCustomDataMap() {
        Map<String, String> baseDataMap = getBaseDataMap();
        Map<String, JsonElement> customDataMap = getCustomDataMap();
        if (customDataMap != null) {
            for (Map.Entry<String, JsonElement> entry : customDataMap.entrySet()) {
                baseDataMap.put(entry.getKey(), (String) TangramUtils.gson.fromJson(entry.getValue().toString(), String.class));
            }
        }
        return baseDataMap;
    }

    public final Map<String, String> getBaseDataMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", this.id);
        linkedHashMap.put("parent_id", this.parent_id);
        linkedHashMap.put("name", this.name);
        linkedHashMap.put("componentName", this.componentName);
        linkedHashMap.put("styleId", this.styleId);
        linkedHashMap.put("title", this.title);
        linkedHashMap.put("subTitle", this.subTitle);
        linkedHashMap.put("text", this.text);
        linkedHashMap.put("image", this.image);
        linkedHashMap.put("background", this.background);
        linkedHashMap.put("currentPageName", this.currentPageName);
        linkedHashMap.put("routerPath", getRouterPath());
        linkedHashMap.put("rootPageName", this.rootPageName);
        linkedHashMap.put("rootScreenType", this.rootScreenType);
        return linkedHashMap;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getCurrentPageName() {
        return this.currentPageName;
    }

    public final /* synthetic */ <T> T getCustomData() {
        JsonElement customDataJsonElement = getCustomDataJsonElement();
        if (customDataJsonElement == null) {
            return null;
        }
        Gson gson = TangramUtils.gson;
        String string = customDataJsonElement.toString();
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) gson.fromJson(string, Object.class);
    }

    public final JsonElement getCustomDataJsonElement() {
        return this.customDataJsonElement;
    }

    public final Map<String, JsonElement> getCustomDataMap() {
        JsonElement jsonElement = this.customDataJsonElement;
        if (jsonElement == null) {
            return null;
        }
        return (Map) TangramUtils.gson.fromJson(jsonElement, new TypeToken<Map<String, ? extends JsonElement>>() { // from class: com.disney.wdpro.tangram.config.model.BaseData$customDataMap$1
        }.getType());
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getItemSourceCode() {
        return this.itemSourceCode;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNeedDataSource() {
        return this.needDataSource;
    }

    public final Integer getOrder() {
        return this.order;
    }

    public final String getParent_id() {
        return this.parent_id;
    }

    public final String getRootPageName() {
        return this.rootPageName;
    }

    public final String getRootScreenType() {
        return this.rootScreenType;
    }

    public final RouteData getRouter() {
        return this.router;
    }

    public final String getRouterPath() {
        RouteData routeData;
        RouteData routeData2;
        RouteData routeData3 = this.router;
        if (routeData3 != null) {
            String str = routeData3 != null ? routeData3.get_path$tangram_release() : null;
            if (str != null && !StringsKt.isBlank(str) && (((routeData = this.router) == null || !routeData.isInvalid()) && (routeData2 = this.router) != null)) {
                return routeData2.getPath();
            }
        }
        return null;
    }

    public final ShowStatus getShowStatus() {
        return this.showStatus;
    }

    public final SimpleStyle getSimpleStyle() {
        return this.simpleStyle;
    }

    public final String getSourceCode() {
        return this.sourceCode;
    }

    public final String getStringType() {
        return this.stringType;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public final List<BaseData> getSubItems() {
        return this.subItems;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> getTrackClickDataMap() {
        TrackingData.TrackingContext properties;
        TrackingData trackingData = this.trackingData;
        if (trackingData != null && trackingData.isInvalid()) {
            return new LinkedHashMap();
        }
        RouteUtil routeUtil = RouteUtil.INSTANCE;
        TrackingData trackingData2 = this.trackingData;
        return routeUtil.fillPathMap((trackingData2 == null || (properties = trackingData2.getProperties()) == null) ? null : properties.getClick(), getBaseAndCustomDataMap());
    }

    public final Map<String, String> getTrackViewDataMap() {
        TrackingData.TrackingContext properties;
        TrackingData trackingData = this.trackingData;
        if (trackingData != null && trackingData.isInvalid()) {
            return new LinkedHashMap();
        }
        RouteUtil routeUtil = RouteUtil.INSTANCE;
        TrackingData trackingData2 = this.trackingData;
        return routeUtil.fillPathMap((trackingData2 == null || (properties = trackingData2.getProperties()) == null) ? null : properties.getView(), getBaseAndCustomDataMap());
    }

    public final TrackingData getTrackingData() {
        return this.trackingData;
    }

    public final BaseData initByDate(BaseData sourceBean) {
        Intrinsics.checkNotNullParameter(sourceBean, "sourceBean");
        BaseData baseData = new BaseData();
        baseData.id = sourceBean.id;
        baseData.name = sourceBean.name;
        baseData.componentName = sourceBean.componentName;
        baseData.styleId = sourceBean.styleId;
        baseData.title = sourceBean.title;
        baseData.subTitle = sourceBean.subTitle;
        baseData.text = sourceBean.text;
        baseData.image = sourceBean.image;
        baseData.background = sourceBean.background;
        baseData.order = sourceBean.order;
        baseData.needDataSource = sourceBean.needDataSource;
        baseData.sourceCode = sourceBean.sourceCode;
        baseData.itemSourceCode = sourceBean.itemSourceCode;
        baseData.trackingData = sourceBean.trackingData;
        baseData.accessibilityData = sourceBean.accessibilityData;
        baseData.router = sourceBean.router;
        baseData.showStatus = sourceBean.showStatus;
        baseData.customDataJsonElement = sourceBean.customDataJsonElement;
        baseData.rootPageName = sourceBean.rootPageName;
        baseData.rootScreenType = sourceBean.rootScreenType;
        return baseData;
    }

    public final void setAccessibilityData(AccessibilityData accessibilityData) {
        this.accessibilityData = accessibilityData;
    }

    public final void setBackground(String str) {
        this.background = str;
    }

    public final void setBaseAndCustomDataMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.baseAndCustomDataMap = map;
    }

    public final void setBaseDataMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.baseDataMap = map;
    }

    public final void setComponentName(String str) {
        this.componentName = str;
    }

    public final void setCurrentPageName(String str) {
        this.currentPageName = str;
    }

    public final void setCustomDataJsonElement(JsonElement jsonElement) {
        this.customDataJsonElement = jsonElement;
    }

    public final void setCustomDataMap(Map<String, JsonElement> map) {
        this.customDataMap = map;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setItemSourceCode(String str) {
        this.itemSourceCode = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNeedDataSource(boolean z) {
        this.needDataSource = z;
    }

    public final void setOrder(Integer num) {
        this.order = num;
    }

    public final void setParent_id(String str) {
        this.parent_id = str;
    }

    public final void setRootPageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rootPageName = str;
    }

    public final void setRootScreenType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rootScreenType = str;
    }

    public final void setRouter(RouteData routeData) {
        this.router = routeData;
    }

    public final void setRouterPath(String str) {
        this.routerPath = str;
    }

    public final void setShowStatus(ShowStatus showStatus) {
        this.showStatus = showStatus;
    }

    public final void setSimpleStyle(SimpleStyle simpleStyle) {
        if (simpleStyle != null) {
            simpleStyle.setBackground(this.background);
            simpleStyle.set_customDataJsonElement(this.customDataJsonElement);
        } else {
            simpleStyle = null;
        }
        this.simpleStyle = simpleStyle;
    }

    public final void setSourceCode(String str) {
        this.sourceCode = str;
    }

    public final void setStringType(String str) {
        this.stringType = str;
    }

    public final void setStyleId(String str) {
        this.styleId = str;
    }

    public final void setSubItems(List<BaseData> list) {
        this.subItems = list;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTrackingData(TrackingData trackingData) {
        this.trackingData = trackingData;
    }
}
