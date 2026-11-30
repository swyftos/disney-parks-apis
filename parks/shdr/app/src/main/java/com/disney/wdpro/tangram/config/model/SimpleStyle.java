package com.disney.wdpro.tangram.config.model;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.gson.Ignore;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\rGHIJKLMNOPQRSBO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u00107\u001a\u0004\u0018\u0001H8\"\u0006\b\u0000\u00108\u0018\u0001H\u0086\b¢\u0006\u0002\u00109J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\nHÆ\u0003JQ\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0013\u0010'\u001a\u0004\u0018\u00010(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0013\u0010/\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0013\u00103\u001a\u0004\u0018\u0001048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006T"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "", "type", "", "id", "name", "styleBean", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleBean;", "background", "_customDataJsonElement", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleBean;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getId", "setId", "getName", "setName", "getStyleBean", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleBean;", "setStyleBean", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleBean;)V", "getBackground", "setBackground", "get_customDataJsonElement", "()Lcom/google/gson/JsonElement;", "set_customDataJsonElement", "(Lcom/google/gson/JsonElement;)V", "layout", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;", "getLayout", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "getSize", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "section", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", "getSection", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", UIProperty.margin, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;", "getMargin", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;", "color", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;", "getColor", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;", UIProperty.font, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;", "getFont", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;", "getCustomData", "T", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "StyleBean", "ColorWrap", "FontWrap", "Layout", "SizeWrap", "MarginWrap", "Margin", "BaseColor", "BaseFont", "LayoutParam", "BaseParent", "FontType", "StyleParamEnum", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleStyle {

    @Ignore
    private JsonElement _customDataJsonElement;

    @Ignore
    private String background;

    @SerializedName("styleId")
    private String id;
    private String name;

    @SerializedName("style")
    private StyleBean styleBean;
    private String type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseColor;", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;", "<init>", "()V", "normal", "", "getNormal", "()Ljava/lang/String;", "setNormal", "(Ljava/lang/String;)V", "highlighted", "getHighlighted", "setHighlighted", "disable", "getDisable", "setDisable", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BaseColor extends BaseParent<BaseColor> {
        private String disable;
        private String highlighted;
        private String normal;

        public final String getDisable() {
            String str = this.disable;
            if (str != null) {
                return str;
            }
            BaseColor parent = getParent();
            if (parent != null) {
                return parent.getDisable();
            }
            return null;
        }

        public final String getHighlighted() {
            String str = this.highlighted;
            if (str != null) {
                return str;
            }
            BaseColor parent = getParent();
            if (parent != null) {
                return parent.getHighlighted();
            }
            return null;
        }

        public final String getNormal() {
            String str = this.normal;
            if (str != null) {
                return str;
            }
            BaseColor parent = getParent();
            if (parent != null) {
                return parent.getNormal();
            }
            return null;
        }

        public final void setDisable(String str) {
            this.disable = str;
        }

        public final void setHighlighted(String str) {
            this.highlighted = str;
        }

        public final void setNormal(String str) {
            this.normal = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u000b\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseFont;", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;", "<init>", "()V", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "getSize", "()Ljava/lang/Integer;", "setSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "lines", "getLines", "setLines", "type", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontType;", "getType", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontType;", "setType", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontType;)V", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BaseFont extends BaseParent<BaseFont> {
        private Integer lines;
        private Integer size;
        private FontType type;

        public final Integer getLines() {
            Integer num = this.lines;
            if (num != null) {
                return num;
            }
            BaseFont parent = getParent();
            if (parent != null) {
                return parent.getLines();
            }
            return null;
        }

        public final Integer getSize() {
            Integer num = this.size;
            if (num != null) {
                return num;
            }
            BaseFont parent = getParent();
            if (parent != null) {
                return parent.getSize();
            }
            return null;
        }

        public final FontType getType() {
            FontType fontType = this.type;
            if (fontType != null) {
                return fontType;
            }
            BaseFont parent = getParent();
            if (parent != null) {
                return parent.getType();
            }
            return null;
        }

        public final void setLines(Integer num) {
            this.lines = num;
        }

        public final void setSize(Integer num) {
            this.size = num;
        }

        public final void setType(FontType fontType) {
            this.type = fontType;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;", "T", "", "<init>", "()V", "parentKey", "", "getParentKey", "()Ljava/lang/String;", "parent", "getParent", "()Ljava/lang/Object;", "setParent", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class BaseParent<T> {

        @Ignore
        private T parent;

        @SerializedName("parent")
        private final String parentKey;

        public final T getParent() {
            return this.parent;
        }

        public final String getParentKey() {
            return this.parentKey;
        }

        public final void setParent(T t) {
            this.parent = t;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J!\u0010\u0015\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R(\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;", "", "colorsMap", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseColor;", "<init>", "(Ljava/util/Map;)V", "getColorsMap", "()Ljava/util/Map;", "setColorsMap", "title", "getTitle", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseColor;", "subTitle", "getSubTitle", "text", "getText", "icon", "getIcon", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ColorWrap {
        private Map<String, BaseColor> colorsMap;

        /* JADX WARN: Multi-variable type inference failed */
        public ColorWrap() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ColorWrap(Map<String, BaseColor> colorsMap) {
            Intrinsics.checkNotNullParameter(colorsMap, "colorsMap");
            this.colorsMap = colorsMap;
        }

        public /* synthetic */ ColorWrap(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ColorWrap copy$default(ColorWrap colorWrap, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = colorWrap.colorsMap;
            }
            return colorWrap.copy(map);
        }

        public final Map<String, BaseColor> component1() {
            return this.colorsMap;
        }

        public final ColorWrap copy(Map<String, BaseColor> colorsMap) {
            Intrinsics.checkNotNullParameter(colorsMap, "colorsMap");
            return new ColorWrap(colorsMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ColorWrap) && Intrinsics.areEqual(this.colorsMap, ((ColorWrap) other).colorsMap);
        }

        public final Map<String, BaseColor> getColorsMap() {
            return this.colorsMap;
        }

        public final BaseColor getIcon() {
            return this.colorsMap.get(StyleParamEnum.KEY_STYLE_ICON.getType());
        }

        public final BaseColor getSubTitle() {
            return this.colorsMap.get(StyleParamEnum.KEY_STYLE_SUBTITLE.getType());
        }

        public final BaseColor getText() {
            return this.colorsMap.get(StyleParamEnum.KEY_STYLE_TEXT.getType());
        }

        public final BaseColor getTitle() {
            return this.colorsMap.get(StyleParamEnum.KEY_STYLE_TITLE.getType());
        }

        public int hashCode() {
            return this.colorsMap.hashCode();
        }

        public final void setColorsMap(Map<String, BaseColor> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.colorsMap = map;
        }

        public String toString() {
            return "ColorWrap(colorsMap=" + this.colorsMap + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontType;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "HEAVY", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum FontType {
        NORMAL,
        HEAVY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J!\u0010\u0015\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R,\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;", "", "fontsMap", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseFont;", "<init>", "(Ljava/util/Map;)V", "getFontsMap", "()Ljava/util/Map;", "setFontsMap", "title", "getTitle", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseFont;", "subTitle", "getSubTitle", "text", "getText", "icon", "getIcon", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FontWrap {

        @Ignore
        private Map<String, BaseFont> fontsMap;

        /* JADX WARN: Multi-variable type inference failed */
        public FontWrap() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public FontWrap(Map<String, BaseFont> fontsMap) {
            Intrinsics.checkNotNullParameter(fontsMap, "fontsMap");
            this.fontsMap = fontsMap;
        }

        public /* synthetic */ FontWrap(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FontWrap copy$default(FontWrap fontWrap, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = fontWrap.fontsMap;
            }
            return fontWrap.copy(map);
        }

        public final Map<String, BaseFont> component1() {
            return this.fontsMap;
        }

        public final FontWrap copy(Map<String, BaseFont> fontsMap) {
            Intrinsics.checkNotNullParameter(fontsMap, "fontsMap");
            return new FontWrap(fontsMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FontWrap) && Intrinsics.areEqual(this.fontsMap, ((FontWrap) other).fontsMap);
        }

        public final Map<String, BaseFont> getFontsMap() {
            return this.fontsMap;
        }

        public final BaseFont getIcon() {
            return this.fontsMap.get(StyleParamEnum.KEY_STYLE_ICON.getType());
        }

        public final BaseFont getSubTitle() {
            return this.fontsMap.get(StyleParamEnum.KEY_STYLE_SUBTITLE.getType());
        }

        public final BaseFont getText() {
            return this.fontsMap.get(StyleParamEnum.KEY_STYLE_TEXT.getType());
        }

        public final BaseFont getTitle() {
            return this.fontsMap.get(StyleParamEnum.KEY_STYLE_TITLE.getType());
        }

        public int hashCode() {
            return this.fontsMap.hashCode();
        }

        public final void setFontsMap(Map<String, BaseFont> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.fontsMap = map;
        }

        public String toString() {
            return "FontWrap(fontsMap=" + this.fontsMap + ")";
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u001e\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001fJ=\u0010 \u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001R.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;", "", "sourceSize", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", "sourceMargin", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Margin;", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getSourceSize$tangram_release", "()Ljava/util/Map;", "setSourceSize$tangram_release", "(Ljava/util/Map;)V", "getSourceMargin$tangram_release", "setSourceMargin$tangram_release", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "getSize", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "setSize", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;)V", UIProperty.margin, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;", "getMargin", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;", "setMargin", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;)V", "component1", "component1$tangram_release", "component2", "component2$tangram_release", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Layout {

        @Ignore
        private MarginWrap margin;

        @Ignore
        private SizeWrap size;

        @SerializedName(UIProperty.margin)
        private Map<String, Margin> sourceMargin;

        @SerializedName(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)
        private Map<String, LayoutParam> sourceSize;

        /* JADX WARN: Multi-variable type inference failed */
        public Layout() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Layout(Map<String, LayoutParam> map, Map<String, Margin> map2) {
            this.sourceSize = map;
            this.sourceMargin = map2;
        }

        public /* synthetic */ Layout(Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Layout copy$default(Layout layout, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                map = layout.sourceSize;
            }
            if ((i & 2) != 0) {
                map2 = layout.sourceMargin;
            }
            return layout.copy(map, map2);
        }

        public final Map<String, LayoutParam> component1$tangram_release() {
            return this.sourceSize;
        }

        public final Map<String, Margin> component2$tangram_release() {
            return this.sourceMargin;
        }

        public final Layout copy(Map<String, LayoutParam> sourceSize, Map<String, Margin> sourceMargin) {
            return new Layout(sourceSize, sourceMargin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Layout)) {
                return false;
            }
            Layout layout = (Layout) other;
            return Intrinsics.areEqual(this.sourceSize, layout.sourceSize) && Intrinsics.areEqual(this.sourceMargin, layout.sourceMargin);
        }

        public final MarginWrap getMargin() {
            return this.margin;
        }

        public final SizeWrap getSize() {
            return this.size;
        }

        public final Map<String, Margin> getSourceMargin$tangram_release() {
            return this.sourceMargin;
        }

        public final Map<String, LayoutParam> getSourceSize$tangram_release() {
            return this.sourceSize;
        }

        public int hashCode() {
            Map<String, LayoutParam> map = this.sourceSize;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map<String, Margin> map2 = this.sourceMargin;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }

        public final void setMargin(MarginWrap marginWrap) {
            this.margin = marginWrap;
        }

        public final void setSize(SizeWrap sizeWrap) {
            this.size = sizeWrap;
        }

        public final void setSourceMargin$tangram_release(Map<String, Margin> map) {
            this.sourceMargin = map;
        }

        public final void setSourceSize$tangram_release(Map<String, LayoutParam> map) {
            this.sourceSize = map;
        }

        public String toString() {
            return "Layout(sourceSize=" + this.sourceSize + ", sourceMargin=" + this.sourceMargin + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0006\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u000b\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR \u0010\u000e\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128F@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;", "<init>", "()V", UIProperty.width, "", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", UIProperty.height, "getHeight", "setHeight", "radius", "getRadius", "setRadius", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "", "getRatio", "()Ljava/lang/Double;", "setRatio", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LayoutParam extends BaseParent<LayoutParam> {
        private Integer height;
        private Integer radius;

        @SerializedName("radio")
        private Double ratio;
        private Integer width;

        public final Integer getHeight() {
            Integer num = this.height;
            if (num != null) {
                return num;
            }
            LayoutParam parent = getParent();
            if (parent != null) {
                return parent.getHeight();
            }
            return null;
        }

        public final Integer getRadius() {
            Integer num = this.radius;
            if (num != null) {
                return num;
            }
            LayoutParam parent = getParent();
            if (parent != null) {
                return parent.getRadius();
            }
            return null;
        }

        public final Double getRatio() {
            Double d = this.ratio;
            if (d != null) {
                return d;
            }
            LayoutParam parent = getParent();
            if (parent != null) {
                return parent.getRatio();
            }
            return null;
        }

        public final Integer getWidth() {
            Integer num = this.width;
            if (num != null) {
                return num;
            }
            LayoutParam parent = getParent();
            if (parent != null) {
                return parent.getWidth();
            }
            return null;
        }

        public final void setHeight(Integer num) {
            this.height = num;
        }

        public final void setRadius(Integer num) {
            this.radius = num;
        }

        public final void setRatio(Double d) {
            this.ratio = d;
        }

        public final void setWidth(Integer num) {
            this.width = num;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u000b\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR \u0010\u000e\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR \u0010\u0011\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR \u0010\u0014\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR \u0010\u0017\u001a\u0004\u0018\u00010\u00058FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Margin;", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;", "<init>", "()V", "left", "", "getLeft", "()Ljava/lang/Integer;", "setLeft", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", UIProperty.top, "getTop", "setTop", "right", "getRight", "setRight", UIProperty.bottom, "getBottom", "setBottom", "horizon", "getHorizon", "setHorizon", "vertical", "getVertical", "setVertical", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Margin extends BaseParent<Margin> {
        private Integer bottom;
        private Integer horizon;
        private Integer left;
        private Integer right;
        private Integer top;
        private Integer vertical;

        public final Integer getBottom() {
            Integer num = this.bottom;
            if (num != null) {
                return num;
            }
            Margin parent = getParent();
            if (parent != null) {
                return parent.getBottom();
            }
            return null;
        }

        public final Integer getHorizon() {
            Integer num = this.horizon;
            if (num != null) {
                return num;
            }
            Margin parent = getParent();
            if (parent != null) {
                return parent.getHorizon();
            }
            return null;
        }

        public final Integer getLeft() {
            Integer num = this.left;
            if (num != null) {
                return num;
            }
            Margin parent = getParent();
            if (parent != null) {
                return parent.getLeft();
            }
            return null;
        }

        public final Integer getRight() {
            Integer num = this.right;
            if (num != null) {
                return num;
            }
            Margin parent = getParent();
            if (parent != null) {
                return parent.getRight();
            }
            return null;
        }

        public final Integer getTop() {
            Integer num = this.top;
            if (num != null) {
                return num;
            }
            Margin parent = getParent();
            if (parent != null) {
                return parent.getTop();
            }
            return null;
        }

        public final Integer getVertical() {
            Integer num = this.vertical;
            if (num != null) {
                return num;
            }
            Margin parent = getParent();
            if (parent != null) {
                return parent.getVertical();
            }
            return null;
        }

        public final void setBottom(Integer num) {
            this.bottom = num;
        }

        public final void setHorizon(Integer num) {
            this.horizon = num;
        }

        public final void setLeft(Integer num) {
            this.left = num;
        }

        public final void setRight(Integer num) {
            this.right = num;
        }

        public final void setTop(Integer num) {
            this.top = num;
        }

        public final void setVertical(Integer num) {
            this.vertical = num;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;", "", "marginsMap", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Margin;", "<init>", "(Ljava/util/Map;)V", "getMarginsMap", "()Ljava/util/Map;", UIProperty.margin, "getMargin", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Margin;", "section", "getSection", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MarginWrap {
        private final Map<String, Margin> marginsMap;

        /* JADX WARN: Multi-variable type inference failed */
        public MarginWrap() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public MarginWrap(Map<String, Margin> marginsMap) {
            Intrinsics.checkNotNullParameter(marginsMap, "marginsMap");
            this.marginsMap = marginsMap;
        }

        public /* synthetic */ MarginWrap(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MarginWrap copy$default(MarginWrap marginWrap, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = marginWrap.marginsMap;
            }
            return marginWrap.copy(map);
        }

        public final Map<String, Margin> component1() {
            return this.marginsMap;
        }

        public final MarginWrap copy(Map<String, Margin> marginsMap) {
            Intrinsics.checkNotNullParameter(marginsMap, "marginsMap");
            return new MarginWrap(marginsMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MarginWrap) && Intrinsics.areEqual(this.marginsMap, ((MarginWrap) other).marginsMap);
        }

        public final Margin getMargin() {
            return this.marginsMap.get(StyleParamEnum.KEY_STYLE_MARGIN.getType());
        }

        public final Map<String, Margin> getMarginsMap() {
            return this.marginsMap;
        }

        public final Margin getSection() {
            return this.marginsMap.get(StyleParamEnum.KEY_STYLE_SECTION.getType());
        }

        public int hashCode() {
            return this.marginsMap.hashCode();
        }

        public String toString() {
            return "MarginWrap(marginsMap=" + this.marginsMap + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "", "sizesMap", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", "<init>", "(Ljava/util/Map;)V", "getSizesMap", "()Ljava/util/Map;", "image", "getImage", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", "section", "getSection", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SizeWrap {
        private final Map<String, LayoutParam> sizesMap;

        /* JADX WARN: Multi-variable type inference failed */
        public SizeWrap() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public SizeWrap(Map<String, LayoutParam> sizesMap) {
            Intrinsics.checkNotNullParameter(sizesMap, "sizesMap");
            this.sizesMap = sizesMap;
        }

        public /* synthetic */ SizeWrap(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashMap() : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SizeWrap copy$default(SizeWrap sizeWrap, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = sizeWrap.sizesMap;
            }
            return sizeWrap.copy(map);
        }

        public final Map<String, LayoutParam> component1() {
            return this.sizesMap;
        }

        public final SizeWrap copy(Map<String, LayoutParam> sizesMap) {
            Intrinsics.checkNotNullParameter(sizesMap, "sizesMap");
            return new SizeWrap(sizesMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SizeWrap) && Intrinsics.areEqual(this.sizesMap, ((SizeWrap) other).sizesMap);
        }

        public final LayoutParam getImage() {
            return this.sizesMap.get(StyleParamEnum.KEY_STYLE_IMAGE.getType());
        }

        public final LayoutParam getSection() {
            return this.sizesMap.get(StyleParamEnum.KEY_STYLE_SECTION.getType());
        }

        public final Map<String, LayoutParam> getSizesMap() {
            return this.sizesMap;
        }

        public int hashCode() {
            return this.sizesMap.hashCode();
        }

        public String toString() {
            return "SizeWrap(sizesMap=" + this.sizesMap + ")";
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b#J\u001e\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b%J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003JI\u0010'\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0004HÖ\u0001R.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006."}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleBean;", "", "sourceColor", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseColor;", "sourceFont", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseFont;", "layout", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;)V", "getSourceColor$tangram_release", "()Ljava/util/Map;", "setSourceColor$tangram_release", "(Ljava/util/Map;)V", "getSourceFont$tangram_release", "setSourceFont$tangram_release", "getLayout", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;", "setLayout", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;)V", UIProperty.font, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;", "getFont", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;", "setFont", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;)V", "color", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;", "getColor", "()Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;", "setColor", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;)V", "component1", "component1$tangram_release", "component2", "component2$tangram_release", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class StyleBean {

        @Ignore
        private ColorWrap color;

        @Ignore
        private FontWrap font;

        @SerializedName("layout")
        private Layout layout;

        @SerializedName("color")
        private Map<String, BaseColor> sourceColor;

        @SerializedName(UIProperty.font)
        private Map<String, BaseFont> sourceFont;

        public StyleBean() {
            this(null, null, null, 7, null);
        }

        public StyleBean(Map<String, BaseColor> map, Map<String, BaseFont> map2, Layout layout) {
            this.sourceColor = map;
            this.sourceFont = map2;
            this.layout = layout;
        }

        public /* synthetic */ StyleBean(Map map, Map map2, Layout layout, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2, (i & 4) != 0 ? null : layout);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StyleBean copy$default(StyleBean styleBean, Map map, Map map2, Layout layout, int i, Object obj) {
            if ((i & 1) != 0) {
                map = styleBean.sourceColor;
            }
            if ((i & 2) != 0) {
                map2 = styleBean.sourceFont;
            }
            if ((i & 4) != 0) {
                layout = styleBean.layout;
            }
            return styleBean.copy(map, map2, layout);
        }

        public final Map<String, BaseColor> component1$tangram_release() {
            return this.sourceColor;
        }

        public final Map<String, BaseFont> component2$tangram_release() {
            return this.sourceFont;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Layout getLayout() {
            return this.layout;
        }

        public final StyleBean copy(Map<String, BaseColor> sourceColor, Map<String, BaseFont> sourceFont, Layout layout) {
            return new StyleBean(sourceColor, sourceFont, layout);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StyleBean)) {
                return false;
            }
            StyleBean styleBean = (StyleBean) other;
            return Intrinsics.areEqual(this.sourceColor, styleBean.sourceColor) && Intrinsics.areEqual(this.sourceFont, styleBean.sourceFont) && Intrinsics.areEqual(this.layout, styleBean.layout);
        }

        public final ColorWrap getColor() {
            return this.color;
        }

        public final FontWrap getFont() {
            return this.font;
        }

        public final Layout getLayout() {
            return this.layout;
        }

        public final Map<String, BaseColor> getSourceColor$tangram_release() {
            return this.sourceColor;
        }

        public final Map<String, BaseFont> getSourceFont$tangram_release() {
            return this.sourceFont;
        }

        public int hashCode() {
            Map<String, BaseColor> map = this.sourceColor;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map<String, BaseFont> map2 = this.sourceFont;
            int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
            Layout layout = this.layout;
            return iHashCode2 + (layout != null ? layout.hashCode() : 0);
        }

        public final void setColor(ColorWrap colorWrap) {
            this.color = colorWrap;
        }

        public final void setFont(FontWrap fontWrap) {
            this.font = fontWrap;
        }

        public final void setLayout(Layout layout) {
            this.layout = layout;
        }

        public final void setSourceColor$tangram_release(Map<String, BaseColor> map) {
            this.sourceColor = map;
        }

        public final void setSourceFont$tangram_release(Map<String, BaseFont> map) {
            this.sourceFont = map;
        }

        public String toString() {
            return "StyleBean(sourceColor=" + this.sourceColor + ", sourceFont=" + this.sourceFont + ", layout=" + this.layout + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleParamEnum;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "KEY_STYLE_UNKNOWN", "KEY_STYLE_TITLE", "KEY_STYLE_SUBTITLE", "KEY_STYLE_TEXT", "KEY_STYLE_ICON", "KEY_STYLE_IMAGE", "KEY_STYLE_SECTION", "KEY_STYLE_MARGIN", "KEY_STYLE_BACKGROUND", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum StyleParamEnum {
        KEY_STYLE_UNKNOWN("unknown"),
        KEY_STYLE_TITLE("title"),
        KEY_STYLE_SUBTITLE("subTitle"),
        KEY_STYLE_TEXT("text"),
        KEY_STYLE_ICON("icon"),
        KEY_STYLE_IMAGE("image"),
        KEY_STYLE_SECTION("section"),
        KEY_STYLE_MARGIN(UIProperty.margin),
        KEY_STYLE_BACKGROUND("background");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static String[] PARAMS;
        private final String type;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002¢\u0006\u0002\u0010\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006R$\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleParamEnum$Companion;", "", "<init>", "()V", "PARAMS", "", "", "getPARAMS", "()[Ljava/lang/String;", "setPARAMS", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "createArray", "from", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleParamEnum;", ConfigurationName.KEY, "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final String[] createArray() {
                String[] strArr = new String[StyleParamEnum.values().length];
                int length = StyleParamEnum.values().length;
                for (int i = 0; i < length; i++) {
                    strArr[i] = StyleParamEnum.values()[i].getType();
                }
                return strArr;
            }

            public final StyleParamEnum from(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (Intrinsics.areEqual(key, getPARAMS()[1])) {
                    return StyleParamEnum.KEY_STYLE_TITLE;
                }
                if (Intrinsics.areEqual(key, getPARAMS()[2])) {
                    return StyleParamEnum.KEY_STYLE_SUBTITLE;
                }
                if (Intrinsics.areEqual(key, getPARAMS()[3])) {
                    return StyleParamEnum.KEY_STYLE_TEXT;
                }
                if (Intrinsics.areEqual(key, getPARAMS()[4])) {
                    return StyleParamEnum.KEY_STYLE_ICON;
                }
                if (Intrinsics.areEqual(key, getPARAMS()[5])) {
                    return StyleParamEnum.KEY_STYLE_IMAGE;
                }
                if (Intrinsics.areEqual(key, getPARAMS()[6])) {
                    return StyleParamEnum.KEY_STYLE_SECTION;
                }
                if (Intrinsics.areEqual(key, getPARAMS()[7])) {
                    return StyleParamEnum.KEY_STYLE_MARGIN;
                }
                return Intrinsics.areEqual(key, getPARAMS()[8]) ? StyleParamEnum.KEY_STYLE_BACKGROUND : StyleParamEnum.KEY_STYLE_UNKNOWN;
            }

            public final String[] getPARAMS() {
                return StyleParamEnum.PARAMS;
            }

            public final void setPARAMS(String[] strArr) {
                Intrinsics.checkNotNullParameter(strArr, "<set-?>");
                StyleParamEnum.PARAMS = strArr;
            }
        }

        static {
            Companion companion = new Companion(null);
            INSTANCE = companion;
            PARAMS = companion.createArray();
        }

        StyleParamEnum(String str) {
            this.type = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }
    }

    public SimpleStyle() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SimpleStyle(String str, String str2, String str3, StyleBean styleBean, String str4, JsonElement jsonElement) {
        this.type = str;
        this.id = str2;
        this.name = str3;
        this.styleBean = styleBean;
        this.background = str4;
        this._customDataJsonElement = jsonElement;
    }

    public /* synthetic */ SimpleStyle(String str, String str2, String str3, StyleBean styleBean, String str4, JsonElement jsonElement, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : styleBean, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : jsonElement);
    }

    public static /* synthetic */ SimpleStyle copy$default(SimpleStyle simpleStyle, String str, String str2, String str3, StyleBean styleBean, String str4, JsonElement jsonElement, int i, Object obj) {
        if ((i & 1) != 0) {
            str = simpleStyle.type;
        }
        if ((i & 2) != 0) {
            str2 = simpleStyle.id;
        }
        if ((i & 4) != 0) {
            str3 = simpleStyle.name;
        }
        if ((i & 8) != 0) {
            styleBean = simpleStyle.styleBean;
        }
        if ((i & 16) != 0) {
            str4 = simpleStyle.background;
        }
        if ((i & 32) != 0) {
            jsonElement = simpleStyle._customDataJsonElement;
        }
        String str5 = str4;
        JsonElement jsonElement2 = jsonElement;
        return simpleStyle.copy(str, str2, str3, styleBean, str5, jsonElement2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StyleBean getStyleBean() {
        return this.styleBean;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final JsonElement get_customDataJsonElement() {
        return this._customDataJsonElement;
    }

    public final SimpleStyle copy(String type, String id, String name, StyleBean styleBean, String background, JsonElement _customDataJsonElement) {
        return new SimpleStyle(type, id, name, styleBean, background, _customDataJsonElement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleStyle)) {
            return false;
        }
        SimpleStyle simpleStyle = (SimpleStyle) other;
        return Intrinsics.areEqual(this.type, simpleStyle.type) && Intrinsics.areEqual(this.id, simpleStyle.id) && Intrinsics.areEqual(this.name, simpleStyle.name) && Intrinsics.areEqual(this.styleBean, simpleStyle.styleBean) && Intrinsics.areEqual(this.background, simpleStyle.background) && Intrinsics.areEqual(this._customDataJsonElement, simpleStyle._customDataJsonElement);
    }

    public final String getBackground() {
        return this.background;
    }

    public final ColorWrap getColor() {
        StyleBean styleBean = this.styleBean;
        if (styleBean != null) {
            return styleBean.getColor();
        }
        return null;
    }

    public final /* synthetic */ <T> T getCustomData() {
        JsonElement jsonElement = get_customDataJsonElement();
        if (jsonElement == null) {
            return null;
        }
        Gson gson = TangramUtils.gson;
        String string = jsonElement.toString();
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) gson.fromJson(string, Object.class);
    }

    public final FontWrap getFont() {
        StyleBean styleBean = this.styleBean;
        if (styleBean != null) {
            return styleBean.getFont();
        }
        return null;
    }

    public final String getId() {
        return this.id;
    }

    public final Layout getLayout() {
        StyleBean styleBean = this.styleBean;
        if (styleBean != null) {
            return styleBean.getLayout();
        }
        return null;
    }

    public final MarginWrap getMargin() {
        Layout layout = getLayout();
        if (layout != null) {
            return layout.getMargin();
        }
        return null;
    }

    public final String getName() {
        return this.name;
    }

    public final LayoutParam getSection() {
        SizeWrap size = getSize();
        if (size != null) {
            return size.getSection();
        }
        return null;
    }

    public final SizeWrap getSize() {
        Layout layout = getLayout();
        if (layout != null) {
            return layout.getSize();
        }
        return null;
    }

    public final StyleBean getStyleBean() {
        return this.styleBean;
    }

    public final String getType() {
        return this.type;
    }

    public final JsonElement get_customDataJsonElement() {
        return this._customDataJsonElement;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        StyleBean styleBean = this.styleBean;
        int iHashCode4 = (iHashCode3 + (styleBean == null ? 0 : styleBean.hashCode())) * 31;
        String str4 = this.background;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        JsonElement jsonElement = this._customDataJsonElement;
        return iHashCode5 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final void setBackground(String str) {
        this.background = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStyleBean(StyleBean styleBean) {
        this.styleBean = styleBean;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void set_customDataJsonElement(JsonElement jsonElement) {
        this._customDataJsonElement = jsonElement;
    }

    public String toString() {
        return "SimpleStyle(type=" + this.type + ", id=" + this.id + ", name=" + this.name + ", styleBean=" + this.styleBean + ", background=" + this.background + ", _customDataJsonElement=" + this._customDataJsonElement + ")";
    }
}
