package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0003\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b3\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b4\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b5\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b6\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b7\u0010\u001eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b8\u0010\u001eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b9\u0010\u001eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b:\u0010/R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b>\u0010/R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b?\u0010\u001eR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010G\u001a\u00020F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubFeaturedCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "", "dynamicModuleId", "sourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "", "updatedAt", "analyticsListValue", "title", "subtitle", "backgroundColorHex", "backgroundGradientColor1Hex", "backgroundGradientColor2Hex", "backgroundImage", "description", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "note", "noteBackgroundColorHex", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundColor", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "Ljava/lang/String;", "getDynamicModuleId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "J", "getUpdatedAt", "()J", "getAnalyticsListValue", "getTitle", "getSubtitle", "getBackgroundColorHex", "getBackgroundGradientColor1Hex", "getBackgroundGradientColor2Hex", "getBackgroundImage", "getDescription", "Lcom/disney/wdpro/support/dashboard/CTA;", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getNote", "getNoteBackgroundColorHex", "Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HubFeaturedCardItem extends CardItem {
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

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubFeaturedCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, Text text3, String str4, String str5, String str6, String str7, Text text4, CTA cta, Text text5, String str8, ColorUI colorUI, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_FEATURED : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : text3, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & C4Constants.DocumentFlags.EXISTS) != 0 ? null : text4, (i & 8192) != 0 ? null : cta, (i & 16384) != 0 ? null : text5, (i & 32768) != 0 ? null : str8, (i & 65536) != 0 ? null : colorUI, (i & 131072) != 0 ? CardItem.Feature.HUB : feature);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HubFeaturedCardItem(@JsonProperty("moduleId") CardItem.Module module, @JsonProperty("dynamicModuleId") String str, @JsonProperty("sourceGroupId") String str2, @JsonProperty("moduleName") Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") String str3, @JsonProperty("title") Text text2, @JsonProperty("subtitle") Text text3, @JsonProperty("backgroundColorHex") String str4, @JsonProperty("backgroundGradientColor1Hex") String str5, @JsonProperty("backgroundGradientColor2Hex") String str6, @JsonProperty("backgroundImage") String str7, @JsonProperty("description") Text text4, @JsonProperty("cta") CTA cta, @JsonProperty("note") Text text5, @JsonProperty("noteBackgroundColorHex") String str8, @JsonProperty("backgroundColor") ColorUI colorUI, @JsonProperty("feature") CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, "moduleId");
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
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
}
