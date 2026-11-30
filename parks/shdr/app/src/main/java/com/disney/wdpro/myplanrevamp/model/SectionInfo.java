package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010,\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J·\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020*2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b)\u0010+¨\u0006C"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/SectionInfo;", "Ljava/io/Serializable;", "planTemplate", "", "buttonCardTitle", "startColor", "endColor", "buttonCardBackgroundColorStyle", "Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;", "buttonCardBackgroundImage", "buttonCardImage", "buttonCardTag", "", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "tagColor", "tagBackgroundColor", "itemsNumber", "itemsNumberIcon", "theme", "Lcom/disney/wdpro/myplanrevamp/model/FontTheme;", "colorValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/FontTheme;Ljava/lang/String;)V", "getPlanTemplate", "()Ljava/lang/String;", "getButtonCardTitle", "getStartColor", "getEndColor", "getButtonCardBackgroundColorStyle", "()Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;", "getButtonCardBackgroundImage", "getButtonCardImage", "getButtonCardTag", "()Ljava/util/List;", "getTagColor", "getTagBackgroundColor", "getItemsNumber", "getItemsNumberIcon", "getTheme", "()Lcom/disney/wdpro/myplanrevamp/model/FontTheme;", "getColorValue", "isDarkTheme", "", "()Z", "containsId", "urlFriendlyId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SectionInfo implements Serializable {
    private final ColorOrientation buttonCardBackgroundColorStyle;
    private final String buttonCardBackgroundImage;
    private final String buttonCardImage;
    private final List<TagFilter> buttonCardTag;
    private final String buttonCardTitle;
    private final String colorValue;

    @SerializedName("buttonCardBackgroundColor2")
    private final String endColor;
    private final String itemsNumber;
    private final String itemsNumberIcon;
    private final String planTemplate;

    @SerializedName("buttonCardBackgroundColor1")
    private final String startColor;
    private final String tagBackgroundColor;
    private final String tagColor;
    private final FontTheme theme;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FontTheme.values().length];
            try {
                iArr[FontTheme.Dark.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SectionInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public SectionInfo(String str, String str2, String str3, String str4, ColorOrientation colorOrientation, String str5, String str6, List<TagFilter> list, String str7, String str8, String str9, String str10, FontTheme fontTheme, String str11) {
        this.planTemplate = str;
        this.buttonCardTitle = str2;
        this.startColor = str3;
        this.endColor = str4;
        this.buttonCardBackgroundColorStyle = colorOrientation;
        this.buttonCardBackgroundImage = str5;
        this.buttonCardImage = str6;
        this.buttonCardTag = list;
        this.tagColor = str7;
        this.tagBackgroundColor = str8;
        this.itemsNumber = str9;
        this.itemsNumberIcon = str10;
        this.theme = fontTheme;
        this.colorValue = str11;
    }

    public /* synthetic */ SectionInfo(String str, String str2, String str3, String str4, ColorOrientation colorOrientation, String str5, String str6, List list, String str7, String str8, String str9, String str10, FontTheme fontTheme, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : colorOrientation, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : fontTheme, (i & 8192) != 0 ? null : str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanTemplate() {
        return this.planTemplate;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTagBackgroundColor() {
        return this.tagBackgroundColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getItemsNumber() {
        return this.itemsNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getItemsNumberIcon() {
        return this.itemsNumberIcon;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FontTheme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getColorValue() {
        return this.colorValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonCardTitle() {
        return this.buttonCardTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartColor() {
        return this.startColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndColor() {
        return this.endColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ColorOrientation getButtonCardBackgroundColorStyle() {
        return this.buttonCardBackgroundColorStyle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButtonCardBackgroundImage() {
        return this.buttonCardBackgroundImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getButtonCardImage() {
        return this.buttonCardImage;
    }

    public final List<TagFilter> component8() {
        return this.buttonCardTag;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTagColor() {
        return this.tagColor;
    }

    public final boolean containsId(String urlFriendlyId) {
        ArrayList arrayList;
        if (urlFriendlyId != null && urlFriendlyId.length() != 0) {
            List<TagFilter> list = this.buttonCardTag;
            if (list != null) {
                List<TagFilter> list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    String urlFriendlyId2 = ((TagFilter) it.next()).getUrlFriendlyId();
                    if (urlFriendlyId2 == null) {
                        urlFriendlyId2 = "";
                    }
                    arrayList.add(urlFriendlyId2);
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                return arrayList.contains(urlFriendlyId);
            }
        }
        return false;
    }

    public final SectionInfo copy(String planTemplate, String buttonCardTitle, String startColor, String endColor, ColorOrientation buttonCardBackgroundColorStyle, String buttonCardBackgroundImage, String buttonCardImage, List<TagFilter> buttonCardTag, String tagColor, String tagBackgroundColor, String itemsNumber, String itemsNumberIcon, FontTheme theme, String colorValue) {
        return new SectionInfo(planTemplate, buttonCardTitle, startColor, endColor, buttonCardBackgroundColorStyle, buttonCardBackgroundImage, buttonCardImage, buttonCardTag, tagColor, tagBackgroundColor, itemsNumber, itemsNumberIcon, theme, colorValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionInfo)) {
            return false;
        }
        SectionInfo sectionInfo = (SectionInfo) other;
        return Intrinsics.areEqual(this.planTemplate, sectionInfo.planTemplate) && Intrinsics.areEqual(this.buttonCardTitle, sectionInfo.buttonCardTitle) && Intrinsics.areEqual(this.startColor, sectionInfo.startColor) && Intrinsics.areEqual(this.endColor, sectionInfo.endColor) && this.buttonCardBackgroundColorStyle == sectionInfo.buttonCardBackgroundColorStyle && Intrinsics.areEqual(this.buttonCardBackgroundImage, sectionInfo.buttonCardBackgroundImage) && Intrinsics.areEqual(this.buttonCardImage, sectionInfo.buttonCardImage) && Intrinsics.areEqual(this.buttonCardTag, sectionInfo.buttonCardTag) && Intrinsics.areEqual(this.tagColor, sectionInfo.tagColor) && Intrinsics.areEqual(this.tagBackgroundColor, sectionInfo.tagBackgroundColor) && Intrinsics.areEqual(this.itemsNumber, sectionInfo.itemsNumber) && Intrinsics.areEqual(this.itemsNumberIcon, sectionInfo.itemsNumberIcon) && this.theme == sectionInfo.theme && Intrinsics.areEqual(this.colorValue, sectionInfo.colorValue);
    }

    public final ColorOrientation getButtonCardBackgroundColorStyle() {
        return this.buttonCardBackgroundColorStyle;
    }

    public final String getButtonCardBackgroundImage() {
        return this.buttonCardBackgroundImage;
    }

    public final String getButtonCardImage() {
        return this.buttonCardImage;
    }

    public final List<TagFilter> getButtonCardTag() {
        return this.buttonCardTag;
    }

    public final String getButtonCardTitle() {
        return this.buttonCardTitle;
    }

    public final String getColorValue() {
        return this.colorValue;
    }

    public final String getEndColor() {
        return this.endColor;
    }

    public final String getItemsNumber() {
        return this.itemsNumber;
    }

    public final String getItemsNumberIcon() {
        return this.itemsNumberIcon;
    }

    public final String getPlanTemplate() {
        return this.planTemplate;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public final String getTagBackgroundColor() {
        return this.tagBackgroundColor;
    }

    public final String getTagColor() {
        return this.tagColor;
    }

    public final FontTheme getTheme() {
        return this.theme;
    }

    public int hashCode() {
        String str = this.planTemplate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonCardTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.startColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ColorOrientation colorOrientation = this.buttonCardBackgroundColorStyle;
        int iHashCode5 = (iHashCode4 + (colorOrientation == null ? 0 : colorOrientation.hashCode())) * 31;
        String str5 = this.buttonCardBackgroundImage;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonCardImage;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<TagFilter> list = this.buttonCardTag;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str7 = this.tagColor;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.tagBackgroundColor;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.itemsNumber;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.itemsNumberIcon;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        FontTheme fontTheme = this.theme;
        int iHashCode13 = (iHashCode12 + (fontTheme == null ? 0 : fontTheme.hashCode())) * 31;
        String str11 = this.colorValue;
        return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
    }

    public final boolean isDarkTheme() {
        FontTheme fontTheme = this.theme;
        return (fontTheme == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fontTheme.ordinal()]) == 1;
    }

    public String toString() {
        return "SectionInfo(planTemplate=" + this.planTemplate + ", buttonCardTitle=" + this.buttonCardTitle + ", startColor=" + this.startColor + ", endColor=" + this.endColor + ", buttonCardBackgroundColorStyle=" + this.buttonCardBackgroundColorStyle + ", buttonCardBackgroundImage=" + this.buttonCardBackgroundImage + ", buttonCardImage=" + this.buttonCardImage + ", buttonCardTag=" + this.buttonCardTag + ", tagColor=" + this.tagColor + ", tagBackgroundColor=" + this.tagBackgroundColor + ", itemsNumber=" + this.itemsNumber + ", itemsNumberIcon=" + this.itemsNumberIcon + ", theme=" + this.theme + ", colorValue=" + this.colorValue + ")";
    }
}
