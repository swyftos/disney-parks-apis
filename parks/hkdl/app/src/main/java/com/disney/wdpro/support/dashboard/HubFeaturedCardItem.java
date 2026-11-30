package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÙ\u0001\b\u0007\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0003\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010K\u001a\u00020\u001aHÆ\u0003JÙ\u0001\u0010L\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0003\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020RHÖ\u0001J\t\u0010S\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u000207X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006T"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubFeaturedCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "title", "subtitle", "backgroundColorHex", "backgroundGradientColor1Hex", "backgroundGradientColor2Hex", "backgroundImage", APIConstants.JsonKeys.DESCRIPTION, "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "note", "noteBackgroundColorHex", "backgroundColor", "Lcom/disney/wdpro/support/flex/ColorUI;", UserApiClientImpl.PARAM_EPC_FEATURE_KEY, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getAnalyticsListValue", "getTitle", "getSubtitle", "getBackgroundColorHex", "getBackgroundGradientColor1Hex", "getBackgroundGradientColor2Hex", "getBackgroundImage", "getDescription", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getNote", "getNoteBackgroundColorHex", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HubFeaturedCardItem extends CardItem {
    public static final int $stable = 8;
    private final String analyticsListValue;
    private final ColorUI backgroundColor;
    private final String backgroundColorHex;
    private final String backgroundGradientColor1Hex;
    private final String backgroundGradientColor2Hex;
    private final String backgroundImage;
    private final CTA cta;
    private final Text description;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final Text note;
    private final String noteBackgroundColorHex;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final long updatedAt;

    @JsonCreator
    public HubFeaturedCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ HubFeaturedCardItem copy$default(HubFeaturedCardItem hubFeaturedCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, Text text3, String str4, String str5, String str6, String str7, Text text4, CTA cta, Text text5, String str8, ColorUI colorUI, CardItem.Feature feature, int i, Object obj) {
        CardItem.Feature feature2;
        ColorUI colorUI2;
        CardItem.Module module2 = (i & 1) != 0 ? hubFeaturedCardItem.moduleId : module;
        String str9 = (i & 2) != 0 ? hubFeaturedCardItem.dynamicModuleId : str;
        String str10 = (i & 4) != 0 ? hubFeaturedCardItem.sourceGroupId : str2;
        Text text6 = (i & 8) != 0 ? hubFeaturedCardItem.moduleName : text;
        long j2 = (i & 16) != 0 ? hubFeaturedCardItem.updatedAt : j;
        String str11 = (i & 32) != 0 ? hubFeaturedCardItem.analyticsListValue : str3;
        Text text7 = (i & 64) != 0 ? hubFeaturedCardItem.title : text2;
        Text text8 = (i & 128) != 0 ? hubFeaturedCardItem.subtitle : text3;
        String str12 = (i & 256) != 0 ? hubFeaturedCardItem.backgroundColorHex : str4;
        String str13 = (i & 512) != 0 ? hubFeaturedCardItem.backgroundGradientColor1Hex : str5;
        String str14 = (i & 1024) != 0 ? hubFeaturedCardItem.backgroundGradientColor2Hex : str6;
        String str15 = (i & 2048) != 0 ? hubFeaturedCardItem.backgroundImage : str7;
        Text text9 = (i & 4096) != 0 ? hubFeaturedCardItem.description : text4;
        CardItem.Module module3 = module2;
        CTA cta2 = (i & 8192) != 0 ? hubFeaturedCardItem.cta : cta;
        Text text10 = (i & 16384) != 0 ? hubFeaturedCardItem.note : text5;
        String str16 = (i & 32768) != 0 ? hubFeaturedCardItem.noteBackgroundColorHex : str8;
        ColorUI colorUI3 = (i & 65536) != 0 ? hubFeaturedCardItem.backgroundColor : colorUI;
        if ((i & 131072) != 0) {
            colorUI2 = colorUI3;
            feature2 = hubFeaturedCardItem.feature;
        } else {
            feature2 = feature;
            colorUI2 = colorUI3;
        }
        return hubFeaturedCardItem.copy(module3, str9, str10, text6, j2, str11, text7, text8, str12, str13, str14, str15, text9, cta2, text10, str16, colorUI2, feature2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundGradientColor1Hex() {
        return this.backgroundGradientColor1Hex;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBackgroundGradientColor2Hex() {
        return this.backgroundGradientColor2Hex;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Text getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getNoteBackgroundColorHex() {
        return this.noteBackgroundColorHex;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final HubFeaturedCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) CardItem.Module moduleId, @JsonProperty("dynamicModuleId") String dynamicModuleId, @JsonProperty("sourceGroupId") String sourceGroupId, @JsonProperty("moduleName") Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") String analyticsListValue, @JsonProperty("title") Text title, @JsonProperty("subtitle") Text subtitle, @JsonProperty("backgroundColorHex") String backgroundColorHex, @JsonProperty("backgroundGradientColor1Hex") String backgroundGradientColor1Hex, @JsonProperty("backgroundGradientColor2Hex") String backgroundGradientColor2Hex, @JsonProperty("backgroundImage") String backgroundImage, @JsonProperty(APIConstants.JsonKeys.DESCRIPTION) Text description, @JsonProperty("cta") CTA cta, @JsonProperty("note") Text note, @JsonProperty("noteBackgroundColorHex") String noteBackgroundColorHex, @JsonProperty("backgroundColor") ColorUI backgroundColor, @JsonProperty(UserApiClientImpl.PARAM_EPC_FEATURE_KEY) CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, UserApiClientImpl.PARAM_EPC_FEATURE_KEY);
        return new HubFeaturedCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, title, subtitle, backgroundColorHex, backgroundGradientColor1Hex, backgroundGradientColor2Hex, backgroundImage, description, cta, note, noteBackgroundColorHex, backgroundColor, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubFeaturedCardItem)) {
            return false;
        }
        HubFeaturedCardItem hubFeaturedCardItem = (HubFeaturedCardItem) other;
        return this.moduleId == hubFeaturedCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, hubFeaturedCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, hubFeaturedCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, hubFeaturedCardItem.moduleName) && this.updatedAt == hubFeaturedCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, hubFeaturedCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, hubFeaturedCardItem.title) && Intrinsics.areEqual(this.subtitle, hubFeaturedCardItem.subtitle) && Intrinsics.areEqual(this.backgroundColorHex, hubFeaturedCardItem.backgroundColorHex) && Intrinsics.areEqual(this.backgroundGradientColor1Hex, hubFeaturedCardItem.backgroundGradientColor1Hex) && Intrinsics.areEqual(this.backgroundGradientColor2Hex, hubFeaturedCardItem.backgroundGradientColor2Hex) && Intrinsics.areEqual(this.backgroundImage, hubFeaturedCardItem.backgroundImage) && Intrinsics.areEqual(this.description, hubFeaturedCardItem.description) && Intrinsics.areEqual(this.cta, hubFeaturedCardItem.cta) && Intrinsics.areEqual(this.note, hubFeaturedCardItem.note) && Intrinsics.areEqual(this.noteBackgroundColorHex, hubFeaturedCardItem.noteBackgroundColorHex) && Intrinsics.areEqual(this.backgroundColor, hubFeaturedCardItem.backgroundColor) && this.feature == hubFeaturedCardItem.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final String getBackgroundGradientColor1Hex() {
        return this.backgroundGradientColor1Hex;
    }

    public final String getBackgroundGradientColor2Hex() {
        return this.backgroundGradientColor2Hex;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final Text getDescription() {
        return this.description;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    public final Text getNote() {
        return this.note;
    }

    public final String getNoteBackgroundColorHex() {
        return this.noteBackgroundColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    public final Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        String str3 = this.backgroundColorHex;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundGradientColor1Hex;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundGradientColor2Hex;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroundImage;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Text text4 = this.description;
        int iHashCode11 = (iHashCode10 + (text4 == null ? 0 : text4.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode12 = (iHashCode11 + (cta == null ? 0 : cta.hashCode())) * 31;
        Text text5 = this.note;
        int iHashCode13 = (iHashCode12 + (text5 == null ? 0 : text5.hashCode())) * 31;
        String str7 = this.noteBackgroundColorHex;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ColorUI colorUI = this.backgroundColor;
        return ((iHashCode14 + (colorUI != null ? colorUI.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "HubFeaturedCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", subtitle=" + this.subtitle + ", backgroundColorHex=" + this.backgroundColorHex + ", backgroundGradientColor1Hex=" + this.backgroundGradientColor1Hex + ", backgroundGradientColor2Hex=" + this.backgroundGradientColor2Hex + ", backgroundImage=" + this.backgroundImage + ", description=" + this.description + ", cta=" + this.cta + ", note=" + this.note + ", noteBackgroundColorHex=" + this.noteBackgroundColorHex + ", backgroundColor=" + this.backgroundColor + ", feature=" + this.feature + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HubFeaturedCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) CardItem.Module module, @JsonProperty("dynamicModuleId") String str, @JsonProperty("sourceGroupId") String str2, @JsonProperty("moduleName") Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") String str3, @JsonProperty("title") Text text2, @JsonProperty("subtitle") Text text3, @JsonProperty("backgroundColorHex") String str4, @JsonProperty("backgroundGradientColor1Hex") String str5, @JsonProperty("backgroundGradientColor2Hex") String str6, @JsonProperty("backgroundImage") String str7, @JsonProperty(APIConstants.JsonKeys.DESCRIPTION) Text text4, @JsonProperty("cta") CTA cta, @JsonProperty("note") Text text5, @JsonProperty("noteBackgroundColorHex") String str8, @JsonProperty("backgroundColor") ColorUI colorUI, @JsonProperty(UserApiClientImpl.PARAM_EPC_FEATURE_KEY) CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, UserApiClientImpl.PARAM_EPC_FEATURE_KEY);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.title = text2;
        this.subtitle = text3;
        this.backgroundColorHex = str4;
        this.backgroundGradientColor1Hex = str5;
        this.backgroundGradientColor2Hex = str6;
        this.backgroundImage = str7;
        this.description = text4;
        this.cta = cta;
        this.note = text5;
        this.noteBackgroundColorHex = str8;
        this.backgroundColor = colorUI;
        this.feature = feature;
        this.templateType = CardItem.Template.HUB_FEATURED;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubFeaturedCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, Text text3, String str4, String str5, String str6, String str7, Text text4, CTA cta, Text text5, String str8, ColorUI colorUI, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_FEATURED : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : text3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : text4, (i & 8192) != 0 ? null : cta, (i & 16384) != 0 ? null : text5, (i & 32768) != 0 ? null : str8, (i & 65536) != 0 ? null : colorUI, (i & 131072) != 0 ? CardItem.Feature.HUB : feature);
    }
}
