package com.disney.wdpro.tangram.core.service;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\f¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/SimplePageInfo;", "", "name", "", "styleId", "category", "version", "path", "remark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getStyleId", "setStyleId", "getCategory", "getVersion", "getPath", "getRemark", "themeId", "getThemeId", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimplePageInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String category;
    private String name;
    private final String path;
    private final String remark;
    private String styleId;
    private final String version;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/SimplePageInfo$Companion;", "", "<init>", "()V", "initByPageBean", "Lcom/disney/wdpro/tangram/core/service/SimplePageInfo;", "pageBean", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SimplePageInfo initByPageBean(PageBean pageBean) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(pageBean, "pageBean");
            String name = pageBean.getName();
            if (name == null) {
                name = "";
            }
            String styleId = pageBean.getStyleId();
            if (styleId == null) {
                styleId = "";
            }
            String pageCategory = pageBean.getPageCategory();
            if (pageCategory == null) {
                pageCategory = "";
            }
            String version = pageBean.getVersion();
            if (version == null) {
                version = "";
            }
            return new SimplePageInfo(name, styleId, pageCategory, version, pageBean.getPath(), pageBean.getRemark());
        }
    }

    public SimplePageInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SimplePageInfo(String name, String styleId, String category, String version, String str, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(version, "version");
        this.name = name;
        this.styleId = styleId;
        this.category = category;
        this.version = version;
        this.path = str;
        this.remark = str2;
    }

    public /* synthetic */ SimplePageInfo(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }

    public static /* synthetic */ SimplePageInfo copy$default(SimplePageInfo simplePageInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = simplePageInfo.name;
        }
        if ((i & 2) != 0) {
            str2 = simplePageInfo.styleId;
        }
        if ((i & 4) != 0) {
            str3 = simplePageInfo.category;
        }
        if ((i & 8) != 0) {
            str4 = simplePageInfo.version;
        }
        if ((i & 16) != 0) {
            str5 = simplePageInfo.path;
        }
        if ((i & 32) != 0) {
            str6 = simplePageInfo.remark;
        }
        String str7 = str5;
        String str8 = str6;
        return simplePageInfo.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStyleId() {
        return this.styleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    public final SimplePageInfo copy(String name, String styleId, String category, String version, String path, String remark) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(version, "version");
        return new SimplePageInfo(name, styleId, category, version, path, remark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimplePageInfo)) {
            return false;
        }
        SimplePageInfo simplePageInfo = (SimplePageInfo) other;
        return Intrinsics.areEqual(this.name, simplePageInfo.name) && Intrinsics.areEqual(this.styleId, simplePageInfo.styleId) && Intrinsics.areEqual(this.category, simplePageInfo.category) && Intrinsics.areEqual(this.version, simplePageInfo.version) && Intrinsics.areEqual(this.path, simplePageInfo.path) && Intrinsics.areEqual(this.remark, simplePageInfo.remark);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public final String getThemeId() {
        return this.styleId;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((((this.name.hashCode() * 31) + this.styleId.hashCode()) * 31) + this.category.hashCode()) * 31) + this.version.hashCode()) * 31;
        String str = this.path;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.remark;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setStyleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.styleId = str;
    }

    public String toString() {
        return "SimplePageInfo(name=" + this.name + ", styleId=" + this.styleId + ", category=" + this.category + ", version=" + this.version + ", path=" + this.path + ", remark=" + this.remark + ")";
    }
}
