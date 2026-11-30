package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J{\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0014\u0010\"\u001a\u00020#X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006="}, d2 = {"Lcom/disney/wdpro/support/dashboard/Inline2ButtonCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "text", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getText", "updatedAt", "", "getUpdatedAt", "()J", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Inline2ButtonCardItem extends CardItem {
    private final String analyticsListValue;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final ImageDefinition imageDefinition;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final Text text;
    private final long updatedAt;

    public static /* synthetic */ Inline2ButtonCardItem copy$default(Inline2ButtonCardItem inline2ButtonCardItem, CardItem.Module module, String str, String str2, Text text, CardItem.Feature feature, String str3, ImageDefinition imageDefinition, Text text2, CTA cta, CTA cta2, int i, Object obj) {
        if ((i & 1) != 0) {
            module = inline2ButtonCardItem.getModuleId();
        }
        if ((i & 2) != 0) {
            str = inline2ButtonCardItem.getDynamicModuleId();
        }
        if ((i & 4) != 0) {
            str2 = inline2ButtonCardItem.getSourceGroupId();
        }
        if ((i & 8) != 0) {
            text = inline2ButtonCardItem.getModuleName();
        }
        if ((i & 16) != 0) {
            feature = inline2ButtonCardItem.getFeature();
        }
        if ((i & 32) != 0) {
            str3 = inline2ButtonCardItem.getAnalyticsListValue();
        }
        if ((i & 64) != 0) {
            imageDefinition = inline2ButtonCardItem.imageDefinition;
        }
        if ((i & 128) != 0) {
            text2 = inline2ButtonCardItem.text;
        }
        if ((i & 256) != 0) {
            cta = inline2ButtonCardItem.primaryCta;
        }
        if ((i & 512) != 0) {
            cta2 = inline2ButtonCardItem.secondaryCta;
        }
        CTA cta3 = cta;
        CTA cta4 = cta2;
        ImageDefinition imageDefinition2 = imageDefinition;
        Text text3 = text2;
        CardItem.Feature feature2 = feature;
        String str4 = str3;
        return inline2ButtonCardItem.copy(module, str, str2, text, feature2, str4, imageDefinition2, text3, cta3, cta4);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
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

    public final CardItem.Feature component5() {
        return getFeature();
    }

    public final String component6() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final Inline2ButtonCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, CardItem.Feature feature, String analyticsListValue, ImageDefinition imageDefinition, Text text, CTA primaryCta, CTA secondaryCta) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new Inline2ButtonCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, feature, analyticsListValue, imageDefinition, text, primaryCta, secondaryCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Inline2ButtonCardItem)) {
            return false;
        }
        Inline2ButtonCardItem inline2ButtonCardItem = (Inline2ButtonCardItem) other;
        return getModuleId() == inline2ButtonCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), inline2ButtonCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), inline2ButtonCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), inline2ButtonCardItem.getModuleName()) && getFeature() == inline2ButtonCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), inline2ButtonCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.imageDefinition, inline2ButtonCardItem.imageDefinition) && Intrinsics.areEqual(this.text, inline2ButtonCardItem.text) && Intrinsics.areEqual(this.primaryCta, inline2ButtonCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, inline2ButtonCardItem.secondaryCta);
    }

    public int hashCode() {
        int iHashCode = ((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + getFeature().hashCode()) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode2 = (iHashCode + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Text text = this.text;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        return iHashCode4 + (cta2 != null ? cta2.hashCode() : 0);
    }

    public String toString() {
        return "Inline2ButtonCardItem(moduleId=" + getModuleId() + ", dynamicModuleId=" + getDynamicModuleId() + ", sourceGroupId=" + getSourceGroupId() + ", moduleName=" + getModuleName() + ", feature=" + getFeature() + ", analyticsListValue=" + getAnalyticsListValue() + ", imageDefinition=" + this.imageDefinition + ", text=" + this.text + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ')';
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ Inline2ButtonCardItem(CardItem.Module module, String str, String str2, Text text, CardItem.Feature feature, String str3, ImageDefinition imageDefinition, Text text2, CTA cta, CTA cta2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? CardItem.Feature.DASHBOARD : feature, (i & 32) != 0 ? null : str3, imageDefinition, text2, cta, cta2);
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
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final Text getText() {
        return this.text;
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Inline2ButtonCardItem(CardItem.Module module, String str, String str2, Text text, CardItem.Feature feature, String str3, ImageDefinition imageDefinition, Text text2, CTA cta, CTA cta2) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.feature = feature;
        this.analyticsListValue = str3;
        this.imageDefinition = imageDefinition;
        this.text = text2;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.templateType = CardItem.Template.INLINE_2_BUTTON;
        this.updatedAt = System.currentTimeMillis();
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }
}
