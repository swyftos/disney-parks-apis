package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0003J\u0093\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/disney/wdpro/facilityui/model/SearchFacilityInfo;", "Ljava/io/Serializable;", "id", "", "title", "category", "subCategory", "description", "mediaUrl", "mediaUrlAlt", "url", "infoId", "jumpUrl", "tag", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getCategory", "getSubCategory", "getDescription", "getMediaUrl", "getMediaUrlAlt", "getUrl", "getInfoId", "getJumpUrl", "getTag", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SearchFacilityInfo implements Serializable {
    private final String category;
    private final String description;
    private final String id;
    private final String infoId;
    private final String jumpUrl;
    private final String mediaUrl;
    private final String mediaUrlAlt;
    private final String subCategory;
    private final List<String> tag;
    private final String title;
    private final String url;

    public SearchFacilityInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List<String> list) {
        this.id = str;
        this.title = str2;
        this.category = str3;
        this.subCategory = str4;
        this.description = str5;
        this.mediaUrl = str6;
        this.mediaUrlAlt = str7;
        this.url = str8;
        this.infoId = str9;
        this.jumpUrl = str10;
        this.tag = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchFacilityInfo copy$default(SearchFacilityInfo searchFacilityInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchFacilityInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = searchFacilityInfo.title;
        }
        if ((i & 4) != 0) {
            str3 = searchFacilityInfo.category;
        }
        if ((i & 8) != 0) {
            str4 = searchFacilityInfo.subCategory;
        }
        if ((i & 16) != 0) {
            str5 = searchFacilityInfo.description;
        }
        if ((i & 32) != 0) {
            str6 = searchFacilityInfo.mediaUrl;
        }
        if ((i & 64) != 0) {
            str7 = searchFacilityInfo.mediaUrlAlt;
        }
        if ((i & 128) != 0) {
            str8 = searchFacilityInfo.url;
        }
        if ((i & 256) != 0) {
            str9 = searchFacilityInfo.infoId;
        }
        if ((i & 512) != 0) {
            str10 = searchFacilityInfo.jumpUrl;
        }
        if ((i & 1024) != 0) {
            list = searchFacilityInfo.tag;
        }
        String str11 = str10;
        List list2 = list;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return searchFacilityInfo.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<String> component11() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubCategory() {
        return this.subCategory;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMediaUrlAlt() {
        return this.mediaUrlAlt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInfoId() {
        return this.infoId;
    }

    public final SearchFacilityInfo copy(String id, String title, String category, String subCategory, String description, String mediaUrl, String mediaUrlAlt, String url, String infoId, String jumpUrl, List<String> tag) {
        return new SearchFacilityInfo(id, title, category, subCategory, description, mediaUrl, mediaUrlAlt, url, infoId, jumpUrl, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFacilityInfo)) {
            return false;
        }
        SearchFacilityInfo searchFacilityInfo = (SearchFacilityInfo) other;
        return Intrinsics.areEqual(this.id, searchFacilityInfo.id) && Intrinsics.areEqual(this.title, searchFacilityInfo.title) && Intrinsics.areEqual(this.category, searchFacilityInfo.category) && Intrinsics.areEqual(this.subCategory, searchFacilityInfo.subCategory) && Intrinsics.areEqual(this.description, searchFacilityInfo.description) && Intrinsics.areEqual(this.mediaUrl, searchFacilityInfo.mediaUrl) && Intrinsics.areEqual(this.mediaUrlAlt, searchFacilityInfo.mediaUrlAlt) && Intrinsics.areEqual(this.url, searchFacilityInfo.url) && Intrinsics.areEqual(this.infoId, searchFacilityInfo.infoId) && Intrinsics.areEqual(this.jumpUrl, searchFacilityInfo.jumpUrl) && Intrinsics.areEqual(this.tag, searchFacilityInfo.tag);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInfoId() {
        return this.infoId;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    public final String getMediaUrlAlt() {
        return this.mediaUrlAlt;
    }

    public final String getSubCategory() {
        return this.subCategory;
    }

    public final List<String> getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subCategory;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mediaUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mediaUrlAlt;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.url;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.infoId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.jumpUrl;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<String> list = this.tag;
        return iHashCode10 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SearchFacilityInfo(id=" + this.id + ", title=" + this.title + ", category=" + this.category + ", subCategory=" + this.subCategory + ", description=" + this.description + ", mediaUrl=" + this.mediaUrl + ", mediaUrlAlt=" + this.mediaUrlAlt + ", url=" + this.url + ", infoId=" + this.infoId + ", jumpUrl=" + this.jumpUrl + ", tag=" + this.tag + ")";
    }
}
