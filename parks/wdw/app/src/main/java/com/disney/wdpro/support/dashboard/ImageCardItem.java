package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\b\b\u0003\u0010\u000b\u001a\u00020\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104H\u0096\u0002J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00109\u001a\u00020\nHÆ\u0003J\t\u0010:\u001a\u00020\fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010@\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0096\u0001\u0010A\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010BJ\t\u0010C\u001a\u00020\u0011HÖ\u0001J\t\u0010D\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006E"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ImageCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundColor", "", "backgroundColorHex", "height", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/support/dashboard/CTA;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getAnalyticsListValue", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBackgroundColorHex", "getHeight", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "equals", "", "other", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/support/dashboard/CTA;)Lcom/disney/wdpro/support/dashboard/ImageCardItem;", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ImageCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final Integer backgroundColor;

    @Nullable
    private final String backgroundColorHex;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final Integer height;

    @Nullable
    private final ImageDefinition imageDefinition;

    @Nullable
    private final CTA moduleCta;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final String sourceGroupId;

    @NotNull
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public ImageCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty("backgroundColor") @Nullable Integer num, @JsonProperty("backgroundColorHex") @Nullable String str4, @JsonProperty("height") @Nullable Integer num2, @JsonProperty("moduleCta") @Nullable CTA cta) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.feature = feature;
        this.analyticsListValue = str3;
        this.imageDefinition = imageDefinition;
        this.backgroundColor = num;
        this.backgroundColorHex = str4;
        this.height = num2;
        this.moduleCta = cta;
        this.templateType = CardItem.Template.IMAGE;
    }

    public static /* synthetic */ ImageCardItem copy$default(ImageCardItem imageCardItem, CardItem.Module module, String str, String str2, Text text, long j, CardItem.Feature feature, String str3, ImageDefinition imageDefinition, Integer num, String str4, Integer num2, CTA cta, int i, Object obj) {
        if ((i & 1) != 0) {
            module = imageCardItem.moduleId;
        }
        return imageCardItem.copy(module, (i & 2) != 0 ? imageCardItem.dynamicModuleId : str, (i & 4) != 0 ? imageCardItem.sourceGroupId : str2, (i & 8) != 0 ? imageCardItem.moduleName : text, (i & 16) != 0 ? imageCardItem.updatedAt : j, (i & 32) != 0 ? imageCardItem.feature : feature, (i & 64) != 0 ? imageCardItem.analyticsListValue : str3, (i & 128) != 0 ? imageCardItem.imageDefinition : imageDefinition, (i & 256) != 0 ? imageCardItem.backgroundColor : num, (i & 512) != 0 ? imageCardItem.backgroundColorHex : str4, (i & 1024) != 0 ? imageCardItem.height : num2, (i & 2048) != 0 ? imageCardItem.moduleCta : cta);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final ImageCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty("backgroundColor") @Nullable Integer backgroundColor, @JsonProperty("backgroundColorHex") @Nullable String backgroundColorHex, @JsonProperty("height") @Nullable Integer height, @JsonProperty("moduleCta") @Nullable CTA moduleCta) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new ImageCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, feature, analyticsListValue, imageDefinition, backgroundColor, backgroundColorHex, height, moduleCta);
    }

    public boolean equals(@Nullable Object other) {
        CTA cta;
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ImageCardItem.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.ImageCardItem");
        ImageCardItem imageCardItem = (ImageCardItem) other;
        return getModuleId() == imageCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), imageCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), imageCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), imageCardItem.getModuleName()) && getFeature() == imageCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), imageCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.imageDefinition, imageCardItem.imageDefinition) && Intrinsics.areEqual(this.backgroundColor, imageCardItem.backgroundColor) && Intrinsics.areEqual(this.backgroundColorHex, imageCardItem.backgroundColorHex) && Intrinsics.areEqual(this.height, imageCardItem.height) && ((cta = this.moduleCta) == null || cta.equals(imageCardItem.moduleCta));
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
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
        int iHashCode3 = (((((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.feature.hashCode()) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode5 = (iHashCode4 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Integer num = this.backgroundColor;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.backgroundColorHex;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        CTA cta = this.moduleCta;
        return iHashCode8 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", feature=" + this.feature + ", analyticsListValue=" + this.analyticsListValue + ", imageDefinition=" + this.imageDefinition + ", backgroundColor=" + this.backgroundColor + ", backgroundColorHex=" + this.backgroundColorHex + ", height=" + this.height + ", moduleCta=" + this.moduleCta + ")";
    }

    public /* synthetic */ ImageCardItem(CardItem.Module module, String str, String str2, Text text, long j, CardItem.Feature feature, String str3, ImageDefinition imageDefinition, Integer num, String str4, Integer num2, CTA cta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? CardItem.Feature.DASHBOARD : feature, (i & 64) != 0 ? null : str3, imageDefinition, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : cta);
    }
}
