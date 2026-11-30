package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0012HÆ\u0003J\t\u0010,\u001a\u00020\u0014HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u008f\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006="}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubSectionHeaderCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "backgroundColorHex", "icon", "iconColorHex", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/CardItem$Template;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColorHex", "getCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getIcon", "getIconColorHex", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getSourceGroupId", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubSectionHeaderCardItem extends CardItem {
    private final String analyticsListValue;
    private final String backgroundColorHex;
    private final CTA cta;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final String icon;
    private final String iconColorHex;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final long updatedAt;

    public HubSectionHeaderCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ HubSectionHeaderCardItem copy$default(HubSectionHeaderCardItem hubSectionHeaderCardItem, CardItem.Module module, String str, String str2, Text text, long j, String str3, String str4, String str5, String str6, CTA cta, CardItem.Feature feature, CardItem.Template template, int i, Object obj) {
        if ((i & 1) != 0) {
            module = hubSectionHeaderCardItem.getModuleId();
        }
        return hubSectionHeaderCardItem.copy(module, (i & 2) != 0 ? hubSectionHeaderCardItem.getDynamicModuleId() : str, (i & 4) != 0 ? hubSectionHeaderCardItem.getSourceGroupId() : str2, (i & 8) != 0 ? hubSectionHeaderCardItem.getModuleName() : text, (i & 16) != 0 ? hubSectionHeaderCardItem.getUpdatedAt() : j, (i & 32) != 0 ? hubSectionHeaderCardItem.getAnalyticsListValue() : str3, (i & 64) != 0 ? hubSectionHeaderCardItem.backgroundColorHex : str4, (i & 128) != 0 ? hubSectionHeaderCardItem.icon : str5, (i & 256) != 0 ? hubSectionHeaderCardItem.iconColorHex : str6, (i & 512) != 0 ? hubSectionHeaderCardItem.cta : cta, (i & 1024) != 0 ? hubSectionHeaderCardItem.getFeature() : feature, (i & 2048) != 0 ? hubSectionHeaderCardItem.getTemplateType() : template);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    public final CardItem.Feature component11() {
        return getFeature();
    }

    public final CardItem.Template component12() {
        return getTemplateType();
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
    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIconColorHex() {
        return this.iconColorHex;
    }

    public final HubSectionHeaderCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, String analyticsListValue, String backgroundColorHex, String icon, String iconColorHex, CTA cta, CardItem.Feature feature, CardItem.Template templateType) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        return new HubSectionHeaderCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, analyticsListValue, backgroundColorHex, icon, iconColorHex, cta, feature, templateType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubSectionHeaderCardItem)) {
            return false;
        }
        HubSectionHeaderCardItem hubSectionHeaderCardItem = (HubSectionHeaderCardItem) other;
        return getModuleId() == hubSectionHeaderCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), hubSectionHeaderCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), hubSectionHeaderCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), hubSectionHeaderCardItem.getModuleName()) && getUpdatedAt() == hubSectionHeaderCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), hubSectionHeaderCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.backgroundColorHex, hubSectionHeaderCardItem.backgroundColorHex) && Intrinsics.areEqual(this.icon, hubSectionHeaderCardItem.icon) && Intrinsics.areEqual(this.iconColorHex, hubSectionHeaderCardItem.iconColorHex) && Intrinsics.areEqual(this.cta, hubSectionHeaderCardItem.cta) && getFeature() == hubSectionHeaderCardItem.getFeature() && getTemplateType() == hubSectionHeaderCardItem.getTemplateType();
    }

    public int hashCode() {
        int iHashCode = ((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        String str = this.backgroundColorHex;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconColorHex;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CTA cta = this.cta;
        return ((((iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 31) + getFeature().hashCode()) * 31) + getTemplateType().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HubSectionHeaderCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", backgroundColorHex=").append(this.backgroundColorHex).append(", icon=").append(this.icon).append(", iconColorHex=").append(this.iconColorHex).append(", cta=").append(this.cta).append(", feature=").append(getFeature()).append(", templateType=");
        sb.append(getTemplateType()).append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubSectionHeaderCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, String str4, String str5, String str6, CTA cta, CardItem.Feature feature, CardItem.Template template, int i, DefaultConstructorMarker defaultConstructorMarker) {
        module = (i & 1) != 0 ? CardItem.Module.HUB_SECTION_HEADER : module;
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) == 0 ? cta : null, (i & 1024) != 0 ? CardItem.Feature.HUB : feature, (i & 2048) != 0 ? CardItem.Template.HUB_SECTION_HEADER : template);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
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

    public final String getBackgroundColorHex() {
        return this.backgroundColorHex;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIconColorHex() {
        return this.iconColorHex;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubSectionHeaderCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, String str4, String str5, String str6, CTA cta, CardItem.Feature feature, CardItem.Template template) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        Intrinsics.checkNotNullParameter(template, "templateType");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str3;
        this.backgroundColorHex = str4;
        this.icon = str5;
        this.iconColorHex = str6;
        this.cta = cta;
        this.feature = feature;
        this.templateType = template;
    }
}
