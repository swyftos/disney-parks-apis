package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J{\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FinderConfiguration;", "Ljava/io/Serializable;", "tagBorderGradientColors", "", "", "tagTitle", "tagTextColor", "myPlanTabListEmptyImage", "myPlanTabListEmptyText", "myPlanPinIcon", "mapListDragHintText", "mapListAAPDescriptionText", "mapListRecommendFilterText", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTagBorderGradientColors", "()Ljava/util/List;", "getTagTitle", "()Ljava/lang/String;", "getTagTextColor", "getMyPlanTabListEmptyImage", "getMyPlanTabListEmptyText", "getMyPlanPinIcon", "getMapListDragHintText", "getMapListAAPDescriptionText", "getMapListRecommendFilterText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinderConfiguration implements Serializable {
    private final String mapListAAPDescriptionText;
    private final String mapListDragHintText;
    private final String mapListRecommendFilterText;
    private final String myPlanPinIcon;
    private final String myPlanTabListEmptyImage;
    private final String myPlanTabListEmptyText;
    private final List<String> tagBorderGradientColors;
    private final String tagTextColor;
    private final String tagTitle;

    public FinderConfiguration() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public FinderConfiguration(List<String> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.tagBorderGradientColors = list;
        this.tagTitle = str;
        this.tagTextColor = str2;
        this.myPlanTabListEmptyImage = str3;
        this.myPlanTabListEmptyText = str4;
        this.myPlanPinIcon = str5;
        this.mapListDragHintText = str6;
        this.mapListAAPDescriptionText = str7;
        this.mapListRecommendFilterText = str8;
    }

    public /* synthetic */ FinderConfiguration(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinderConfiguration copy$default(FinderConfiguration finderConfiguration, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            list = finderConfiguration.tagBorderGradientColors;
        }
        if ((i & 2) != 0) {
            str = finderConfiguration.tagTitle;
        }
        if ((i & 4) != 0) {
            str2 = finderConfiguration.tagTextColor;
        }
        if ((i & 8) != 0) {
            str3 = finderConfiguration.myPlanTabListEmptyImage;
        }
        if ((i & 16) != 0) {
            str4 = finderConfiguration.myPlanTabListEmptyText;
        }
        if ((i & 32) != 0) {
            str5 = finderConfiguration.myPlanPinIcon;
        }
        if ((i & 64) != 0) {
            str6 = finderConfiguration.mapListDragHintText;
        }
        if ((i & 128) != 0) {
            str7 = finderConfiguration.mapListAAPDescriptionText;
        }
        if ((i & 256) != 0) {
            str8 = finderConfiguration.mapListRecommendFilterText;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        String str14 = str2;
        return finderConfiguration.copy(list, str, str14, str3, str13, str11, str12, str9, str10);
    }

    public final List<String> component1() {
        return this.tagBorderGradientColors;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTagTitle() {
        return this.tagTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTagTextColor() {
        return this.tagTextColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMyPlanTabListEmptyImage() {
        return this.myPlanTabListEmptyImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMyPlanTabListEmptyText() {
        return this.myPlanTabListEmptyText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMyPlanPinIcon() {
        return this.myPlanPinIcon;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMapListDragHintText() {
        return this.mapListDragHintText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMapListAAPDescriptionText() {
        return this.mapListAAPDescriptionText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMapListRecommendFilterText() {
        return this.mapListRecommendFilterText;
    }

    public final FinderConfiguration copy(List<String> tagBorderGradientColors, String tagTitle, String tagTextColor, String myPlanTabListEmptyImage, String myPlanTabListEmptyText, String myPlanPinIcon, String mapListDragHintText, String mapListAAPDescriptionText, String mapListRecommendFilterText) {
        return new FinderConfiguration(tagBorderGradientColors, tagTitle, tagTextColor, myPlanTabListEmptyImage, myPlanTabListEmptyText, myPlanPinIcon, mapListDragHintText, mapListAAPDescriptionText, mapListRecommendFilterText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderConfiguration)) {
            return false;
        }
        FinderConfiguration finderConfiguration = (FinderConfiguration) other;
        return Intrinsics.areEqual(this.tagBorderGradientColors, finderConfiguration.tagBorderGradientColors) && Intrinsics.areEqual(this.tagTitle, finderConfiguration.tagTitle) && Intrinsics.areEqual(this.tagTextColor, finderConfiguration.tagTextColor) && Intrinsics.areEqual(this.myPlanTabListEmptyImage, finderConfiguration.myPlanTabListEmptyImage) && Intrinsics.areEqual(this.myPlanTabListEmptyText, finderConfiguration.myPlanTabListEmptyText) && Intrinsics.areEqual(this.myPlanPinIcon, finderConfiguration.myPlanPinIcon) && Intrinsics.areEqual(this.mapListDragHintText, finderConfiguration.mapListDragHintText) && Intrinsics.areEqual(this.mapListAAPDescriptionText, finderConfiguration.mapListAAPDescriptionText) && Intrinsics.areEqual(this.mapListRecommendFilterText, finderConfiguration.mapListRecommendFilterText);
    }

    public final String getMapListAAPDescriptionText() {
        return this.mapListAAPDescriptionText;
    }

    public final String getMapListDragHintText() {
        return this.mapListDragHintText;
    }

    public final String getMapListRecommendFilterText() {
        return this.mapListRecommendFilterText;
    }

    public final String getMyPlanPinIcon() {
        return this.myPlanPinIcon;
    }

    public final String getMyPlanTabListEmptyImage() {
        return this.myPlanTabListEmptyImage;
    }

    public final String getMyPlanTabListEmptyText() {
        return this.myPlanTabListEmptyText;
    }

    public final List<String> getTagBorderGradientColors() {
        return this.tagBorderGradientColors;
    }

    public final String getTagTextColor() {
        return this.tagTextColor;
    }

    public final String getTagTitle() {
        return this.tagTitle;
    }

    public int hashCode() {
        List<String> list = this.tagBorderGradientColors;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.tagTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tagTextColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.myPlanTabListEmptyImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.myPlanTabListEmptyText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.myPlanPinIcon;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mapListDragHintText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mapListAAPDescriptionText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mapListRecommendFilterText;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "FinderConfiguration(tagBorderGradientColors=" + this.tagBorderGradientColors + ", tagTitle=" + this.tagTitle + ", tagTextColor=" + this.tagTextColor + ", myPlanTabListEmptyImage=" + this.myPlanTabListEmptyImage + ", myPlanTabListEmptyText=" + this.myPlanTabListEmptyText + ", myPlanPinIcon=" + this.myPlanPinIcon + ", mapListDragHintText=" + this.mapListDragHintText + ", mapListAAPDescriptionText=" + this.mapListAAPDescriptionText + ", mapListRecommendFilterText=" + this.mapListRecommendFilterText + ")";
    }
}
