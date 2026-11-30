package com.disney.wdpro.share_lib.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0011\u0010\u0012J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0003J\u008b\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0001J\u0013\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R&\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u0011\u0010/\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b0\u0010\u0014¨\u0006C"}, d2 = {"Lcom/disney/wdpro/share_lib/response/Category;", "Ljava/io/Serializable;", "id", "", "code", "configSchemaId", "title", "description", "methods", "", "enabled", "", "needLanding", "updateTime", "imageSmall", "Lcom/disney/wdpro/share_lib/response/ImageSmall;", "imageBig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getCode", "setCode", "getConfigSchemaId", "setConfigSchemaId", "getTitle", "setTitle", "getDescription", "setDescription", "getMethods", "()Ljava/util/List;", "setMethods", "(Ljava/util/List;)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getNeedLanding", "setNeedLanding", "getUpdateTime", "setUpdateTime", "getImageSmall", "setImageSmall", "getImageBig", "setImageBig", "iconUrl", "getIconUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Category implements Serializable {
    private String code;
    private String configSchemaId;
    private String description;
    private boolean enabled;
    private String id;

    @SerializedName("thumbImage_5_4")
    private List<ImageSmall> imageBig;

    @SerializedName("thumbImage_1_1")
    private List<ImageSmall> imageSmall;
    private List<String> methods;
    private boolean needLanding;
    private String title;
    private String updateTime;

    public Category(String id, String code, String configSchemaId, String title, String description, List<String> methods, boolean z, boolean z2, String updateTime, List<ImageSmall> list, List<ImageSmall> imageBig) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(configSchemaId, "configSchemaId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(imageBig, "imageBig");
        this.id = id;
        this.code = code;
        this.configSchemaId = configSchemaId;
        this.title = title;
        this.description = description;
        this.methods = methods;
        this.enabled = z;
        this.needLanding = z2;
        this.updateTime = updateTime;
        this.imageSmall = list;
        this.imageBig = imageBig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Category copy$default(Category category, String str, String str2, String str3, String str4, String str5, List list, boolean z, boolean z2, String str6, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = category.id;
        }
        if ((i & 2) != 0) {
            str2 = category.code;
        }
        if ((i & 4) != 0) {
            str3 = category.configSchemaId;
        }
        if ((i & 8) != 0) {
            str4 = category.title;
        }
        if ((i & 16) != 0) {
            str5 = category.description;
        }
        if ((i & 32) != 0) {
            list = category.methods;
        }
        if ((i & 64) != 0) {
            z = category.enabled;
        }
        if ((i & 128) != 0) {
            z2 = category.needLanding;
        }
        if ((i & 256) != 0) {
            str6 = category.updateTime;
        }
        if ((i & 512) != 0) {
            list2 = category.imageSmall;
        }
        if ((i & 1024) != 0) {
            list3 = category.imageBig;
        }
        List list4 = list2;
        List list5 = list3;
        boolean z3 = z2;
        String str7 = str6;
        List list6 = list;
        boolean z4 = z;
        String str8 = str5;
        String str9 = str3;
        return category.copy(str, str2, str9, str4, str8, list6, z4, z3, str7, list4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<ImageSmall> component10() {
        return this.imageSmall;
    }

    public final List<ImageSmall> component11() {
        return this.imageBig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfigSchemaId() {
        return this.configSchemaId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component6() {
        return this.methods;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getNeedLanding() {
        return this.needLanding;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final Category copy(String id, String code, String configSchemaId, String title, String description, List<String> methods, boolean enabled, boolean needLanding, String updateTime, List<ImageSmall> imageSmall, List<ImageSmall> imageBig) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(configSchemaId, "configSchemaId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(updateTime, "updateTime");
        Intrinsics.checkNotNullParameter(imageBig, "imageBig");
        return new Category(id, code, configSchemaId, title, description, methods, enabled, needLanding, updateTime, imageSmall, imageBig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Category)) {
            return false;
        }
        Category category = (Category) other;
        return Intrinsics.areEqual(this.id, category.id) && Intrinsics.areEqual(this.code, category.code) && Intrinsics.areEqual(this.configSchemaId, category.configSchemaId) && Intrinsics.areEqual(this.title, category.title) && Intrinsics.areEqual(this.description, category.description) && Intrinsics.areEqual(this.methods, category.methods) && this.enabled == category.enabled && this.needLanding == category.needLanding && Intrinsics.areEqual(this.updateTime, category.updateTime) && Intrinsics.areEqual(this.imageSmall, category.imageSmall) && Intrinsics.areEqual(this.imageBig, category.imageBig);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getConfigSchemaId() {
        return this.configSchemaId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getIconUrl() {
        List<ImageSmall> list = this.imageSmall;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List<ImageSmall> list2 = this.imageSmall;
                Intrinsics.checkNotNull(list2);
                String url = list2.get(0).getUrl();
                return url == null ? "" : url;
            }
        }
        return "";
    }

    public final String getId() {
        return this.id;
    }

    public final List<ImageSmall> getImageBig() {
        return this.imageBig;
    }

    public final List<ImageSmall> getImageSmall() {
        return this.imageSmall;
    }

    public final List<String> getMethods() {
        return this.methods;
    }

    public final boolean getNeedLanding() {
        return this.needLanding;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.code.hashCode()) * 31) + this.configSchemaId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.methods.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.needLanding)) * 31) + this.updateTime.hashCode()) * 31;
        List<ImageSmall> list = this.imageSmall;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.imageBig.hashCode();
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final void setConfigSchemaId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.configSchemaId = str;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setImageBig(List<ImageSmall> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imageBig = list;
    }

    public final void setImageSmall(List<ImageSmall> list) {
        this.imageSmall = list;
    }

    public final void setMethods(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.methods = list;
    }

    public final void setNeedLanding(boolean z) {
        this.needLanding = z;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setUpdateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updateTime = str;
    }

    public String toString() {
        return "Category(id=" + this.id + ", code=" + this.code + ", configSchemaId=" + this.configSchemaId + ", title=" + this.title + ", description=" + this.description + ", methods=" + this.methods + ", enabled=" + this.enabled + ", needLanding=" + this.needLanding + ", updateTime=" + this.updateTime + ", imageSmall=" + this.imageSmall + ", imageBig=" + this.imageBig + ")";
    }
}
