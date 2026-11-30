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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006*"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/StyleScheme;", "", "type", "", "_id", "name", "styleBean", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getName", "setName", "getStyleBean", "()Lcom/google/gson/JsonObject;", "setStyleBean", "(Lcom/google/gson/JsonObject;)V", UIProperty.action_value, "id", "getId", "setId", "toStyleTheme", "Lcom/disney/wdpro/tangram/config/model/StyleTheme;", "gson", "Lcom/google/gson/Gson;", "toStyleTemplate", "Lcom/disney/wdpro/tangram/config/model/StyleTemplate;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StyleScheme {
    public static final String THEME_TYPE_NAME = "Page";

    @SerializedName("styleId")
    private String _id;
    private String name;

    @SerializedName("style")
    private JsonObject styleBean;
    private String type;

    public StyleScheme() {
        this(null, null, null, null, 15, null);
    }

    public StyleScheme(String str, String str2, String str3, JsonObject jsonObject) {
        this.type = str;
        this._id = str2;
        this.name = str3;
        this.styleBean = jsonObject;
    }

    public /* synthetic */ StyleScheme(String str, String str2, String str3, JsonObject jsonObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : jsonObject);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String get_id() {
        return this._id;
    }

    public static /* synthetic */ StyleScheme copy$default(StyleScheme styleScheme, String str, String str2, String str3, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = styleScheme.type;
        }
        if ((i & 2) != 0) {
            str2 = styleScheme._id;
        }
        if ((i & 4) != 0) {
            str3 = styleScheme.name;
        }
        if ((i & 8) != 0) {
            jsonObject = styleScheme.styleBean;
        }
        return styleScheme.copy(str, str2, str3, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonObject getStyleBean() {
        return this.styleBean;
    }

    public final StyleScheme copy(String type, String _id, String name, JsonObject styleBean) {
        return new StyleScheme(type, _id, name, styleBean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleScheme)) {
            return false;
        }
        StyleScheme styleScheme = (StyleScheme) other;
        return Intrinsics.areEqual(this.type, styleScheme.type) && Intrinsics.areEqual(this._id, styleScheme._id) && Intrinsics.areEqual(this.name, styleScheme.name) && Intrinsics.areEqual(this.styleBean, styleScheme.styleBean);
    }

    public final String getId() {
        String str = this._id;
        return str == null ? "" : str;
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
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this._id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JsonObject jsonObject = this.styleBean;
        return iHashCode3 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final void setId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._id = value;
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

    public String toString() {
        return "StyleScheme(type=" + this.type + ", _id=" + this._id + ", name=" + this.name + ", styleBean=" + this.styleBean + ")";
    }

    public final StyleTemplate toStyleTemplate() {
        return new StyleTemplate(this.type, getId(), this.name, this.styleBean);
    }

    public final StyleTheme toStyleTheme(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new StyleTheme(this.type, getId(), this.name, (StyleThemeBean) gson.fromJson(String.valueOf(this.styleBean), StyleThemeBean.class));
    }
}
