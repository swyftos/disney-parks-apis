package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalyticData;", "", "assetId", "", "contentId", "linkCategory", "linkType", "pageDetailName", "templateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getContentId", "getLinkCategory", "getLinkType", "getPageDetailName", "getTemplateType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PremierAnalyticData {

    @SerializedName("assetid")
    @Nullable
    private final String assetId;

    @SerializedName("contentid")
    @Nullable
    private final String contentId;

    @SerializedName("link.category")
    @Nullable
    private final String linkCategory;

    @SerializedName("link.type")
    @Nullable
    private final String linkType;

    @SerializedName("page.detailname")
    @Nullable
    private final String pageDetailName;

    @Nullable
    private final String templateType;

    public PremierAnalyticData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.assetId = str;
        this.contentId = str2;
        this.linkCategory = str3;
        this.linkType = str4;
        this.pageDetailName = str5;
        this.templateType = str6;
    }

    public static /* synthetic */ PremierAnalyticData copy$default(PremierAnalyticData premierAnalyticData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = premierAnalyticData.assetId;
        }
        if ((i & 2) != 0) {
            str2 = premierAnalyticData.contentId;
        }
        if ((i & 4) != 0) {
            str3 = premierAnalyticData.linkCategory;
        }
        if ((i & 8) != 0) {
            str4 = premierAnalyticData.linkType;
        }
        if ((i & 16) != 0) {
            str5 = premierAnalyticData.pageDetailName;
        }
        if ((i & 32) != 0) {
            str6 = premierAnalyticData.templateType;
        }
        String str7 = str5;
        String str8 = str6;
        return premierAnalyticData.copy(str, str2, str3, str4, str7, str8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLinkType() {
        return this.linkType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTemplateType() {
        return this.templateType;
    }

    @NotNull
    public final PremierAnalyticData copy(@Nullable String assetId, @Nullable String contentId, @Nullable String linkCategory, @Nullable String linkType, @Nullable String pageDetailName, @Nullable String templateType) {
        return new PremierAnalyticData(assetId, contentId, linkCategory, linkType, pageDetailName, templateType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAnalyticData)) {
            return false;
        }
        PremierAnalyticData premierAnalyticData = (PremierAnalyticData) other;
        return Intrinsics.areEqual(this.assetId, premierAnalyticData.assetId) && Intrinsics.areEqual(this.contentId, premierAnalyticData.contentId) && Intrinsics.areEqual(this.linkCategory, premierAnalyticData.linkCategory) && Intrinsics.areEqual(this.linkType, premierAnalyticData.linkType) && Intrinsics.areEqual(this.pageDetailName, premierAnalyticData.pageDetailName) && Intrinsics.areEqual(this.templateType, premierAnalyticData.templateType);
    }

    @Nullable
    public final String getAssetId() {
        return this.assetId;
    }

    @Nullable
    public final String getContentId() {
        return this.contentId;
    }

    @Nullable
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    @Nullable
    public final String getLinkType() {
        return this.linkType;
    }

    @Nullable
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    public final String getTemplateType() {
        return this.templateType;
    }

    public int hashCode() {
        String str = this.assetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkCategory;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pageDetailName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.templateType;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierAnalyticData(assetId=" + this.assetId + ", contentId=" + this.contentId + ", linkCategory=" + this.linkCategory + ", linkType=" + this.linkType + ", pageDetailName=" + this.pageDetailName + ", templateType=" + this.templateType + ")";
    }
}
