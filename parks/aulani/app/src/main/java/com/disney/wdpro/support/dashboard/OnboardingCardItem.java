package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003Jo\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u00106\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0014\u0010$\u001a\u00020%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006<"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OnboardingCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "shouldAutoPaginate", "", "closeButtonOnLastCard", "items", "", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;ZZLjava/util/List;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getCloseButtonOnLastCard", "()Z", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getShouldAutoPaginate", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "updatedAt", "", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OnboardingCardItem extends CardItem {
    private final String analyticsListValue;
    private final boolean closeButtonOnLastCard;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private List<OnboardingItem> items;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final boolean shouldAutoPaginate;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnboardingCardItem copy$default(OnboardingCardItem onboardingCardItem, CardItem.Module module, String str, String str2, Text text, String str3, boolean z, boolean z2, List list, CardItem.Feature feature, int i, Object obj) {
        if ((i & 1) != 0) {
            module = onboardingCardItem.getModuleId();
        }
        if ((i & 2) != 0) {
            str = onboardingCardItem.getDynamicModuleId();
        }
        if ((i & 4) != 0) {
            str2 = onboardingCardItem.getSourceGroupId();
        }
        if ((i & 8) != 0) {
            text = onboardingCardItem.getModuleName();
        }
        if ((i & 16) != 0) {
            str3 = onboardingCardItem.getAnalyticsListValue();
        }
        if ((i & 32) != 0) {
            z = onboardingCardItem.shouldAutoPaginate;
        }
        if ((i & 64) != 0) {
            z2 = onboardingCardItem.closeButtonOnLastCard;
        }
        if ((i & 128) != 0) {
            list = onboardingCardItem.items;
        }
        if ((i & 256) != 0) {
            feature = onboardingCardItem.getFeature();
        }
        List list2 = list;
        CardItem.Feature feature2 = feature;
        boolean z3 = z;
        boolean z4 = z2;
        String str4 = str3;
        String str5 = str2;
        return onboardingCardItem.copy(module, str, str5, text, str4, z3, z4, list2, feature2);
    }

    public final CardItem.Module component1() {
        return getModuleId();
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

    public final String component5() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShouldAutoPaginate() {
        return this.shouldAutoPaginate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCloseButtonOnLastCard() {
        return this.closeButtonOnLastCard;
    }

    public final List<OnboardingItem> component8() {
        return this.items;
    }

    public final CardItem.Feature component9() {
        return getFeature();
    }

    public final OnboardingCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, String analyticsListValue, boolean shouldAutoPaginate, boolean closeButtonOnLastCard, List<OnboardingItem> items, CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new OnboardingCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, shouldAutoPaginate, closeButtonOnLastCard, items, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingCardItem)) {
            return false;
        }
        OnboardingCardItem onboardingCardItem = (OnboardingCardItem) other;
        return getModuleId() == onboardingCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), onboardingCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), onboardingCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), onboardingCardItem.getModuleName()) && Intrinsics.areEqual(getAnalyticsListValue(), onboardingCardItem.getAnalyticsListValue()) && this.shouldAutoPaginate == onboardingCardItem.shouldAutoPaginate && this.closeButtonOnLastCard == onboardingCardItem.closeButtonOnLastCard && Intrinsics.areEqual(this.items, onboardingCardItem.items) && getFeature() == onboardingCardItem.getFeature();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + (getAnalyticsListValue() != null ? getAnalyticsListValue().hashCode() : 0)) * 31;
        boolean z = this.shouldAutoPaginate;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.closeButtonOnLastCard;
        return ((((i + (z2 ? 1 : z2)) * 31) + this.items.hashCode()) * 31) + getFeature().hashCode();
    }

    public String toString() {
        return "OnboardingCardItem(moduleId=" + getModuleId() + ", dynamicModuleId=" + getDynamicModuleId() + ", sourceGroupId=" + getSourceGroupId() + ", moduleName=" + getModuleName() + ", analyticsListValue=" + getAnalyticsListValue() + ", shouldAutoPaginate=" + this.shouldAutoPaginate + ", closeButtonOnLastCard=" + this.closeButtonOnLastCard + ", items=" + this.items + ", feature=" + getFeature() + ')';
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ OnboardingCardItem(CardItem.Module module, String str, String str2, Text text, String str3, boolean z, boolean z2, List list, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, z, z2, list, (i & 256) != 0 ? CardItem.Feature.DASHBOARD : feature);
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
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final boolean getShouldAutoPaginate() {
        return this.shouldAutoPaginate;
    }

    public final boolean getCloseButtonOnLastCard() {
        return this.closeButtonOnLastCard;
    }

    public final List<OnboardingItem> getItems() {
        return this.items;
    }

    public final void setItems(List<OnboardingItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingCardItem(CardItem.Module module, String str, String str2, Text text, String str3, boolean z, boolean z2, List<OnboardingItem> list, CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.shouldAutoPaginate = z;
        this.closeButtonOnLastCard = z2;
        this.items = list;
        this.feature = feature;
        this.templateType = CardItem.Template.ONBOARDING;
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
