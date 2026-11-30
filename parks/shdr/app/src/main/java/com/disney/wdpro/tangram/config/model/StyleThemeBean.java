package com.disney.wdpro.tangram.config.model;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 BC\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R(\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/StyleThemeBean;", "", "color", "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseColor;", UIProperty.font, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseFont;", "layout", "Lcom/disney/wdpro/tangram/config/model/StyleThemeBean$ThemeLayout;", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/tangram/config/model/StyleThemeBean$ThemeLayout;)V", "getColor", "()Ljava/util/Map;", "setColor", "(Ljava/util/Map;)V", "getFont", "setFont", "getLayout", "()Lcom/disney/wdpro/tangram/config/model/StyleThemeBean$ThemeLayout;", "setLayout", "(Lcom/disney/wdpro/tangram/config/model/StyleThemeBean$ThemeLayout;)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "ThemeLayout", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StyleThemeBean {
    private Map<String, SimpleStyle.BaseColor> color;
    private Map<String, SimpleStyle.BaseFont> font;
    private ThemeLayout layout;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R(\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/StyleThemeBean$ThemeLayout;", "", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$LayoutParam;", UIProperty.margin, "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Margin;", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getSize", "()Ljava/util/Map;", "setSize", "(Ljava/util/Map;)V", "getMargin", "setMargin", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ThemeLayout {
        private Map<String, SimpleStyle.Margin> margin;
        private Map<String, SimpleStyle.LayoutParam> size;

        /* JADX WARN: Multi-variable type inference failed */
        public ThemeLayout() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ThemeLayout(Map<String, SimpleStyle.LayoutParam> map, Map<String, SimpleStyle.Margin> map2) {
            this.size = map;
            this.margin = map2;
        }

        public /* synthetic */ ThemeLayout(Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ThemeLayout copy$default(ThemeLayout themeLayout, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                map = themeLayout.size;
            }
            if ((i & 2) != 0) {
                map2 = themeLayout.margin;
            }
            return themeLayout.copy(map, map2);
        }

        public final Map<String, SimpleStyle.LayoutParam> component1() {
            return this.size;
        }

        public final Map<String, SimpleStyle.Margin> component2() {
            return this.margin;
        }

        public final ThemeLayout copy(Map<String, SimpleStyle.LayoutParam> size, Map<String, SimpleStyle.Margin> margin) {
            return new ThemeLayout(size, margin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThemeLayout)) {
                return false;
            }
            ThemeLayout themeLayout = (ThemeLayout) other;
            return Intrinsics.areEqual(this.size, themeLayout.size) && Intrinsics.areEqual(this.margin, themeLayout.margin);
        }

        public final Map<String, SimpleStyle.Margin> getMargin() {
            return this.margin;
        }

        public final Map<String, SimpleStyle.LayoutParam> getSize() {
            return this.size;
        }

        public int hashCode() {
            Map<String, SimpleStyle.LayoutParam> map = this.size;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map<String, SimpleStyle.Margin> map2 = this.margin;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }

        public final void setMargin(Map<String, SimpleStyle.Margin> map) {
            this.margin = map;
        }

        public final void setSize(Map<String, SimpleStyle.LayoutParam> map) {
            this.size = map;
        }

        public String toString() {
            return "ThemeLayout(size=" + this.size + ", margin=" + this.margin + ")";
        }
    }

    public StyleThemeBean() {
        this(null, null, null, 7, null);
    }

    public StyleThemeBean(Map<String, SimpleStyle.BaseColor> map, Map<String, SimpleStyle.BaseFont> map2, ThemeLayout themeLayout) {
        this.color = map;
        this.font = map2;
        this.layout = themeLayout;
    }

    public /* synthetic */ StyleThemeBean(Map map, Map map2, ThemeLayout themeLayout, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2, (i & 4) != 0 ? null : themeLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StyleThemeBean copy$default(StyleThemeBean styleThemeBean, Map map, Map map2, ThemeLayout themeLayout, int i, Object obj) {
        if ((i & 1) != 0) {
            map = styleThemeBean.color;
        }
        if ((i & 2) != 0) {
            map2 = styleThemeBean.font;
        }
        if ((i & 4) != 0) {
            themeLayout = styleThemeBean.layout;
        }
        return styleThemeBean.copy(map, map2, themeLayout);
    }

    public final Map<String, SimpleStyle.BaseColor> component1() {
        return this.color;
    }

    public final Map<String, SimpleStyle.BaseFont> component2() {
        return this.font;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ThemeLayout getLayout() {
        return this.layout;
    }

    public final StyleThemeBean copy(Map<String, SimpleStyle.BaseColor> color, Map<String, SimpleStyle.BaseFont> font, ThemeLayout layout) {
        return new StyleThemeBean(color, font, layout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleThemeBean)) {
            return false;
        }
        StyleThemeBean styleThemeBean = (StyleThemeBean) other;
        return Intrinsics.areEqual(this.color, styleThemeBean.color) && Intrinsics.areEqual(this.font, styleThemeBean.font) && Intrinsics.areEqual(this.layout, styleThemeBean.layout);
    }

    public final Map<String, SimpleStyle.BaseColor> getColor() {
        return this.color;
    }

    public final Map<String, SimpleStyle.BaseFont> getFont() {
        return this.font;
    }

    public final ThemeLayout getLayout() {
        return this.layout;
    }

    public int hashCode() {
        Map<String, SimpleStyle.BaseColor> map = this.color;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, SimpleStyle.BaseFont> map2 = this.font;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        ThemeLayout themeLayout = this.layout;
        return iHashCode2 + (themeLayout != null ? themeLayout.hashCode() : 0);
    }

    public final void setColor(Map<String, SimpleStyle.BaseColor> map) {
        this.color = map;
    }

    public final void setFont(Map<String, SimpleStyle.BaseFont> map) {
        this.font = map;
    }

    public final void setLayout(ThemeLayout themeLayout) {
        this.layout = themeLayout;
    }

    public String toString() {
        return "StyleThemeBean(color=" + this.color + ", font=" + this.font + ", layout=" + this.layout + ")";
    }
}
