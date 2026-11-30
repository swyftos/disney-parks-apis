package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/StyleTemplate;", "", "type", "", "id", "name", "styleBean", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getId", "setId", "getName", "setName", "getStyleBean", "()Lcom/google/gson/JsonObject;", "setStyleBean", "(Lcom/google/gson/JsonObject;)V", "toSimpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "gson", "Lcom/google/gson/Gson;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StyleTemplate {

    @SerializedName("styleId")
    private String id;
    private String name;

    @SerializedName("style")
    private JsonObject styleBean;
    private String type;

    public StyleTemplate() {
        this(null, null, null, null, 15, null);
    }

    public StyleTemplate(String str, String id, String str2, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.type = str;
        this.id = id;
        this.name = str2;
        this.styleBean = jsonObject;
    }

    public /* synthetic */ StyleTemplate(String str, String str2, String str3, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : jsonObject);
    }

    public static /* synthetic */ StyleTemplate copy$default(StyleTemplate styleTemplate, String str, String str2, String str3, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = styleTemplate.type;
        }
        if ((i & 2) != 0) {
            str2 = styleTemplate.id;
        }
        if ((i & 4) != 0) {
            str3 = styleTemplate.name;
        }
        if ((i & 8) != 0) {
            jsonObject = styleTemplate.styleBean;
        }
        return styleTemplate.copy(str, str2, str3, jsonObject);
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
    public final JsonObject getStyleBean() {
        return this.styleBean;
    }

    public final StyleTemplate copy(String type, String id, String name, JsonObject styleBean) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new StyleTemplate(type, id, name, styleBean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleTemplate)) {
            return false;
        }
        StyleTemplate styleTemplate = (StyleTemplate) other;
        return Intrinsics.areEqual(this.type, styleTemplate.type) && Intrinsics.areEqual(this.id, styleTemplate.id) && Intrinsics.areEqual(this.name, styleTemplate.name) && Intrinsics.areEqual(this.styleBean, styleTemplate.styleBean);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final JsonObject getStyleBean() {
        return this.styleBean;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JsonObject jsonObject = this.styleBean;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStyleBean(JsonObject jsonObject) {
        this.styleBean = jsonObject;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final SimpleStyle toSimpleStyle(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new SimpleStyle(this.type, this.id, this.name, (SimpleStyle.StyleBean) gson.fromJson(String.valueOf(this.styleBean), SimpleStyle.StyleBean.class), null, null, 48, null);
    }

    public String toString() {
        return "StyleTemplate(type=" + this.type + ", id=" + this.id + ", name=" + this.name + ", styleBean=" + this.styleBean + ")";
    }
}
