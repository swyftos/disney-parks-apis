package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bR\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\u0011\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÕ\u0001\u0010d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010hHÖ\u0003J\t\u0010i\u001a\u00020jHÖ\u0001J\t\u0010k\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00105\"\u0004\b9\u00107R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u0010!R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010!R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R\u0013\u0010B\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bC\u0010\u001fR\u0019\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\bE\u00105R\u0019\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00108F¢\u0006\u0006\u001a\u0004\bG\u00105R\u0013\u0010H\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bI\u0010\u001fR\u0013\u0010J\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bK\u0010\u001fR\u0013\u0010L\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bM\u0010\u001fR\u0013\u0010N\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bO\u0010\u001fR\u0013\u0010P\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\bQ\u0010\u001fR\u0013\u0010R\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bS\u0010/¨\u0006l"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/TemplateInfo;", "Ljava/io/Serializable;", "fontTheme", "Lcom/disney/wdpro/myplanrevamp/model/FontTheme;", "title", "", "fontStyleColorValue", "ctaName", "ctaIcon", "filterColor", "backgroundColor1", "backgroundColor2", "backgroundColorStyle", "Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;", UIProperty.backgroundImage, "sections", "", "Lcom/disney/wdpro/myplanrevamp/model/SectionInfo;", "tagFilter", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "tagColor", "tagBackgroundColor", "filterResetButton", "filterDoneButton", "<init>", "(Lcom/disney/wdpro/myplanrevamp/model/FontTheme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFontTheme", "()Lcom/disney/wdpro/myplanrevamp/model/FontTheme;", "setFontTheme", "(Lcom/disney/wdpro/myplanrevamp/model/FontTheme;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getFontStyleColorValue", "setFontStyleColorValue", "getCtaName", "setCtaName", "getCtaIcon", "setCtaIcon", "getFilterColor", "setFilterColor", "getBackgroundColor1", "setBackgroundColor1", "getBackgroundColor2", "setBackgroundColor2", "getBackgroundColorStyle", "()Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;", "setBackgroundColorStyle", "(Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;)V", "getBackgroundImage", "setBackgroundImage", "getSections", "()Ljava/util/List;", "setSections", "(Ljava/util/List;)V", "getTagFilter", "setTagFilter", "getTagColor", "setTagColor", "getTagBackgroundColor", "setTagBackgroundColor", "getFilterResetButton", "setFilterResetButton", "getFilterDoneButton", "setFilterDoneButton", "pageTitleText", "getPageTitleText", "templateList", "getTemplateList", "filterTags", "getFilterTags", "filterPageTitle", "getFilterPageTitle", "filterIcon", "getFilterIcon", "pageBgImageUrl", "getPageBgImageUrl", "pageStartColor", "getPageStartColor", "pageEndColor", "getPageEndColor", "pageBgColorStyle", "getPageBgColorStyle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TemplateInfo implements Serializable {
    private String backgroundColor1;
    private String backgroundColor2;
    private ColorOrientation backgroundColorStyle;
    private String backgroundImage;
    private String ctaIcon;
    private String ctaName;
    private String filterColor;
    private String filterDoneButton;
    private String filterResetButton;
    private String fontStyleColorValue;
    private FontTheme fontTheme;
    private List<SectionInfo> sections;
    private String tagBackgroundColor;
    private String tagColor;
    private List<TagFilter> tagFilter;
    private String title;

    public TemplateInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    public TemplateInfo(FontTheme fontTheme, String str, String str2, String str3, String str4, String str5, String str6, String str7, ColorOrientation colorOrientation, String str8, List<SectionInfo> list, List<TagFilter> list2, String str9, String str10, String str11, String str12) {
        this.fontTheme = fontTheme;
        this.title = str;
        this.fontStyleColorValue = str2;
        this.ctaName = str3;
        this.ctaIcon = str4;
        this.filterColor = str5;
        this.backgroundColor1 = str6;
        this.backgroundColor2 = str7;
        this.backgroundColorStyle = colorOrientation;
        this.backgroundImage = str8;
        this.sections = list;
        this.tagFilter = list2;
        this.tagColor = str9;
        this.tagBackgroundColor = str10;
        this.filterResetButton = str11;
        this.filterDoneButton = str12;
    }

    public /* synthetic */ TemplateInfo(FontTheme fontTheme, String str, String str2, String str3, String str4, String str5, String str6, String str7, ColorOrientation colorOrientation, String str8, List list, List list2, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fontTheme, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : colorOrientation, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : list, (i & 2048) != 0 ? null : list2, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : str10, (i & 16384) != 0 ? null : str11, (i & 32768) != 0 ? null : str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FontTheme getFontTheme() {
        return this.fontTheme;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final List<SectionInfo> component11() {
        return this.sections;
    }

    public final List<TagFilter> component12() {
        return this.tagFilter;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTagColor() {
        return this.tagColor;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTagBackgroundColor() {
        return this.tagBackgroundColor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFilterResetButton() {
        return this.filterResetButton;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getFilterDoneButton() {
        return this.filterDoneButton;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFontStyleColorValue() {
        return this.fontStyleColorValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCtaName() {
        return this.ctaName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCtaIcon() {
        return this.ctaIcon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFilterColor() {
        return this.filterColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundColor1() {
        return this.backgroundColor1;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundColor2() {
        return this.backgroundColor2;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ColorOrientation getBackgroundColorStyle() {
        return this.backgroundColorStyle;
    }

    public final TemplateInfo copy(FontTheme fontTheme, String title, String fontStyleColorValue, String ctaName, String ctaIcon, String filterColor, String backgroundColor1, String backgroundColor2, ColorOrientation backgroundColorStyle, String backgroundImage, List<SectionInfo> sections, List<TagFilter> tagFilter, String tagColor, String tagBackgroundColor, String filterResetButton, String filterDoneButton) {
        return new TemplateInfo(fontTheme, title, fontStyleColorValue, ctaName, ctaIcon, filterColor, backgroundColor1, backgroundColor2, backgroundColorStyle, backgroundImage, sections, tagFilter, tagColor, tagBackgroundColor, filterResetButton, filterDoneButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateInfo)) {
            return false;
        }
        TemplateInfo templateInfo = (TemplateInfo) other;
        return this.fontTheme == templateInfo.fontTheme && Intrinsics.areEqual(this.title, templateInfo.title) && Intrinsics.areEqual(this.fontStyleColorValue, templateInfo.fontStyleColorValue) && Intrinsics.areEqual(this.ctaName, templateInfo.ctaName) && Intrinsics.areEqual(this.ctaIcon, templateInfo.ctaIcon) && Intrinsics.areEqual(this.filterColor, templateInfo.filterColor) && Intrinsics.areEqual(this.backgroundColor1, templateInfo.backgroundColor1) && Intrinsics.areEqual(this.backgroundColor2, templateInfo.backgroundColor2) && this.backgroundColorStyle == templateInfo.backgroundColorStyle && Intrinsics.areEqual(this.backgroundImage, templateInfo.backgroundImage) && Intrinsics.areEqual(this.sections, templateInfo.sections) && Intrinsics.areEqual(this.tagFilter, templateInfo.tagFilter) && Intrinsics.areEqual(this.tagColor, templateInfo.tagColor) && Intrinsics.areEqual(this.tagBackgroundColor, templateInfo.tagBackgroundColor) && Intrinsics.areEqual(this.filterResetButton, templateInfo.filterResetButton) && Intrinsics.areEqual(this.filterDoneButton, templateInfo.filterDoneButton);
    }

    public final String getBackgroundColor1() {
        return this.backgroundColor1;
    }

    public final String getBackgroundColor2() {
        return this.backgroundColor2;
    }

    public final ColorOrientation getBackgroundColorStyle() {
        return this.backgroundColorStyle;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getCtaIcon() {
        return this.ctaIcon;
    }

    public final String getCtaName() {
        return this.ctaName;
    }

    public final String getFilterColor() {
        return this.filterColor;
    }

    public final String getFilterDoneButton() {
        return this.filterDoneButton;
    }

    public final String getFilterIcon() {
        return this.ctaIcon;
    }

    public final String getFilterPageTitle() {
        return this.ctaName;
    }

    public final String getFilterResetButton() {
        return this.filterResetButton;
    }

    public final List<TagFilter> getFilterTags() {
        return this.tagFilter;
    }

    public final String getFontStyleColorValue() {
        return this.fontStyleColorValue;
    }

    public final FontTheme getFontTheme() {
        return this.fontTheme;
    }

    public final ColorOrientation getPageBgColorStyle() {
        return this.backgroundColorStyle;
    }

    public final String getPageBgImageUrl() {
        return this.backgroundImage;
    }

    public final String getPageEndColor() {
        return this.backgroundColor2;
    }

    public final String getPageStartColor() {
        return this.backgroundColor1;
    }

    public final String getPageTitleText() {
        return this.title;
    }

    public final List<SectionInfo> getSections() {
        return this.sections;
    }

    public final String getTagBackgroundColor() {
        return this.tagBackgroundColor;
    }

    public final String getTagColor() {
        return this.tagColor;
    }

    public final List<TagFilter> getTagFilter() {
        return this.tagFilter;
    }

    public final List<SectionInfo> getTemplateList() {
        return this.sections;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        FontTheme fontTheme = this.fontTheme;
        int iHashCode = (fontTheme == null ? 0 : fontTheme.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fontStyleColorValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaIcon;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.filterColor;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroundColor1;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.backgroundColor2;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ColorOrientation colorOrientation = this.backgroundColorStyle;
        int iHashCode9 = (iHashCode8 + (colorOrientation == null ? 0 : colorOrientation.hashCode())) * 31;
        String str8 = this.backgroundImage;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        List<SectionInfo> list = this.sections;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List<TagFilter> list2 = this.tagFilter;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str9 = this.tagColor;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.tagBackgroundColor;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.filterResetButton;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.filterDoneButton;
        return iHashCode15 + (str12 != null ? str12.hashCode() : 0);
    }

    public final void setBackgroundColor1(String str) {
        this.backgroundColor1 = str;
    }

    public final void setBackgroundColor2(String str) {
        this.backgroundColor2 = str;
    }

    public final void setBackgroundColorStyle(ColorOrientation colorOrientation) {
        this.backgroundColorStyle = colorOrientation;
    }

    public final void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public final void setCtaIcon(String str) {
        this.ctaIcon = str;
    }

    public final void setCtaName(String str) {
        this.ctaName = str;
    }

    public final void setFilterColor(String str) {
        this.filterColor = str;
    }

    public final void setFilterDoneButton(String str) {
        this.filterDoneButton = str;
    }

    public final void setFilterResetButton(String str) {
        this.filterResetButton = str;
    }

    public final void setFontStyleColorValue(String str) {
        this.fontStyleColorValue = str;
    }

    public final void setFontTheme(FontTheme fontTheme) {
        this.fontTheme = fontTheme;
    }

    public final void setSections(List<SectionInfo> list) {
        this.sections = list;
    }

    public final void setTagBackgroundColor(String str) {
        this.tagBackgroundColor = str;
    }

    public final void setTagColor(String str) {
        this.tagColor = str;
    }

    public final void setTagFilter(List<TagFilter> list) {
        this.tagFilter = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "TemplateInfo(fontTheme=" + this.fontTheme + ", title=" + this.title + ", fontStyleColorValue=" + this.fontStyleColorValue + ", ctaName=" + this.ctaName + ", ctaIcon=" + this.ctaIcon + ", filterColor=" + this.filterColor + ", backgroundColor1=" + this.backgroundColor1 + ", backgroundColor2=" + this.backgroundColor2 + ", backgroundColorStyle=" + this.backgroundColorStyle + ", backgroundImage=" + this.backgroundImage + ", sections=" + this.sections + ", tagFilter=" + this.tagFilter + ", tagColor=" + this.tagColor + ", tagBackgroundColor=" + this.tagBackgroundColor + ", filterResetButton=" + this.filterResetButton + ", filterDoneButton=" + this.filterDoneButton + ")";
    }
}
