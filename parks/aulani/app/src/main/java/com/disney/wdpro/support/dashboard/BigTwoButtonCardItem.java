package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u0013HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0085\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006>"}, d2 = {"Lcom/disney/wdpro/support/dashboard/BigTwoButtonCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "leftImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "leftCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "rightImage", "rightCta", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getLeftCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getLeftImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getRightCta", "getRightImage", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getUpdatedAt", "()J", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BigTwoButtonCardItem extends CardItem {
    private final String analyticsListValue;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final CTA leftCta;
    private final ImageDefinition leftImage;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA rightCta;
    private final ImageDefinition rightImage;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final long updatedAt;

    public static /* synthetic */ BigTwoButtonCardItem copy$default(BigTwoButtonCardItem bigTwoButtonCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, ImageDefinition imageDefinition, CTA cta, ImageDefinition imageDefinition2, CTA cta2, CardItem.Feature feature, int i, Object obj) {
        if ((i & 1) != 0) {
            module = bigTwoButtonCardItem.getModuleId();
        }
        if ((i & 2) != 0) {
            str = bigTwoButtonCardItem.getDynamicModuleId();
        }
        if ((i & 4) != 0) {
            str2 = bigTwoButtonCardItem.getSourceGroupId();
        }
        if ((i & 8) != 0) {
            text = bigTwoButtonCardItem.getModuleName();
        }
        if ((i & 16) != 0) {
            j = bigTwoButtonCardItem.getUpdatedAt();
        }
        if ((i & 32) != 0) {
            str3 = bigTwoButtonCardItem.getAnalyticsListValue();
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
            feature = bigTwoButtonCardItem.getFeature();
        }
        CTA cta3 = cta2;
        CardItem.Feature feature2 = feature;
        long j2 = j;
        String str4 = str2;
        Text text2 = text;
        return bigTwoButtonCardItem.copy(module, str, str4, text2, j2, str3, imageDefinition, cta, imageDefinition2, cta3, feature2);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getRightCta() {
        return this.rightCta;
    }

    public final CardItem.Feature component11() {
        return getFeature();
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    public final Text component4() {
        return getModuleName();
    }

    public final long component5() {
        return getUpdatedAt();
    }

    public final String component6() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDefinition getLeftImage() {
        return this.leftImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getLeftCta() {
        return this.leftCta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ImageDefinition getRightImage() {
        return this.rightImage;
    }

    public final BigTwoButtonCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, String analyticsListValue, ImageDefinition leftImage, CTA leftCta, ImageDefinition rightImage, CTA rightCta, CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new BigTwoButtonCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, leftImage, leftCta, rightImage, rightCta, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BigTwoButtonCardItem)) {
            return false;
        }
        BigTwoButtonCardItem bigTwoButtonCardItem = (BigTwoButtonCardItem) other;
        return getModuleId() == bigTwoButtonCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), bigTwoButtonCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), bigTwoButtonCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), bigTwoButtonCardItem.getModuleName()) && getUpdatedAt() == bigTwoButtonCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), bigTwoButtonCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.leftImage, bigTwoButtonCardItem.leftImage) && Intrinsics.areEqual(this.leftCta, bigTwoButtonCardItem.leftCta) && Intrinsics.areEqual(this.rightImage, bigTwoButtonCardItem.rightImage) && Intrinsics.areEqual(this.rightCta, bigTwoButtonCardItem.rightCta) && getFeature() == bigTwoButtonCardItem.getFeature();
    }

    public int hashCode() {
        int iHashCode = ((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        ImageDefinition imageDefinition = this.leftImage;
        int iHashCode2 = (iHashCode + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        CTA cta = this.leftCta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.rightImage;
        int iHashCode4 = (iHashCode3 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        CTA cta2 = this.rightCta;
        return ((iHashCode4 + (cta2 != null ? cta2.hashCode() : 0)) * 31) + getFeature().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BigTwoButtonCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", leftImage=").append(this.leftImage).append(", leftCta=").append(this.leftCta).append(", rightImage=").append(this.rightImage).append(", rightCta=").append(this.rightCta).append(", feature=").append(getFeature()).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ BigTwoButtonCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, ImageDefinition imageDefinition, CTA cta, ImageDefinition imageDefinition2, CTA cta2, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, imageDefinition, cta, imageDefinition2, cta2, (i & 1024) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final ImageDefinition getLeftImage() {
        return this.leftImage;
    }

    public final CTA getLeftCta() {
        return this.leftCta;
    }

    public final ImageDefinition getRightImage() {
        return this.rightImage;
    }

    public final CTA getRightCta() {
        return this.rightCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigTwoButtonCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, ImageDefinition imageDefinition, CTA cta, ImageDefinition imageDefinition2, CTA cta2, CardItem.Feature feature) {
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

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}
