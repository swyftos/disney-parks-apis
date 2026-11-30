package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ju\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/TemplateDetail;", "Ljava/io/Serializable;", "bannerImage", "", "title", "facetTag", "", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "description", "sections", "Lcom/disney/wdpro/myplanrevamp/model/SectionData;", "recommendationBackgroundImage", "disclaimer", "upsellInfo", "Lcom/disney/wdpro/myplanrevamp/model/UpsellInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/UpsellInfo;)V", "getBannerImage", "()Ljava/lang/String;", "getTitle", "getFacetTag", "()Ljava/util/List;", "getDescription", "getSections", "getRecommendationBackgroundImage", "getDisclaimer", "getUpsellInfo", "()Lcom/disney/wdpro/myplanrevamp/model/UpsellInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TemplateDetail implements Serializable {
    private final String bannerImage;
    private final String description;
    private final String disclaimer;
    private final List<TagFilter> facetTag;
    private final String recommendationBackgroundImage;
    private final List<SectionData> sections;
    private final String title;
    private final UpsellInfo upsellInfo;

    public TemplateDetail() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public TemplateDetail(String str, String str2, List<TagFilter> list, String str3, List<SectionData> list2, String str4, String str5, UpsellInfo upsellInfo) {
        this.bannerImage = str;
        this.title = str2;
        this.facetTag = list;
        this.description = str3;
        this.sections = list2;
        this.recommendationBackgroundImage = str4;
        this.disclaimer = str5;
        this.upsellInfo = upsellInfo;
    }

    public /* synthetic */ TemplateDetail(String str, String str2, List list, String str3, List list2, String str4, String str5, UpsellInfo upsellInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5, (i & 128) != 0 ? null : upsellInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateDetail copy$default(TemplateDetail templateDetail, String str, String str2, List list, String str3, List list2, String str4, String str5, UpsellInfo upsellInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateDetail.bannerImage;
        }
        if ((i & 2) != 0) {
            str2 = templateDetail.title;
        }
        if ((i & 4) != 0) {
            list = templateDetail.facetTag;
        }
        if ((i & 8) != 0) {
            str3 = templateDetail.description;
        }
        if ((i & 16) != 0) {
            list2 = templateDetail.sections;
        }
        if ((i & 32) != 0) {
            str4 = templateDetail.recommendationBackgroundImage;
        }
        if ((i & 64) != 0) {
            str5 = templateDetail.disclaimer;
        }
        if ((i & 128) != 0) {
            upsellInfo = templateDetail.upsellInfo;
        }
        String str6 = str5;
        UpsellInfo upsellInfo2 = upsellInfo;
        List list3 = list2;
        String str7 = str4;
        return templateDetail.copy(str, str2, list, str3, list3, str7, str6, upsellInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBannerImage() {
        return this.bannerImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<TagFilter> component3() {
        return this.facetTag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<SectionData> component5() {
        return this.sections;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRecommendationBackgroundImage() {
        return this.recommendationBackgroundImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final UpsellInfo getUpsellInfo() {
        return this.upsellInfo;
    }

    public final TemplateDetail copy(String bannerImage, String title, List<TagFilter> facetTag, String description, List<SectionData> sections, String recommendationBackgroundImage, String disclaimer, UpsellInfo upsellInfo) {
        return new TemplateDetail(bannerImage, title, facetTag, description, sections, recommendationBackgroundImage, disclaimer, upsellInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateDetail)) {
            return false;
        }
        TemplateDetail templateDetail = (TemplateDetail) other;
        return Intrinsics.areEqual(this.bannerImage, templateDetail.bannerImage) && Intrinsics.areEqual(this.title, templateDetail.title) && Intrinsics.areEqual(this.facetTag, templateDetail.facetTag) && Intrinsics.areEqual(this.description, templateDetail.description) && Intrinsics.areEqual(this.sections, templateDetail.sections) && Intrinsics.areEqual(this.recommendationBackgroundImage, templateDetail.recommendationBackgroundImage) && Intrinsics.areEqual(this.disclaimer, templateDetail.disclaimer) && Intrinsics.areEqual(this.upsellInfo, templateDetail.upsellInfo);
    }

    public final String getBannerImage() {
        return this.bannerImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final List<TagFilter> getFacetTag() {
        return this.facetTag;
    }

    public final String getRecommendationBackgroundImage() {
        return this.recommendationBackgroundImage;
    }

    public final List<SectionData> getSections() {
        return this.sections;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UpsellInfo getUpsellInfo() {
        return this.upsellInfo;
    }

    public int hashCode() {
        String str = this.bannerImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TagFilter> list = this.facetTag;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<SectionData> list2 = this.sections;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.recommendationBackgroundImage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disclaimer;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UpsellInfo upsellInfo = this.upsellInfo;
        return iHashCode7 + (upsellInfo != null ? upsellInfo.hashCode() : 0);
    }

    public String toString() {
        return "TemplateDetail(bannerImage=" + this.bannerImage + ", title=" + this.title + ", facetTag=" + this.facetTag + ", description=" + this.description + ", sections=" + this.sections + ", recommendationBackgroundImage=" + this.recommendationBackgroundImage + ", disclaimer=" + this.disclaimer + ", upsellInfo=" + this.upsellInfo + ")";
    }
}
