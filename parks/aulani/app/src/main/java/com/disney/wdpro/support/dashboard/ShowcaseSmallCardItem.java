package com.disney.wdpro.support.dashboard;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010)J\u0017\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010=\u001a\u00020\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jº\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0096\u0002J\t\u0010H\u001a\u00020\u0015HÖ\u0001J\t\u0010I\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0016\u0010\r\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0014\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u0010\u0011\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006J"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "subtitle", "minitext", "selectedIndexForProgressIndicator", "", "impressionTrackingAnalytics", "", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/Integer;Ljava/util/Map;)V", "getDynamicModuleId", "()Ljava/lang/String;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getMinitext", "()Lcom/disney/wdpro/support/dashboard/Text;", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "getPrimaryCta", "getSecondaryCta", "getSelectedIndexForProgressIndicator", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/Integer;Ljava/util/Map;)Lcom/disney/wdpro/support/dashboard/ShowcaseSmallCardItem;", "equals", "", "other", "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ShowcaseSmallCardItem extends ShowcaseCardItem {
    private final String dynamicModuleId;
    private final ImageDefinition imageDefinition;
    private final Map<String, String> impressionTrackingAnalytics;
    private final Text minitext;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final Integer selectedIndexForProgressIndicator;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final long updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowcaseSmallCardItem copy$default(ShowcaseSmallCardItem showcaseSmallCardItem, CardItem.Module module, String str, String str2, Text text, long j, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, Integer num, Map map, int i, Object obj) {
        ShowcaseSmallCardItem showcaseSmallCardItem2;
        Integer num2;
        CardItem.Module moduleId = (i & 1) != 0 ? showcaseSmallCardItem.getModuleId() : module;
        String dynamicModuleId = (i & 2) != 0 ? showcaseSmallCardItem.getDynamicModuleId() : str;
        String sourceGroupId = (i & 4) != 0 ? showcaseSmallCardItem.getSourceGroupId() : str2;
        Text moduleName = (i & 8) != 0 ? showcaseSmallCardItem.getModuleName() : text;
        long updatedAt = (i & 16) != 0 ? showcaseSmallCardItem.getUpdatedAt() : j;
        CTA primaryCta = (i & 32) != 0 ? showcaseSmallCardItem.getPrimaryCta() : cta;
        CTA secondaryCta = (i & 64) != 0 ? showcaseSmallCardItem.getSecondaryCta() : cta2;
        CTA moduleCta = (i & 128) != 0 ? showcaseSmallCardItem.getModuleCta() : cta3;
        ImageDefinition imageDefinition2 = (i & 256) != 0 ? showcaseSmallCardItem.getImageDefinition() : imageDefinition;
        Text title = (i & 512) != 0 ? showcaseSmallCardItem.getTitle() : text2;
        Text subtitle = (i & 1024) != 0 ? showcaseSmallCardItem.getSubtitle() : text3;
        Text minitext = (i & 2048) != 0 ? showcaseSmallCardItem.getMinitext() : text4;
        if ((i & 4096) != 0) {
            showcaseSmallCardItem2 = showcaseSmallCardItem;
            num2 = showcaseSmallCardItem2.selectedIndexForProgressIndicator;
        } else {
            showcaseSmallCardItem2 = showcaseSmallCardItem;
            num2 = num;
        }
        return showcaseSmallCardItem2.copy(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, primaryCta, secondaryCta, moduleCta, imageDefinition2, title, subtitle, minitext, num2, (i & 8192) != 0 ? showcaseSmallCardItem2.getImpressionTrackingAnalytics() : map);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    public final Text component10() {
        return getTitle();
    }

    public final Text component11() {
        return getSubtitle();
    }

    public final Text component12() {
        return getMinitext();
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getSelectedIndexForProgressIndicator() {
        return this.selectedIndexForProgressIndicator;
    }

    public final Map<String, String> component14() {
        return getImpressionTrackingAnalytics();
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

    public final CTA component6() {
        return getPrimaryCta();
    }

    public final CTA component7() {
        return getSecondaryCta();
    }

    public final CTA component8() {
        return getModuleCta();
    }

    public final ImageDefinition component9() {
        return getImageDefinition();
    }

    public final ShowcaseSmallCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, long updatedAt, CTA primaryCta, CTA secondaryCta, CTA moduleCta, ImageDefinition imageDefinition, Text title, Text subtitle, Text minitext, Integer selectedIndexForProgressIndicator, Map<String, String> impressionTrackingAnalytics) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ShowcaseSmallCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, primaryCta, secondaryCta, moduleCta, imageDefinition, title, subtitle, minitext, selectedIndexForProgressIndicator, impressionTrackingAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getPrimaryCta() == null ? 0 : getPrimaryCta().hashCode())) * 31) + (getSecondaryCta() == null ? 0 : getSecondaryCta().hashCode())) * 31) + (getModuleCta() == null ? 0 : getModuleCta().hashCode())) * 31) + (getImageDefinition() == null ? 0 : getImageDefinition().hashCode())) * 31) + getTitle().hashCode()) * 31) + (getSubtitle() == null ? 0 : getSubtitle().hashCode())) * 31) + (getMinitext() == null ? 0 : getMinitext().hashCode())) * 31;
        Integer num = this.selectedIndexForProgressIndicator;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (getImpressionTrackingAnalytics() != null ? getImpressionTrackingAnalytics().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShowcaseSmallCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", primaryCta=").append(getPrimaryCta()).append(", secondaryCta=").append(getSecondaryCta()).append(", moduleCta=").append(getModuleCta()).append(", imageDefinition=").append(getImageDefinition()).append(", title=").append(getTitle()).append(", subtitle=").append(getSubtitle()).append(", minitext=");
        sb.append(getMinitext()).append(", selectedIndexForProgressIndicator=").append(this.selectedIndexForProgressIndicator).append(", impressionTrackingAnalytics=").append(getImpressionTrackingAnalytics()).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ ShowcaseSmallCardItem(CardItem.Module module, String str, String str2, Text text, long j, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, Integer num, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : cta, (i & 64) != 0 ? null : cta2, (i & 128) != 0 ? null : cta3, (i & 256) != 0 ? null : imageDefinition, text2, (i & 1024) != 0 ? null : text3, (i & 2048) != 0 ? null : text4, (i & 4096) != 0 ? null : num, (i & 8192) != 0 ? null : map);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getMinitext() {
        return this.minitext;
    }

    public final Integer getSelectedIndexForProgressIndicator() {
        return this.selectedIndexForProgressIndicator;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowcaseSmallCardItem(CardItem.Module module, String str, String str2, Text text, long j, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, Integer num, Map<String, String> map) {
        super(module, null, 0L, null, null, null, null, imageDefinition, text2, null, null, ImageOrientation.RIGHT, map, null, 9854, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(text2, "title");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.imageDefinition = imageDefinition;
        this.title = text2;
        this.subtitle = text3;
        this.minitext = text4;
        this.selectedIndexForProgressIndicator = num;
        this.impressionTrackingAnalytics = map;
        this.templateType = CardItem.Template.SHOWCASE_SMALL;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(Object other) {
        CTA primaryCta;
        CTA secondaryCta;
        CTA moduleCta;
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, getClass())) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.ShowcaseSmallCardItem");
        ShowcaseSmallCardItem showcaseSmallCardItem = (ShowcaseSmallCardItem) other;
        return getModuleId() == showcaseSmallCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), showcaseSmallCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), showcaseSmallCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), showcaseSmallCardItem.getModuleName()) && ((primaryCta = getPrimaryCta()) == null || primaryCta.equals(showcaseSmallCardItem.getPrimaryCta())) && (((secondaryCta = getSecondaryCta()) == null || secondaryCta.equals(showcaseSmallCardItem.getSecondaryCta())) && (((moduleCta = getModuleCta()) == null || moduleCta.equals(showcaseSmallCardItem.getModuleCta())) && Intrinsics.areEqual(getTitle(), showcaseSmallCardItem.getTitle()) && Intrinsics.areEqual(getSubtitle(), showcaseSmallCardItem.getSubtitle()) && Intrinsics.areEqual(getMinitext(), showcaseSmallCardItem.getMinitext()) && Intrinsics.areEqual(this.selectedIndexForProgressIndicator, showcaseSmallCardItem.selectedIndexForProgressIndicator) && Intrinsics.areEqual(getImpressionTrackingAnalytics(), showcaseSmallCardItem.getImpressionTrackingAnalytics()) && getFeature() == showcaseSmallCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), showcaseSmallCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(getImageDefinition(), showcaseSmallCardItem.getImageDefinition())));
    }
}
