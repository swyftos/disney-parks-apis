package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0015HÆ\u0003J\t\u00107\u001a\u00020\u0017HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003J\u00ad\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0014\u0010+\u001a\u00020,X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0016\u0010\n\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006H"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubMultiCardItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "title", "subtitle", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "items", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "backgroundColorHex", "itemShadowColorHex", "updatedAt", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JLcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColorHex", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getItemShadowColorHex", "getItems", "()Ljava/util/List;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubMultiCardItem extends MultiCardItemBase {
    private final String analyticsListValue;
    private final String backgroundColorHex;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final String itemShadowColorHex;
    private final List<ShowcaseItem> items;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final long updatedAt;

    public final CardItem.Module component1() {
        return getModuleId();
    }

    public final List<ShowcaseItem> component10() {
        return getItems();
    }

    public final String component11() {
        return getBackgroundColorHex();
    }

    public final String component12() {
        return getItemShadowColorHex();
    }

    public final long component13() {
        return getUpdatedAt();
    }

    public final CardItem.Feature component14() {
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

    public final String component5() {
        return getAnalyticsListValue();
    }

    public final Text component6() {
        return getTitle();
    }

    public final Text component7() {
        return getSubtitle();
    }

    public final CTA component8() {
        return getPrimaryCta();
    }

    public final CTA component9() {
        return getSecondaryCta();
    }

    public final HubMultiCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, String analyticsListValue, Text title, Text subtitle, CTA primaryCta, CTA secondaryCta, List<ShowcaseItem> items, String backgroundColorHex, String itemShadowColorHex, long updatedAt, CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new HubMultiCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, title, subtitle, primaryCta, secondaryCta, items, backgroundColorHex, itemShadowColorHex, updatedAt, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubMultiCardItem)) {
            return false;
        }
        HubMultiCardItem hubMultiCardItem = (HubMultiCardItem) other;
        return getModuleId() == hubMultiCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), hubMultiCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), hubMultiCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), hubMultiCardItem.getModuleName()) && Intrinsics.areEqual(getAnalyticsListValue(), hubMultiCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(getTitle(), hubMultiCardItem.getTitle()) && Intrinsics.areEqual(getSubtitle(), hubMultiCardItem.getSubtitle()) && Intrinsics.areEqual(getPrimaryCta(), hubMultiCardItem.getPrimaryCta()) && Intrinsics.areEqual(getSecondaryCta(), hubMultiCardItem.getSecondaryCta()) && Intrinsics.areEqual(getItems(), hubMultiCardItem.getItems()) && Intrinsics.areEqual(getBackgroundColorHex(), hubMultiCardItem.getBackgroundColorHex()) && Intrinsics.areEqual(getItemShadowColorHex(), hubMultiCardItem.getItemShadowColorHex()) && getUpdatedAt() == hubMultiCardItem.getUpdatedAt() && getFeature() == hubMultiCardItem.getFeature();
    }

    public int hashCode() {
        return (((((((((((((((((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getSubtitle() == null ? 0 : getSubtitle().hashCode())) * 31) + (getPrimaryCta() == null ? 0 : getPrimaryCta().hashCode())) * 31) + (getSecondaryCta() == null ? 0 : getSecondaryCta().hashCode())) * 31) + getItems().hashCode()) * 31) + (getBackgroundColorHex() == null ? 0 : getBackgroundColorHex().hashCode())) * 31) + (getItemShadowColorHex() != null ? getItemShadowColorHex().hashCode() : 0)) * 31) + Long.hashCode(getUpdatedAt())) * 31) + getFeature().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HubMultiCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", title=").append(getTitle()).append(", subtitle=").append(getSubtitle()).append(", primaryCta=").append(getPrimaryCta()).append(", secondaryCta=").append(getSecondaryCta()).append(", items=").append(getItems()).append(", backgroundColorHex=").append(getBackgroundColorHex()).append(", itemShadowColorHex=");
        sb.append(getItemShadowColorHex()).append(", updatedAt=").append(getUpdatedAt()).append(", feature=").append(getFeature()).append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubMultiCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List list, String str4, String str5, long j, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_MULTI_VIDEOS : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : text2, (i & 64) != 0 ? null : text3, (i & 128) != 0 ? null : cta, (i & 256) != 0 ? null : cta2, list, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? System.currentTimeMillis() : j, (i & 8192) != 0 ? CardItem.Feature.HUB : feature);
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public List<ShowcaseItem> getItems() {
        return this.items;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase
    public String getItemShadowColorHex() {
        return this.itemShadowColorHex;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubMultiCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List<ShowcaseItem> list, String str4, String str5, long j, CardItem.Feature feature) {
        super(module, null, null, null, null, null, null, 126, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.title = text2;
        this.subtitle = text3;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.items = list;
        this.backgroundColorHex = str4;
        this.itemShadowColorHex = str5;
        this.updatedAt = j;
        this.feature = feature;
        this.templateType = CardItem.Template.HUB_MULTI_VIDEOS;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}
