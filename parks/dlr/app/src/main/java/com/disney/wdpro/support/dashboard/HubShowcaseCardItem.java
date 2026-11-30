package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B±\u0001\b\u0007\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0003\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010A\u001a\u00020\u0012HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0015HÆ\u0003J\t\u0010D\u001a\u00020\u0017HÆ\u0003J\t\u0010E\u001a\u00020\u0019HÆ\u0003J±\u0001\u0010F\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u0011\u001a\u00020\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0014\u001a\u00020\u00152\b\b\u0003\u0010\u0016\u001a\u00020\u00172\b\b\u0003\u0010\u0018\u001a\u00020\u0019HÆ\u0001J\u0013\u0010G\u001a\u00020\u00152\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010.R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u000204X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006M"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubShowcaseCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", CBSpecialEventsConstants.TITLE, "subtitle", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "backgroundColorHex", "isShowPlayButton", "", "updatedAt", "", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageOrientation;Ljava/lang/String;ZJLcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "getSubtitle", "getImageOrientation", "()Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "getBackgroundColorHex", "()Z", "getUpdatedAt", "()J", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HubShowcaseCardItem extends ShowcaseCardItem {
    public static final int $stable = 8;

    @Nullable
    private final String backgroundColorHex;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final ImageDefinition imageDefinition;

    @NotNull
    private final ImageOrientation imageOrientation;
    private final boolean isShowPlayButton;

    @Nullable
    private final CTA moduleCta;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final Text title;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HubShowcaseCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text2, @JsonProperty("subtitle") @Nullable Text text3, @JsonProperty("imageOrientation") @NotNull ImageOrientation imageOrientation, @JsonProperty("backgroundColorHex") @Nullable String str3, @JsonProperty("isShowPlayButton") boolean z, @JsonProperty("updatedAt") long j, @JsonProperty("feature") @NotNull CardItem.Feature feature) {
        super(module, text, 0L, null, null, null, null, imageDefinition, text2, null, null, imageOrientation, null, null, 13948, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.imageDefinition = imageDefinition;
        this.title = text2;
        this.subtitle = text3;
        this.imageOrientation = imageOrientation;
        this.backgroundColorHex = str3;
        this.isShowPlayButton = z;
        this.updatedAt = j;
        this.feature = feature;
        this.templateType = CardItem.Template.HUB_SHOWCASE;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsShowPlayButton() {
        return this.isShowPlayButton;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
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

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @NotNull
    public final HubShowcaseCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("imageOrientation") @NotNull ImageOrientation imageOrientation, @JsonProperty("backgroundColorHex") @Nullable String backgroundColorHex, @JsonProperty("isShowPlayButton") boolean isShowPlayButton, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("feature") @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new HubShowcaseCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, primaryCta, secondaryCta, moduleCta, imageDefinition, title, subtitle, imageOrientation, backgroundColorHex, isShowPlayButton, updatedAt, feature);
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubShowcaseCardItem)) {
            return false;
        }
        HubShowcaseCardItem hubShowcaseCardItem = (HubShowcaseCardItem) other;
        return this.moduleId == hubShowcaseCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, hubShowcaseCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, hubShowcaseCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, hubShowcaseCardItem.moduleName) && Intrinsics.areEqual(this.primaryCta, hubShowcaseCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hubShowcaseCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, hubShowcaseCardItem.moduleCta) && Intrinsics.areEqual(this.imageDefinition, hubShowcaseCardItem.imageDefinition) && Intrinsics.areEqual(this.title, hubShowcaseCardItem.title) && Intrinsics.areEqual(this.subtitle, hubShowcaseCardItem.subtitle) && this.imageOrientation == hubShowcaseCardItem.imageOrientation && Intrinsics.areEqual(this.backgroundColorHex, hubShowcaseCardItem.backgroundColorHex) && this.isShowPlayButton == hubShowcaseCardItem.isShowPlayButton && this.updatedAt == hubShowcaseCardItem.updatedAt && this.feature == hubShowcaseCardItem.feature;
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

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @NotNull
    public ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode5 = (iHashCode4 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode6 = (iHashCode5 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode7 = (iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode8 = (iHashCode7 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode9 = (((iHashCode8 + (text3 == null ? 0 : text3.hashCode())) * 31) + this.imageOrientation.hashCode()) * 31;
        String str2 = this.backgroundColorHex;
        return ((((((iHashCode9 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isShowPlayButton)) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.feature.hashCode();
    }

    public final boolean isShowPlayButton() {
        return this.isShowPlayButton;
    }

    @NotNull
    public String toString() {
        return "HubShowcaseCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", imageOrientation=" + this.imageOrientation + ", backgroundColorHex=" + this.backgroundColorHex + ", isShowPlayButton=" + this.isShowPlayButton + ", updatedAt=" + this.updatedAt + ", feature=" + this.feature + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubShowcaseCardItem(CardItem.Module module, String str, String str2, Text text, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, ImageOrientation imageOrientation, String str3, boolean z, long j, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_SHOWCASE : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : cta, (i & 32) != 0 ? null : cta2, (i & 64) != 0 ? null : cta3, imageDefinition, (i & 256) != 0 ? null : text2, (i & 512) != 0 ? null : text3, (i & 1024) != 0 ? ImageOrientation.TOP : imageOrientation, (i & 2048) != 0 ? null : str3, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? System.currentTimeMillis() : j, (i & 16384) != 0 ? CardItem.Feature.HUB : feature);
    }
}
