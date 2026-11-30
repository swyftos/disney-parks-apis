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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00106\u001a\u00020\u0013HÆ\u0003J\u0085\u0001\u00107\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/disney/wdpro/support/dashboard/BigTwoButtonCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "leftImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "leftCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "rightImage", "rightCta", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getAnalyticsListValue", "getLeftImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getLeftCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getRightImage", "getRightCta", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BigTwoButtonCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final CTA leftCta;

    @Nullable
    private final ImageDefinition leftImage;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA rightCta;

    @Nullable
    private final ImageDefinition rightImage;

    @Nullable
    private final String sourceGroupId;

    @NotNull
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public BigTwoButtonCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("leftImage") @Nullable ImageDefinition imageDefinition, @JsonProperty("leftCta") @Nullable CTA cta, @JsonProperty("rightImage") @Nullable ImageDefinition imageDefinition2, @JsonProperty("rightCta") @Nullable CTA cta2, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.leftImage = imageDefinition;
        this.leftCta = cta;
        this.rightImage = imageDefinition2;
        this.rightCta = cta2;
        this.feature = feature;
        this.templateType = CardItem.Template.BIG_TWO_BUTTON;
    }

    public static /* synthetic */ BigTwoButtonCardItem copy$default(BigTwoButtonCardItem bigTwoButtonCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, ImageDefinition imageDefinition, CTA cta, ImageDefinition imageDefinition2, CTA cta2, CardItem.Feature feature, int i, Object obj) {
        if ((i & 1) != 0) {
            module = bigTwoButtonCardItem.moduleId;
        }
        if ((i & 2) != 0) {
            str = bigTwoButtonCardItem.dynamicModuleId;
        }
        if ((i & 4) != 0) {
            str2 = bigTwoButtonCardItem.sourceGroupId;
        }
        if ((i & 8) != 0) {
            text = bigTwoButtonCardItem.moduleName;
        }
        if ((i & 16) != 0) {
            j = bigTwoButtonCardItem.updatedAt;
        }
        if ((i & 32) != 0) {
            str3 = bigTwoButtonCardItem.analyticsListValue;
        }
        if ((i & 64) != 0) {
            imageDefinition = bigTwoButtonCardItem.leftImage;
        }
        if ((i & 128) != 0) {
            cta = bigTwoButtonCardItem.leftCta;
        }
        if ((i & 256) != 0) {
            imageDefinition2 = bigTwoButtonCardItem.rightImage;
        }
        if ((i & 512) != 0) {
            cta2 = bigTwoButtonCardItem.rightCta;
        }
        if ((i & 1024) != 0) {
            feature = bigTwoButtonCardItem.feature;
        }
        CTA cta3 = cta2;
        CardItem.Feature feature2 = feature;
        long j2 = j;
        String str4 = str2;
        Text text2 = text;
        return bigTwoButtonCardItem.copy(module, str, str4, text2, j2, str3, imageDefinition, cta, imageDefinition2, cta3, feature2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getRightCta() {
        return this.rightCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDefinition getLeftImage() {
        return this.leftImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getLeftCta() {
        return this.leftCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ImageDefinition getRightImage() {
        return this.rightImage;
    }

    @NotNull
    public final BigTwoButtonCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("leftImage") @Nullable ImageDefinition leftImage, @JsonProperty("leftCta") @Nullable CTA leftCta, @JsonProperty("rightImage") @Nullable ImageDefinition rightImage, @JsonProperty("rightCta") @Nullable CTA rightCta, @JsonProperty(FtueActivity.EXTRA_LOB_ID) @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new BigTwoButtonCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, leftImage, leftCta, rightImage, rightCta, feature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BigTwoButtonCardItem)) {
            return false;
        }
        BigTwoButtonCardItem bigTwoButtonCardItem = (BigTwoButtonCardItem) other;
        return this.moduleId == bigTwoButtonCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, bigTwoButtonCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, bigTwoButtonCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, bigTwoButtonCardItem.moduleName) && this.updatedAt == bigTwoButtonCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, bigTwoButtonCardItem.analyticsListValue) && Intrinsics.areEqual(this.leftImage, bigTwoButtonCardItem.leftImage) && Intrinsics.areEqual(this.leftCta, bigTwoButtonCardItem.leftCta) && Intrinsics.areEqual(this.rightImage, bigTwoButtonCardItem.rightImage) && Intrinsics.areEqual(this.rightCta, bigTwoButtonCardItem.rightCta) && this.feature == bigTwoButtonCardItem.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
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
    public final CTA getLeftCta() {
        return this.leftCta;
    }

    @Nullable
    public final ImageDefinition getLeftImage() {
        return this.leftImage;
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

    @Nullable
    public final CTA getRightCta() {
        return this.rightCta;
    }

    @Nullable
    public final ImageDefinition getRightImage() {
        return this.rightImage;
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
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageDefinition imageDefinition = this.leftImage;
        int iHashCode5 = (iHashCode4 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        CTA cta = this.leftCta;
        int iHashCode6 = (iHashCode5 + (cta == null ? 0 : cta.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.rightImage;
        int iHashCode7 = (iHashCode6 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        CTA cta2 = this.rightCta;
        return ((iHashCode7 + (cta2 != null ? cta2.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    @NotNull
    public String toString() {
        return "BigTwoButtonCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", leftImage=" + this.leftImage + ", leftCta=" + this.leftCta + ", rightImage=" + this.rightImage + ", rightCta=" + this.rightCta + ", feature=" + this.feature + ")";
    }

    public /* synthetic */ BigTwoButtonCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, ImageDefinition imageDefinition, CTA cta, ImageDefinition imageDefinition2, CTA cta2, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, imageDefinition, cta, imageDefinition2, cta2, (i & 1024) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }
}
