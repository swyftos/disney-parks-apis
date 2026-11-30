package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0099\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0014\u0010)\u001a\u00020*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\n\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#¨\u0006B"}, d2 = {"Lcom/disney/wdpro/support/dashboard/MultiCardItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "title", "subtitle", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "items", "", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "backgroundColorHex", "itemShadowColorHex", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColorHex", "getDynamicModuleId", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getItemShadowColorHex", "getItems", "()Ljava/util/List;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MultiCardItem extends MultiCardItemBase {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiCardItem copy$default(MultiCardItem multiCardItem, CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List list, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            module = multiCardItem.getModuleId();
        }
        if ((i & 2) != 0) {
            str = multiCardItem.getDynamicModuleId();
        }
        if ((i & 4) != 0) {
            str2 = multiCardItem.getSourceGroupId();
        }
        if ((i & 8) != 0) {
            text = multiCardItem.getModuleName();
        }
        if ((i & 16) != 0) {
            str3 = multiCardItem.getAnalyticsListValue();
        }
        if ((i & 32) != 0) {
            text2 = multiCardItem.getTitle();
        }
        if ((i & 64) != 0) {
            text3 = multiCardItem.getSubtitle();
        }
        if ((i & 128) != 0) {
            cta = multiCardItem.getPrimaryCta();
        }
        if ((i & 256) != 0) {
            cta2 = multiCardItem.getSecondaryCta();
        }
        if ((i & 512) != 0) {
            list = multiCardItem.getItems();
        }
        if ((i & 1024) != 0) {
            str4 = multiCardItem.getBackgroundColorHex();
        }
        if ((i & 2048) != 0) {
            str5 = multiCardItem.getItemShadowColorHex();
        }
        String str6 = str4;
        String str7 = str5;
        CTA cta3 = cta2;
        List list2 = list;
        Text text4 = text3;
        CTA cta4 = cta;
        String str8 = str3;
        Text text5 = text2;
        return multiCardItem.copy(module, str, str2, text, str8, text5, text4, cta4, cta3, list2, str6, str7);
    }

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

    public final MultiCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, String analyticsListValue, Text title, Text subtitle, CTA primaryCta, CTA secondaryCta, List<ShowcaseItem> items, String backgroundColorHex, String itemShadowColorHex) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(items, "items");
        return new MultiCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, title, subtitle, primaryCta, secondaryCta, items, backgroundColorHex, itemShadowColorHex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiCardItem)) {
            return false;
        }
        MultiCardItem multiCardItem = (MultiCardItem) other;
        return getModuleId() == multiCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), multiCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), multiCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), multiCardItem.getModuleName()) && Intrinsics.areEqual(getAnalyticsListValue(), multiCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(getTitle(), multiCardItem.getTitle()) && Intrinsics.areEqual(getSubtitle(), multiCardItem.getSubtitle()) && Intrinsics.areEqual(getPrimaryCta(), multiCardItem.getPrimaryCta()) && Intrinsics.areEqual(getSecondaryCta(), multiCardItem.getSecondaryCta()) && Intrinsics.areEqual(getItems(), multiCardItem.getItems()) && Intrinsics.areEqual(getBackgroundColorHex(), multiCardItem.getBackgroundColorHex()) && Intrinsics.areEqual(getItemShadowColorHex(), multiCardItem.getItemShadowColorHex());
    }

    public int hashCode() {
        return (((((((((((((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getSubtitle() == null ? 0 : getSubtitle().hashCode())) * 31) + (getPrimaryCta() == null ? 0 : getPrimaryCta().hashCode())) * 31) + (getSecondaryCta() == null ? 0 : getSecondaryCta().hashCode())) * 31) + getItems().hashCode()) * 31) + (getBackgroundColorHex() == null ? 0 : getBackgroundColorHex().hashCode())) * 31) + (getItemShadowColorHex() != null ? getItemShadowColorHex().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MultiCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", title=").append(getTitle()).append(", subtitle=").append(getSubtitle()).append(", primaryCta=").append(getPrimaryCta()).append(", secondaryCta=").append(getSecondaryCta()).append(", items=").append(getItems()).append(", backgroundColorHex=").append(getBackgroundColorHex()).append(", itemShadowColorHex=");
        sb.append(getItemShadowColorHex()).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ MultiCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List list, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, text2, text3, (i & 128) != 0 ? null : cta, (i & 256) != 0 ? null : cta2, list, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, CTA cta, CTA cta2, List<ShowcaseItem> list, String str4, String str5) {
        super(module, null, null, null, null, null, null, 126, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(list, "items");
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
        this.templateType = CardItem.Template.MULTI_CARD;
        this.feature = CardItem.Feature.DASHBOARD;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.MultiCardItemBase, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }
}
