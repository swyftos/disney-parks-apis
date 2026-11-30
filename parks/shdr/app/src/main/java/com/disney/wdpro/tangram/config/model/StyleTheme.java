package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/StyleTheme;", "", "type", "", "id", "name", "styleBean", "Lcom/disney/wdpro/tangram/config/model/StyleThemeBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/tangram/config/model/StyleThemeBean;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getId", "setId", "getName", "setName", "getStyleBean", "()Lcom/disney/wdpro/tangram/config/model/StyleThemeBean;", "setStyleBean", "(Lcom/disney/wdpro/tangram/config/model/StyleThemeBean;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StyleTheme {

    @SerializedName("styleId")
    private String id;
    private String name;

    @SerializedName("style")
    private StyleThemeBean styleBean;
    private String type;

    public StyleTheme() {
        this(null, null, null, null, 15, null);
    }

    public StyleTheme(String str, String str2, String str3, StyleThemeBean styleThemeBean) {
        this.type = str;
        this.id = str2;
        this.name = str3;
        this.styleBean = styleThemeBean;
    }

    public /* synthetic */ StyleTheme(String str, String str2, String str3, StyleThemeBean styleThemeBean, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : styleThemeBean);
    }

    public static /* synthetic */ StyleTheme copy$default(StyleTheme styleTheme, String str, String str2, String str3, StyleThemeBean styleThemeBean, int i, Object obj) {
        if ((i & 1) != 0) {
            str = styleTheme.type;
        }
        if ((i & 2) != 0) {
            str2 = styleTheme.id;
        }
        if ((i & 4) != 0) {
            str3 = styleTheme.name;
        }
        if ((i & 8) != 0) {
            styleThemeBean = styleTheme.styleBean;
        }
        return styleTheme.copy(str, str2, str3, styleThemeBean);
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
    public final StyleThemeBean getStyleBean() {
        return this.styleBean;
    }

    public final StyleTheme copy(String type, String id, String name, StyleThemeBean styleBean) {
        return new StyleTheme(type, id, name, styleBean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleTheme)) {
            return false;
        }
        StyleTheme styleTheme = (StyleTheme) other;
        return Intrinsics.areEqual(this.type, styleTheme.type) && Intrinsics.areEqual(this.id, styleTheme.id) && Intrinsics.areEqual(this.name, styleTheme.name) && Intrinsics.areEqual(this.styleBean, styleTheme.styleBean);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final StyleThemeBean getStyleBean() {
        return this.styleBean;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        StyleThemeBean styleThemeBean = this.styleBean;
        return iHashCode3 + (styleThemeBean != null ? styleThemeBean.hashCode() : 0);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStyleBean(StyleThemeBean styleThemeBean) {
        this.styleBean = styleThemeBean;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "StyleTheme(type=" + this.type + ", id=" + this.id + ", name=" + this.name + ", styleBean=" + this.styleBean + ")";
    }
}
