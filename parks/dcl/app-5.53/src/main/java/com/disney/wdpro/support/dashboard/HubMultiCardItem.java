package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0004R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010 \u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R \u0010*\u001a\b\u0012\u0004\u0012\u00020\b0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0004R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b1\u0010\u0004R\u001a\u00103\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u00108\u001a\u0002078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubMultiCardItem;", "Lcom/disney/wdpro/support/dashboard/MultiCardItemBase;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "getAnalyticsListValue", "title", "getTitle", "subtitle", "getSubtitle", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "getSecondaryCta", "", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "backgroundColorHex", "getBackgroundColorHex", "itemShadowColorHex", "getItemShadowColorHex", "", "updatedAt", "J", "getUpdatedAt", "()J", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class HubMultiCardItem extends MultiCardItemBase {
    private final String analyticsListValue;
    private final String backgroundColorHex;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final String itemShadowColorHex;
    private final List<Object> items;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final Text subtitle;
    private final Text title;
    private final long updatedAt;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubMultiCardItem)) {
            return false;
        }
        HubMultiCardItem hubMultiCardItem = (HubMultiCardItem) other;
        return this.moduleId == hubMultiCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, hubMultiCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, hubMultiCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, hubMultiCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, hubMultiCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, hubMultiCardItem.title) && Intrinsics.areEqual(this.subtitle, hubMultiCardItem.subtitle) && Intrinsics.areEqual(this.primaryCta, hubMultiCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hubMultiCardItem.secondaryCta) && Intrinsics.areEqual(this.items, hubMultiCardItem.items) && Intrinsics.areEqual(this.backgroundColorHex, hubMultiCardItem.backgroundColorHex) && Intrinsics.areEqual(this.itemShadowColorHex, hubMultiCardItem.itemShadowColorHex) && this.updatedAt == hubMultiCardItem.updatedAt && this.feature == hubMultiCardItem.feature;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode8 = (((iHashCode7 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.items.hashCode()) * 31;
        String str3 = this.backgroundColorHex;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemShadowColorHex;
        return ((((iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "HubMultiCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", items=" + this.items + ", backgroundColorHex=" + this.backgroundColorHex + ", itemShadowColorHex=" + this.itemShadowColorHex + ", updatedAt=" + this.updatedAt + ", feature=" + this.feature + ")";
    }
}
