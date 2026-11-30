package com.disney.wdpro.facility.flex;

import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b7\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010E\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jæ\u0001\u0010I\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00162\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001e¨\u0006P"}, d2 = {"Lcom/disney/wdpro/facility/flex/ItemDTO;", "", "accessibility", "", "analytics", "Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "backgroundColor", "componentName", "contentType", "deeplinkCta", "Lcom/disney/wdpro/facility/flex/CtaDTO;", ResortConfigurationModel.MB_DESC_KEY, "Lcom/disney/wdpro/facility/flex/TextDTO;", "gif", "Lcom/disney/wdpro/facility/flex/ImageDTO;", "icon", "Lcom/disney/wdpro/facility/flex/IconDTO;", "iconColor", "image", "minAppVersion", "primaryCta", "showPlay", "", "subtitle", "templateId", "title", "style", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getAnalytics", "()Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;", "getBackgroundColor", "getComponentName", "getContentType", "getDeeplinkCta", "()Lcom/disney/wdpro/facility/flex/CtaDTO;", "getDescription", "()Lcom/disney/wdpro/facility/flex/TextDTO;", "getGif", "()Lcom/disney/wdpro/facility/flex/ImageDTO;", "getIcon", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getIconColor", "getImage", "getMinAppVersion", "getPrimaryCta", "getShowPlay", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSubtitle", "getTemplateId", "getTitle", "getStyle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/facility/flex/DynamicAnalyticsDTO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Lcom/disney/wdpro/facility/flex/TextDTO;Lcom/disney/wdpro/facility/flex/ImageDTO;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/ImageDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/Boolean;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;Lcom/disney/wdpro/facility/flex/TextDTO;Ljava/lang/String;)Lcom/disney/wdpro/facility/flex/ItemDTO;", "equals", "other", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ItemDTO {

    @Nullable
    private final String accessibility;

    @Nullable
    private final DynamicAnalyticsDTO analytics;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final CtaDTO deeplinkCta;

    @Nullable
    private final TextDTO description;

    @Nullable
    private final ImageDTO gif;

    @Nullable
    private final IconDTO icon;

    @Nullable
    private final String iconColor;

    @Nullable
    private final ImageDTO image;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final CtaDTO primaryCta;

    @Nullable
    private final Boolean showPlay;

    @Nullable
    private final String style;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final String templateId;

    @Nullable
    private final TextDTO title;

    public ItemDTO(@JsonProperty("accessibility") @Nullable String str, @JsonProperty("analytics") @Nullable DynamicAnalyticsDTO dynamicAnalyticsDTO, @JsonProperty("backgroundColor") @ColorDeserialize @Nullable String str2, @JsonProperty("componentName") @Nullable String str3, @JsonProperty("contentType") @Nullable String str4, @JsonProperty("deeplinkCta") @Nullable CtaDTO ctaDTO, @JsonProperty(ResortConfigurationModel.MB_DESC_KEY) @Nullable TextDTO textDTO, @JsonProperty("gif") @Nullable ImageDTO imageDTO, @JsonProperty("icon") @Nullable IconDTO iconDTO, @JsonProperty("iconColor") @ColorDeserialize @Nullable String str5, @JsonProperty("image") @Nullable ImageDTO imageDTO2, @JsonProperty("minAppVersion") @Nullable String str6, @JsonProperty("primaryCta") @Nullable CtaDTO ctaDTO2, @JsonProperty("showPlay") @Nullable Boolean bool, @JsonProperty("subtitle") @Nullable TextDTO textDTO2, @JsonProperty("templateId") @Nullable String str7, @JsonProperty("title") @Nullable TextDTO textDTO3, @JsonProperty("style") @Nullable String str8) {
        this.accessibility = str;
        this.analytics = dynamicAnalyticsDTO;
        this.backgroundColor = str2;
        this.componentName = str3;
        this.contentType = str4;
        this.deeplinkCta = ctaDTO;
        this.description = textDTO;
        this.gif = imageDTO;
        this.icon = iconDTO;
        this.iconColor = str5;
        this.image = imageDTO2;
        this.minAppVersion = str6;
        this.primaryCta = ctaDTO2;
        this.showPlay = bool;
        this.subtitle = textDTO2;
        this.templateId = str7;
        this.title = textDTO3;
        this.style = str8;
    }

    public static /* synthetic */ ItemDTO copy$default(ItemDTO itemDTO, String str, DynamicAnalyticsDTO dynamicAnalyticsDTO, String str2, String str3, String str4, CtaDTO ctaDTO, TextDTO textDTO, ImageDTO imageDTO, IconDTO iconDTO, String str5, ImageDTO imageDTO2, String str6, CtaDTO ctaDTO2, Boolean bool, TextDTO textDTO2, String str7, TextDTO textDTO3, String str8, int i, Object obj) {
        String str9;
        TextDTO textDTO4;
        String str10 = (i & 1) != 0 ? itemDTO.accessibility : str;
        DynamicAnalyticsDTO dynamicAnalyticsDTO2 = (i & 2) != 0 ? itemDTO.analytics : dynamicAnalyticsDTO;
        String str11 = (i & 4) != 0 ? itemDTO.backgroundColor : str2;
        String str12 = (i & 8) != 0 ? itemDTO.componentName : str3;
        String str13 = (i & 16) != 0 ? itemDTO.contentType : str4;
        CtaDTO ctaDTO3 = (i & 32) != 0 ? itemDTO.deeplinkCta : ctaDTO;
        TextDTO textDTO5 = (i & 64) != 0 ? itemDTO.description : textDTO;
        ImageDTO imageDTO3 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? itemDTO.gif : imageDTO;
        IconDTO iconDTO2 = (i & 256) != 0 ? itemDTO.icon : iconDTO;
        String str14 = (i & 512) != 0 ? itemDTO.iconColor : str5;
        ImageDTO imageDTO4 = (i & 1024) != 0 ? itemDTO.image : imageDTO2;
        String str15 = (i & 2048) != 0 ? itemDTO.minAppVersion : str6;
        CtaDTO ctaDTO4 = (i & 4096) != 0 ? itemDTO.primaryCta : ctaDTO2;
        Boolean bool2 = (i & 8192) != 0 ? itemDTO.showPlay : bool;
        String str16 = str10;
        TextDTO textDTO6 = (i & 16384) != 0 ? itemDTO.subtitle : textDTO2;
        String str17 = (i & 32768) != 0 ? itemDTO.templateId : str7;
        TextDTO textDTO7 = (i & 65536) != 0 ? itemDTO.title : textDTO3;
        if ((i & 131072) != 0) {
            textDTO4 = textDTO7;
            str9 = itemDTO.style;
        } else {
            str9 = str8;
            textDTO4 = textDTO7;
        }
        return itemDTO.copy(str16, dynamicAnalyticsDTO2, str11, str12, str13, ctaDTO3, textDTO5, imageDTO3, iconDTO2, str14, imageDTO4, str15, ctaDTO4, bool2, textDTO6, str17, textDTO4, str9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ImageDTO getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getShowPlay() {
        return this.showPlay;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextDTO getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CtaDTO getDeeplinkCta() {
        return this.deeplinkCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextDTO getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDTO getGif() {
        return this.gif;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final IconDTO getIcon() {
        return this.icon;
    }

    @NotNull
    public final ItemDTO copy(@JsonProperty("accessibility") @Nullable String accessibility, @JsonProperty("analytics") @Nullable DynamicAnalyticsDTO analytics, @JsonProperty("backgroundColor") @ColorDeserialize @Nullable String backgroundColor, @JsonProperty("componentName") @Nullable String componentName, @JsonProperty("contentType") @Nullable String contentType, @JsonProperty("deeplinkCta") @Nullable CtaDTO deeplinkCta, @JsonProperty(ResortConfigurationModel.MB_DESC_KEY) @Nullable TextDTO description, @JsonProperty("gif") @Nullable ImageDTO gif, @JsonProperty("icon") @Nullable IconDTO icon, @JsonProperty("iconColor") @ColorDeserialize @Nullable String iconColor, @JsonProperty("image") @Nullable ImageDTO image, @JsonProperty("minAppVersion") @Nullable String minAppVersion, @JsonProperty("primaryCta") @Nullable CtaDTO primaryCta, @JsonProperty("showPlay") @Nullable Boolean showPlay, @JsonProperty("subtitle") @Nullable TextDTO subtitle, @JsonProperty("templateId") @Nullable String templateId, @JsonProperty("title") @Nullable TextDTO title, @JsonProperty("style") @Nullable String style) {
        return new ItemDTO(accessibility, analytics, backgroundColor, componentName, contentType, deeplinkCta, description, gif, icon, iconColor, image, minAppVersion, primaryCta, showPlay, subtitle, templateId, title, style);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemDTO)) {
            return false;
        }
        ItemDTO itemDTO = (ItemDTO) other;
        return Intrinsics.areEqual(this.accessibility, itemDTO.accessibility) && Intrinsics.areEqual(this.analytics, itemDTO.analytics) && Intrinsics.areEqual(this.backgroundColor, itemDTO.backgroundColor) && Intrinsics.areEqual(this.componentName, itemDTO.componentName) && Intrinsics.areEqual(this.contentType, itemDTO.contentType) && Intrinsics.areEqual(this.deeplinkCta, itemDTO.deeplinkCta) && Intrinsics.areEqual(this.description, itemDTO.description) && Intrinsics.areEqual(this.gif, itemDTO.gif) && Intrinsics.areEqual(this.icon, itemDTO.icon) && Intrinsics.areEqual(this.iconColor, itemDTO.iconColor) && Intrinsics.areEqual(this.image, itemDTO.image) && Intrinsics.areEqual(this.minAppVersion, itemDTO.minAppVersion) && Intrinsics.areEqual(this.primaryCta, itemDTO.primaryCta) && Intrinsics.areEqual(this.showPlay, itemDTO.showPlay) && Intrinsics.areEqual(this.subtitle, itemDTO.subtitle) && Intrinsics.areEqual(this.templateId, itemDTO.templateId) && Intrinsics.areEqual(this.title, itemDTO.title) && Intrinsics.areEqual(this.style, itemDTO.style);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final DynamicAnalyticsDTO getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final CtaDTO getDeeplinkCta() {
        return this.deeplinkCta;
    }

    @Nullable
    public final TextDTO getDescription() {
        return this.description;
    }

    @Nullable
    public final ImageDTO getGif() {
        return this.gif;
    }

    @Nullable
    public final IconDTO getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getIconColor() {
        return this.iconColor;
    }

    @Nullable
    public final ImageDTO getImage() {
        return this.image;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final Boolean getShowPlay() {
        return this.showPlay;
    }

    @Nullable
    public final String getStyle() {
        return this.style;
    }

    @Nullable
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final TextDTO getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DynamicAnalyticsDTO dynamicAnalyticsDTO = this.analytics;
        int iHashCode2 = (iHashCode + (dynamicAnalyticsDTO == null ? 0 : dynamicAnalyticsDTO.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CtaDTO ctaDTO = this.deeplinkCta;
        int iHashCode6 = (iHashCode5 + (ctaDTO == null ? 0 : ctaDTO.hashCode())) * 31;
        TextDTO textDTO = this.description;
        int iHashCode7 = (iHashCode6 + (textDTO == null ? 0 : textDTO.hashCode())) * 31;
        ImageDTO imageDTO = this.gif;
        int iHashCode8 = (iHashCode7 + (imageDTO == null ? 0 : imageDTO.hashCode())) * 31;
        IconDTO iconDTO = this.icon;
        int iHashCode9 = (iHashCode8 + (iconDTO == null ? 0 : iconDTO.hashCode())) * 31;
        String str5 = this.iconColor;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ImageDTO imageDTO2 = this.image;
        int iHashCode11 = (iHashCode10 + (imageDTO2 == null ? 0 : imageDTO2.hashCode())) * 31;
        String str6 = this.minAppVersion;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        CtaDTO ctaDTO2 = this.primaryCta;
        int iHashCode13 = (iHashCode12 + (ctaDTO2 == null ? 0 : ctaDTO2.hashCode())) * 31;
        Boolean bool = this.showPlay;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        TextDTO textDTO2 = this.subtitle;
        int iHashCode15 = (iHashCode14 + (textDTO2 == null ? 0 : textDTO2.hashCode())) * 31;
        String str7 = this.templateId;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        TextDTO textDTO3 = this.title;
        int iHashCode17 = (iHashCode16 + (textDTO3 == null ? 0 : textDTO3.hashCode())) * 31;
        String str8 = this.style;
        return iHashCode17 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItemDTO(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", backgroundColor=" + this.backgroundColor + ", componentName=" + this.componentName + ", contentType=" + this.contentType + ", deeplinkCta=" + this.deeplinkCta + ", description=" + this.description + ", gif=" + this.gif + ", icon=" + this.icon + ", iconColor=" + this.iconColor + ", image=" + this.image + ", minAppVersion=" + this.minAppVersion + ", primaryCta=" + this.primaryCta + ", showPlay=" + this.showPlay + ", subtitle=" + this.subtitle + ", templateId=" + this.templateId + ", title=" + this.title + ", style=" + this.style + ")";
    }
}
